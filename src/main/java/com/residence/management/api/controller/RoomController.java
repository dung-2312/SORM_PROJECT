package com.residence.management.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.residence.management.api.entity.Room;
import com.residence.management.api.entity.RoomImage;
import com.residence.management.api.entity.RoomFeature;
import com.residence.management.api.service.RoomService;

@RestController
@RequestMapping("/api/rooms")
@CrossOrigin(origins = "*")
public class RoomController {

    @Autowired
    private RoomService roomService;

    // Lấy tất cả phòng
    @GetMapping
    public ResponseEntity<List<Room>> getAllRooms() {
        List<Room> rooms = roomService.getAllRooms();
        return ResponseEntity.ok(rooms);
    }

    // Lấy phòng theo ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getRoomById(@PathVariable Integer id) {
        try {
            Room room = roomService.getRoomById(id);
            return ResponseEntity.ok(room);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Lấy phòng theo loại
    @GetMapping("/type/{roomType}")
    public ResponseEntity<List<Room>> getRoomsByType(@PathVariable String roomType) {
        List<Room> rooms = roomService.getRoomsByType(roomType);
        return ResponseEntity.ok(rooms);
    }

    // Lấy phòng theo trạng thái
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Room>> getRoomsByStatus(@PathVariable String status) {
        List<Room> rooms = roomService.getRoomsByStatus(status);
        return ResponseEntity.ok(rooms);
    }

    // Lấy phòng có sẵn
    @GetMapping("/available")
    public ResponseEntity<List<Room>> getAvailableRooms() {
        List<Room> rooms = roomService.getAvailableRooms();
        return ResponseEntity.ok(rooms);
    }

    // Tìm kiếm phòng
    @GetMapping("/search")
    public ResponseEntity<List<Room>> searchRooms(
            @RequestParam(required = false) String roomType,
            @RequestParam(required = false) String building,
            @RequestParam(required = false) Integer minCapacity,
            @RequestParam(required = false) Integer maxCapacity,
            @RequestParam(required = false) String minPrice,
            @RequestParam(required = false) String maxPrice) {
        
        List<Room> rooms = roomService.searchRooms(roomType, building, minCapacity, maxCapacity, minPrice, maxPrice);
        return ResponseEntity.ok(rooms);
    }

    // Lấy hình ảnh phòng
    @GetMapping("/{id}/images")
    public ResponseEntity<List<RoomImage>> getRoomImages(@PathVariable Integer id) {
        List<RoomImage> images = roomService.getRoomImages(id);
        return ResponseEntity.ok(images);
    }

    // Lấy tiện ích phòng
    @GetMapping("/{id}/features")
    public ResponseEntity<List<RoomFeature>> getRoomFeatures(@PathVariable Integer id) {
        List<RoomFeature> features = roomService.getRoomFeatures(id);
        return ResponseEntity.ok(features);
    }

    // Tạo phòng mới
    @PostMapping
    public ResponseEntity<?> createRoom(@RequestBody RoomRequest request) {
        try {
            Room room = roomService.createRoom(request);
            return ResponseEntity.ok(room);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        }
    }

    // Cập nhật phòng
    @PutMapping("/{id}")
    public ResponseEntity<?> updateRoom(@PathVariable Integer id, @RequestBody RoomRequest request) {
        try {
            Room room = roomService.updateRoom(id, request);
            return ResponseEntity.ok(room);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        }
    }

    // Xóa phòng
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteRoom(@PathVariable Integer id) {
        try {
            roomService.deleteRoom(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        }
    }

    // Thêm hình ảnh phòng
    @PostMapping("/{id}/images")
    public ResponseEntity<?> addRoomImage(@PathVariable Integer id, @RequestBody ImageRequest request) {
        try {
            RoomImage image = roomService.addRoomImage(id, request);
            return ResponseEntity.ok(image);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        }
    }

    // Thêm tiện ích phòng
    @PostMapping("/{id}/features")
    public ResponseEntity<?> addRoomFeature(@PathVariable Integer id, @RequestBody FeatureRequest request) {
        try {
            RoomFeature feature = roomService.addRoomFeature(id, request);
            return ResponseEntity.ok(feature);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        }
    }

    // DTO Classes
    public static class RoomRequest {
        private String roomNumber;
        private String building;
        private String roomType;
        private String status;
        private Integer capacity;
        private String pricePerMonth;
        private String description;
        private String amenities;
        private String pricePerDay;

        // Getters and Setters
        public String getRoomNumber() { return roomNumber; }
        public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }
        
        public String getBuilding() { return building; }
        public void setBuilding(String building) { this.building = building; }
        
        public String getRoomType() { return roomType; }
        public void setRoomType(String roomType) { this.roomType = roomType; }
        
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
        
        public Integer getCapacity() { return capacity; }
        public void setCapacity(Integer capacity) { this.capacity = capacity; }
        
        public String getPricePerMonth() { return pricePerMonth; }
        public void setPricePerMonth(String pricePerMonth) { this.pricePerMonth = pricePerMonth; }
        
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        
        public String getAmenities() { return amenities; }
        public void setAmenities(String amenities) { this.amenities = amenities; }
        
        public String getPricePerDay() { return pricePerDay; }
        public void setPricePerDay(String pricePerDay) { this.pricePerDay = pricePerDay; }
    }

    public static class ImageRequest {
        private String imageUrl;
        private String imageType;
        private Integer displayOrder;

        // Getters and Setters
        public String getImageUrl() { return imageUrl; }
        public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
        
        public String getImageType() { return imageType; }
        public void setImageType(String imageType) { this.imageType = imageType; }
        
        public Integer getDisplayOrder() { return displayOrder; }
        public void setDisplayOrder(Integer displayOrder) { this.displayOrder = displayOrder; }
    }

    public static class FeatureRequest {
        private String featureName;
        private String featureValue;

        // Getters and Setters
        public String getFeatureName() { return featureName; }
        public void setFeatureName(String featureName) { this.featureName = featureName; }
        
        public String getFeatureValue() { return featureValue; }
        public void setFeatureValue(String featureValue) { this.featureValue = featureValue; }
    }

    public static class ErrorResponse {
        private String message;

        public ErrorResponse(String message) {
            this.message = message;
        }

        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
    }
}