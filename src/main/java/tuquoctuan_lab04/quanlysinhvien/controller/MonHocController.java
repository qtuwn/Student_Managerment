package tuquoctuan_lab04.quanlysinhvien.controller;

import tuquoctuan_lab04.quanlysinhvien.entity.MonHoc;
import tuquoctuan_lab04.quanlysinhvien.service.MonHocService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/monhoc")
public class MonHocController {
    @Autowired
    private MonHocService monHocService;

    @GetMapping
    public String showAllMonHoc(Model model) {
        List<MonHoc> dsMonHoc = monHocService.getAllMonHoc();
        model.addAttribute("dsMonHoc", dsMonHoc);
        return "monhoc/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("monhoc", new MonHoc());
        return "monhoc/add";
    }

    @PostMapping("/add")
    public String addMonHoc(@Valid @ModelAttribute("monhoc") MonHoc monHoc, BindingResult result) {
        if (result.hasErrors()) {
            return "monhoc/add";
        }
        monHocService.addMonHoc(monHoc);
        return "redirect:/monhoc";
    }

    @GetMapping("/edit/{maMon}")
    public String showEditForm(@PathVariable("maMon") String maMon, Model model) {
        MonHoc monHoc = monHocService.getMonHocById(maMon);
        if (monHoc == null) {
            return "redirect:/monhoc";
        }
        model.addAttribute("monhoc", monHoc);
        return "monhoc/edit";
    }

    @PostMapping("/edit")
    public String updateMonHoc(@Valid @ModelAttribute("monhoc") MonHoc monHoc, BindingResult result) {
        if (result.hasErrors()) {
            return "monhoc/edit";
        }
        monHocService.updateMonHoc(monHoc);
        return "redirect:/monhoc";
    }

    @GetMapping("/delete/{maMon}")
    public String deleteMonHoc(@PathVariable("maMon") String maMon) {
        monHocService.deleteMonHoc(maMon);
        return "redirect:/monhoc";
    }
}
