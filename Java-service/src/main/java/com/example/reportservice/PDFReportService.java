package com.example.reportservice;

import com.example.reportservice.dto.StudentDto;
import org.openpdf.text.Document;
import org.openpdf.text.Paragraph;
import org.openpdf.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;


import java.io.ByteArrayOutputStream;
@Service
public class PDFReportService {

    public byte [] generateReport (StudentDto student){
        try{
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            Document document = new Document();
            PdfWriter.getInstance(document,outputStream);
            document.open();
            document.add(new Paragraph("Student Report"));
            document.add(new Paragraph(" "));
            document.add(new Paragraph("ID : " + student.getId()));
            document.add(new Paragraph("Name : " + student.getName()));
            document.add(new Paragraph("Email : " + student.getEmail()));
            document.add(new Paragraph("Age : " + student.getAge()));
            document.close();
            return outputStream.toByteArray();


        } catch (Exception e){
            throw  new RuntimeException("Failed to generate PDF");
        }
    }
}
