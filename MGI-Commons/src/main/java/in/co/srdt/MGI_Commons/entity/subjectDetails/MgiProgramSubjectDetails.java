package in.co.srdt.MGI_Commons.entity.subjectDetails;

import in.co.srdt.MGI_Commons.commons.CreatedAndUpdated;
import jakarta.persistence.*;

@Entity
public class MgiProgramSubjectDetails extends CreatedAndUpdated {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long mgiProgramSubjectDetailsId;
    private Long mgiProgramDetailsId;
    private Long mgiSubjectDetailsId;

    public Long getMgiProgramSubjectDetailsId() {
        return mgiProgramSubjectDetailsId;
    }

    public void setMgiProgramSubjectDetailsId(Long mgiProgramSubjectDetailsId) {
        this.mgiProgramSubjectDetailsId = mgiProgramSubjectDetailsId;
    }

    public Long getMgiProgramDetailsId() {
        return mgiProgramDetailsId;
    }

    public void setMgiProgramDetailsId(Long mgiProgramDetailsId) {
        this.mgiProgramDetailsId = mgiProgramDetailsId;
    }

    public Long getMgiSubjectDetailsId() {
        return mgiSubjectDetailsId;
    }

    public void setMgiSubjectDetailsId(Long mgiSubjectDetailsId) {
        this.mgiSubjectDetailsId = mgiSubjectDetailsId;
    }
}
