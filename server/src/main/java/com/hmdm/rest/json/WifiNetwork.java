package com.hmdm.rest.json;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * ALL MDM: a Wi-Fi network registered in a configuration.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class WifiNetwork {

    /** The networks of a stored list which have a name; empty for a missing or invalid list. */
    public static List<WifiNetwork> parse(String json) throws IOException {
        List<WifiNetwork> networks = new ArrayList<>();
        if (json != null && !json.trim().isEmpty()) {
            for (WifiNetwork network : new ObjectMapper().readValue(json, WifiNetwork[].class)) {
                if (network.getSsid() != null && !network.getSsid().trim().isEmpty()) {
                    networks.add(network);
                }
            }
        }
        return networks;
    }

    private String ssid;
    private String password;
    private String securityType;
    private boolean deviceMac;

    public String getSsid() {
        return ssid;
    }

    public void setSsid(String ssid) {
        this.ssid = ssid;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getSecurityType() {
        return securityType;
    }

    public void setSecurityType(String securityType) {
        this.securityType = securityType;
    }

    public boolean isDeviceMac() {
        return deviceMac;
    }

    public void setDeviceMac(boolean deviceMac) {
        this.deviceMac = deviceMac;
    }
}
