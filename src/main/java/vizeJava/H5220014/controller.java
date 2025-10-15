package vizeJava.H5220014;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;


import java.util.Arrays;


import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Objects;
import java.util.stream.Collectors;
import org.springframework.web.bind.annotation.RequestBody;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

@RestController
@RequestMapping

public class controller {

    @GetMapping("/")
    public String getStudentInfo() {
        return "H5220014 Gizem Yorulmaz";
    }

    @GetMapping("/cevap1")
    public String[] kelimeSirala(@RequestParam String metin) {
        String[] kelimeler = metin.split("\\s+");
        Arrays.sort(kelimeler);
        return kelimeler;
    }

    @GetMapping("/cevap2")
    public Integer opHesapla(
            @RequestParam("op") String op,
            @RequestParam("sayi1") Integer sayi1,
            @RequestParam("sayi2") Integer sayi2
    ) {
        Integer result = -1;

        switch (op) {
            case "+":
                result = sayi1 + sayi2;
                break;
            case "-":
                result = sayi1 - sayi2;
                break;
            case "*":
                result = sayi1 * sayi2;
                break;
            case "/":
                if (sayi2 != 0)
                {
                    result = sayi1 / sayi2;
                }
                else
                {
                    result = -1;
                }
                break;
            default:
                result = -1;
                break;
        }

        return result;
    }

    @GetMapping("/cevap3")
    public String TarihSaat(@RequestParam(required = false) String format) {
        LocalDateTime simdikiZaman = LocalDateTime.now();
        DateTimeFormatter TarihSaatformatter;

        if (format == null || format.isEmpty()) {
            TarihSaatformatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        } else {
            TarihSaatformatter = DateTimeFormatter.ofPattern(format);
        }
        String formatliTarih = simdikiZaman.format(TarihSaatformatter);
        return formatliTarih;
    }

    @PostMapping("/cevap4")
    public Boolean ipDogrulama(@RequestParam String IP) {

        return validateIP(IP);
    }

    private boolean validateIP(String ipAddress) {
        String[] numbers = ipAddress.split("\\.");

        if (numbers.length != 4) {
            return false;
        }

        try {
            for (String number : numbers) {
                int num = Integer.parseInt(number);
                if (num < 0 || num > 255) {
                    return false;
                }
            }
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    @PostMapping("/cevap5")
    public String dosyaFiltreleme(@RequestBody FiltrelemeIstegi istek){
        String klasorAdresi = istek.getKlasorAdresi();
        long Size = istek.getSize();
        String sonucDosyasiAdi = istek.getSonucDosyasiAdi();

        File klasor = new File(klasorAdresi);
        if (!klasor.exists() || !klasor.isDirectory())
        {
            return "Hata: Geçersiz klasör adresi";
        }

        try {
            File sonucDosyasi = new File(klasor.getAbsolutePath(), sonucDosyasiAdi);
            FileWriter writer = new FileWriter(sonucDosyasi);

            Files.walk(Paths.get(klasorAdresi))
                    .filter(Files::isRegularFile)
                    .filter(path -> {
                        try {
                            return Files.size(path) > Size;
                        } catch (IOException e) {
                            e.printStackTrace();
                            return false;
                        }
                    })
                    .forEach(path -> {
                        try {
                            writer.write(path.toString() + System.lineSeparator());
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    });

            writer.close();
            return sonucDosyasi.getAbsolutePath();
        } catch (IOException e) {
            e.printStackTrace();
            return "null";
        }
    }

}





