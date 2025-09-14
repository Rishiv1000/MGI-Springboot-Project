package in.co.srdt.MGI_Commons.dto.studentDetails;

import in.co.srdt.MGI_Commons.commons.CreatedAndUpdatedDto;

public class MgiStudentDetailsDto extends CreatedAndUpdatedDto {

    private Long mgiStudentDetailsId;
    private String userDetailsId;
    private String rollNo;
    private Long mgiCareerDetailsId;
    private Long mgiProgramDetailsId;

    public Long getMgiStudentDetailsId() {
        return mgiStudentDetailsId;
    }

    public void setMgiStudentDetailsId(Long mgiStudentDetailsId) {
        this.mgiStudentDetailsId = mgiStudentDetailsId;
    }

    public String getUserDetailsId() {
        return userDetailsId;
    }

    public void setUserDetailsId(String userDetailsId) {
        this.userDetailsId = userDetailsId;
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
