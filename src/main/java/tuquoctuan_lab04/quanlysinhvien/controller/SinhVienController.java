package tuquoctuan_lab04.quanlysinhvien.controller;

import tuquoctuan_lab04.quanlysinhvien.entity.SinhVien;
import tuquoctuan_lab04.quanlysinhvien.entity.Lop;
import tuquoctuan_lab04.quanlysinhvien.entity.MonHoc;
import tuquoctuan_lab04.quanlysinhvien.service.SinhVienService;
import tuquoctuan_lab04.quanlysinhvien.service.LopService;
import tuquoctuan_lab04.quanlysinhvien.service.MonHocService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import java.util.HashSet;
import java.util.Set;

@Controller
@RequestMapping("/sinhvien")
public class SinhVienController {
    @Autowired
    private SinhVienService sinhVienService;

    @Autowired
    private LopService lopService;

    @Autowired
    private MonHocService monHocService;

    @GetMapping
    public String showAllSinhVien(Model model) {
        List<SinhVien> dsSinhVien = sinhVienService.getAllSinhVien();
        model.addAttribute("dsSinhVien", dsSinhVien);
        return "sinhvien/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("sinhvien", new SinhVien());
        List<Lop> dsLop = lopService.getAllLop();
        List<MonHoc> dsMonHoc = monHocService.getAllMonHoc();
        model.addAttribute("dsLop", dsLop);
        model.addAttribute("dsMonHoc", dsMonHoc);
        return "sinhvien/add";
    }

    @PostMapping("/add")
    public String addSinhVien(@Valid @ModelAttribute("sinhvien") SinhVien sinhVien,
            BindingResult result,
            @RequestParam(value = "monHocIds", required = false) List<String> monHocIds,
            Model model) {
        if (result.hasErrors()) {
            List<Lop> dsLop = lopService.getAllLop();
            List<MonHoc> dsMonHoc = monHocService.getAllMonHoc();
            model.addAttribute("dsLop", dsLop);
            model.addAttribute("dsMonHoc", dsMonHoc);
            return "sinhvien/add";
        }
        if (sinhVien.getLop() != null && sinhVien.getLop().getMaLop() != null) {
            Lop lop = lopService.getLopById(sinhVien.getLop().getMaLop());
            sinhVien.setLop(lop);
        } else {
            sinhVien.setLop(null);
        }

        if (monHocIds != null && !monHocIds.isEmpty()) {
            Set<MonHoc> monHocs = new HashSet<>();
            for (String maMon : monHocIds) {
                MonHoc mh = monHocService.getMonHocById(maMon);
                if (mh != null) {
                    monHocs.add(mh);
                }
            }
            sinhVien.setMonHocs(monHocs);
        } else {
            sinhVien.setMonHocs(new HashSet<>());
        }
        sinhVienService.addSinhVien(sinhVien);
        return "redirect:/sinhvien";
    }

    @GetMapping("/edit/{mssv}")
    public String showEditForm(@PathVariable("mssv") String mssv, Model model) {
        SinhVien sinhVien = sinhVienService.getSinhVienById(mssv);
        if (sinhVien == null) {
            return "redirect:/sinhvien";
        }
        model.addAttribute("sinhvien", sinhVien);
        List<Lop> dsLop = lopService.getAllLop();
        List<MonHoc> dsMonHoc = monHocService.getAllMonHoc();
        model.addAttribute("dsLop", dsLop);
        model.addAttribute("dsMonHoc", dsMonHoc);
        return "sinhvien/edit";
    }

    @PostMapping("/edit")
    public String updateSinhVien(@Valid @ModelAttribute("sinhvien") SinhVien sinhVien,
            BindingResult result,
            @RequestParam(value = "monHocIds", required = false) List<String> monHocIds,
            Model model) {
        if (result.hasErrors()) {
            model.addAttribute("dsLop", lopService.getAllLop());
            model.addAttribute("dsMonHoc", monHocService.getAllMonHoc());
            return "sinhvien/edit";
        }
        // Thêm xử lý Lop
        if (sinhVien.getLop() != null && sinhVien.getLop().getMaLop() != null) {
            Lop lop = lopService.getLopById(sinhVien.getLop().getMaLop());
            sinhVien.setLop(lop);
        } else {
            sinhVien.setLop(null);
        }
        // Thêm xử lý MonHoc
        if (monHocIds != null && !monHocIds.isEmpty()) {
            Set<MonHoc> monHocs = new HashSet<>();
            for (String maMon : monHocIds) {
                MonHoc mh = monHocService.getMonHocById(maMon);
                if (mh != null)
                    monHocs.add(mh);
            }
            sinhVien.setMonHocs(monHocs);
        } else {
            sinhVien.setMonHocs(new HashSet<>()); // Dùng empty set thay vì null
        }
        sinhVienService.updateSinhVien(sinhVien);
        return "redirect:/sinhvien";
    }

    @GetMapping("/delete/{mssv}")
    public String deleteSinhVien(@PathVariable("mssv") String mssv) {
        sinhVienService.deleteSinhVien(mssv);
        return "redirect:/sinhvien";
    }
}
