package org.example.apiconsumerliveanalytics.Model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;

public class ApiDetail {
    @JsonProperty("url")
    String url;
    @JsonProperty("method")
    String method;
    @JsonProperty("ipAddress")
    String ipAddress;
    @JsonProperty("host")
    String host;
    @JsonProperty("queryParams")
    Map<String, String> queryParams;
    @JsonProperty("executionTime")
    Long executionTime;
    @JsonProperty("userAgent")
    String userAgent;
    @JsonProperty("clientId")
    String clientId;

    public ApiDetail() {}
    private ApiDetail(String url, String method, String ipAddress, String host, Map<String, String> queryParams, Long executionTime, String userAgent, String clientId) {
        this.url = url;
        this.method = method;
        this.ipAddress = ipAddress;
        this.host = host;
        this.queryParams = queryParams;
        this.executionTime = executionTime;
        this.userAgent = userAgent;
        this.clientId = clientId;
    }
    public void printAll(){
        System.out.println("url: " + url);
        System.out.println("method: " + method);
        System.out.println("ipAddress: " + ipAddress);
        System.out.println("host: " + host);
        for (Map.Entry<String, String> entry : queryParams.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
        System.out.println("executionTime: " + executionTime);
        System.out.println("userAgent: " + userAgent);
        System.out.println("clientId: " + clientId);
    }
    public static class ApiDetailBuilder {
        String url;
        String method;
        String ipAddress;
        String host;
        Map<String, String> queryParams;
        Long executionTime;
        String userAgent;
        String clientId;


        public ApiDetailBuilder setUrl(String url) {
            this.url = url;
            return this;
        }
        public ApiDetailBuilder setMethod(String method) {
            this.method = method;
            return this;
        }
        public ApiDetailBuilder setIpAddress(String ipAddress) {
            this.ipAddress = ipAddress;
            return this;
        }
        public ApiDetailBuilder setHost(String host) {
            this.host = host;
            return this;
        }
        public ApiDetailBuilder setQueryParams(Map<String, String> queryParams) {
            this.queryParams = queryParams;
            return this;
        }
        public ApiDetailBuilder setExecutionTime(Long executionTime) {
            this.executionTime = executionTime;
            return this;
        }
        public ApiDetailBuilder setUserAgent(String userAgent) {
            this.userAgent = userAgent;
            return this;
        }

        public ApiDetailBuilder setClientId(String clientId) {
            this.clientId = clientId;
            return this;
        }
        public ApiDetail build() {
            return new ApiDetail(url, method, ipAddress, host, queryParams, executionTime, userAgent, clientId);
        }
    }
}
