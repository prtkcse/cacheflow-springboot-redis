package enterprise.sharma.prateek.cacheflow;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class CacheFlowApplication {

	public static void main(String[] args) {
		SpringApplication.run(CacheFlowApplication.class, args);
	}

}
