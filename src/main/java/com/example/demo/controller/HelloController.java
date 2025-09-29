package com.example.demo.controller;

import com.example.demo.model.Items;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class HelloController {

    private List<Items> itemList = new ArrayList<>();

    public HelloController() {
        itemList.add(new Items(1L, "Mac Book Pro", "8 GB RAM 256 GB SSD Intel Core i7", 1199.99));
        itemList.add(new Items(2L, "Mac Book Pro", "16 GB RAM 500 GB SSD Apple M1", 1499.99));
        itemList.add(new Items(3L, "Mac Book Pro", "16 GB RAM 1 GB SSD Apple M1", 1799.99));
        itemList.add(new Items(4L, "ASUS Tuf Gaming", "16 GB RAM 500 GB SSD Intel Core i7", 1299.99));
        itemList.add(new Items(5L, "HP Laser Pro", "8 GB RAM 500 GB SSD Intel Core i5", 999.99));
        itemList.add(new Items(6L, "Lenovo Legion", "32 GB RAM 512 GB SSD Intel Core i7", 1399.99));
    }

    @GetMapping("/")
    public String showItems(Model model) {
        model.addAttribute("items", itemList);
        return "index";
    }
}
