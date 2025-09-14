package in.co.srdt.MGI_Commons.entity.subjectDetails;

import in.co.srdt.MGI_Commons.commons.CreatedAndUpdated;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class MgiSubjectUnitDetails extends CreatedAndUpdated {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long mgiSubjectUnitDetailsId;

    @Column(length = 50)
    private String name;

    @Column(length = 750)
    private String description;
    private Boolean isActive;

    @ManyToOne
    @JoinColumn(name = "mgi_subject_details_id")
    private MgiSubjectDetails mgiSubjectDetails;

    public Long getMgiSubjectUnitDetailsId() {
        return mgiSubjectUnitDetailsId;
    }

    public void setMgiSubjectUnitDetailsId(Long mgiSubjectUnitDetailsId) {
        this.mgiSubjectUnitDetailsId = mgiSubjectUnitDetailsId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    public MgiSubjectDetails getMgiSubjectDetails() {
        return mgiSubjectDetails;
    }

    public void setMgiSubjectDetails(MgiSubjectDetails mgiSubjectDetails) {
        this.mgiSubjectDetails = mgiSubjectDetails;
    }

}
