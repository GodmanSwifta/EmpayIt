package com.swifta.core.config;

import com.swifta.core.interceptor.LogHttpHeaderClientInterceptor;
import com.swifta.core.service.simreg.SimRegClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.ws.client.support.interceptor.ClientInterceptor;

@Configuration
public class SoapConfig {
    @Value("${clm.sim-reg.url}")
    private String simRegUrl;

    @Qualifier("SimReg")
    @Bean
    public Jaxb2Marshaller marshaller() {
        Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
        // this is the package name specified in the <generatePackage> specified in
        // pom.xml
        marshaller.setContextPath("com.swifta.core.simreg");
        return marshaller;
    }

    @Qualifier("Lending")
    @Bean
    public Jaxb2Marshaller marshallerLending() {
        Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
        // this is the package name specified in the <generatePackage> specified in
        // pom.xml
        marshaller.setContextPath("com.swifta.core.lendscore");
        return marshaller;
    }

    @Qualifier("LendingWallet")
    @Bean
    public Jaxb2Marshaller marshallerLendingWallet() {
        Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
        // this is the package name specified in the <generatePackage> specified in
        // pom.xml
        marshaller.setContextPath("com.swifta.core.mtnwallet");
        return marshaller;
    }

    @Bean
    public SimRegClient simRegClient(@Qualifier("SimReg") Jaxb2Marshaller marshaller) {
        SimRegClient client = new SimRegClient(simRegUrl);
        client.setDefaultUri(simRegUrl);
        client.setMarshaller(marshaller);
        client.setUnmarshaller(marshaller);
        client.setInterceptors(new ClientInterceptor[]{new LogHttpHeaderClientInterceptor()});
        return client;
    }
}
