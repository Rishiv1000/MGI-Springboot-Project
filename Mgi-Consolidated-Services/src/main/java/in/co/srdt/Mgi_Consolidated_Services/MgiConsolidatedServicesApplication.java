package in.co.srdt.Mgi_Consolidated_Services;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = "in.co.srdt")
@EnableJpaRepositories(basePackages = "in.co.srdt")
@EntityScan(basePackages = "in.co.srdt")
public class MgiConsolidatedServicesApplication {

	public static void main(String[] args) {
		SpringApplication.run(MgiConsolidatedServicesApplication.class, args);
	}

}
