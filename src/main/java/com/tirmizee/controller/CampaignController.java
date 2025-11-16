package com.tirmizee.controller;

import com.tirmizee.document.CouponDocument;
import com.tirmizee.service.CouponService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/campaign")
public class CampaignController {

    private final CouponService couponService;

    @PostMapping("/redeem")
    public Mono<CouponDocument> redeemCoupon(
            @RequestParam String campaignCode,
            @RequestParam String customerId,
            @RequestParam String cardRef) {
        return couponService.redeemCoupon(campaignCode, customerId, cardRef);
    }

}
