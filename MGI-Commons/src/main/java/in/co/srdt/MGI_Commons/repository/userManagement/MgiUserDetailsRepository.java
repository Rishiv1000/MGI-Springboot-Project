package in.co.srdt.MGI_Commons.repository.userManagement;

import in.co.srdt.MGI_Commons.dto.userManagement.MgiUserLoginDto;
import in.co.srdt.MGI_Commons.entity.userManagement.MgiUserDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface MgiUserDetailsRepository extends JpaRepository<MgiUserDetails,String> {

    @Query(value = """
        select 
        a.mgi_user_details_id as userDetailsId, 
        a.display_name as userName , 
        concat(c.name,' ',c.acad_year) as programName ,
        a.profile_photo as profilePhoto
        from mgi_user_details a,mgi_student_details b, mgi_program_details c, users d
        where a.mgi_user_details_id = d.username 
                  and a.mgi_user_details_id = b.mgi_user_details_id 
                  and b.mgi_program_details_id = c.mgi_program_details_id 
                  and d.username =:userId 
                  and d.password = :password 
                  and d.enabled = 1
                """, nativeQuery = true)
    MgiUserLoginDto getUserDetails(@Param("userId") String userId,
                                   @Param("password") String password);
}