package ma.enset.tp2ormjpahibernate;

import ma.enset.tp2ormjpahibernate.entities.Product;
import ma.enset.tp2ormjpahibernate.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class Tp2OrmJpaHibernateApplication {

    public static void main(String[] args) {
        SpringApplication.run(Tp2OrmJpaHibernateApplication.class, args);
    }
    @Bean
    CommandLineRunner start(ProductRepository productRepository){
      return args -> {
        Product p1 =new Product();
        p1.setName("Computer");
        p1.setPrice(4500);
        p1.setQuantity(2);
        Product p2=new Product(null, "Printer",1200,13);
        Product p3=Product.builder()
                .name("iphone").price(5000).quantity(5)
                .build();
        productRepository.save(p1);
        productRepository.save(p2);
        productRepository.save(p3);

        List<Product> products =productRepository.findAll();
        products.forEach(p->{
            System.out.println(p.toString());
        });

      };
    }
}
