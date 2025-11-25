package com.fitness.user.Dto;

import lombok.Data;

@Data
public class RegisterRequest {

	private String email;

    private String password;

    private String keycloakId;

    private String firstName;
    private String lastName;

}
