package com.example.Spring_boot_Elearning.services.impl;

import com.example.Spring_boot_Elearning.entities.Video;
import com.example.Spring_boot_Elearning.repositories.VideoRepository;
import com.example.Spring_boot_Elearning.services.VideoService;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.beans.factory.annotation.Value;


import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

@Service
public class VideoServiceImpl implements VideoService {

    @Value("${file.video}")
    String DIR;

    private VideoRepository videoRepository;

    public VideoServiceImpl(VideoRepository videoRepository) {
        this.videoRepository = videoRepository;
    }

    @PostConstruct
    public void init(){
        File file = new File(DIR);

        if(!file.exists()){
            file.mkdir();
            System.out.println("Folder created");

        }else{

            System.out.println("Folder already created");
        }
    }
    @Override
    public Video save(Video video, MultipartFile file) {

        //original file name
        try {

            String filename = file.getOriginalFilename();
            String contextType = file.getContentType();
            InputStream inputStream = file.getInputStream();






            //file path
            String cleanFileName = StringUtils.cleanPath(filename);

          // folder path : create
            String cleanFolder=StringUtils.cleanPath(DIR);

            Path path = Paths.get(cleanFolder ,cleanFileName);

            System.out.println(contextType);
            System.out.println(path);



            //folder path with filename

            //copy to the folder

            Files.copy(inputStream,path, StandardCopyOption.REPLACE_EXISTING);

            //video meta data

            video.setContentType(contextType);
            video.setFilePath(path.toString());

            //metadata save

            return videoRepository.save(video);





        } catch (IOException e) {
            e.printStackTrace();
            return null;

        }

    }

    @Override
    public Video get(String videoId) {
        return null;
    }

    @Override
    public Video getByTitle(String title) {
        return null;
    }

    @Override
    public List<Video> getAll() {
        return List.of();
    }
}

