package in.co.srdt.MGI_Commons.dto.academicStructure;


public record MgiFacultyResponseDto(
        String facultyName,
        String profilePhoto,
        String userDetailsId,
        Long countOfStudents,
        Long countOfCourses

) {}