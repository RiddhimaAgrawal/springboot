package com.microservice2.Listner.Service;
import com.microservice2.Listner.entity.Details;
import com.microservice2.Listner.Repository.DetailsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DetailsService {

    @Autowired
    private final DetailsRepository detailsRepository;
    public DetailsService(DetailsRepository detailsRepository) {
        this.detailsRepository = detailsRepository;
    }

    public void saveDetails(Details details) {
        if (details.getId() != null && detailsRepository.existsById(details.getId())) {
            Details existing = detailsRepository.findById(details.getId()).orElse(null);
            if (existing != null) {
                existing.setCustomerId(details.getCustomerId());
                existing.setUserId(details.getUserId());
                existing.setContactNumber(details.getContactNumber());
                existing.setEmail(details.getEmail());
                detailsRepository.save(existing);
            }
        } else {
            detailsRepository.save(details);
        }
    }

    public void deleteDetails(String customerId) {

        detailsRepository.deleteByCustomerId(customerId);
    }
}
