package in.co.srdt.MGI_Commons.dto.subjectDetails;

public class MgiSubjectResponseDto {
    private Long subjectId;
    private Long subjectOffering;
    private String title;

    public MgiSubjectResponseDto(Long subjectId, Long subjectOffering, String title) {
        this.subjectId = subjectId;
        this.subjectOffering = subjectOffering;
        this.title = title;
    }

    public Long getSubjectId() {
        return subjectId;
    }

    public Long getSubjectOffering() {
        return subjectOffering;
    }

    public String getTitle() {
        return title;
    }
}