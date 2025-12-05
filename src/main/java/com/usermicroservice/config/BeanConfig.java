package com.usermicroservice.config;

import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.web.client.RestTemplate;

import com.usermicroservice.endpoint.HotelEndPoint;
import com.usermicroservice.endpoint.ReviewEndPoint;

@Configuration
public class BeanConfig {

	@Autowired
	private Environment environment;
	
	
	@Bean
	ModelMapper modelMapper() {
		ModelMapper mapper = new ModelMapper();
		mapper.getConfiguration().setAmbiguityIgnored(true).setMatchingStrategy(MatchingStrategies.STRICT);
		return mapper;

	}

	@Bean
	@LoadBalanced
	RestTemplate restTemplate() {
		return new RestTemplate();
	}
	
	
	@Bean
	ReviewEndPoint reviewEndPoint() {
		String reviewEndPointUrl=environment.getRequiredProperty("review.service.url");
		String getReviewUsingUserIdUri=environment.getRequiredProperty("review.service.get.review.info");
		return new ReviewEndPoint(reviewEndPointUrl,getReviewUsingUserIdUri);
	}
	
	@Bean
	HotelEndPoint hotelEndPoint() {
		String hotelEndPointUrl=environment.getRequiredProperty("hotel.service.url");
		String getHotelInfoUsingIdUri=environment.getRequiredProperty("hotel.service.get.hotel.info");
		return new HotelEndPoint(hotelEndPointUrl,getHotelInfoUsingIdUri);
	}
	
		

}
