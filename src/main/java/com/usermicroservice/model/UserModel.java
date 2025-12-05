package com.usermicroservice.model;

import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserModel {

	private String uuid;

	private String name;

	private String email;

	private String about;
	
	private List<ReviewModel> reviewModels=new ArrayList<>();
	
}
