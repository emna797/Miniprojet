package com.emna.plantes.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.emna.plantes.entites.Image;

public interface ImageRepository extends JpaRepository<Image , Long> {

}
