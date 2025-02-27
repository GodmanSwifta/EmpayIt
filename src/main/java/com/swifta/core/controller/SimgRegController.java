package com.swifta.core.controller;

import com.swifta.core.dto.simreg.SimRegInfo;
import com.swifta.core.service.simreg.SimRegService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping(path = "/simReg", produces = MediaType.APPLICATION_JSON_VALUE)
public class SimgRegController {
    private final SimRegService simRegService;

    public SimgRegController(SimRegService simRegService) {
        this.simRegService = simRegService;
    }

    @GetMapping
    public ResponseEntity<SimRegInfo> getSimRegistrationDetails(@RequestParam("msisdn") String msisdn){
        SimRegInfo sImRegInfo = simRegService.getSimRegInfo(msisdn);

        log.info(msisdn+" SImRegInfo -> {}",sImRegInfo);

        return ResponseEntity.ok(sImRegInfo);
    }
}
