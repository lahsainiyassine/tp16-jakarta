package ma.ens.tp8monitoring.service;

import io.micrometer.core.instrument.Metrics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class DemoService {
    private static final Logger logger = LoggerFactory.getLogger(DemoService.class);

    public String processData() {
        logger.debug("Début de processData()");
        Metrics.counter("custom.requests.count").increment();
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        logger.info("Fin de processData() - métrique custom.requests.count incrémentée");
        return "Traitement terminé avec succès";
    }
}
