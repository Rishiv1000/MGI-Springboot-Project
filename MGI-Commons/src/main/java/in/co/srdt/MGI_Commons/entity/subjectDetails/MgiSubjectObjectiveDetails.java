package in.co.srdt.MGI_Commons.entity.subjectDetails;

import in.co.srdt.MGI_Commons.commons.CreatedAndUpdated;
import jakarta.persistence.*;

@Entity
public class MgiSubjectObjectiveDetails extends CreatedAndUpdated {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long mgiSubjectObjectiveDetailsId;

    @Column( length = 750)
    private String objective;

    @ManyToOne
    @JoinColumn(name = "mgi_subject_details_id")
    private MgiSubjectDetails mgiSubjectDetails;

    public Long getMgiSubjectObjectiveDetailsId() {
        return mgiSubjectObjectiveDetailsId;
    }

    public MgiSubjectDetails getMgiSubjectDetails() {
        return mgiSubjectDetails;
    }

    public void setMgiSubjectDetails(MgiSubjectDetails mgiSubjectDetails) {
        this.mgiSubjectDetails = mgiSubjectDetails;
    }

    public void setMgiSubjectObjectiveDetailsId(Long mgiSubjectObjectiveDetailsId) {
        this.mgiSubjectObjectiveDetailsId = mgiSubjectObjectiveDetailsId;
    }

    public String getObjective() {
        return objective;
    }

    public void setObjective(String objective) {
        this.objective = objective;
    }
}