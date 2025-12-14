package wiki.firebbs;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import wiki.firebbs.util.GlobalApi;

import static wiki.firebbs.util.GlobalApi.println;
@SpringBootApplication
public class FireBBSApplication {

    public static void main(String[] args) {
        SpringApplication.run(FireBBSApplication.class, args);
        println(GlobalApi.FormatString("Starting..."));
        println("Init.....");
        Initing.INIT();
    }

}
