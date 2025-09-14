package in.co.srdt.MGI_Commons.repository.subjectDetails;

import in.co.srdt.MGI_Commons.entity.subjectDetails.MgiSubjectUnitDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MgiSubjectUnitDetailsRepository extends JpaRepository<MgiSubjectUnitDetails, Long> {

    List<MgiSubjectUnitDetails> findByMgiSubjectDetails_MgiSubjectDetailsId(Long subjectDetailsId);
}
