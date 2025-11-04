package com.residence.management.api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.residence.management.api.entity.RoomImage;

@Repository
public interface RoomImageRepository extends JpaRepository<RoomImage, Integer> {

    List<RoomImage> findByRoomId(Integer roomId);

    List<RoomImage> findByRoomIdOrderByDisplayOrderAsc(Integer roomId);

    List<RoomImage> findByImageType(String imageType);

    @Query("SELECT ri FROM RoomImage ri WHERE ri.room.id = :roomId AND ri.imageType = :imageType ORDER BY ri.displayOrder ASC")
    List<RoomImage> findByRoomIdAndImageTypeOrderByDisplayOrder(@Param("roomId") Integer roomId, 
                                                               @Param("imageType") String imageType);

    @Query("SELECT ri FROM RoomImage ri WHERE ri.room.id = :roomId AND ri.displayOrder = 0")
    List<RoomImage> findMainImagesByRoomId(@Param("roomId") Integer roomId);
}

