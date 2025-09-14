package in.co.srdt.MGI_Commons.repository.academicStructure;


import in.co.srdt.MGI_Commons.entity.academicStructure.MgiSubjectInstructorDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MgiSubjectInstructorDetailsRepository  extends JpaRepository<MgiSubjectInstructorDetails, Long> {

    boolean existsByMgiSubjectOffering_MgiSubjectOfferingDetailsId(Long offeringId);
}
