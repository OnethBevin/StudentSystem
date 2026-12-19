package com.Test.Oneth.CrudOperations.src;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class StudentRequest {

    @NotBlank(message = " Name is required")
    private String sName;
    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String sEmail;
    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^[+0-9() -]{7,20}$", message = "Phone number must contain 7 to 20 valid phone characters")
    private String sPhoneNO;
    @Min(value = 1, message = "Age must be greater than zero")
    private int sAge;
    private boolean registered;

    public String getSName() {
        return sName;
    }

    public String getSEmail() {
        return sEmail;
    }

    public String getSPhoneNO() {
        return sPhoneNO;
    }

    public int getSAge() {
        return sAge;
    }

    public boolean isRegistered() {
        return registered;
    }

    public void setSName(String sName) { this.sName = sName; }
    public void setSEmail(String sEmail) { this.sEmail = sEmail; }
    public void setSPhoneNO(String sPhoneNO) { this.sPhoneNO = sPhoneNO; }
    public void setSAge(int sAge) { this.sAge = sAge; }
    public void setRegistered(boolean registered) { this.registered = registered; }
}
