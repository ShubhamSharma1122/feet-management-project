package com.fleezy.service;

import com.fleezy.dto.TripDto;
import jakarta.validation.Valid;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.RequestBody;

public interface TripService {

    Page<TripDto> showTrips(Pageable pageable);
    void deleteTrip(Integer id);
    void addTrip(@Valid @RequestBody @NotNull TripDto tripDto);
    void editTrip(TripDto tripDto);
}
