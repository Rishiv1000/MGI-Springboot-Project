package in.co.srdt.MGI_Commons.dto.userManagement;

import in.co.srdt.MGI_Commons.commons.CreatedAndUpdatedDto;

public class MgiUserEmailDetailsDto extends CreatedAndUpdatedDto {

    private Long mgiUserEmailDetailsId;
    private String mgiUserDetailsId;
    private String email;

    public Long getMgiUserEmailDetailsId() {
        return mgiUserEmailDetailsId;
    }

    public void setMgiUserEmailDetailsId(Long mgiUserEmailDetailsId) {
        this.mgiUserEmailDetailsId = mgiUserEmailDetailsId;
    }

    public String getMgiUserDetailsId() {
        return mgiUserDetailsId;
    }

    public void setMgiUserDetailsId(String mgiUserDetailsId) {
        this.mgiUserDetailsId = mgiUserDetailsId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}