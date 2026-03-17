package tuquoctuan_lab04.quanlysinhvien.service;

import tuquoctuan_lab04.quanlysinhvien.entity.MonHoc;
import tuquoctuan_lab04.quanlysinhvien.Repository.IMonHocRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MonHocService {
    @Autowired
    private IMonHocRepository monHocRepository;

    public List<MonHoc> getAllMonHoc() {
        return monHocRepository.findAll();
    }

    public MonHoc getMonHocById(String maMon) {
        return monHocRepository.findById(maMon).orElse(null);
    }

    public void addMonHoc(MonHoc monHoc) {
        monHocRepository.save(monHoc);
    }

    public void deleteMonHoc(String maMon) {
        monHocRepository.deleteById(maMon);
    }

    public void updateMonHoc(MonHoc monHoc) {
        monHocRepository.save(monHoc);
    }
}
