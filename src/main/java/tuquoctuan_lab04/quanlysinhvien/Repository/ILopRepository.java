package tuquoctuan_lab04.quanlysinhvien.Repository;

import tuquoctuan_lab04.quanlysinhvien.entity.Lop;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ILopRepository extends JpaRepository<Lop, Integer> {
}