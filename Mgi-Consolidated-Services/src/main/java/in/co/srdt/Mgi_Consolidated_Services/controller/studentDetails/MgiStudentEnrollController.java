package in.co.srdt.Mgi_Consolidated_Services.controller.studentDetails;

import in.co.srdt.MGI_Commons.dto.studentDetails.MgiStudentEnrollDetailsDto;
import in.co.srdt.MGI_Commons.dto.subjectDetails.MgiSubjectInfoDto;
import in.co.srdt.Mgi_Consolidated_Services.service.studentDetails.MgiStudentEnrollService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/studentSubjectEnroll")
public class MgiStudentEnrollController {

    private final MgiStudentEnrollService enrollService;

    public MgiStudentEnrollController(MgiStudentEnrollService enrollService) {
        this.enrollService = enrollService;
    }

    // Enroll student in multiple subjects
    @PostMapping("/save")
    public ResponseEntity<?> enrollStudent(@RequestBody MgiStudentEnrollDetailsDto request) {
        try {
            MgiStudentEnrollDetailsDto result = enrollService.enrollStudent(request);
            return ResponseEntity.ok(result);
        } catch (RuntimeException e) {
            String msg = e.getMessage();
            if (msg.contains("Student not found")) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("status", 404, "message", msg));
            } else if (msg.contains("Subject not found")) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("status", 404, "message", msg));
            } else if (msg.contains("already enrolled")) {
                return ResponseEntity.status(HttpStatus.CONFLICT)
                        .body(Map.of("status", 409, "message", msg));
            } else {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                        .body(Map.of("status", 500, "message", msg));
            }
        }
    }


    @PostMapping("/enroll")
    public ResponseEntity<?> enrollStudent1(@RequestBody MgiStudentEnrollDetailsDto request) {
        try {
            MgiStudentEnrollDetailsDto result = enrollService.enrollStudent1(request);

            return ResponseEntity.ok(result);

        } catch (RuntimeException e) {
            String msg = e.getMessage();
            if (msg != null && msg.contains("Student not found")) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("status", 404, "message", msg));
            } else if (msg != null && msg.contains("Subject not found")) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("status", 404, "message", msg));
            } else if (msg != null && msg.contains("already enrolled")) {
                return ResponseEntity.status(HttpStatus.CONFLICT)
                        .body(Map.of("status", 409, "message", msg));
            } else {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                        .body(Map.of("status", 500, "message", msg));
            }
        }
    }


    // Fetch enrolled + not enrolled subjects
    @GetMapping("/getById/{userDetailsId}")
    public ResponseEntity<?> getEnrolledAndNotEnrolledByUserId(@PathVariable String userDetailsId) {
        try {
            Map<String, List<MgiSubjectInfoDto>> result = enrollService.getEnrolledAndNotEnrolledByUserId(userDetailsId);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("status", 404, "message", "Could not fetch subjects: " + e.getMessage()));
        }
    }
}