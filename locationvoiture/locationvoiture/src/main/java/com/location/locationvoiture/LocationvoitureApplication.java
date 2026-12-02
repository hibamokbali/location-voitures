package com.location.locationvoiture;

import com.location.locationvoiture.entities.Admin;
import com.location.locationvoiture.repositories.UtilisateurRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LocationvoitureApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(LocationvoitureApplication.class, args);
	}
	@Autowired
	private UtilisateurRepo utilisateurRepo;
	@Override
	public void run(String... args) throws Exception {
		if (utilisateurRepo.findByEmail("admin@gmail.com") == null) {
			utilisateurRepo.save(new Admin("Admin", "Admin",
					"admin@gmail.com", "admin123", "12345678"));
		}

	}
}
