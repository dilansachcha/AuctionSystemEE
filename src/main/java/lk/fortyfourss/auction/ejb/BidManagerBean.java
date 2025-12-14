package lk.fortyfourss.auction.ejb;

import jakarta.annotation.Resource;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.jms.JMSContext;
import jakarta.jms.Topic;
import jakarta.persistence.*;
import lk.fortyfourss.auction.model.Bid;
import lk.fortyfourss.auction.model.Product;
import lk.fortyfourss.auction.model.User;

import java.sql.Timestamp;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Stateless
public class BidManagerBean {

    @PersistenceContext(unitName = "auctionPU")
    private EntityManager em;

    @Resource(lookup = "jms/BidTopic")
    private Topic bidTopic;

    @Inject
    private JMSContext jmsContext;

    public void placeBid(Long productId, Long userId, double amount) {
        Bid bid = new Bid();
        bid.setProductId(productId);
        bid.setUserId(userId);
        bid.setAmount(amount);
        bid.setTimestamp(new Timestamp(System.currentTimeMillis()));
        em.persist(bid);

        // Fetch extra info
        String productName = em.find(Product.class, productId).getName();
        String userEmail = em.find(User.class, userId).getEmail();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a");
        String time = bid.getTimestamp().toLocalDateTime().format(formatter);

        String message = "📢 New Bid → " +
                "Product: " + productName +
                " | User: " + userEmail +
                " | Amount: Rs " + amount +
                " | Time: " + time;

        jmsContext.createProducer().send(bidTopic, message);
    }


    public double getHighestBid(Long productId) {
        TypedQuery<Double> query = em.createQuery(
                "SELECT MAX(b.amount) FROM Bid b WHERE b.productId = :productId", Double.class
        );
        query.setParameter("productId", productId);
        Double result = query.getSingleResult();
        return result != null ? result : 0.0;
    }

    public Map<Long, Double> getHighestBidsForAllProducts() {
        TypedQuery<Object[]> query = em.createQuery(
                "SELECT b.productId, MAX(b.amount) FROM Bid b GROUP BY b.productId", Object[].class
        );

        List<Object[]> results = query.getResultList();
        Map<Long, Double> map = new HashMap<>();

        for (Object[] row : results) {
            Long productId = (Long) row[0];
            Double maxBid = (Double) row[1];
            map.put(productId, maxBid);
        }

        return map;
    }

    public List<Object[]> getBidHistoryWithDetails() {
        return em.createQuery(
                "SELECT b.amount, b.timestamp, u.email, p.name " +
                        "FROM Bid b JOIN User u ON b.userId = u.id " +
                        "JOIN Product p ON b.productId = p.id " +
                        "ORDER BY b.timestamp DESC", Object[].class
        ).getResultList();
    }

    public Product getProductById(Long id) {
        return em.find(Product.class, id);
    }

}
