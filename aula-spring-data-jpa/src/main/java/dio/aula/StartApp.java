package dio.aula;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import dio.aula.model.User;
import dio.aula.repository.UserRepository;

@Component
public class StartApp implements CommandLineRunner {

  @Autowired
  private UserRepository repository;

  @Override
  public void run(String... args) throws Exception {
    // TODO Auto-generated method stub
    // throw new UnsupportedOperationException("Unimplemented method 'run'");

    User user = new User();
    user.setName("ISAQUE NOBRE");
    user.setUsername("isaque");
    user.setPassword("raiz123");
    repository.save(user);

    for (User u : repository.findAll()) {
      System.out.println(u);
    }

  }

}
