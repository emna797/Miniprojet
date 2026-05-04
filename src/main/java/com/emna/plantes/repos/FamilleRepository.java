package com.emna.plantes.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.emna.plantes.entites.Famille;
import com.emna.plantes.entites.plante;

@RepositoryRestResource(path = "fam") 
@CrossOrigin("http://localhost:4200/") //pour autoriser angular  
public interface FamilleRepository extends JpaRepository<Famille, Long> {

}
