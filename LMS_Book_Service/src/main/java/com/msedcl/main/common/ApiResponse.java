package com.msedcl.main.common;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder            //The Builder Pattern helps you construct complex objects step-by-step without writing multiple constructors or using long parameter lists.

public class ApiResponse<T> {

	private String status;
	private String message;
	private T data;
}
