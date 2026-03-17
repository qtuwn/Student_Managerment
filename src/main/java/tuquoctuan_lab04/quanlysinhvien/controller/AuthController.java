package tuquoctuan_lab04.quanlysinhvien.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.servlet.http.HttpSession;
import tuquoctuan_lab04.quanlysinhvien.entity.User;
import tuquoctuan_lab04.quanlysinhvien.service.AuthService;
import java.util.Optional;

@Controller
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    // Trang đăng nhập
    @GetMapping("/login")
    public String showLoginPage(Model model) {
        model.addAttribute("user", new User());
        return "auth/login";
    }

    // Xử lý đăng nhập
    @PostMapping("/login")
    public String handleLogin(@RequestParam String username, 
                            @RequestParam String password,
                            HttpSession session,
                            RedirectAttributes redirectAttributes) {
        Optional<User> user = authService.loginUser(username, password);
        
        if (user.isPresent()) {
            // Lưu thông tin user vào session
            session.setAttribute("currentUser", user.get());
            session.setAttribute("userId", user.get().getUserId());
            session.setAttribute("username", user.get().getUsername());
            session.setAttribute("role", user.get().getRole());
            
            redirectAttributes.addFlashAttribute("message", "Đăng nhập thành công!");
            return "redirect:/";
        } else {
            redirectAttributes.addFlashAttribute("error", "Tên đăng nhập hoặc mật khẩu không chính xác!");
            return "redirect:/auth/login";
        }
    }

    // Trang đăng kí
    @GetMapping("/register")
    public String showRegisterPage(Model model) {
        model.addAttribute("user", new User());
        return "auth/register";
    }

    // Xử lý đăng kí
    @PostMapping("/register")
    public String handleRegister(@ModelAttribute User user,
                                RedirectAttributes redirectAttributes) {
        // Kiểm tra độ dài mật khẩu
        if (user.getPassword() == null || user.getPassword().length() < 6) {
            redirectAttributes.addFlashAttribute("error", "Mật khẩu phải có ít nhất 6 ký tự!");
            return "redirect:/auth/register";
        }

        // Kiểm tra username đã tồn tại
        if (authService.isUsernameExists(user.getUsername())) {
            redirectAttributes.addFlashAttribute("error", "Tên đăng nhập đã tồn tại!");
            return "redirect:/auth/register";
        }

        // Kiểm tra email đã tồn tại
        if (authService.isEmailExists(user.getEmail())) {
            redirectAttributes.addFlashAttribute("error", "Email đã được sử dụng!");
            return "redirect:/auth/register";
        }

        // Đăng kí user
        boolean registered = authService.registerUser(user);
        
        if (registered) {
            redirectAttributes.addFlashAttribute("message", "Đăng kí thành công! Vui lòng đăng nhập.");
            return "redirect:/auth/login";
        } else {
            redirectAttributes.addFlashAttribute("error", "Đăng kí thất bại! Vui lòng kiểm tra lại thông tin.");
            return "redirect:/auth/register";
        }
    }

    // Đăng xuất
    @GetMapping("/logout")
    public String logout(HttpSession session, RedirectAttributes redirectAttributes) {
        session.invalidate();
        redirectAttributes.addFlashAttribute("message", "Đã đăng xuất!");
        return "redirect:/auth/login";
    }
}
