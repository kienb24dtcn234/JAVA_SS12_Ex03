package re.homework;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JavaSs12Ex3Application {
    static HospitalConfig hospitalConfig = new HospitalConfig();

    public JavaSs12Ex3Application(HospitalConfig hospitalConfig) {
        this.hospitalConfig = hospitalConfig;
    }

    public static void main(String[] args) {
        SpringApplication.run(JavaSs12Ex3Application.class, args);


        hospitalConfig.init();
    }

}
