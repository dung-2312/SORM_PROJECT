package com.residence.management.api.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.residence.management.api.entity.Room;
import com.residence.management.api.entity.RoomImage;
import com.residence.management.api.entity.RoomFeature;
import com.residence.management.api.repository.RoomRepository;
import com.residence.management.api.repository.RoomImageRepository;
import com.residence.management.api.repository.RoomFeatureRepository;
import com.residence.management.api.controller.RoomController.RoomRequest;
import com.residence.management.api.controller.RoomController.ImageRequest;
import com.residence.management.api.controller.RoomController.FeatureRequest;

@Service
@Transactional
public class RoomService {

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private RoomImageRepository roomImageRepository;

    @Autowired
    private RoomFeatureRepository roomFeatureRepository;

    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    public Room getRoomById(Integer id) {
        return roomRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Room not found"));
    }

    public List<Room> getRoomsByType(String roomType) {
        return roomRepository.findByRoomType(roomType);
    }

    public List<Room> getRoomsByStatus(String status) {
        return roomRepository.findByStatus(status);
    }

    public List<Room> getAvailableRooms() {
        return roomRepository.findByStatus("Available");
    }

    public List<Room> searchRooms(String roomType, String building, Integer minCapacity, 
                                 Integer maxCapacity, String minPrice, String maxPrice) {
        // This would need to be implemented with custom query
        // For now, return all rooms
        return roomRepository.findAll();
    }

    public List<RoomImage> getRoomImages(Integer roomId) {
        return roomImageRepository.findByRoomIdOrderByDisplayOrderAsc(roomId);
    }

    public List<RoomFeature> getRoomFeatures(Integer roomId) {
        return roomFeatureRepository.findByRoomId(roomId);
    }

    public Room createRoom(RoomRequest request) {
        Room room = new Room();
        room.setRoomNumber(request.getRoomNumber());
        room.setBuilding(request.getBuilding());
        room.setRoomType(request.getRoomType());
        room.setStatus(request.getStatus());
        room.setCapacity(request.getCapacity());
        
        if (request.getPricePerMonth() != null) {
            room.setPricePerMonth(new BigDecimal(request.getPricePerMonth()));
        }
        
        room.setDescription(request.getDescription());
        room.setAmenities(request.getAmenities());
        
        if (request.getPricePerDay() != null) {
            room.setPricePerDay(new BigDecimal(request.getPricePerDay()));
        }
        
        room.setCreatedAt(LocalDateTime.now());
        room.setUpdatedAt(LocalDateTime.now());

        return roomRepository.save(room);
    }

    public Room updateRoom(Integer id, RoomRequest request) {
        Room room = getRoomById(id);
        
        if (request.getRoomNumber() != null) {
            room.setRoomNumber(request.getRoomNumber());
        }
        if (request.getBuilding() != null) {
            room.setBuilding(request.getBuilding());
        }
        if (request.getRoomType() != null) {
            room.setRoomType(request.getRoomType());
        }
        if (request.getStatus() != null) {
            room.setStatus(request.getStatus());
        }
        if (request.getCapacity() != null) {
            room.setCapacity(request.getCapacity());
        }
        if (request.getPricePerMonth() != null) {
            room.setPricePerMonth(new BigDecimal(request.getPricePerMonth()));
        }
        if (request.getDescription() != null) {
            room.setDescription(request.getDescription());
        }
        if (request.getAmenities() != null) {
            room.setAmenities(request.getAmenities());
        }
        if (request.getPricePerDay() != null) {
            room.setPricePerDay(new BigDecimal(request.getPricePerDay()));
        }
        
        room.setUpdatedAt(LocalDateTime.now());

        return roomRepository.save(room);
    }

    public void deleteRoom(Integer id) {
        Room room = getRoomById(id);
        roomRepository.delete(room);
    }

    public RoomImage addRoomImage(Integer roomId, ImageRequest request) {
        Room room = getRoomById(roomId);
        
        RoomImage image = new RoomImage();
        image.setRoom(room);
        image.setImageUrl(request.getImageUrl());
        image.setImageType(request.getImageType() != null ? request.getImageType() : "MAIN");
        image.setDisplayOrder(request.getDisplayOrder() != null ? request.getDisplayOrder() : 0);
        image.setCreatedAt(LocalDateTime.now());

        return roomImageRepository.save(image);
    }

    public RoomFeature addRoomFeature(Integer roomId, FeatureRequest request) {
        Room room = getRoomById(roomId);
        
        RoomFeature feature = new RoomFeature();
        feature.setRoom(room);
        feature.setFeatureName(request.getFeatureName());
        feature.setFeatureValue(request.getFeatureValue());
        feature.setCreatedAt(LocalDateTime.now());

        return roomFeatureRepository.save(feature);
    }

    public List<String> getAllFeatureNames() {
        return roomFeatureRepository.findAllDistinctFeatureNames();
    }
}