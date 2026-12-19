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

## Capture d'écran d'exécution

Commande exécutée : `.\mvnw.cmd package`

![Capture d'exécution - tp16-jakarta](screenshots/execution.png)
