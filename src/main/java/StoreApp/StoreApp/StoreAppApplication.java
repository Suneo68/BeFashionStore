package StoreApp.StoreApp;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Map;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.cloudinary.Cloudinary;

@SpringBootApplication
public class StoreAppApplication {

    @Value("${cloudinary.cloud_name}")
    private String cloudName;

    @Value("${cloudinary.api_key}")
    private String apiKey;

    @Value("${cloudinary.api_secret}")
    private String apiSecret;

    public static void main(String[] args) {
        SpringApplication.run(StoreAppApplication.class, args);

        try {
            // Lấy IP thật của máy (dù là Ethernet hay Wi-Fi)
            String ip = InetAddress.getLocalHost().getHostAddress();
            System.out.println("-----------------------------------------------------------");
            System.out.println("🚀 Server ready at: http://" + ip + ":8080");
            System.out.println("📘 Swagger UI available at: http://" + ip + ":8080/swagger-ui.html");
        } catch (UnknownHostException e) {
            System.out.println("⚠️ Could not determine local IP address. Fallback to localhost.");
            System.out.println("🚀 Server ready at: http://localhost:8080");
            System.out.println("📘 Swagger UI available at: http://localhost:8080/swagger-ui.html");
        }
    }

    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }

    @Bean
    public Cloudinary cloudinaryConfig() {
        Map<String, String> config = new HashMap<>();
        config.put("cloud_name", cloudName);
        config.put("api_key", apiKey);
        config.put("api_secret", apiSecret);
        return new Cloudinary(config);
    }
}
