package in.co.srdt.MGI_Commons.entity.userManagement;

import in.co.srdt.MGI_Commons.commons.CreatedAndUpdated;
import jakarta.persistence.*;
import java.sql.Date;

@Entity
public class MgiUserDetails extends CreatedAndUpdated {
    @Id
    @Column(nullable = false, unique = true)
    private String mgiUserDetailsId;

    @Column(length = 100)
    private String displayName;

    @Column(length = 50)
    private String firstName;

    @Column(length = 50)
    private String middleName;

    @Column(length = 50)
    private String lastName;

    @Column(length = 250)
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