package in.co.srdt.MGI_Commons.repository.subjectDetails;

import in.co.srdt.MGI_Commons.entity.subjectDetails.MgiSubjectTopicDetails;
import in.co.srdt.MGI_Commons.entity.subjectDetails.MgiSubjectUnitDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MgiSubjectTopicDetailsRepository extends JpaRepository<MgiSubjectTopicDetails, Long> {

    List<MgiSubjectTopicDetails> findByMgiSubjectUnitDetails_MgiSubjectUnitDetailsId(Long mgiSubjectUnitDetailsId);

    List<MgiSubjectTopicDetails> findByMgiSubjectUnitDetails(MgiSubjectUnitDetails unit);

}
