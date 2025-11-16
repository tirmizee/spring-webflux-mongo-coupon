package com.tirmizee.repository;

import com.tirmizee.DateTimeUtils;
import com.tirmizee.constant.CouponState;
import com.tirmizee.document.CouponDocument;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.time.Instant;

@Slf4j
@Repository
@RequiredArgsConstructor
public class CustomCouponRepositoryImpl implements CustomCouponRepository {

    private final ReactiveMongoTemplate reactiveMongoTemplate;

    @Override
    public Mono<CouponDocument> redeemOneCoupon(String campaignCode, String customerId, String cardRef) {

        Criteria criteria = Criteria
                .where("campaignCode").is(campaignCode)
                .and("state").is(CouponState.UNUSED);

        Query query = new Query(criteria).limit(1);

        Instant now = Instant.now();
        Instant endOfDay = DateTimeUtils.toEndOfDay(now);

        Update update = new Update()
                .set("state", CouponState.USED)
                .set("customerId", customerId)
                .set("cardRef",cardRef)
                .set("registeredDate", now)
                .set("expiredDate", endOfDay)
                .set("updateDate", now);

        FindAndModifyOptions opts = FindAndModifyOptions
                .options()
                .returnNew(true);

        return reactiveMongoTemplate.findAndModify(query, update, opts, CouponDocument.class);
    }

    @Override
    public Mono<CouponDocument> rollbackCoupon(String campaignCode, String couponCode) {

        Criteria criteria = Criteria
                .where("campaignCode").is(campaignCode)
                .and("couponCode").is(couponCode)
                .and("state").is(CouponState.USED);

        Query query = new Query(criteria);

        Update update = new Update()
                .set("state", CouponState.UNUSED)
                .unset("customerId")
                .unset("cardRef")
                .set("updateDate", Instant.now());

        FindAndModifyOptions options = FindAndModifyOptions
                .options()
                .returnNew(true);

        return reactiveMongoTemplate.findAndModify(query, update, options, CouponDocument.class);
    }
}
