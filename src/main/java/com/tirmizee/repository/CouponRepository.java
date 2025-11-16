package com.tirmizee.repository;

import com.tirmizee.document.CouponDocument;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

public interface CouponRepository extends ReactiveMongoRepository<CouponDocument, String>, CustomCouponRepository {

}
