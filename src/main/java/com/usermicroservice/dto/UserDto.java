package com.usermicroservice.dto;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDto {

	private String uuid;

	private String name;

	private String email;

	private String about;
	
	private boolean isActive=true;
	
	private List<ReviewDto> reviewDto=new ArrayList<>();;
}
