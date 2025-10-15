package IleriJavaFinal.H5220014.repo;

import IleriJavaFinal.H5220014.entity.Oyuncak;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OyuncakciRepository extends JpaRepository<Oyuncak, Long> {
}
