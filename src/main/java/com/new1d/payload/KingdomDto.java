package com.new1d.payload;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class KingdomDto {

    @NotEmpty
    @Size(min=3,message = "name should be more than 3 letters")
    public String name;

    @Email
    private String email;

    @Size(min=10,max=10,message = "Mobile no. should be 10 digits")
    private String mobile;
}
