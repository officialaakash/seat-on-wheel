package com.seatOnWheels.seat_on_wheels.config;

import com.seatOnWheels.seat_on_wheels.dto.cardtos.CarResponseDTO;
import com.seatOnWheels.seat_on_wheels.dto.cardtos.SeatConfigResponseDTO;
import com.seatOnWheels.seat_on_wheels.dto.tripdtos.TripResponseDTO;
import com.seatOnWheels.seat_on_wheels.entity.Car;
import com.seatOnWheels.seat_on_wheels.entity.SeatConfig;
import com.seatOnWheels.seat_on_wheels.entity.Trip;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperConfig {
    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);

        modelMapper.typeMap(SeatConfig.class, SeatConfigResponseDTO.class).addMappings(
                mapper -> {
                    mapper.map(src -> src.getCar().getId(), SeatConfigResponseDTO::setCarId);
                });

        modelMapper.typeMap(Car.class, CarResponseDTO.class).addMappings(
                mapper -> {
                    mapper.map(src -> src.getOwner().getName(), CarResponseDTO::setOwnerName);
                });

        modelMapper.typeMap(Trip.class, TripResponseDTO.class).addMappings(
                mapper->{
                    mapper.map(src -> src.getCar().getOwner().getName(), TripResponseDTO::setOwnerName);
                    mapper.map(trip -> trip.getCar().getId(),TripResponseDTO::setCarId);
                    mapper.map(trip -> trip.getCar().getBrand(),TripResponseDTO::setCarBrand);
                    mapper.map(trip -> trip.getCar().getModel(),TripResponseDTO::setCarModel);
                    mapper.map(trip -> trip.getCar().getVehicleNumber(),TripResponseDTO::setVehicleNumber);
                });

        return modelMapper;
    }

}