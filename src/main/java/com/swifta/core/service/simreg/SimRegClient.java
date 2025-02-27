
package com.swifta.core.service.simreg;

import com.swifta.core.simreg.CommonInfromationType;
import com.swifta.core.simreg.GetSubscriberDetailsRequestType;
import com.swifta.core.simreg.GetSubscriberDetailsResponseType;
import com.swifta.core.simreg.ObjectFactory;
import io.micrometer.core.annotation.Timed;
import jakarta.xml.bind.JAXBElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ws.client.core.support.WebServiceGatewaySupport;
import org.springframework.ws.soap.client.core.SoapActionCallback;

import java.util.Date;

public class SimRegClient extends WebServiceGatewaySupport {

	private static final Logger log = LoggerFactory.getLogger(SimRegClient.class);

	private String simRegUrl;

	public SimRegClient(String simRegUrl) {
		this.simRegUrl = simRegUrl;
	}

	@Timed
	public GetSubscriberDetailsResponseType getSubscriberDetails(String msisdn) {
		GetSubscriberDetailsRequestType request = new GetSubscriberDetailsRequestType();
		CommonInfromationType commonInfromation = new CommonInfromationType();
		commonInfromation.setMSISDN(msisdn);
		commonInfromation.setTransactionId(String.valueOf(new Date().getTime()));
		commonInfromation.setSenderID("Swifta");
		commonInfromation.setOpCoID("NG");
		request.setCommonInformation(commonInfromation);
		request.setServiceCode("GSM");
		request.setOperation("getSubscriberInfo");
		request.setAdditionalInfoRequired("Y");
		request.setUserName("esfuser");

		log.info("Requesting mtn details for " + msisdn);

		ObjectFactory objectFactory = new ObjectFactory();

		JAXBElement<GetSubscriberDetailsRequestType> getSubscriberDetailsRequestTypeJAXBElement = objectFactory.createGetSubscriberDetailsRequest(request);


		JAXBElement<GetSubscriberDetailsResponseType> responseTypeJAXBElement = (JAXBElement<GetSubscriberDetailsResponseType>) getWebServiceTemplate()
				.marshalSendAndReceive(simRegUrl, getSubscriberDetailsRequestTypeJAXBElement,
									   new SoapActionCallback("http://www.example.org/MTNN_GetSubscriberDetails/GetSubscriberDetailsRequest"));

		GetSubscriberDetailsResponseType response = responseTypeJAXBElement.getValue();
		log.info("email - {}, firstname- {}",response.getEmailID(),response.getPersonalInformation().getFirstName());
		return response;
	}

}
