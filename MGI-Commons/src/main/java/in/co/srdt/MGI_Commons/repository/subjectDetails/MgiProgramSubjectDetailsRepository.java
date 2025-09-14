package in.co.srdt.MGI_Commons.repository.subjectDetails;

import in.co.srdt.MGI_Commons.entity.subjectDetails.MgiProgramSubjectDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MgiProgramSubjectDetailsRepository extends JpaRepository<MgiProgramSubjectDetails, Long> {
}
