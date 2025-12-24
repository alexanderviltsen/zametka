package zametka.zametka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
public class ZametkaApplication {
    public static void main(String[] args) {
        SpringApplication.run(ZametkaApplication.class, args);
    }

}
