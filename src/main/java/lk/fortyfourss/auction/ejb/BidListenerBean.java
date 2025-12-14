package lk.fortyfourss.auction.ejb;

import jakarta.ejb.ActivationConfigProperty;
import jakarta.ejb.MessageDriven;
import jakarta.inject.Inject;
import jakarta.jms.Message;
import jakarta.jms.MessageListener;
import jakarta.jms.TextMessage;
import lk.fortyfourss.auction.singleton.BidMessageCollectorBean;

@MessageDriven(
        mappedName = "jms/BidTopic",
        activationConfig = {
                @ActivationConfigProperty(propertyName = "destinationType", propertyValue = "jakarta.jms.Topic"),
                @ActivationConfigProperty(propertyName = "destinationLookup", propertyValue = "jms/BidTopic")
        }
)

public class BidListenerBean implements MessageListener {

    @Inject
    private BidMessageCollectorBean collector;

    @Override
    public void onMessage(Message message) {
        try {
            if (message instanceof TextMessage textMsg) {
                String msg = textMsg.getText();
                collector.addMessage(msg); // Store in Singleton for admin panel
                System.out.println("🔔 [JMS Listener] " + msg);
            } else {
                System.out.println("⚠️ [JMS Listener] Unknown message type received.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


