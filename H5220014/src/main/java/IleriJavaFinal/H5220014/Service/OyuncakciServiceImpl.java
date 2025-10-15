package IleriJavaFinal.H5220014.Service;

import IleriJavaFinal.H5220014.entity.Oyuncak;
import IleriJavaFinal.H5220014.repo.OyuncakciRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
@Slf4j
public class OyuncakciServiceImpl implements OyuncakciService{

    @Autowired
    OyuncakciRepository oyuncakciRepo;
    @Override
    public Oyuncak ekle(Oyuncak Oyuncak) {
        return oyuncakciRepo.save(Oyuncak);
    }

    @Override
    public Oyuncak getir(Long id) {
        return oyuncakciRepo.getReferenceById(id);
    }

    @Override
    public void sil(Long id) {
        oyuncakciRepo.deleteById(id);
    }

    @Override
    public Oyuncak guncelle(Oyuncak Oyuncak) {
        return oyuncakciRepo.save(Oyuncak);
    }

    @Override
    public List<Oyuncak> getir() {
        return oyuncakciRepo.findAll();
    }
}
