package hu.norbi.cataloge_service.service;

import hu.norbi.cataloge_service.model.Category;
import hu.norbi.cataloge_service.model.Product;
import hu.norbi.cataloge_service.repository.CategoryRepository;
import hu.norbi.cataloge_service.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class InitDbService {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;
    private final JdbcTemplate jdbcTemplate;


    public void deleteAudTables(){

        jdbcTemplate.update("DELETE FROM product_aud");
        jdbcTemplate.update("DELETE FROM category_aud");
        jdbcTemplate.update("DELETE FROM revinfo");

    }

    public void deleteDb(){

        productRepository.deleteAll();
        categoryRepository.deleteAll();

    }


    public void initDb(){

        Category c1 = new Category();
        c1.setName("Phone");
        categoryRepository.saveAndFlush(c1);

        Category c2 = new Category();
        c2.setName("TV");
        categoryRepository.saveAndFlush(c2);

        Category c3 = new Category();
        c3.setName("Washing Machine");
        categoryRepository.saveAndFlush(c3);

        //------------------------------

        Product p1 = new Product();
        p1.setName("iPhone 15");
        p1.setPrice(399999);
        p1.setCategory(c1);
        productRepository.save(p1);

        Product p2 = new Product();
        p2.setName("Lg 55 c5");
        p2.setPrice(399999);
        p2.setCategory(c2);
        productRepository.save(p2);

        Product p3 = new Product();
        p3.setName("Whirlpool ffd9");
        p3.setPrice(169999);
        p3.setCategory(c3);
        productRepository.save(p3);

        Product p4 = new Product();
        p4.setName("Samsung 65 q7");
        p4.setPrice(199999);
        p4.setCategory(c2);
        productRepository.save(p4);

        Product p5 = new Product();
        p5.setName("iPhone 14");
        p5.setPrice(199999);
        p5.setCategory(c1);
        productRepository.save(p5);

        Product p6 = new Product();
        p6.setName("Whirlpool ffd8");
        p6.setPrice(149999);
        p6.setCategory(c3);
        productRepository.save(p6);

        Product p7 = new Product();
        p7.setName("Samsung s95");
        p7.setPrice(599999);
        p7.setCategory(c2);
        productRepository.save(p7);

        Product p8 = new Product();
        p8.setName("iPhone 16");
        p8.setPrice(499999);
        p8.setCategory(c1);
        productRepository.save(p8);

        Product p9 = new Product();
        p9.setName("iPhone 17");
        p9.setPrice(299999);
        p9.setCategory(c1);
        productRepository.save(p9);

        Product p10 = new Product();
        p10.setName("Samdung ww8");
        p10.setPrice(139999);
        p10.setCategory(c3);
        productRepository.save(p10);

        Product p11 = new Product();
        p11.setName("Samdung ww9");
        p11.setPrice(169999);
        p11.setCategory(c3);
        productRepository.save(p11);





    }


}
