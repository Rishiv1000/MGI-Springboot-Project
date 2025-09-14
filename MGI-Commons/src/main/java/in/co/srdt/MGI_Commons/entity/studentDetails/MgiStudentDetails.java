package in.co.srdt.MGI_Commons.entity.studentDetails;
import in.co.srdt.MGI_Commons.commons.CreatedAndUpdated;
import in.co.srdt.MGI_Commons.entity.userManagement.MgiUserDetails;
import jakarta.persistence.*;

@Entity
@Table(name = "mgiStudentDetails")
public class MgiStudentDetails extends CreatedAndUpdated {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long mgiStudentDetailsId;

    @OneToOne
    @JoinColumn(name = "mgiUserDetailsId")
    private MgiUserDetails mgiUserDetails;

    private Long mgiCareerDetailsId;
    private Long mgiProgramDetailsId;

    @Column(unique = true, length = 20)
    private String rollNo;

    public Long getMgiStudentDetailsId() {
        return mgiStudentDetailsId;
    }

    public void setMgiStudentDetailsId(Long mgiStudentDetailsId) {
        this.mgiStudentDetailsId = mgiStudentDetailsId;
    }

    public MgiUserDetails getMgiUserDetails() {
        return mgiUserDetails;
    }

    public void setMgiUserDetails(MgiUserDetails mgiUserDetails) {
        this.mgiUserDetails = mgiUserDetails;
    }

    public String getRollNo() {
        return rollNo;
    }

    public void setRollNo(String rollNo) {
        this.rollNo = rollNo;
    }

    public Long getMgiCareerDetailsId() {
        return mgiCareerDetailsId;
    }

    public void setMgiCareerDetailsId(Long mgiCareerDetailsId) {
        this.mgiCareerDetailsId = mgiCareerDetailsId;
    }

    public Long getMgiProgramDetailsId() {
        return mgiProgramDetailsId;
    }

    public void setMgiProgramDetailsId(Long mgiProgramDetailsId) {
        this.mgiProgramDetailsId = mgiProgramDetailsId;
    }
}
