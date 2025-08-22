package tw.esunbank.financial;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("tw.esunbank.financial.repository")
public class FinancialPreferenceSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(FinancialPreferenceSystemApplication.class, args);
	}

}
