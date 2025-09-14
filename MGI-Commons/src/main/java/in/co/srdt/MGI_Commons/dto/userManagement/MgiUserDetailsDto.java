package in.co.srdt.MGI_Commons.dto.userManagement;

import in.co.srdt.MGI_Commons.commons.CreatedAndUpdatedDto;

import java.sql.Date;

public class MgiUserDetailsDto extends CreatedAndUpdatedDto {

    private String mgiUserDetailsId;
    private String displayName;
    private String firstName;
    private String middleName;
    private String lastName;
    private String profilePhoto;
    private Date dateOfBirth;

    public String getMgiUserDetailsId() {
        return mgiUserDetailsId;
    }

    public void setMgiUserDetailsId(String mgiUserDetailsId) {
        this.mgiUserDetailsId = mgiUserDetailsId;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getProfilePhoto() {
        return profilePhoto;
    }

    public void setProfilePhoto(String profilePhoto) {
        this.profilePhoto = profilePhoto;
    }

    public Date getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(Date dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }


}