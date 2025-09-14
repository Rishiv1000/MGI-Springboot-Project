package in.co.srdt.MGI_Commons.repository.subjectDetails;

import in.co.srdt.MGI_Commons.entity.subjectDetails.MgiSubjectUnitDetails;
import in.co.srdt.MGI_Commons.entity.subjectDetails.MgiSubjectUnitOutcomeDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MgiSubjectUnitOutcomeDetailsRepository extends JpaRepository<MgiSubjectUnitOutcomeDetails, Long> {

    List<MgiSubjectUnitOutcomeDetails> findByMgiSubjectUnitDetails(MgiSubjectUnitDetails unit);
}
