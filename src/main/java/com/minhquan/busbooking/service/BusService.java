package com.minhquan.busbooking.service;

import com.minhquan.busbooking.entity.Bus;
import com.minhquan.busbooking.exception.ConflictException;
import com.minhquan.busbooking.exception.ResourceNotFoundException;
import com.minhquan.busbooking.repository.BusRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BusService {

    private final BusRepository busRepository;

    public BusService(BusRepository busRepository) {
        this.busRepository = busRepository;
    }

    @Transactional(readOnly = true)
    public List<Bus> findAll() {
        return busRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Bus findById(Long id) {
        return busRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy xe có id = " + id));
    }

    @Transactional
    public Bus create(Bus bus) {
        bus.setId(null);
        bus.setLicensePlate(normalize(bus.getLicensePlate()));
        if (busRepository.existsByLicensePlate(bus.getLicensePlate())) {
            throw new ConflictException("Biển số " + bus.getLicensePlate() + " đã tồn tại");
        }
        return busRepository.save(bus);
    }

    @Transactional
    public Bus update(Long id, Bus data) {
        Bus bus = findById(id);
        String plate = normalize(data.getLicensePlate());
        if (busRepository.existsByLicensePlateAndIdNot(plate, id)) {
            throw new ConflictException("Biển số " + plate + " đã thuộc về xe khác");
        }
        bus.setLicensePlate(plate);
        bus.setBusType(data.getBusType());
        bus.setTotalSeats(data.getTotalSeats());
        return busRepository.save(bus);
    }

    @Transactional
    public void delete(Long id) {
        findById(id);
        busRepository.deleteById(id);
    }

    private String normalize(String plate) {
        return plate.trim().toUpperCase();
    }
}