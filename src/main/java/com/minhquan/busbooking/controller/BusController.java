package com.minhquan.busbooking.controller;

import com.minhquan.busbooking.entity.Bus;
import com.minhquan.busbooking.service.BusService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/buses")
public class BusController {

    private final BusService busService;

    public BusController(BusService busService) {
        this.busService = busService;
    }

    @GetMapping
    public List<Bus> getAll() {
        return busService.findAll();
    }

    @GetMapping("/{id}")
    public Bus getById(@PathVariable Long id) {
        return busService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Bus create(@Valid @RequestBody Bus bus) {
        return busService.create(bus);
    }

    @PutMapping("/{id}")
    public Bus update(@PathVariable Long id, @Valid @RequestBody Bus data) {
        return busService.update(id, data);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        busService.delete(id);
    }
}