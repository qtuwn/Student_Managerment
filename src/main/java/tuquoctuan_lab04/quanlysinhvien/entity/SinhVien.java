package tuquoctuan_lab04.quanlysinhvien.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.time.LocalDate;
import java.util.Set;

@Data
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity(name = "SinhVien")
@Table(name = "SinhVien")
public class SinhVien {
        @Id
        @EqualsAndHashCode.Include
        @Column(name = "MSSV", length = 10)
        @Size(min = 10, max = 10, message = "MSSV phải có 10 chữ số")
        @Pattern(regexp = "\\d{10}", message = "MSSV phải là 10 chữ số")
        private String mssv;

        @NotNull(message = "Họ và tên không được để trống")
        @Column(name = "HoTen", length = 50)
        private String hoTen;

        @Past(message = "Ngày sinh phải là ngày trong quá khứ")
        @Column(name = "NgaySinh")
        private LocalDate ngaySinh;

        @Email(message = "Email phải hợp lệ")
        @NotNull(message = "Email không được để trống")
        @Column(name = "Email")
        private String email;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "MaLop", referencedColumnName = "MaLop", foreignKey = @ForeignKey(name = "FK_SINHVIEN_LOP"))
        private Lop lop;

        @OneToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "UserId", referencedColumnName = "UserId", foreignKey = @ForeignKey(name = "FK_SINHVIEN_USER"))
        private User user;

        @ManyToMany(fetch = FetchType.LAZY)
        @JoinTable(name = "SinhVien_MonHoc", joinColumns = { @JoinColumn(name = "MSSV") }, inverseJoinColumns = {
                        @JoinColumn(name = "MaMon") })
        private Set<MonHoc> monHocs;
}
