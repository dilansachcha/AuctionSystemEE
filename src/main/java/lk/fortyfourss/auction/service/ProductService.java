package lk.fortyfourss.auction.service;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import lk.fortyfourss.auction.model.Product;

import java.sql.Timestamp;
import java.util.List;

@Stateless
public class ProductService {

    @PersistenceContext(unitName = "auctionPU")
    private EntityManager em;

    public List<Product> getAllProducts() {
        return em.createQuery("SELECT p FROM Product p", Product.class).getResultList();
    }

    public List<Product> getAvailableProducts() {
        TypedQuery<Product> query = em.createQuery(
                "SELECT p FROM Product p WHERE p.status = 'Available' AND p.bidEndTime > CURRENT_TIMESTAMP",
                Product.class
        );
        return query.getResultList();
    }

    public List<Product> getEndedProducts() {
        TypedQuery<Product> query = em.createQuery(
                "SELECT p FROM Product p WHERE p.bidEndTime <= CURRENT_TIMESTAMP",
                Product.class
        );
        return query.getResultList();
    }

    public Product getProductById(Long id) {
        return em.find(Product.class, id);
    }

    public void markAsExpired(Long productId) {
        Product product = em.find(Product.class, productId);
        if (product != null && "Available".equalsIgnoreCase(product.getStatus())) {
            product.setStatus("Expired");
            product.setBidEndTime(new Timestamp(System.currentTimeMillis())); //now
        }
    }
}
