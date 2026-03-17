package tuquoctuan_lab04.quanlysinhvien.service;

import tuquoctuan_lab04.quanlysinhvien.entity.SinhVien;
import tuquoctuan_lab04.quanlysinhvien.Repository.ISinhVienRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class SinhVienService {
    @Autowired
    private ISinhVienRepository sinhVienRepository;

    @Transactional
    public List<SinhVien> getAllSinhVien() {
        return sinhVienRepository.findAll();
    }

    public SinhVien getSinhVienById(String mssv) {
        return sinhVienRepository.findById(mssv).orElse(null);
    }

    public void addSinhVien(SinhVien sinhVien) {
        sinhVienRepository.save(sinhVien);
    }

    public void deleteSinhVien(String mssv) {
        sinhVienRepository.deleteById(mssv);
    }

    public void updateSinhVien(SinhVien sinhVien) {
        sinhVienRepository.save(sinhVien);
    }
}
