# TP7 – JMS avec ActiveMQ (LSI3 – Développement d'applications réparties)

## Description

Solution de messagerie JMS avec ActiveMQ en Java : broker embarqué,
producteur et consommateur sur un Topic.

### Structure du projet

![Structure du projet](images/stru.png)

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

### Démarrage du broker

![Console du broker](images/broker.png)

### Consommateur en attente

![Console du consommateur en attente](images/consumer.png)

### Envoi du message par le producteur

![Console du producteur](images/producer.png)

### Message reçu par le consommateur

![Message reçu](images/console-consumer.png)
