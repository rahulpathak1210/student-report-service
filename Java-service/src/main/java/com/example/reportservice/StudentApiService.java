package com.example.reportservice;


import com.example.reportservice.dto.StudentDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class StudentApiService {


    private final RestTemplate restTemplate;


    public StudentApiService ( RestTemplate restTemplate){
        this.restTemplate =restTemplate;
    }

    @Value("${node.api.base-url}")
    private String nodeApiUrl;


    public StudentDto getStudent(Long id, String accessToken, String refreshToken, String csrfToken) {
        String url = nodeApiUrl + "/api/v1/students/" + id;
        HttpHeaders headers = new HttpHeaders();
        headers.add("Cookie", "accessToken=" + accessToken + "; refreshToken=" + refreshToken);
        headers.add("x-csrf-token", csrfToken);
        HttpEntity<?> entity = new HttpEntity<>(headers);
        ResponseEntity<StudentDto> response = restTemplate.exchange(url, HttpMethod.GET, entity, StudentDto.class);

        return response.getBody();
    }

}
