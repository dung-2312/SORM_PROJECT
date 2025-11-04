package com.residence.management.api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.residence.management.api.entity.Room;

@Repository
public interface RoomRepository extends JpaRepository<Room, Integer> {

    // Spring Data JPA sẽ tự động tạo câu lệnh tìm kiếm các phòng theo trạng thái
    List<Room> findByStatus(String status);

    // Spring Data JPA sẽ tự động tạo câu lệnh tìm kiếm các phòng theo tòa nhà
    List<Room> findByBuilding(String building);

    // Tìm phòng theo loại phòng
    List<Room> findByRoomType(String roomType);

    // Tìm phòng có sẵn
    List<Room> findByStatusAndCapacityGreaterThanEqual(String status, Integer capacity);
}