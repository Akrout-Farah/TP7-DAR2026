# TP7 – JMS avec ActiveMQ (LSI3 – Développement d'applications réparties)

## Description

Solution de messagerie JMS avec ActiveMQ en Java : broker embarqué,
producteur et consommateur sur un Topic.

## Structure

[`stru.png`](images/stru.png)

- `EmbededActiveMQ` : démarre le broker sur `tcp://0.0.0.0:61616`. C'est la
  classe `BrokerStarter` mentionnée à l'étape 5 de l'énoncé.
- `JMSProducer` : publie `Hello World! From: Farah Akrout` sur le Topic
  `TP7.TOPIC` (session transactionnelle, message non persistant).
- `JMSConsumer` : reçoit les messages de façon asynchrone avec un
  `MessageListener`.

## Exécution

1. Lancer `EmbededActiveMQ`.
2. Lancer `JMSConsumer`.
3. Lancer `JMSProducer`.

Le consommateur doit être lancé avant le producteur. Un Topic non durable ne
conserve pas les messages.

## Résultat

- [`broker.png`](images/broker.png) : console après le démarrage du broker ;
- [`consumer.png`](images/consumer.png) : console du consommateur en attente ;
- [`producer.png`](images/producer.png) : console après l'envoi du message ;
- [`console-consumer.png`](images/console-consumer.png) : console avec
  `Message reçu : Hello World! From: Farah Akrout`.
