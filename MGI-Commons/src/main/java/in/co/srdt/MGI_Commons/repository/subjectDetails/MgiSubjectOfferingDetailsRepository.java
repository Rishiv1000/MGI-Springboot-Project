package in.co.srdt.MGI_Commons.repository.subjectDetails;

import in.co.srdt.MGI_Commons.entity.subjectDetails.MgiSubjectOfferingDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MgiSubjectOfferingDetailsRepository extends JpaRepository<MgiSubjectOfferingDetails,Long> {

    @Query("SELECT o FROM MgiSubjectOfferingDetails o")
    List<MgiSubjectOfferingDetails> findAllOfferings();

}
