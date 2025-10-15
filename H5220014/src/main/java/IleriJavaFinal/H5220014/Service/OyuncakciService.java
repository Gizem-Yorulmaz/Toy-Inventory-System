package IleriJavaFinal.H5220014.Service;

import IleriJavaFinal.H5220014.entity.Oyuncak;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface OyuncakciService {

    Oyuncak ekle(Oyuncak Oyuncak);

    Oyuncak getir(Long id);

    void sil(Long id);

    Oyuncak guncelle(Oyuncak Oyuncak);

    List<Oyuncak>getir();


}
