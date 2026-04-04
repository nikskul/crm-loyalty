package ru.nikskul.opencrm.loyalty;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(
    scanBasePackages = {"ru.nikskul.opencrm"}
)
public class LoyaltyApplication {

  public static void main(String[] args) {
    SpringApplication.run(LoyaltyApplication.class, args);
  }

}
