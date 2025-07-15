package com.swifta.core.service;

import com.swifta.core.dto.*;
import com.swifta.core.errors.BadRequestException;
import com.swifta.core.errors.ResourceNotFoundException;
import com.swifta.core.helper.IdConfig;
import com.swifta.core.models.AdminUser;
import com.swifta.core.models.Agent;
import com.swifta.core.models.AuthUser;
import com.swifta.core.models.Customer;
import com.swifta.core.repository.AgentRepository;
import com.swifta.core.repository.ClientRepository;
import com.swifta.core.repository.CustomerRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class AgentServiceImpl extends ClientServiceImpl<AgentDto, Agent> implements AgentService{
    private final AgentRepository agentRepository;
    private final AuthUserService authUserService;
    private final AdminService adminService;
    public ClientRepository getRepository() {
        return agentRepository;
    }

    @Override
    public AgentDto save(AgentDto agentDto) {
        Optional<Agent> optionalAgent = agentRepository.findByPhone(agentDto.getPhone());
        if (optionalAgent.isPresent())
            throw new RuntimeException("Phone Already exist");
        agentDto.setUserId(getUserId());
        agentDto.setActive(true);
        agentDto.setCreatedBy(getLoggedInUser());
        agentDto = super.save(agentDto);
        return agentDto;
    }

    private String getUserId() {
        return IdConfig.generateAgentId();
    }

    @Override
    public List<AgentDto> findAllByCreatedBy(AdminUser adminUser) {
        List<Agent> agentList = agentRepository.findAllByCreatedBy(adminUser);
        List<AgentDto> agentDtoList = new ArrayList<>();
        agentList.forEach(x -> {
            agentDtoList.add(new AgentDto(x));
        });
        return agentDtoList;
    }

//    public AgentDto findByPhone(String phone) {
//        try {
//            return super.findByPhone(phone);
//        } catch (Exception ex) {
//            throw new BadRequestException("You are not a registered agent");
//        }
//
//    }

    private AdminUserDto getLoggedInUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userEmail = authentication.getName();
        AuthUserDto authUserDto = authUserService.findByEmail(userEmail);
        AdminUser adminUser = (AdminUser) adminService.findByAuthUser(AuthUserDto.toAuthUser(authUserDto));
        if(authUserDto == null) {
            throw new ResourceNotFoundException("AuthUser", "id", "email");
        }
        return new AdminUserDto(adminUser);
    }
}
