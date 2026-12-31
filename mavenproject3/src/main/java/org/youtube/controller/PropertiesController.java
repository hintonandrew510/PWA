/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.youtube.controller;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.GetMapping;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Controller
public class PropertiesController {

    @GetMapping("/show-properties")
    public String showProperties(Model model) {
        try {
            ClassPathResource resource = new ClassPathResource("application.properties");
            String content = StreamUtils.copyToString(resource.getInputStream(), StandardCharsets.UTF_8);
            model.addAttribute("propertiesContent", content);
        } catch (IOException e) {
            model.addAttribute("propertiesContent", "Error loading application.properties: " + e.getMessage());
        }
        return "properties-view";
    }
}
