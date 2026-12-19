# TP 16 : Supervision et Journalisation (`tp16-jakarta`)

## Endpoints & Outils
- App (`8080`) : `/process`, `/actuator/health`, `/actuator/info`, `/actuator/metrics`, `/actuator/prometheus`
- Prometheus (`9090`) : `prometheus.yml` + `alert-rules.yml` (`ApplicationDown`)
- Grafana (`3000`) : `admin` / `admin`, Data Source Prometheus `http://localhost:9090`, Dashboard ID `4701`

## Lancement
```bash
./mvnw clean package
docker compose up -d --build
```


## Captures d'écran d'exécution

### 1. Exécution `/process` et traces `logs/application.log`
![Exécution `/process` et traces `logs/application.log`](screenshots/01-endpoint-process-et-logs.png)

### 2. Actuator `/actuator/health` & `/actuator/prometheus`
![Actuator `/actuator/health` & `/actuator/prometheus`](screenshots/02-actuator-health-prometheus.png)

### 3. Règles `prometheus.yml` & `alert-rules.yml`
![Règles `prometheus.yml` & `alert-rules.yml`](screenshots/03-prometheus-alert-rules.png)

### 4. Tests et packaging (`mvnw package`)
![Tests et packaging (`mvnw package`)](screenshots/04-tests-et-package.png)
