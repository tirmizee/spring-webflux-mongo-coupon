package com.tirmizee;

import com.tirmizee.repository.CouponRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringWebfluxMongoCouponApplication {

	public static void main(String[] args) {
		var context = SpringApplication.run(SpringWebfluxMongoCouponApplication.class, args);
		var repo = context.getBean(CouponRepository.class);
//		var external = context.getBean(ExternalService.class);
//		var service = context.getBean(CouponService.class);

//		var all  = repo
//				.findAll()
//				.filter(o -> o.getState().equals(CouponState.USED))
//				.collectList()
//				.doOnNext(System.out::println);
//		all.subscribe();
//
//		repo.redeemOneCoupon("CP001", "41001")
//				.doOnNext(System.out::println)
//				.subscribe();
//
//		repo.redeemOneCoupon("CP001", "41002")
//				.doOnNext(System.out::println)
//				.subscribe();
//
//		repo.redeemOneCoupon("CP001", "41003", "2221")
//				.doOnNext(System.out::println)
//				.subscribe();
//
//		var request = new ExternalRequest();
//		request.setCifid("C123456");
//		request.setCardRef("CARD-001");
//		request.setPromoCode("PROMO-INVALID");
//		external.register(request)
//				.doOnSuccess(System.out::println)
//				.subscribe();

//		service.registerCoupon("CP001","C123456", "INVALID").subscribe();
	}

}
