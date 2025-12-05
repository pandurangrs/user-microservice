package com.usermicroservice.endpoint;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import com.usermicroservice.model.HotelModel;

public class HotelEndPoint {

	@Autowired
	private RestTemplate restTemplate;

	private String hotelEndPointUrl;

	private String getHotelInfoUsingIdUri;

	@Autowired
	public HotelEndPoint(String hotelEndPointUrl, String getHotelInfoUsingIdUri) {
		this.hotelEndPointUrl = hotelEndPointUrl;
		this.getHotelInfoUsingIdUri = getHotelInfoUsingIdUri;
	}

	public HotelModel getHotelInfo(String hotelUuid) {

		HotelModel hotelModel = null;

		try {
			// create Url
			String url = UriComponentsBuilder.fromHttpUrl(hotelEndPointUrl)
			                                .path(getHotelInfoUsingIdUri+hotelUuid)
			                                .toUriString();


			// response
			ResponseEntity<HotelModel> response = restTemplate.exchange(url, HttpMethod.GET, null,
					new ParameterizedTypeReference<HotelModel>() {
					});

			hotelModel = response.getBody();

		} catch (Exception e) {
			e.printStackTrace();
		}

		return hotelModel;
	}

}
