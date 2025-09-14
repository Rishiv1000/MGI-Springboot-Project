package in.co.srdt.MGI_Commons.entity.subjectDetails;

import in.co.srdt.MGI_Commons.commons.CreatedAndUpdated;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class MgiSubjectDetails extends CreatedAndUpdated {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long mgiSubjectDetailsId;

    @Column(length = 15, unique = true,nullable = false)
    private String code;

    private Boolean isActive;

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    public Long getMgiSubjectDetailsId() {
        return mgiSubjectDetailsId;
    }

    public void setMgiSubjectDetailsId(Long mgiSubjectDetailsId) {
        this.mgiSubjectDetailsId = mgiSubjectDetailsId;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }
}

