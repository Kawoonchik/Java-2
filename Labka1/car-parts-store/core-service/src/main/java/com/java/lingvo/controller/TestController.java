package com.java.lingvo.controller;

import com.java.lingvo.service.DictionaryBusinessService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class TestController {

    private final DictionaryBusinessService dictionaryBusinessService;

    @GetMapping("/test-add-word")
    public String testAddWord(@RequestParam String word, @RequestParam(defaultValue = "false") boolean error) {
        dictionaryBusinessService.addWord(1L, word, error);
        return "Дію викликано! Перевір консоль.";
    }
}