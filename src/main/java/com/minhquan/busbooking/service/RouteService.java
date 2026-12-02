package com.minhquan.busbooking.service;

import com.minhquan.busbooking.entity.Route;
import com.minhquan.busbooking.exception.ResourceNotFoundException;
import com.minhquan.busbooking.repository.RouteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RouteService {

    private final RouteRepository routeRepository;

    public RouteService(RouteRepository routeRepository) {
        this.routeRepository = routeRepository;
    }

    @Transactional(readOnly = true)
    public List<Route> findAll() {
        return routeRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Route findById(Long id) {
        return routeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy tuyến có id = " + id));
    }

    @Transactional
    public Route create(Route route) {
        route.setId(null); // bỏ id client gửi lên, để CSDL tự tăng
        return routeRepository.save(route);
    }

    @Transactional
    public Route update(Long id, Route data) {
        Route route = findById(id);
        route.setOrigin(data.getOrigin());
        route.setDestination(data.getDestination());
        route.setDistanceKm(data.getDistanceKm());
        route.setDurationMinutes(data.getDurationMinutes());
        return routeRepository.save(route);
    }

    @Transactional
    public void delete(Long id) {
        findById(id); // không có thì ném 404
        routeRepository.deleteById(id);
    }
}