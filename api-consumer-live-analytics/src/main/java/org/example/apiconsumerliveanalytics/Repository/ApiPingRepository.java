package org.example.apiconsumerliveanalytics.Repository;


import org.example.apiconsumerliveanalytics.Model.ApiPing;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface ApiPingRepository extends JpaRepository<ApiPing, Long> {
    List<ApiPing> getApiPingByClientId(String clientId);
}

