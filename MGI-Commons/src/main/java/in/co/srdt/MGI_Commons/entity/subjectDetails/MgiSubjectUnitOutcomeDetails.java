package in.co.srdt.MGI_Commons.entity.subjectDetails;

import in.co.srdt.MGI_Commons.commons.CreatedAndUpdated;
import jakarta.persistence.*;

@Entity
public class MgiSubjectUnitOutcomeDetails extends CreatedAndUpdated {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long mgiSubjectUnitOutcomeDetailsId;

    @Column(length = 750)
    private String description;

    @ManyToOne
    @JoinColumn(name = "mgi_subject_unit_details_id")
    private MgiSubjectUnitDetails mgiSubjectUnitDetails;

    public Long getMgiSubjectUnitOutcomeDetailsId() {
        return mgiSubjectUnitOutcomeDetailsId;
    }

    public void setMgiSubjectUnitOutcomeDetailsId(Long mgiSubjectUnitOutcomeDetailsId) {
        this.mgiSubjectUnitOutcomeDetailsId = mgiSubjectUnitOutcomeDetailsId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public MgiSubjectUnitDetails getMgiUnitDetails() {
        return mgiSubjectUnitDetails;
    }

    public void setMgiUnitDetails(MgiSubjectUnitDetails mgiSubjectUnitDetails) {
        this.mgiSubjectUnitDetails = mgiSubjectUnitDetails;
    }
}
