package com.mini_crm.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerDTO {
	private Long id;

	@NotBlank
	@Size(max = 100)
	private String name;

	@Email
	@NotBlank
	private String email;

	private String phone;

	private String company;

	private String status;
}
