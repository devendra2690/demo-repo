package dev.demo.b;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.InetAddress;
import java.net.NetworkInterface;
import java.time.OffsetDateTime;
import java.util.*;
import java.util.stream.Collectors;

@RestController
public class WhoAmIController {

    private static final Logger log = LoggerFactory.getLogger(WhoAmIController.class);

    @GetMapping("/whoami")
    public Map<String, Object> whoAmI() {
        log.info("Received /whoami request");
        Map<String, Object> out = new LinkedHashMap<>();
        try {
            String envHostname = Optional.ofNullable(System.getenv("HOSTNAME")).orElse("");
            InetAddress local = InetAddress.getLocalHost();
            List<String> allIps = Collections.list(NetworkInterface.getNetworkInterfaces())
                    .stream()
                    .flatMap(ni -> Collections.list(ni.getInetAddresses()).stream())
                    .filter(addr -> !addr.isLoopbackAddress() && addr.getHostAddress().indexOf(':') < 0)
                    .map(InetAddress::getHostAddress)
                    .distinct()
                    .collect(Collectors.toList());
            out.put("time", OffsetDateTime.now().toString());
            out.put("javaHostname", local.getHostName());
            out.put("javaHostAddress", local.getHostAddress());
            out.put("envHostname", envHostname);
            out.put("allIPv4", allIps);
            log.info("whoami response: {}", out);
        } catch (Exception e) {
            log.error("Error building whoami response", e);
            out.put("error", e.toString());
        }
        return out;
    }
}
