package com.tns.Placementmanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.tns.Placementmanagement.entity.Placement;
import com.tns.Placementmanagement.service.Placementservice;

@RestController
public class Placementcontroller {
	
	@Autowired        // Creates the Object automatically without using "new" keyword
	private Placementservice ps;
	
	@GetMapping("/api/placements")
	public List<Placement> getPlaced(){
		return ps.getPlacement();
		
	}
	
	@PostMapping("/placement-api")
	public Placement createPlacement(@RequestBody Placement p) {
		return ps.addPlacement(p);
		
	}
	
	@PutMapping("/{id}")
	public Placement updatePlacement(@PathVariable("id") long id,@RequestBody Placement p) {
		return ps.modifyPlacement(id,p);
		
	}
	@DeleteMapping("/placements/delete/{id}")
	public void deletePlacement(@PathVariable("id") long id) {
		ps.removePlacement(id);
	}

}
