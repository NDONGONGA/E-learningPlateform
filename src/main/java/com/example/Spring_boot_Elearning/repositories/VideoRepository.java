package com.example.Spring_boot_Elearning.repositories;

import com.example.Spring_boot_Elearning.entities.Video;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VideoRepository extends JpaRepository<Video,String> {
    Optional<Video> findById(String title);
    //query

    //native

    //criteria

}
