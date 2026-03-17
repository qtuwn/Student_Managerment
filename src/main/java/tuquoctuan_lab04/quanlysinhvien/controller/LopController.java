package tuquoctuan_lab04.quanlysinhvien.controller;

import tuquoctuan_lab04.quanlysinhvien.entity.Lop;
import tuquoctuan_lab04.quanlysinhvien.service.LopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/lop")
public class LopController {
    @Autowired
    private LopService lopService;

    @GetMapping("/")
    public String home() {
        return "redirect:/lop";
    }

    @GetMapping
    public String showAllLop(Model model) {
        List<Lop> dsLop = lopService.getAllLop();
        model.addAttribute("dsLop", dsLop);
        return "lop/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("lop", new Lop());
        return "lop/add";
    }

    @PostMapping("/add")
    public String addLop(@Valid @ModelAttribute("lop") Lop lop, BindingResult result) {
        if (result.hasErrors()) {
            return "lop/add";
        }
        lopService.addLop(lop);
        return "redirect:/lop";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Integer id, Model model) {
        Lop lop = lopService.getLopById(id);
        if (lop == null) {
            return "redirect:/lop";
        }
        model.addAttribute("lop", lop);
        return "lop/edit";
    }

    @PostMapping("/edit")
    public String updateLop(@Valid @ModelAttribute("lop") Lop lop, BindingResult result) {
        if (result.hasErrors()) {
            return "lop/edit";
        }
        lopService.updateLop(lop);
        return "redirect:/lop";
    }

    @GetMapping("/delete/{id}")
    public String deleteLop(@PathVariable("id") Integer id) {
        lopService.deleteLop(id);
        return "redirect:/lop";
    }
}
