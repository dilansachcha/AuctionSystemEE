package lk.fortyfourss.auction.ejb;

import jakarta.ejb.Schedule;
import jakarta.ejb.Singleton;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import lk.fortyfourss.auction.model.Product;

@Singleton
public class AuctionExpiryScheduler {

    @PersistenceContext(unitName = "auctionPU")
    private EntityManager em;

    @Schedule(hour = "*", minute = "*/1", persistent = false)
    public void markExpiredAuctions() {
        List<Product> expired = em.createQuery(
                "SELECT p FROM Product p WHERE p.status = 'Available' AND p.bidEndTime < CURRENT_TIMESTAMP",
                Product.class
        ).getResultList();

        for (Product p : expired) {
            p.setStatus("Expired");
        }

        if (!expired.isEmpty()) {
            System.out.println("Expired products marked at " + new java.util.Date() + " — Count: " + expired.size());
        }
    }
}
