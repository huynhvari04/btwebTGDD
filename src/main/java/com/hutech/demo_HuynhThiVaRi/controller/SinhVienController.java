package com.hutech.demo_HuynhThiVaRi.controller;

import com.hutech.demo_HuynhThiVaRi.model.SinhVien;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class SinhVienController {

    // 👉 Danh sách sinh viên giả lập
    private List<SinhVien> danhSach = new ArrayList<>();

    // 📌 HIỂN THỊ FORM THÊM
    @GetMapping("/sinhvien")
    public String showForm(Model model) {
        model.addAttribute("sinhVien", new SinhVien());
        return "sinhvien/form-sinhvien";
    }

    // 💾 LƯU (THÊM + SỬA)
    @PostMapping("/sinhvien")
    public String submitForm(@Valid @ModelAttribute("sinhVien") SinhVien sinhVien,
                             BindingResult bindingResult,
                             Model model) {

        if (bindingResult.hasErrors()) {
            return "sinhvien/list-sinhvien";
        }

        // Nếu id == null → thêm mới
        if (sinhVien.getId() == null) {
            sinhVien.setId((long) (danhSach.size() + 1));
            danhSach.add(sinhVien);
        } else {
            // 👉 SỬA
            for (int i = 0; i < danhSach.size(); i++) {
                if (danhSach.get(i).getId().equals(sinhVien.getId())) {
                    danhSach.set(i, sinhVien);
                    break;
                }
            }
        }

        return "redirect:/sinhvien/list";
    }

    // 📋 DANH SÁCH
    @GetMapping("/sinhvien/list")
    public String list(Model model) {
        model.addAttribute("list", danhSach);
        return "list-sinhvien";
    }

    // ✏️ FORM SỬA
    @GetMapping("/sinhvien/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        for (SinhVien sv : danhSach) {
            if (sv.getId().equals(id)) {
                model.addAttribute("sinhVien", sv);
                return "sinhvien/form-sinhvien";
            }
        }
        return "redirect:/sinhvien/list";
    }

    // 🗑️ XÓA
    @GetMapping("/sinhvien/delete/{id}")
    public String delete(@PathVariable Long id) {
        danhSach.removeIf(sv -> sv.getId().equals(id));
        return "redirect:/sinhvien/list";
    }
}