package com.klef.fsad.exam.service;

import com.klef.fsad.exam.entity.Hotel;
import com.klef.fsad.exam.repository.HotelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HotelServiceImpl implements HotelService {

    @Autowired
    private HotelRepository hotelRepository;

    @Override
    public Hotel addHotel(Hotel hotel) {
        return hotelRepository.save(hotel);
    }

    @Override
    public Hotel updateHotel(Hotel hotel) {
        if (hotelRepository.existsById(hotel.getHotelId())) {
            return hotelRepository.save(hotel);
        }
        return null;
    }
}
