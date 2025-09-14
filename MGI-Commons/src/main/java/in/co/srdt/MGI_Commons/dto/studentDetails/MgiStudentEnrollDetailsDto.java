package in.co.srdt.MGI_Commons.dto.studentDetails;

import in.co.srdt.MGI_Commons.commons.CreatedAndUpdatedDto;

public class MgiStudentEnrollDetailsDto extends CreatedAndUpdatedDto {
    private Long mgiStudentEnrollDetailsId;
    private String userDetailsId;
    private Long subjectId;

    public Long getMgiStudentEnrollDetailsId() {
        return mgiStudentEnrollDetailsId;
    }

    public void setMgiStudentEnrollDetailsId(Long mgiStudentEnrollDetailsId) {
        this.mgiStudentEnrollDetailsId = mgiStudentEnrollDetailsId;
    }

    public String getUserDetailsId() {
        return userDetailsId;
    }

    public void setUserDetailsId(String userDetailsId) {
        this.userDetailsId = userDetailsId;
    }

    public Long getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(Long subjectId) {
        this.subjectId = subjectId;
    }
}