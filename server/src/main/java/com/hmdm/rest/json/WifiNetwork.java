package com.hmdm.rest.json;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * ALL MDM: a Wi-Fi network registered in a configuration.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class WifiNetwork {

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
