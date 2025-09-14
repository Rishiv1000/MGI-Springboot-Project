package in.co.srdt.MGI_Commons.repository.academicStructure;

import in.co.srdt.MGI_Commons.dto.academicStructure.MgiFacultyResponseDto;
import in.co.srdt.MGI_Commons.entity.academicStructure.MgiFacultyDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface MgiFacultyDetailsRepository extends JpaRepository<MgiFacultyDetails, Long> {

    @Query(value = """
    SELECT
        uds.display_name AS facultyName,
        uds.profile_photo AS profilePhoto,
        uds.mgi_user_details_id AS userId,
        (
            SELECT COUNT(DISTINCT se.mgi_student_details_id)
            FROM mgi_student_enroll_details se
            JOIN mgi_subject_offering_details sod2
              ON se.mgi_subject_offering_details_id = sod2.mgi_subject_offering_details_id
            JOIN mgi_subject_instructor_details sid2
              ON sid2.mgi_subject_offering_details_id = sod2.mgi_subject_offering_details_id
            WHERE sid2.mgi_faculty_details_id = fs.mgi_faculty_details_id
              AND se.is_active = 1
        ) AS countOfStudents,
        (
            SELECT COUNT(DISTINCT sid2.mgi_subject_offering_details_id)
            FROM mgi_subject_instructor_details sid2
            WHERE sid2.mgi_faculty_details_id = fs.mgi_faculty_details_id
        ) AS countOfCourses
    FROM mgi_subject_instructor_details sid
    JOIN mgi_faculty_details fs
        ON sid.mgi_faculty_details_id = fs.mgi_faculty_details_id
    JOIN mgi_user_details uds
        ON fs.mgi_user_detail_id = uds.mgi_user_details_id
    JOIN mgi_subject_offering_details sods
        ON sid.mgi_subject_offering_details_id = sods.mgi_subject_offering_details_id
    WHERE sods.mgi_subject_offering_details_id = :offeringId
    """, nativeQuery = true)
    MgiFacultyResponseDto getFacultySummaryByOfferingId(@Param("offeringId") Long offeringId);
}
