package com.swifta.core.service.simreg;


import com.swifta.core.dto.simreg.SimRegInfo;

public interface SimRegService {

    SimRegInfo getSimRegInfo(String imsisdn);
}
