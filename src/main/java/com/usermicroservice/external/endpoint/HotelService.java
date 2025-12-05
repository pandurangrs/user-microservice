package com.usermicroservice.external.endpoint;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.usermicroservice.model.HotelModel;

@FeignClient(name="HOTEL-MICROSERVICE/hoter-micro/")
public interface HotelService {

	@GetMapping("hotels/{hotelUuid}")
	HotelModel getHotelInfo(@PathVariable String hotelUuid);
}
