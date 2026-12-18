package az.khazar.library.controller;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class CommonData {
    @ModelAttribute("siteName")
    public String siteName() { return "Khazar Library"; }
}