package tuquoctuan_lab04.quanlysinhvien.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Set;

@Data
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity(name = "MonHoc")
@Table(name = "MonHoc")
public class MonHoc {
    @Id
    @EqualsAndHashCode.Include
    @Column(name = "MaMon", length = 10)
    @Size(min = 1, max = 10, message = "Mã môn phải từ 1 đến 10 ký tự")
    private String maMon;

    @Size(min = 5, max = 50, message = "Tên môn phải từ 5 đến 50 ký tự")
    @Column(name = "TenMon")
    private String tenMon;

    @ManyToMany(mappedBy = "monHocs", fetch = FetchType.LAZY)
    private Set<SinhVien> sinhViens;
}
