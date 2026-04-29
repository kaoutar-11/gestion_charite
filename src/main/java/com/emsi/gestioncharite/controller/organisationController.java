package com.emsi.gestioncharite.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; // ✅ BON IMPORT
import org.springframework.web.bind.annotation.GetMapping;
import com.emsi.gestioncharite.entity.Organisation;

import java.util.ArrayList;
import java.util.List;

@Controller
public class organisationController {

    @GetMapping("/organisations")
    public String getOrganisations(Model model) {


        List<Organisation> list = new ArrayList<>();

        list.add(new Organisation(1L, "Association A", "a@gmail.com"));
        list.add(new Organisation(2L, "Association B", "b@gmail.com"));
        list.add(new Organisation(3L, "Association C", "c@gmail.com"));

        model.addAttribute("organisations", list);

        return "admin/tableorganistation";
    }
}