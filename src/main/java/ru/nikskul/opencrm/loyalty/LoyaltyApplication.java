package ru.nikskul.opencrm.loyalty;

import jakarta.annotation.PostConstruct;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import ru.nikskul.opencrm.security.security.configuration.SecurityConfiguration;

@SpringBootApplication(
    scanBasePackages = {"ru.nikskul.opencrm.security"}
)
public class LoyaltyApplication {

  private final ApplicationContext context;

  public LoyaltyApplication(ApplicationContext context) {
    this.context = context;
  }

  public static void main(String[] args) {
    SpringApplication.run(LoyaltyApplication.class, args);
  }

  @PostConstruct
  void run() {
    System.out.println(context.containsBean(SecurityConfiguration.class.getSimpleName()));
  }

}
