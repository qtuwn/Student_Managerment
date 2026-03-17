package tuquoctuan_lab04.quanlysinhvien.interceptor;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) 
            throws Exception {
        HttpSession session = request.getSession();
        
        // Kiểm tra xem user đã đăng nhập chưa
        Object userId = session.getAttribute("userId");
        
        // Nếu chưa đăng nhập và không phải đường dẫn auth, chuyển hướng đến login
        if (userId == null && !request.getRequestURI().startsWith("/auth")) {
            response.sendRedirect("/auth/login");
            return false;
        }
        
        return true;
    }
}
