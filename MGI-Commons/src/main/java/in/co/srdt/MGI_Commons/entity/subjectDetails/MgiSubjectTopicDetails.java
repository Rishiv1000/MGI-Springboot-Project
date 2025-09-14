package in.co.srdt.MGI_Commons.entity.subjectDetails;

import in.co.srdt.MGI_Commons.commons.CreatedAndUpdated;
import jakarta.persistence.*;

@Entity
public class MgiSubjectTopicDetails extends CreatedAndUpdated {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long mgiSubjectTopicDetailsId;

    @Column(length = 50)
    private String name;

    @Column(length = 750)
    private String description;

    private Boolean isActive;

    @ManyToOne
    @JoinColumn(name = "mgiSubjectUnitDetailsId")
    private MgiSubjectUnitDetails mgiSubjectUnitDetails;

    public Long getMgiSubjectTopicDetailsId() {
        return mgiSubjectTopicDetailsId;
    }

    public void setMgiSubjectTopicDetailsId(Long mgiSubjectTopicDetailsId) {
        this.mgiSubjectTopicDetailsId = mgiSubjectTopicDetailsId;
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

    public MgiSubjectUnitDetails getMgiUnitDetails() {
        return mgiSubjectUnitDetails;
    }

    public void setMgiUnitDetails(MgiSubjectUnitDetails mgiSubjectUnitDetails) {
        this.mgiSubjectUnitDetails = mgiSubjectUnitDetails;
    }
}
