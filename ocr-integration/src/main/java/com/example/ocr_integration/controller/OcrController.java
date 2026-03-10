package com.example.ocr_integration.controller;

import com.example.ocr_integration.entity.OcrData;
import com.example.ocr_integration.service.FetchDB;
import com.example.ocr_integration.service.OcrService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileOutputStream;
import java.util.List;

@RestController
@RequestMapping("/ocr")
@CrossOrigin(origins = "*")
public class OcrController {

    private final OcrService ocrService;
    private final FetchDB fetchDB;

    public OcrController(OcrService ocrService, FetchDB fetchDB) {
        this.ocrService = ocrService;
        this.fetchDB=fetchDB;
    }

    @GetMapping("/health")
    public String check() {
        return "OCR Service Working";
    }

    @GetMapping("/{id}")
    public OcrData fetchById(@PathVariable Long id){
        return fetchDB.fetchById(id);
    }

    @GetMapping
    public List<OcrData> fetchDB(){
        return fetchDB.fetchDB();
    }

    @PostMapping("/extract")
    public OcrData extractAndSave(@RequestParam("file") MultipartFile file) {

        try {
            File convFile = new File(System.getProperty("java.io.tmpdir")
                    + file.getOriginalFilename());
            FileOutputStream fos = new FileOutputStream(convFile);
            fos.write(file.getBytes());
            fos.close();

            return ocrService.extractAndSave(convFile);

        } catch (Exception e) {
            throw new RuntimeException("File Processing Failed", e);
        }
    }
}