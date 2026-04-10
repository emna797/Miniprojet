package com.emna.plantes.restcontrollers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.emna.plantes.entites.plante;
import com.emna.plantes.service.PlanteService;

import lombok.AllArgsConstructor;

@RestController 
@RequestMapping("/api") 
@CrossOrigin 
@AllArgsConstructor
public class PlanteRESTController {
	//@Autowired 
	private final PlanteService planteService; 
	//@RequestMapping(method = RequestMethod.GET) 
	@GetMapping() 
	public List<plante> getAllPlantes() { 
	return planteService.getAllPlantes(); 
	} 
	//@RequestMapping(value="/{id}",method = RequestMethod.GET) 
	@GetMapping("/{id}") 
	public plante getPlanteById(@PathVariable("id") Long id) {  
	return planteService.getPlante(id); 
	}
	//@RequestMapping(method = RequestMethod.POST) 
	@PostMapping() 
	public plante createPlante(@RequestBody plante p) { 
	return planteService.savePlante(p); 
	}
	//@RequestMapping(method = RequestMethod.PUT) 
	@PutMapping() 
	public plante updatePlante(@RequestBody plante p) { 
	return planteService.updatePlante(p); 
	}
	//@RequestMapping(value="/{id}",method = RequestMethod.DELETE) 
	@DeleteMapping("/{id}") 
	public void deletePlante(@PathVariable("id") Long id) 
	{ 
		planteService.deletePlanteById(id); 
	}
	//@RequestMapping(value="/plantFam/{idCat}",method = RequestMethod.GET) 
	@GetMapping("/plantFam/{idFam}") 
	public List<plante> getPlantesByCatId(@PathVariable("idFam") Long idFam) { 
	return planteService.findByFamilleIdFam(idFam); 
	}
}
