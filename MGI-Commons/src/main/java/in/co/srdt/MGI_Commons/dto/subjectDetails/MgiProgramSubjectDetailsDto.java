package in.co.srdt.MGI_Commons.dto.subjectDetails;

import in.co.srdt.MGI_Commons.commons.CreatedAndUpdatedDto;

public class MgiProgramSubjectDetailsDto extends CreatedAndUpdatedDto {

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
