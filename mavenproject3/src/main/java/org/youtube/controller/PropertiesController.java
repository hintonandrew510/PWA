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
import org.springframework.core.env.Environment;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.springframework.beans.factory.annotation.Value;


@Controller
public class PropertiesController {

    private final Environment environment;

    @Value("${application.profile}")
     private String activeProfile;
    public PropertiesController(Environment environment) {
        this.environment = environment;
    }

    @GetMapping("/show-properties")
    public String showProperties(Model model) {
        try {
            String fileName = "application-local.properties";
            boolean isDevActive = environment.acceptsProfiles(profiles -> profiles.test("dev"));
            boolean isDProdActive = environment.acceptsProfiles(profiles -> profiles.test("prod"));
            if (isDProdActive) {
                fileName = "application-prod.properties";
            }
            if (isDevActive) {
                fileName = "application-dev.properties";
            }
            ClassPathResource resource = new ClassPathResource(fileName);
            String content = StreamUtils.copyToString(resource.getInputStream(), StandardCharsets.UTF_8);
            model.addAttribute("propertiesContent", content);
            model.addAttribute("fileName", fileName + " - " + activeProfile);
        } catch (IOException e) {
            model.addAttribute("propertiesContent", "Error loading application.properties: " + e.getMessage());
        }
        return "properties-view";
    }
}
