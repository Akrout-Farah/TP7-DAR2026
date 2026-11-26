package jms;

import org.apache.activemq.broker.BrokerService;

public class EmbededActiveMQ {

    public static void main(String[] args) throws Exception {
        BrokerService broker = new BrokerService();
        broker.addConnector("tcp://0.0.0.0:61616");
        broker.setPersistent(false);

        broker.start();
        System.out.println("Broker ActiveMQ démarré sur le port 61616...");

        broker.waitUntilStopped();
    }
}
