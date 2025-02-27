package com.swifta.core.dto.simreg;

import javax.xml.datatype.XMLGregorianCalendar;
import java.util.List;

public class SubscriberSpecification {
    protected List<Identification> identification;
    protected String name;
    protected String serviceActionCode;
    protected Object status;
    protected XMLGregorianCalendar effectiveDate;

    public List<Identification> getIdentification() {
        return identification;
    }

    public void setIdentification(List<Identification> identification) {
        this.identification = identification;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getServiceActionCode() {
        return serviceActionCode;
    }

    public void setServiceActionCode(String serviceActionCode) {
        this.serviceActionCode = serviceActionCode;
    }

    public Object getStatus() {
        return status;
    }

    public void setStatus(Object status) {
        this.status = status;
    }

    public XMLGregorianCalendar getEffectiveDate() {
        return effectiveDate;
    }

    public void setEffectiveDate(XMLGregorianCalendar effectiveDate) {
        this.effectiveDate = effectiveDate;
    }
}
