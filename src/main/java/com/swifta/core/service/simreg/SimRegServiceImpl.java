package com.swifta.core.service.simreg;

import com.swifta.core.dto.simreg.*;
import com.swifta.core.simreg.GetSubscriberDetailsResponseType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.xml.datatype.XMLGregorianCalendar;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * FOR RECORD
 * wsimport -keep -verbose ..\..\main\resources\wsdl\GetCustomerProfileDetails.wsdl -B-XautoNameResolution -p com.swifta.core.simreg
 * Oyewole Samuel
 */

@Slf4j
@Service
public class SimRegServiceImpl implements SimRegService {

    private XMLGregorianCalendar xmlGregorianCalendar;
    private SimRegInfo simRegInfo;
    @Value("${enable-simreg-sample-response}")
    private boolean runSampleResponse;
    private SimRegClient simRegClient;


    public SimRegServiceImpl(SimRegClient simRegClient) {
        this.simRegClient = simRegClient;
    }

    @Override
    public SimRegInfo getSimRegInfo(String msisd) {

        if (this.runSampleResponse) {

            try {
                return this.getSampleResponse(msisd);

            } catch (Exception e) {

                log.error(e.getMessage(), e);
                return null;
            }
        }

        GetSubscriberDetailsResponseType subscriberDetailsResponseType = simRegClient.getSubscriberDetails(msisd);
        return convertToSimRegInfo(msisd, subscriberDetailsResponseType);
    }

    private SimRegInfo convertToSimRegInfo(String msisdn, GetSubscriberDetailsResponseType subscriberDetailsResponseType) {
        simRegInfo = new SimRegInfo();
        simRegInfo.setTitle(subscriberDetailsResponseType.getPersonalInformation().getTitle());
        simRegInfo.setFirstName(subscriberDetailsResponseType.getPersonalInformation().getFirstName());
        simRegInfo.setFamilyName(subscriberDetailsResponseType.getPersonalInformation().getLastName());
        simRegInfo.setGender(subscriberDetailsResponseType.getPersonalInformation().getGender());
        simRegInfo.setDateOfBirth(subscriberDetailsResponseType.getPersonalInformation().getDOB());
        simRegInfo.setNationality(subscriberDetailsResponseType.getPersonalInformation().getNationality());
        simRegInfo.setPersonDetails(subscriberDetailsResponseType.getEmailID());

        List<AddressDetails> addressDetailsList = new ArrayList<>();
        List<String> phoneNumbers = new ArrayList<>();
        List<String> comleteEmail = new ArrayList<>();


        AddressDetails address = new AddressDetails();
        address.setCityCode(subscriberDetailsResponseType.getAddressDetails().getResedentialAddress().getCity());
        address.setCityName(subscriberDetailsResponseType.getAddressDetails().getResedentialAddress().getCity());
        address.setCountryCode(subscriberDetailsResponseType.getAddressDetails().getResedentialAddress().getCountryDesc());
        address.setDistrict(subscriberDetailsResponseType.getAddressDetails().getResedentialAddress().getDistrict());
        address.setPostalCode(subscriberDetailsResponseType.getAddressDetails().getResedentialAddress().getPOBox());
        address.setLineOne(subscriberDetailsResponseType.getAddressDetails().getResedentialAddress().getLine1());
        address.setLineTwo(subscriberDetailsResponseType.getAddressDetails().getResedentialAddress().getLine2());
        address.setLineThree(subscriberDetailsResponseType.getAddressDetails().getResedentialAddress().getLine3());
        address.setCountryName(subscriberDetailsResponseType.getAddressDetails().getResedentialAddress().getCountry());

        addressDetailsList.add(address);
        comleteEmail.add(subscriberDetailsResponseType.getEmailID());
        phoneNumbers.add(msisdn);

        simRegInfo.setAddressDetails(addressDetailsList);
        simRegInfo.setCompleteNumber(phoneNumbers);
        simRegInfo.setCompleteEmail(comleteEmail);

        return simRegInfo;
    }

    private SimRegInfo getSampleResponse(String MSISDN) throws Exception {

        simRegInfo = new SimRegInfo();
        simRegInfo.setTitle("ms");
        simRegInfo.setFirstName("Caroline");
        simRegInfo.setFamilyName("Bennett");
        simRegInfo.setGender("female");
//        simRegInfo.setDateOfBirth("19740827");
        simRegInfo.setDateOfBirth("19900101");
        simRegInfo.setNationality("Nigerian");
        simRegInfo.setPersonDetails("");

        List<EmploymentDetails> employList = new ArrayList<>();
        List<AddressDetails> addressDetailsList = new ArrayList<>();
        List<SubscriberSpecification> subSpecList = new ArrayList<>();
        List<String> phoneNumbers = new ArrayList<>();
        List<String> comleteEmail = new ArrayList<>();

        EmploymentDetails ep = new EmploymentDetails();
        ep.setEndDate("2017-01-09T22:24:29Z");
        ep.setJobTitle("Project Manager");
        ep.setJobTitleCode("PM");
        ep.setOrgName("Swifta System and Services");
        ep.setDuration("2014-01-09T22:24:29Z");

        AddressDetails address = new AddressDetails();
        address.setCityCode("LG");
        address.setCityName("Victory Island");
        address.setCountryCode("NG");
        address.setDistrict("Eti-osa local govt area");
        address.setPostalCode("23401");
        address.setState("Lagos");
        address.setUseCode("");
        address.setLineOne("5947 daisy dr");
        address.setLineTwo("");
        address.setLineThree("");
        address.setCountryName("Nigeria");

        Identification id = new Identification();
        id.setIdType("SSN");
        id.setIdValue("420-81-1996");

        SubscriberSpecification ss = new SubscriberSpecification();
        ss.setIdentification(Arrays.asList(id));
        ss.setEffectiveDate(xmlGregorianCalendar);
        ss.setServiceActionCode("436");
        ss.setStatus("active");
        ss.setName("");

        employList.add(ep);
        addressDetailsList.add(address);
//        comleteEmail.add(MSISDN + ".bennett@example.com");
        phoneNumbers.add(MSISDN);

        simRegInfo.setEmploymentDetails(employList);
        simRegInfo.setAddressDetails(addressDetailsList);
        simRegInfo.setCompleteNumber(phoneNumbers);
//        simRegInfo.setCompleteEmail(comleteEmail);
        simRegInfo.setSubscriberSpec(subSpecList);

        return simRegInfo;
    }


}
