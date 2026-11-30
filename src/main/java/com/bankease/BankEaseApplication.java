package com.bankease;
import com.bankease.entity.User; import com.bankease.repository.UserRepository; import org.springframework.boot.*; import org.springframework.boot.autoconfigure.SpringBootApplication; import org.springframework.context.annotation.Bean; import org.springframework.security.crypto.password.PasswordEncoder;
@SpringBootApplication public class BankEaseApplication{
 public static void main(String[] args){SpringApplication.run(BankEaseApplication.class,args);}
 @Bean CommandLineRunner createDefaultAdmin(UserRepository users,PasswordEncoder encoder){return args->{if(users.findByEmail("admin@bankease.com").isEmpty()){User a=new User();a.setFullName("System Administrator");a.setEmail("admin@bankease.com");a.setPassword(encoder.encode("Admin@123"));a.setRole("ROLE_ADMIN");a.setEnabled(true);users.save(a);}};}
}
