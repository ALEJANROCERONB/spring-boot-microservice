package com.alejanroceron.logistics;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class ShipmentService {

    private final ShipmentRepository repository;

    public Page<Shipment> findAll(String status, Pageable pageable) {
        if (status != null) {
            ShipmentStatus s = ShipmentStatus.valueOf(status.toUpperCase());
            return repository.findByStatus(s, pageable);
        }
        return repository.findAll(pageable);
    }

    public Shipment findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Shipment not found"));
    }

    public Shipment create(ShipmentRequest request) {
        Shipment shipment = Shipment.builder()
                .origin(request.origin())
                .destination(request.destination())
                .driver(request.driver())
                .cargo(request.cargo())
                .weight(request.weight())
                .build();
        return repository.save(shipment);
    }

    public Shipment updateStatus(Long id, ShipmentStatus status) {
        Shipment shipment = findById(id);
        shipment.setStatus(status);
        return repository.save(shipment);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Shipment not found");
        }
        repository.deleteById(id);
    }
}
