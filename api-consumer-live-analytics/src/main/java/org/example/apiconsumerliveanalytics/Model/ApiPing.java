package org.example.apiconsumerliveanalytics.Model;

import jakarta.persistence.*;
import java.time.OffsetDateTime;
import java.math.BigDecimal;
import java.util.Map;

@Entity
@Table(name = "\"ApiPings\"")
public class ApiPing {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "created_at", nullable = false, columnDefinition = "TIMESTAMPTZ")
    private OffsetDateTime createdAt;

    @Column(nullable = false, columnDefinition = "TEXT DEFAULT ''")
    private String url;

    @Column(nullable = false)
    private String method;

    @Column(name = "ip_address")
    private String ipAddress;

    private String host;

    @Column(name = "query_params", columnDefinition = "jsonb")
    private String queryParams;

    @Column(name = "client_id")
    private String clientId;

    @Column(name = "execution_time")
    private BigDecimal executionTime;

    @Column(name = "user_agent", columnDefinition = "TEXT")
    private String userAgent;

    private String country;

    private BigDecimal latitude;

    private BigDecimal longitude;

    @Column(name = "device_type", columnDefinition = "TEXT")
    private String deviceType;

    private String os;

    private String browser;

    // --- Getters & Setters ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public String getMethod() { return method; }
    public void setMethod(String method) { this.method = method; }

    public String getIpAddress() { return ipAddress; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }

    public String getHost() { return host; }
    public void setHost(String host) { this.host = host; }

    public String getQueryParams() { return queryParams; }
    public void setQueryParams(String queryParams) { this.queryParams = queryParams; }

    public String getClientId() { return clientId; }
    public void setClientId(String clientId) { this.clientId = clientId; }

    public BigDecimal getExecutionTime() { return executionTime; }
    public void setExecutionTime(BigDecimal executionTime) { this.executionTime = executionTime; }

    public String getUserAgent() { return userAgent; }
    public void setUserAgent(String userAgent) { this.userAgent = userAgent; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public BigDecimal getLatitude() { return latitude; }
    public void setLatitude(BigDecimal latitude) { this.latitude = latitude; }

    public BigDecimal getLongitude() { return longitude; }
    public void setLongitude(BigDecimal longitude) { this.longitude = longitude; }

    public String getDeviceType() { return deviceType; }
    public void setDeviceType(String deviceType) { this.deviceType = deviceType; }

    public String getOs() { return os; }
    public void setOs(String os) { this.os = os; }

    public String getBrowser() { return browser; }
    public void setBrowser(String browser) { this.browser = browser; }

    // Generic Methods

    public void printAll(){
        System.out.println("url: " + url);
        System.out.println("method: " + method);
        System.out.println("ipAddress: " + ipAddress);
        System.out.println("host: " + host);
        System.out.println("queryParams: " + queryParams);
        System.out.println("executionTime: " + executionTime);
        System.out.println("userAgent: " + userAgent);
        System.out.println("clientId: " + clientId);
    }
}
