package in.co.srdt.MGI_Commons.entity.academicStructure;

import in.co.srdt.MGI_Commons.commons.CreatedAndUpdated;
import jakarta.persistence.*;

@Entity
public class MgiProgramDetails extends CreatedAndUpdated {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long mgiProgramDetailsId;

    @Column(length = 50)
    private String name;

    @Column(length = 15)
    private String acadYear;

    private Boolean isActive;

    @ManyToOne
    @JoinColumn(name = "mgi_career_details_id")
    private MgiCareerDetails mgiCareerDetails;

    public Long getMgiProgramDetailsId() {
        return mgiProgramDetailsId;
    }

    public void setMgiProgramDetailsId(Long mgiProgramDetailsId) {
        this.mgiProgramDetailsId = mgiProgramDetailsId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAcadYear() {
        return acadYear;
    }

    public void setAcadYear(String acadYear) {
        this.acadYear = acadYear;
    }

    public Boolean getActive() {
        return isActive;
    }

    public void setActive(Boolean active) {
        isActive = active;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    public MgiCareerDetails getMgiCareerDetails() {
        return mgiCareerDetails;
    }

    public void setMgiCareerDetails(MgiCareerDetails mgiCareerDetails) {
        this.mgiCareerDetails = mgiCareerDetails;
    }
}
