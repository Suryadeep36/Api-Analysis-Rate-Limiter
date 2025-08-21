package org.example.apianalysis.Filter;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.apianalysis.Model.ApiDetail;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.annotation.Order;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Component
@Order(1)
public class ApiFilter implements Filter {
    @Autowired
    KafkaTemplate<String, String> kafkaTemplate;
    @Value("${myapp.api.key}")
    String clientId;

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("ApiFilter init");
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain)
            throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) servletRequest;
        System.out.println("New Request Came!!!");
        String url = request.getRequestURI();
        String method = request.getMethod();
//        System.out.println("Headers:");
//        request.getHeaderNames().asIterator().forEachRemaining(
//                name -> System.out.println("  " + name + ": " + request.getHeader(name))
//        );
        String ipAddress;
        String forwardedFor = request.getHeader("X-Forwarded-For");
        if (forwardedFor != null) {
            ipAddress = forwardedFor;
        } else {
            ipAddress = request.getRemoteAddr();
        }
        String host = request.getRemoteHost();
        String queryString = request.getQueryString();
        Map<String, String> parameterMap = new HashMap<String, String>();
        if(queryString != null){
            String[] query = queryString.split("&");
            for (String s : query) {
                String[] keyValue = s.split("=");
                String key = keyValue[0];
                String value = keyValue[1];
                parameterMap.put(key, value);
            }
        }
        String userAgent = request.getHeader("User-Agent");


        // continue the filter chain
        Long start = System.currentTimeMillis();
        filterChain.doFilter(servletRequest, servletResponse);
        Long end = System.currentTimeMillis();

        Long executionTime = end - start;
        ApiDetail apiDetail = new ApiDetail.ApiDetailBuilder()
                .setUrl(url)
                .setHost(host)
                .setMethod(method)
                .setExecutionTime(executionTime)
                .setIpAddress(ipAddress)
                .setQueryParams(parameterMap)
                .setUserAgent(userAgent)
                .setClientId(clientId)
                .build();


        //print all the details
        apiDetail.printAll();

        //serialize the api object to JSON
        ObjectMapper objectMapper = new ObjectMapper();
        String json = objectMapper.writeValueAsString(apiDetail);
        System.out.println(json);

        //send to kafka producer
        kafkaTemplate.send("springboot-api", json);
    }

    @Override
    public void destroy() {
        System.out.println("ApiFilter destroy");
    }
}
