package com.swifta.core.controller;

import com.swifta.core.constant.ResponseStatusCode;
import com.swifta.core.dto.AgentDto;
import com.swifta.core.responses.AppSuccessResponse;
import com.swifta.core.service.AgentService;
import com.swifta.core.service.CustomerService;
import com.swifta.core.service.UtilityService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/agent")
public class AgentController {

    private static AgentService agentService;

    @RequestMapping( value = "/create", method = RequestMethod.POST)
    public ResponseEntity<?> create(AgentDto agentDto, HttpServletRequest request) {

        agentDto = agentService.save(agentDto);
        AppSuccessResponse<AgentDto> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", agentDto);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @RequestMapping( value = "/update/{id}", method = RequestMethod.POST)
    public ResponseEntity<?> update(@PathVariable String id, AgentDto agentDto, HttpServletRequest request) {
        agentDto = agentService.update(id, agentDto);
        AppSuccessResponse<AgentDto> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", agentDto);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @RequestMapping( value = "/read/{userId}", method = RequestMethod.GET)
    public ResponseEntity<?> readById(@PathVariable String userId, HttpServletRequest request) {
        AgentDto agentDto = agentService.findByUserId(userId);
        AppSuccessResponse<AgentDto> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", agentDto);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @RequestMapping( value = "/readAll", method = RequestMethod.GET)
    public ResponseEntity<?> readAll(HttpServletRequest request) {
        List<AgentDto> agentDtoList = agentService.findAll();
        AppSuccessResponse<List<AgentDto>> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", agentDtoList);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }
}
