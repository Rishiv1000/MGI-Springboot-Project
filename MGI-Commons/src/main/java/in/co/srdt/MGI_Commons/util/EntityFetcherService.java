package in.co.srdt.MGI_Commons.util;

import in.co.srdt.MGI_Commons.exception.ResourceNotFoundException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

@Component
public class EntityFetcherService {

    public <T> T getEntityById(Long id, JpaRepository<T, Long> repository, String entityName) {
        return repository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(entityName + " not found for given id : " + id));
    }

    public <T> T getEntityByStringId(String id, JpaRepository<T, String> repository, String entityName) {
        return repository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(entityName + " not found for given id : " + id));
    }
}