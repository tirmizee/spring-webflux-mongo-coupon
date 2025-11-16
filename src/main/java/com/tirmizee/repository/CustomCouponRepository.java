package com.tirmizee.repository;

import com.tirmizee.document.CouponDocument;
import reactor.core.publisher.Mono;

public interface CustomCouponRepository {
    Mono<CouponDocument> redeemOneCoupon(String campaignCode, String customerId, String cardRef);
    Mono<CouponDocument> rollbackCoupon(String campaignCode, String couponCode);
}
