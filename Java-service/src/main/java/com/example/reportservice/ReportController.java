package com.example.reportservice;


import com.example.reportservice.dto.StudentDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/studnets")
public class ReportController {

    @Autowired
    private final StudentApiService studentApiService;

    private final PDFReportService pdfReportService;

    public ReportController(PDFReportService pdfReportService, StudentApiService studentApiService) {
        this.pdfReportService = pdfReportService;
        this.studentApiService = studentApiService;
    }


    @GetMapping("/{id}/report")
    public ResponseEntity<byte[]> generateReport(
            @PathVariable Long id,
            @CookieValue(name = "accessToken", required = false) String accessToken,
            @CookieValue(name = "refreshToken", required = false) String refreshToken,
            @CookieValue(name = "csrfToken", required = false) String csrfToken) {

        StudentDto studentDto = studentApiService.getStudent(id, accessToken, refreshToken, csrfToken);
        byte[] pdf = pdfReportService.generateReport(studentDto);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentDisposition(ContentDisposition.attachment()
                .filename("student-report-" + id + ".pdf").build());

        return ResponseEntity.ok().headers(headers).body(pdf);
    }
}