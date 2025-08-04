package com.example.Spring_boot_Elearning.services;



import com.example.Spring_boot_Elearning.entities.Video;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface VideoService  {

    //save  video

    Video save(Video video, MultipartFile file);

    //get vide by id

    Video get(String videoId);

    // get video by title

    Video getByTitle(String title);

    List<Video> getAll();
}