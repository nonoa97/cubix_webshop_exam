package hu.norbi.cataloge_service;

import hu.norbi.cataloge_service.service.InitDbService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import tokenlib.JwtService;

@SpringBootApplication(scanBasePackageClasses = {CatalogeServiceApplication.class, JwtService.class})
@RequiredArgsConstructor
@EnableCaching
@EnableDiscoveryClient
public class CatalogeServiceApplication implements CommandLineRunner {

    private final InitDbService initDbService;

    public static void main(String[] args) {
        SpringApplication.run(CatalogeServiceApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        initDbService.deleteDb();
        initDbService.deleteAudTables();
        initDbService.initDb();
    }
}
