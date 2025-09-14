package in.co.srdt.MGI_Commons.entity.userManagement;

import in.co.srdt.MGI_Commons.commons.CreatedAndUpdated;
import jakarta.persistence.*;

@Entity
public class MgiUserAddressDetails extends CreatedAndUpdated {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long mgiUserAddressDetailsId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = false, name = "mgiUserDetailsId")
    private MgiUserDetails mgiUserDetails;

    private Long pinCode;

    @Column( length = 100)
    private String addressType;

    @Column( length = 100)
    private  String addressLine1;

    @Column( length = 100)
    private String addressLine2;

    @Column( length = 100)
    private String addressLine3;

    @Column( length = 10)
    private String city;

    @Column( length = 10)
    private String state;

    @Column( length = 10)
    private String country;


    public Long getMgiUserAddressDetailsId() {
        return mgiUserAddressDetailsId;
    }

    public void setMgiUserAddressDetailsId(Long mgiUserAddressDetailsId) {
        this.mgiUserAddressDetailsId = mgiUserAddressDetailsId;
    }

    public MgiUserDetails getMgiUserDetails() {
        return mgiUserDetails;
    }

    public void setMgiUserDetails(MgiUserDetails mgiUserDetails) {
        this.mgiUserDetails = mgiUserDetails;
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
