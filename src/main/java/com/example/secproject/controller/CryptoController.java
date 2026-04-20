package com.example.secproject.controller;

import com.example.secproject.service.CryptoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class CryptoController {

    @Autowired
    private CryptoService cryptoService;

    // POST /crypt
    @PostMapping("/crypt")
    public String crypt(@RequestParam String text) {
        return cryptoService.crypt(text);
    }

    // GET /decrypt
    @GetMapping("/decrypt")
    public String decrypt(@RequestParam String text) {
        try {
            return cryptoService.decrypt(text);
        } catch (Exception e) {
            return "Erreur : texte Base64 invalide";
        }
    }
    // POST /hash
    @PostMapping("/hash")
    public String hash(@RequestParam String text) {
        return cryptoService.hash(text);
    }
}