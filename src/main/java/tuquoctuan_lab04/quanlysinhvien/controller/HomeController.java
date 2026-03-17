package tuquoctuan_lab04.quanlysinhvien.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {
    @GetMapping("/")
    public String home(HttpSession session, Model model) {
        // Kiểm tra user đã đăng nhập chưa
        Object userId = session.getAttribute("userId");
        
        if (userId == null) {
            // Nếu chưa đăng nhập, chuyển hướng đến trang đăng nhập
            return "redirect:/auth/login";
        }
        
        // Nếu đã đăng nhập, chuyển hướng đến danh sách lớp
        return "redirect:/lop";
    }
}
