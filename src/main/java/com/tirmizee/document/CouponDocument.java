package com.tirmizee.document;

import com.tirmizee.constant.CouponState;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document("coupons")
public class CouponDocument {

    @Id
    private String id;
    private String campaignCode;
    private String couponCode;
    private CouponState state;
    private String customerId;
    private String cardRef;
    private Instant registeredDate;
    private Instant expiredDate;
    private Instant createdDate;
    private Instant updatedDate;

    @Override
    public String toString() {
        return String.format(
                "{" +
                        "\"id\":\"%s\", " +
                        "\"campaignCode\":\"%s\", " +
                        "\"couponCode\":\"%s\", " +
                        "\"state\":\"%s\", " +
                        "\"customerId\":\"%s\", " +
                        "\"cardRef\":\"%s\", " +
                        "\"registeredDate\":\"%s\", " +
                        "\"expiredDate\":\"%s\", " +
                        "\"createdDate\":\"%s\", " +
                        "\"updatedDate\":\"%s\"" +
                        "}",
                id, campaignCode, couponCode, state, customerId, cardRef,
                registeredDate, expiredDate, createdDate, updatedDate
        );
    }

}
