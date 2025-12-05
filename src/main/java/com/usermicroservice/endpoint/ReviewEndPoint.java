package com.usermicroservice.endpoint;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import com.usermicroservice.model.ReviewModel;

public class ReviewEndPoint {

	Logger logger = LoggerFactory.getLogger(ReviewEndPoint.class);

	@Autowired
	private RestTemplate restTemplate;

	private String reviewEndPointUrl;

	private String getReviewUsingUserIdUri;

	@Autowired
	public ReviewEndPoint(String reviewEndPointUrl, String getReviewUsingUserIdUri) {
		this.reviewEndPointUrl = reviewEndPointUrl;
		this.getReviewUsingUserIdUri = getReviewUsingUserIdUri;
	}

	// get ReviewModel using UserId
	public List<ReviewModel> getReviewData(String userUuid) {
		logger.info("Calling to the Review Service with Url : {}", reviewEndPointUrl);
		List<ReviewModel> reviewModels = null;

		try {
			// Create Url
			String url = UriComponentsBuilder.fromHttpUrl(reviewEndPointUrl).path(getReviewUsingUserIdUri)
					.queryParam("userUuid", userUuid).toUriString();

			// send request and get the response
			ResponseEntity<List<ReviewModel>> response = restTemplate.exchange(url, HttpMethod.GET, null,
					new ParameterizedTypeReference<List<ReviewModel>>() {
					});

			reviewModels = response.getBody();

			if (reviewModels == null) {
				reviewModels = new ArrayList<>();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return reviewModels;

	}
}
