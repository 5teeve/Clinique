**TODO : QR patients via RabbitMQ**

**Infra**
- [x] RabbitMQ Docker en marche
- [ ] (optionnel) `message-broker/docker-compose.yml`

**Spring principal (producer)**
- [x] Ajouter `spring-boot-starter-amqp` au `pom.xml`
- [x] Config RabbitMQ dans `application.properties`
- [x] Créer `QrRequest`, `RabbitConfig`, `QrProducer`
- [x] Appeler `qrProducer.demanderQr(...)` après sauvegarde du patient
- [x] `try/catch` si RabbitMQ down

**qr-worker (consumer)**
- [x] Projet initialisé (Spring Initializr)
- [x] Ajouter ZXing au `pom.xml`
- [x] Recréer un générateur QR simple dans `generator/` (sans appel API ni `main()`)
- [x] Créer `QrRequest` (copie), `RabbitConfig` (même queue), `QrListener`
- [x] `cdn.base.dir=/usr/local/cdn` dans `application.properties`
- [x] Générer vers `/usr/local/cdn/patient/[id]/qrcode/[id]-qrcode.jpeg`
- [x] Droits d'écriture sur `/usr/local/cdn`
- [x] `run.sh` (encore besoin ??)

**Fiabilité (optionnel)**
- [ ] Retry + DLQ `qr.generate.dlq`

**Test final**
- [ ] Créer un patient
- [ ] Queue `qr.generate` : Ready = 1 (worker éteint)
- [ ] Lancer worker → message consommé
- [ ] Fichier `.jpeg` présent dans le CDN

**Plus tard**
- [ ] Supprimer `qr-code-generator/`

Prochaine action : colle les classes de `qr-code-generator` + la classe de création patient. Je sors le zip.