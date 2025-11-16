package com.tirmizee.service;

import com.tirmizee.document.CouponDocument;
import com.tirmizee.repository.CouponRepository;
import com.tirmizee.service.model.ExternalRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Slf4j
@Service
@RequiredArgsConstructor
public class CouponService {

    private final CouponRepository couponRepository;
    private final ExternalService externalService;

    public Mono<CouponDocument> redeemCoupon(String campaignCode, String customerId, String cardRef) {
        return couponRepository.redeemOneCoupon(campaignCode, customerId, cardRef)
                .doOnNext(coupon -> System.out.println("Redeemed couponId: " + coupon.getId() + " by " + customerId))
                .doOnError(err -> System.err.println("Failed to redeem coupon: " + err.getMessage()));
    }

    public Mono<String> registerCoupon(String campaignCode, String customerId, String cardRef) {
        return couponRepository.redeemOneCoupon(campaignCode, customerId, cardRef)
                .flatMap(coupon -> {

                    log.info("STEP 1: " + coupon);

                    var request = new ExternalRequest();
                    request.setCifid(customerId);
                    request.setCardRef("CARD-001");
                    request.setPromoCode(campaignCode);

                    return externalService.register(request)
                            .flatMap(response -> {


                                log.info("STEP 2: " + response);
                                return Mono.just("SSS");

                            }).onErrorResume(ex -> {
                                log.error("External register failed: {}", ex.toString());
                                return couponRepository.rollbackCoupon(campaignCode, coupon.getCouponCode())
                                        .doOnSuccess(o -> log.info("rollback success: {} {}", o.getCampaignCode(), o.getCouponCode()))
                                        .then(Mono.error(new IllegalStateException("External registration failed")));
                            });
                });
    }

}
