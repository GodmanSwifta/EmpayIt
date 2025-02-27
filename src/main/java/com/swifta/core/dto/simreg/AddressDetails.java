package com.swifta.core.dto.simreg;

import static com.google.common.base.Strings.isNullOrEmpty;

public class AddressDetails {
    private String useCode;
    private String lineOne;
    private String lineTwo;
    private Object lineThree;
    private String cityName;
    private String district;
    private String state;
    private String countryName;
    private String countryCode;
    private String cityCode;
    private String postalCode;

    public String getUseCode() {
        return useCode;
    }

    public void setUseCode(String useCode) {
        this.useCode = useCode;
    }

    public String getLineOne() {
        return lineOne;
    }

    public void setLineOne(String lineOne) {
        this.lineOne = lineOne;
    }

    public String getLineTwo() {
        return lineTwo;
    }

    public void setLineTwo(String lineTwo) {
        this.lineTwo = lineTwo;
    }

    public Object getLineThree() {
        return lineThree;
    }

    public void setLineThree(Object lineThree) {
        this.lineThree = lineThree;
    }

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCountryName() {
        return countryName;
    }

    public void setCountryName(String countryName) {
        this.countryName = countryName;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public String getCityCode() {
        return cityCode;
    }

    public void setCityCode(String cityCode) {
        this.cityCode = cityCode;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String toFormattedString(){
        return checkDetail(useCode).concat(checkDetail(lineOne)).concat(checkDetail(lineTwo))
                .concat(checkDetail(String.valueOf(lineThree))).concat(checkDetail(cityName))
                .concat(checkDetail(String.valueOf(district))).concat(checkDetail(state))
                .concat(checkDetail(String.valueOf(countryName))).concat(checkDetail(countryCode))
                .concat(checkDetail(String.valueOf(cityCode))).concat(checkDetail(postalCode));
    }

    private String checkDetail(String s){
       return !isNullOrEmpty(s) ? s.concat(", ") : "";
    }
}
