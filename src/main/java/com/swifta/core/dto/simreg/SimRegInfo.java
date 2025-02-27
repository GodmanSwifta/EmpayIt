package com.swifta.core.dto.simreg;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class SimRegInfo {
    private String title;
    private String familyName;
    private String firstName;
    private String gender;
    private String dateOfBirth;
    private String personDetails;
    private String nationality;
    private List<String> completeNumber;//should be phone Number
    private List<String> completeEmail;
    private List<EmploymentDetails> employmentDetails;
    private List<AddressDetails> addressDetails;
    private List<SubscriberSpecification> subscriberSpec;
    private List<AdditionalDetails> additionalDetails;

    @Override
    public String toString() {
        return "SImRegInfo{" +
                "title='" + title + '\'' +
                ", familyName='" + familyName + '\'' +
                ", firstName='" + firstName + '\'' +
                ", gender='" + gender + '\'' +
                ", dateOfBirth='" + dateOfBirth + '\'' +
                ", personDetails='" + personDetails + '\'' +
                ", nationality='" + nationality + '\'' +
                ", completeNumber=" + completeNumber +
                ", completeEmail=" + completeEmail +
                ", employmentDetails=" + employmentDetails +
                ", addressDetails=" + addressDetails.toString() +
                ", subscriberSpec=" + subscriberSpec +
                ", additionalDetails=" + additionalDetails +
                '}';
    }
}
