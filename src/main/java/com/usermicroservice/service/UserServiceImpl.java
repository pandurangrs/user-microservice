package com.usermicroservice.service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.usermicroservice.dao.UserDao;
import com.usermicroservice.dto.ReviewDto;
import com.usermicroservice.dto.UserDto;
import com.usermicroservice.endpoint.HotelEndPoint;
import com.usermicroservice.endpoint.ReviewEndPoint;
import com.usermicroservice.entity.User;
import com.usermicroservice.external.endpoint.HotelService;
import com.usermicroservice.external.endpoint.ReviewService;
import com.usermicroservice.mapper.Mapper;
import com.usermicroservice.model.HotelModel;
import com.usermicroservice.model.ReviewModel;
import com.usermicroservice.model.UserModel;
import com.usermicroservice.model.UserResponse;

@Service
public class UserServiceImpl implements UserService {

	Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

	private Mapper mapper;

	private UserDao userDao;

//	private RestTemplate restTemplate;

	@Autowired
	private ReviewEndPoint reviewEndPoint;
	
	@Autowired
	private HotelEndPoint hotelEndPoint;
	
	@Autowired
	private HotelService hotelServie;

	@Autowired
	private ReviewService reviewService;
	
	@Autowired
	public UserServiceImpl(Mapper mapper, UserDao userDao) {
		this.mapper = mapper;
		this.userDao = userDao;

	}

	// Save User
	@Override
	public UserModel saveUser(UserDto userDto) {

		User user = mapper.convert(userDto, User.class);
		user.setUuid(UUID.randomUUID().toString());
		user.setActive(true);
		
		UserModel userModel = mapper.convert(userDao.saveUser(user), UserModel.class);
		List<ReviewModel> reviewModels=new ArrayList<>();
		if(!userDto.getReviewDto().isEmpty()) {
			for(ReviewDto reviewDto:userDto.getReviewDto()) {
				reviewDto.setUserUuid(userModel.getUuid());
				ReviewModel reviewModel=reviewService.saveReview(reviewDto);
				reviewModels.add(reviewModel);
				
			}
			userModel.setReviewModels(reviewModels);
		}
		
		return userModel;
	}

	@Override
	public UserResponse getUserList(int pagesize, int pageNumber) {

		UserResponse userResponse = new UserResponse();
		Page<User> pagePost = userDao.getUserList(pagesize, pageNumber);

		List<User> users = pagePost.getContent();

		List<UserModel> usermodels = mapper.convertToList(users, UserModel.class);
		
		usermodels.forEach(userModel ->{
//			List<ReviewModel> reviewModels = reviewEndPoint.getReviewData(userModel.getUuid());
			List<ReviewModel> reviewModels = reviewService.getReviewList(userModel.getUuid());			
			reviewModels.forEach(reviewModel ->{
//				HotelModel hotelModel=hotelEndPoint.getHotelInfo(reviewModel.getHotelUuid());
				if(reviewModel.getHotelUuid()!=null) {
					HotelModel hotelModel=hotelServie.getHotelInfo(reviewModel.getHotelUuid());

					reviewModel.setHotelModel(hotelModel);
				}
				
			});
			
			userModel.setReviewModels(reviewModels);
		});
		
		
		
//		usermodels.forEach(usermodel -> {
//			ArrayList<ReviewModel> arrayListData = restTemplate.getForObject(
//					"http://192.168.0.207:9092/revivew-micro2/get-review-using-id?userUuid=" + usermodel.getUuid(),
//					ArrayList.class);
//			logger.info("List is : {}", arrayListData);
//			usermodel.setReviewModels(arrayListData);
//		});

		userResponse.setUserModels(usermodels);
		buildPaginationResponse(userResponse, pagePost);

		return userResponse;
	}

	private void buildPaginationResponse(UserResponse userResponse, Page<User> pagePost) {
		userResponse.setLastPage(pagePost.isLast());
		userResponse.setPageNumber(pagePost.getNumber());
		userResponse.setPageSize(pagePost.getSize());
		userResponse.setTotalElements(pagePost.getTotalElements());
		userResponse.setTotalPages(pagePost.getTotalPages());

	}

	@Override
	public UserModel getUserUsingUuid(String userUuid) {
		User user = userDao.getUserUsingUuid(userUuid);

		// fetch rating of the above user from RATING SERVICE
		UserModel userModel = mapper.convert(user, UserModel.class);
//		http://192.168.0.207:9092/revivew-micro2/get-review-using-id?userUuid=846562ce-0f7d-49b6-8142-e62d1cdbc23d
//		ArrayList arrayListData = restTemplate.getForObject(
//				"http://192.168.0.207:9092/revivew-micro2/get-review-using-id?userUuid=" + userUuid, ArrayList.class);
//		logger.info("List is : {}", arrayListData);

//		List<ReviewModel> reviewModels = reviewEndPoint.getReviewData(userUuid);
		List<ReviewModel> reviewModels = reviewService.getReviewList(userUuid);			

		reviewModels.forEach(reviewModel ->{
//			HotelModel hotelModel=hotelEndPoint.getHotelInfo(reviewModel.getHotelUuid());
			
			HotelModel hotelModel=hotelServie.getHotelInfo(reviewModel.getHotelUuid());
			reviewModel.setHotelModel(hotelModel);
		});
		
		userModel.setReviewModels(reviewModels);
		return userModel;
	}

	@Override
	public UserModel updateUser(String userUuid, UserDto userDto) {

		User user = userDao.getUserUsingUuid(userUuid);
		user.setAbout(userDto.getAbout());
		user.setActive(userDto.isActive());
		user.setEmail(userDto.getEmail());
		user.setName(userDto.getName());
		return mapper.convert(userDao.saveUser(user), UserModel.class);
	}

	@Override
	public void deleteUser(String userUuid) {

		User user = userDao.getUserUsingUuid(userUuid);
		userDao.deleteUser(user);

	}

}
