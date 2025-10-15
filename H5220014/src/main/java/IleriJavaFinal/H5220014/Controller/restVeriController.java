package IleriJavaFinal.H5220014.Controller;

import IleriJavaFinal.H5220014.Service.OyuncakciService;
import IleriJavaFinal.H5220014.dto.OyuncakciDTO;
import IleriJavaFinal.H5220014.entity.Oyuncak;
import jakarta.persistence.Id;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.yaml.snakeyaml.events.Event;
import org.yaml.snakeyaml.tokens.Token;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@CrossOrigin(origins = "http://localhost:8080")
@RestController
@Slf4j
public class restVeriController {

   @Autowired
    OyuncakciService oyuncakciService;

    @PostMapping("/ekle")
    public String ekle(@RequestBody OyuncakciDTO oyuncakciDTO){

        log.info("Ekle servisi çağırıldı - İsteğin geldiği zaman: {}", LocalDateTime.now());

        Oyuncak oyuncak= new Oyuncak();
        oyuncak.setAd(oyuncakciDTO.getAd());
        oyuncak.setDesi(oyuncakciDTO.getDesi());
        oyuncak.setNotlar(oyuncakciDTO.getNotlar());
        oyuncak.setTur(oyuncakciDTO.getTur());
        oyuncak.setAlisTarihi(oyuncakciDTO.getAlisTarihi());
        oyuncak.setAlisFiyati(oyuncakciDTO.getAlisFiyati());
        Oyuncak eklenmisOyuncak = oyuncakciService.ekle(oyuncak);
        return eklenmisOyuncak.getAd() + " " + " Adlı Yeni Oyuncak Eklendi.";

    }
    @GetMapping("/getir")
    public OyuncakciDTO getir(Long id){

        log.info("Getir servisi çağırıldı - İsteğin geldiği zaman: {}", LocalDateTime.now());

        Oyuncak oyuncak = oyuncakciService.getir(id);
        OyuncakciDTO oyuncakciDTO = new OyuncakciDTO(oyuncak.getID(),oyuncak.getAlisTarihi(), oyuncak.getAlisFiyati(), oyuncak.getAd(), oyuncak.getTur(), oyuncak.getDesi(), oyuncak.getNotlar());

        return oyuncakciDTO;
    }

    @PutMapping("/guncelle/{id}")
    public OyuncakciDTO guncelle(@PathVariable Long id, @RequestBody OyuncakciDTO oyuncakciDTO) {
        log.info("Guncelle servisi çağırıldı - İsteğin geldiği zaman: {}", LocalDateTime.now());

        Oyuncak oyuncak = oyuncakciService.getir(id);

        if (oyuncak == null) {
            return null;
        }
        oyuncak.setAd(oyuncakciDTO.getAd());
        oyuncak.setDesi(oyuncakciDTO.getDesi());
        oyuncak.setNotlar(oyuncakciDTO.getNotlar());
        oyuncak.setTur(oyuncakciDTO.getTur());
        oyuncak.setAlisTarihi(oyuncakciDTO.getAlisTarihi());
        oyuncak.setAlisFiyati(oyuncakciDTO.getAlisFiyati());

        oyuncakciService.guncelle(oyuncak);

        return new OyuncakciDTO(
                oyuncak.getID(),
                oyuncak.getAlisTarihi(),
                oyuncak.getAlisFiyati(),
                oyuncak.getAd(),
                oyuncak.getTur(),
                oyuncak.getDesi(),
                oyuncak.getNotlar()
        );
    }

    @DeleteMapping("/sil")
    public String sil(Long id){

        log.info("Sil servisi çağırıldı - İsteğin geldiği zaman: {}", LocalDateTime.now());

        oyuncakciService.sil(id);
        return "Oyuncak Silindi";
    }

    @GetMapping("/listele")
    public ResponseEntity<List<OyuncakciDTO>> tumOyuncaklariListele() {
        log.info("Listele servisi çağırıldı - İsteğin geldiği zaman: {}", LocalDateTime.now());
        try {
            List<Oyuncak> oyuncakList = oyuncakciService.getir();
            List<OyuncakciDTO> tumOyuncaklar = new ArrayList<>();
            for (Oyuncak o : oyuncakList) {
                OyuncakciDTO oDTO = new OyuncakciDTO(o.getID(), o.getAlisTarihi(), o.getAlisFiyati(), o.getAd(), o.getTur(), o.getDesi(), o.getNotlar());
                tumOyuncaklar.add(oDTO);
            }
            return ResponseEntity.ok(tumOyuncaklar);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }


}
