package in.co.srdt.MGI_Commons.repository.studentDetails;

import in.co.srdt.MGI_Commons.dto.subjectDetails.MgiSubjectInfoDto;
import in.co.srdt.MGI_Commons.entity.studentDetails.MgiStudentEnrollDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface MgiStudentEnrollDetailsRepository extends JpaRepository<MgiStudentEnrollDetails, Long> {

    List<MgiStudentEnrollDetails> findByMgiStudentDetails_MgiUserDetails_MgiUserDetailsId(String userDetailsId);

    // Enrolled subjects
    @Query(value = """
            SELECT
                s.mgi_subject_details_id AS subjectDetailsId,
                s.mgi_subject_offering_details_id AS offeringId,
                s.title AS subjectTitle,
                u.display_name AS facultyName,
                COUNT(sud.mgi_subject_unit_details_id) AS unitCount
            FROM mgi_subject_offering_details s
            JOIN mgi_subject_details sd
                ON s.mgi_subject_details_id = sd.mgi_subject_details_id
            LEFT JOIN mgi_subject_instructor_details si
                ON s.mgi_subject_offering_details_id = si.mgi_subject_offering_details_id
            LEFT JOIN mgi_faculty_details f
                ON si.mgi_faculty_details_id = f.mgi_faculty_details_id
            LEFT JOIN mgi_user_details u
                ON f.mgi_user_detail_id = u.mgi_user_details_id
            LEFT JOIN mgi_subject_unit_details sud
                ON sd.mgi_subject_details_id = sud.mgi_subject_details_id
            WHERE s.is_active = 1
              AND s.mgi_subject_offering_details_id IN (
                SELECT e.mgi_subject_offering_details_id
                FROM mgi_student_enroll_details e
                JOIN mgi_student_details st 
                    ON e.mgi_student_details_id = st.mgi_student_details_id
                WHERE st.mgi_user_details_id = :userDetailsId
            )
            GROUP BY s.mgi_subject_offering_details_id, s.title, u.display_name
            """, nativeQuery = true)
    List<MgiSubjectInfoDto> findEnrolledSubjects(@Param("userDetailsId") String userDetailsId);

    // Not enrolled subjects
    @Query(value = """
            SELECT
                s.mgi_subject_details_id AS subjectDetailsId,
                s.mgi_subject_offering_details_id AS offeringId,
                s.title AS subjectTitle,
                u.display_name AS facultyName,
                COUNT(sud.mgi_subject_unit_details_id) AS unitCount
            FROM mgi_subject_offering_details s
            JOIN mgi_subject_details sd
                ON s.mgi_subject_details_id = sd.mgi_subject_details_id
            LEFT JOIN mgi_subject_instructor_details si
                ON s.mgi_subject_offering_details_id = si.mgi_subject_offering_details_id
            LEFT JOIN mgi_faculty_details f
                ON si.mgi_faculty_details_id = f.mgi_faculty_details_id
            LEFT JOIN mgi_user_details u
                ON f.mgi_user_detail_id = u.mgi_user_details_id
            LEFT JOIN mgi_subject_unit_details sud
                ON sd.mgi_subject_details_id = sud.mgi_subject_details_id
            WHERE s.is_active = 1
              AND s.mgi_subject_offering_details_id NOT IN (
                SELECT e.mgi_subject_offering_details_id
                FROM mgi_student_enroll_details e
                JOIN mgi_student_details st 
                    ON e.mgi_student_details_id = st.mgi_student_details_id
                WHERE st.mgi_user_details_id = :userDetailsId
            )
            GROUP BY s.mgi_subject_offering_details_id, s.title, u.display_name
            """, nativeQuery = true)
    List<MgiSubjectInfoDto> findNotEnrolledSubjects(@Param("userDetailsId") String userDetailsId);

}