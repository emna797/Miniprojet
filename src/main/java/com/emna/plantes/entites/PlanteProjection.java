package com.emna.plantes.entites;

import org.springframework.data.rest.core.config.Projection;

@Projection(name = "nomPlante", types = { plante.class })
public interface PlanteProjection {
	public String getNomPlante(); 
}
