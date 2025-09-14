package in.co.srdt.MGI_Commons.dto.subjectDetails;

public class MgiSubjectInfoDto {
    private Long subjectDetailsId;
    private Long offeringId;
    private String subjectTitle;
    private String facultyName;
    private Long unitCount;

    public MgiSubjectInfoDto(Long subjectDetailsId, Long offeringId, String subjectTitle, String facultyName, Long unitCount) {
        this.subjectDetailsId = subjectDetailsId;
        this.offeringId = offeringId;
        this.subjectTitle = subjectTitle;
        this.facultyName = facultyName;
        this.unitCount = unitCount;
    }

    public Long getSubjectDetailsId() {
        return subjectDetailsId;
    }

    public Long getOfferingId() {
        return offeringId;
    }

    public String getSubjectTitle() {
        return subjectTitle;
    }

    public String getFacultyName() {
        return facultyName;
    }

    public Long getUnitCount() {
        return unitCount;
    }
}