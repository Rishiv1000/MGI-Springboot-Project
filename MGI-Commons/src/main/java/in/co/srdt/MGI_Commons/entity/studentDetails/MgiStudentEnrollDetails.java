package in.co.srdt.MGI_Commons.entity.studentDetails;

import in.co.srdt.MGI_Commons.commons.CreatedAndUpdated;
import in.co.srdt.MGI_Commons.entity.subjectDetails.MgiSubjectOfferingDetails;
import jakarta.persistence.*;

@Entity
@Table(name = "mgiStudentEnrollDetails")
public class MgiStudentEnrollDetails extends CreatedAndUpdated {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long mgiStudentEnrollDetailsId;

    @ManyToOne
    @JoinColumn(name = "mgiStudentDetailsId", nullable = false)
    private MgiStudentDetails mgiStudentDetails;

    @ManyToOne
    @JoinColumn(name = "mgiSubjectOfferingDetailsId", nullable = false)
    private MgiSubjectOfferingDetails mgiSubjectOffering;

    private Boolean isActive;

    public Long getMgiStudentEnrollDetailsId() {
        return mgiStudentEnrollDetailsId;
    }

    public void setMgiStudentEnrollDetailsId(Long mgiStudentEnrollDetailsId) {
        this.mgiStudentEnrollDetailsId = mgiStudentEnrollDetailsId;
    }

    public MgiStudentDetails getMgiStudentDetails() {
        return mgiStudentDetails;
    }

    public void setMgiStudentDetails(MgiStudentDetails mgiStudentDetailsId) {
        this.mgiStudentDetails = mgiStudentDetailsId;
    }

    public MgiSubjectOfferingDetails getMgiSubjectOffering() {
        return mgiSubjectOffering;
    }

    public void setMgiSubjectOffering(MgiSubjectOfferingDetails mgaSubjectOffering) {
        this.mgiSubjectOffering = mgaSubjectOffering;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean active) {
        isActive = active;
    }
}