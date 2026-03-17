package tuquoctuan_lab04.quanlysinhvien.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tuquoctuan_lab04.quanlysinhvien.Repository.IUserRepository;
import tuquoctuan_lab04.quanlysinhvien.entity.User;
import java.util.Optional;

@Service
public class AuthService {
    
    @Autowired
    private IUserRepository userRepository;

    // Đăng kí tài khoản mới
    public boolean registerUser(User user) {
        // Kiểm tra username đã tồn tại
        if (userRepository.existsByUsername(user.getUsername())) {
            return false;
        }
        
        // Kiểm tra email đã tồn tại
        if (userRepository.existsByEmail(user.getEmail())) {
            return false;
        }
        
        // Mã hóa mật khẩu (cần implement hàm này hoặc dùng BCryptPasswordEncoder)
        user.setPassword(encodePassword(user.getPassword()));
        user.setRole("USER");
        user.setIsActive(true);
        
        userRepository.save(user);
        return true;
    }

    // Đăng nhập
    public Optional<User> loginUser(String username, String password) {
        Optional<User> user = userRepository.findByUsername(username);
        
        if (user.isPresent()) {
            // Kiểm tra mật khẩu và trạng thái active
            if (user.get().getIsActive() && verifyPassword(password, user.get().getPassword())) {
                return user;
            }
        }
        
        return Optional.empty();
    }

    // Tìm user theo username
    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    // Tìm user theo email
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    // Kiểm tra username đã tồn tại
    public boolean isUsernameExists(String username) {
        return userRepository.existsByUsername(username);
    }

    // Kiểm tra email đã tồn tại
    public boolean isEmailExists(String email) {
        return userRepository.existsByEmail(email);
    }

    // Mã hóa mật khẩu (sử dụng hàm đơn giản, nên dùng BCrypt trong production)
    private String encodePassword(String password) {
        // TODO: Dùng BCryptPasswordEncoder thay vì mã hóa đơn giản này
        // return new BCryptPasswordEncoder().encode(password);
        return password; // Tạm thời không mã hóa
    }

    // Xác thực mật khẩu
    private boolean verifyPassword(String plainPassword, String encodedPassword) {
        // TODO: Dùng BCryptPasswordEncoder
        // return new BCryptPasswordEncoder().matches(plainPassword, encodedPassword);
        return plainPassword.equals(encodedPassword); // Tạm thời so sánh trực tiếp
    }
}
