package in.co.srdt.MGI_Commons.dto.userManagement;

import in.co.srdt.MGI_Commons.commons.CreatedAndUpdatedDto;

public class MgiUserAddressDetailsDto extends CreatedAndUpdatedDto {
    private Long mgiUserAddressDetailsId;
    private String mgiUserDetailsId;
    private Long pinCode;
    private String addressType;
    private String addressLine1;
    private String addressLine2;
    private String addressLine3;
    private String city;
    private String state;
    private String country;

    public Long getMgiUserAddressDetailsId() {
        return mgiUserAddressDetailsId;
    }

    public void setMgiUserAddressDetailsId(Long mgiUserAddressDetailsId) {
        this.mgiUserAddressDetailsId = mgiUserAddressDetailsId;
    }

    public String getMgiUserDetailsId() {
        return mgiUserDetailsId;
    }

    public void setMgiUserDetailsId(String mgiUserDetailsId) {
        this.mgiUserDetailsId = mgiUserDetailsId;
    }

    public Long getPinCode() {
        return pinCode;
    }

    public void setPinCode(Long pinCode) {
        this.pinCode = pinCode;
    }

    public String getAddressType() {
        return addressType;
    }

    public void setAddressType(String addressType) {
        this.addressType = addressType;
    }

    public String getAddressLine1() {
        return addressLine1;
    }

    public void setAddressLine1(String addressLine1) {
        this.addressLine1 = addressLine1;
    }

    public String getAddressLine2() {
        return addressLine2;
    }

    public void setAddressLine2(String addressLine2) {
        this.addressLine2 = addressLine2;
    }

    public String getAddressLine3() {
        return addressLine3;
    }

    public void setAddressLine3(String addressLine3) {
        this.addressLine3 = addressLine3;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }
}
