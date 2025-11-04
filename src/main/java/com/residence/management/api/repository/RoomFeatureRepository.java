package com.residence.management.api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.residence.management.api.entity.RoomFeature;

@Repository
public interface RoomFeatureRepository extends JpaRepository<RoomFeature, Integer> {

    List<RoomFeature> findByRoomId(Integer roomId);

    List<RoomFeature> findByFeatureName(String featureName);

    @Query("SELECT rf FROM RoomFeature rf WHERE rf.room.id = :roomId AND rf.featureName = :featureName")
    List<RoomFeature> findByRoomIdAndFeatureName(@Param("roomId") Integer roomId, 
                                                 @Param("featureName") String featureName);

    @Query("SELECT DISTINCT rf.featureName FROM RoomFeature rf")
    List<String> findAllDistinctFeatureNames();
}

