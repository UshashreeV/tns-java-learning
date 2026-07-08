package com.tns.Placementmanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tns.Placementmanagement.entity.Placement;
import com.tns.Placementmanagement.repository.Placementrepo;

@Service
public class Placementservice {
	
	@Autowired
	private Placementrepo pr;
	
	
	//Create Operation
	public Placement addPlacement(Placement p) {
		return pr.save(p);
	}
	
	//Read Operation
	public List<Placement> getPlacement(){
		return (List<Placement>) pr.findAll();
	}
	
	//Update Operation
	public Placement modifyPlacement(long id,Placement p) {
		Placement existing = pr.findById(id)
				.orElseThrow(() -> new RuntimeException("Placement not found with ID" + id));
				
				existing.setName(p.getName());
				existing.setQualification(p.getQualification());
				existing.setYear(p.getYear());
				
		return pr.save(existing);
	}
	
	
	//Delete Operation
	public void removePlacement(long id) {
		pr.deleteById(id);
	}
	
}
