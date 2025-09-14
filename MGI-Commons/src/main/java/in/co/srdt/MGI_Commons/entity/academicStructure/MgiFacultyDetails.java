package in.co.srdt.MGI_Commons.entity.academicStructure;

import in.co.srdt.MGI_Commons.commons.CreatedAndUpdated;
import in.co.srdt.MGI_Commons.entity.userManagement.MgiUserDetails;
import jakarta.persistence.*;

@Entity
public class MgiFacultyDetails extends CreatedAndUpdated {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long mgiFacultyDetailsId;

    @OneToOne
    @JoinColumn(name = "mgiUserDetailId")
    private MgiUserDetails mgiUserDetails;

    @Column(length = 200)
    private String description;

    private Boolean isActive;

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean active) {
        isActive = active;
    }

    public Long getMgiFacultyDetailsId() {
        return mgiFacultyDetailsId;
    }

    public void setMgiFacultyDetailsId(Long mgiFacultyDetailsId) {
        this.mgiFacultyDetailsId = mgiFacultyDetailsId;
    }

    public Boolean getActive() {
        return isActive;
    }

    public void setActive(Boolean active) {
        isActive = active;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public MgiUserDetails getMgiUserDetails() {
        return mgiUserDetails;
    }

    public void setMgiUserDetails(MgiUserDetails mgiUserDetails) {
        this.mgiUserDetails = mgiUserDetails;
    }
}