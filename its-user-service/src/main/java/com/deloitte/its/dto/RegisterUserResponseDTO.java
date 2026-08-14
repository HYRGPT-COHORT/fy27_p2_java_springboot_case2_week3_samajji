package com.deloitte.its.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class RegisterUserResponseDTO {
	private String email;
	private String name;
	private String gender;
	private String message;
}
