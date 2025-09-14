package in.co.srdt.MGI_Commons.repository.subjectDetails;

import in.co.srdt.MGI_Commons.entity.subjectDetails.MgiSubjectDetails;
import in.co.srdt.MGI_Commons.entity.subjectDetails.MgiSubjectObjectiveDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MgiSubjectObjectiveDetailsRepository extends JpaRepository<MgiSubjectObjectiveDetails,Long> {


    List<MgiSubjectObjectiveDetails> findByMgiSubjectDetails(MgiSubjectDetails subjectDetails);
}


