package IleriJavaFinal.H5220014;

import IleriJavaFinal.H5220014.entity.Oyuncak;
import IleriJavaFinal.H5220014.repo.OyuncakciRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;

@SpringBootApplication
public class H5220014Application implements CommandLineRunner {

	@Autowired
	OyuncakciRepository oyuncakciRepository;

	public static void main(String[] args) {
		SpringApplication.run(H5220014Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		Oyuncak oyuncak = new Oyuncak();
		        oyuncak.setAlisTarihi(LocalDate.of(2024, 1, 20));
				oyuncak.setAlisFiyati(1.00);
				oyuncak.setAd("araba");
				oyuncak.setTur("oyuncak");
				oyuncak.setDesi(2);
				oyuncak.setNotlar("oyuncaktir");
		        oyuncakciRepository.save(oyuncak);
	}
}
