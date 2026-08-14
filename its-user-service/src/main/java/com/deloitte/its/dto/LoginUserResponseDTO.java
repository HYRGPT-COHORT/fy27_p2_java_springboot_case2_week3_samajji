package com.deloitte.its.dto;

import com.deloitte.its.entity.User;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@NoArgsConstructor
@AllArgsConstructor
@Data
public class LoginUserResponseDTO {
	private User user;
	private String message;
}
