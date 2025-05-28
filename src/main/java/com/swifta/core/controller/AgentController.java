package com.swifta.core.controller;

import com.swifta.core.constant.ResponseStatusCode;
import com.swifta.core.dto.AgentDto;
import com.swifta.core.request.AgentRequest;
import com.swifta.core.request.CustomerRequest;
import com.swifta.core.responses.AppSuccessResponse;
import com.swifta.core.service.AgentService;
import com.swifta.core.service.UtilityService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/agents")
public class AgentController {

    private final AgentService agentService;

    @PostMapping("")
    public ResponseEntity<AppSuccessResponse<AgentDto>> create(@RequestBody AgentRequest agentRequest) {
        AgentDto agentDto = new AgentDto(agentRequest);
        agentDto = agentService.save(agentDto);
        AppSuccessResponse<AgentDto> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", agentDto);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AppSuccessResponse<AgentDto>> update(@PathVariable String id, @RequestBody AgentDto agentDto) {
        agentDto = agentService.update(id, agentDto);
        AppSuccessResponse<AgentDto> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", agentDto);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<AppSuccessResponse<AgentDto>> readById(@PathVariable String userId) {
        AgentDto agentDto = agentService.findByUserId(userId);
        AppSuccessResponse<AgentDto> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", agentDto);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<AppSuccessResponse<List<AgentDto>>> readAll() {
        List<AgentDto> agentDtoList = agentService.findAll();
        AppSuccessResponse<List<AgentDto>> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", agentDtoList);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }
}
