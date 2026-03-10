package com.example.ocr_integration.service;

import com.example.ocr_integration.entity.OcrData;
import com.example.ocr_integration.repository.OcrDataRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;


@Service
public class FetchDB {

    private OcrDataRepository ocrDataRepository;

    FetchDB(OcrDataRepository ocrDataRepository){
        this.ocrDataRepository=ocrDataRepository;
    }

    public OcrData fetchById(Long id){
        return ocrDataRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Data not found for id: " + id));
    }

    public List<OcrData> fetchDB(){
        return ocrDataRepository.findAll();
    }
}
