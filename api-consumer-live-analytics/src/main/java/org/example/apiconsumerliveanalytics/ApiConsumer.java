package org.example.apiconsumerliveanalytics;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.apiconsumerliveanalytics.Model.ApiDetail;
import org.example.apiconsumerliveanalytics.Model.ApiPing;
import org.example.apiconsumerliveanalytics.Repository.ApiPingRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;


@Service
public class ApiConsumer {
    @KafkaListener(topics = "springboot-api", groupId = "analysis-group")
    public void listen(String apiInString) {
        try{
            ObjectMapper mapper = new ObjectMapper();
            ApiPing apiPing = mapper.readValue(apiInString, ApiPing.class);

        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}
