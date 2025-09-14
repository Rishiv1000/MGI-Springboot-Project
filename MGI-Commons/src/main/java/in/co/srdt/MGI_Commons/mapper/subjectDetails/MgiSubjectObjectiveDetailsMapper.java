package in.co.srdt.MGI_Commons.mapper.subjectDetails;

import in.co.srdt.MGI_Commons.dto.subjectDetails.MgiSubjectObjectiveDetailsDto;
import in.co.srdt.MGI_Commons.entity.subjectDetails.MgiSubjectObjectiveDetails;
import org.springframework.stereotype.Component;

@Component
public class MgiSubjectObjectiveDetailsMapper {
    public MgiSubjectObjectiveDetailsDto toDto(MgiSubjectObjectiveDetails subjectObjectiveDetails){
        return new MgiSubjectObjectiveDetailsDto(
                subjectObjectiveDetails.getMgiSubjectObjectiveDetailsId(),
                subjectObjectiveDetails.getObjective(),
                subjectObjectiveDetails.getCreatedBy(),
                subjectObjectiveDetails.getUpdatedBy()

        );

    }
    public MgiSubjectObjectiveDetails toEntity(MgiSubjectObjectiveDetailsDto dto){
        MgiSubjectObjectiveDetails subjectObjectiveDetails=new MgiSubjectObjectiveDetails();
        subjectObjectiveDetails.setMgiSubjectObjectiveDetailsId(dto.mgiSubjectObjectiveDetailsId());
        subjectObjectiveDetails.setObjective(dto.objective());
        subjectObjectiveDetails.setCreatedBy(dto.createdBy());
        subjectObjectiveDetails.setUpdatedBy(dto.updatedBy());
        return subjectObjectiveDetails;
    }
}
