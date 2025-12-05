package com.usermicroservice.external.endpoint;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.usermicroservice.dto.ReviewDto;
import com.usermicroservice.model.ReviewModel;

@FeignClient(name="REVIEW-MICROSERVICE/revivew-micro2/")
public interface ReviewService {

	//get review using userUuid
	@GetMapping("get-review-using-id")
	List<ReviewModel> getReviewList(@RequestParam String userUuid);
	
	//save Review
	@PostMapping("review")
	ReviewModel saveReview(@RequestBody ReviewDto reviewDto);
		
	//update Review
	@PutMapping("review/{reviewUuid}")
	ReviewModel updateReview(@PathVariable String reviewUuid, @RequestBody ReviewDto reviewDto);
	
	//delete Review
	@DeleteMapping("review/{reviewUuid}")
	void deleteReview(@PathVariable String reviewUuid);
	
	//get Review uisng reviewUuid
	@GetMapping("review/{reviewUuid}")
	ReviewModel getReviewUsingUuid(@PathVariable String reviewUuid);
}
