package in.co.srdt.MGI_Commons.dto.userManagement;

public class MgiUserPhoneDetailsDto{

    private Long MgiUserPhoneDetailsId;
    private Long phone;
    private String mgiUserDetailsId;
    private String createdBy;
    private String updatedBy;

    public Long getMgiUserPhoneDetailsId() {
        return MgiUserPhoneDetailsId;
    }

    public void setMgiUserPhoneDetailsId(Long mgiUserPhoneDetailsId) {
        MgiUserPhoneDetailsId = mgiUserPhoneDetailsId;
    }

    public Long getPhone() {
        return phone;
    }

    public void setPhone(Long phone) {
        this.phone = phone;
    }

    public String getMgiUserDetailsId() {
        return mgiUserDetailsId;
    }

    public void setMgiUserDetailsId(String mgiUserDetailsId) {
        this.mgiUserDetailsId = mgiUserDetailsId;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public String getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy;
    }
}