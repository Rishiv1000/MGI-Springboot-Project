
package in.co.srdt.MGI_Commons.entity.academicStructure;

import in.co.srdt.MGI_Commons.commons.CreatedAndUpdated;
import in.co.srdt.MGI_Commons.entity.subjectDetails.MgiSubjectOfferingDetails;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class MgiSubjectInstructorDetails extends CreatedAndUpdated {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long mgiSubjectInstructorId;

    @ManyToOne
    @JoinColumn(name = "mgiFacultyDetailsId")
    private MgiFacultyDetails mgiFacultyDetails;

    @OneToOne
    @JoinColumn(name="mgiSubjectOfferingDetailsId")
    private MgiSubjectOfferingDetails mgiSubjectOffering;


    public Long getMgiSubjectInstructorId() {
        return mgiSubjectInstructorId;
    }

    public void setMgiSubjectInstructorId(Long mgiSubjectInstructorId) {
        this.mgiSubjectInstructorId = mgiSubjectInstructorId;
    }

    public MgiFacultyDetails getMgiFacultyDetails() {
        return mgiFacultyDetails;
    }

    public void setMgiFacultyDetails(MgiFacultyDetails mgiFacultyDetails) {
        this.mgiFacultyDetails = mgiFacultyDetails;
    }

    public MgiSubjectOfferingDetails getMgiSubjectOffering() {
        return mgiSubjectOffering;
    }

    public void setMgiSubjectOffering(MgiSubjectOfferingDetails mgiSubjectOffering) {
        this.mgiSubjectOffering = mgiSubjectOffering;
    }
}