package org.example.javasnfa26sd21301.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HoaDonPageController {

    @GetMapping({"/", "/hoa-don"})
    public String hoaDon() {
        return "hoa-don";
    }
}