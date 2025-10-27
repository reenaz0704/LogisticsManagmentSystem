package com.alpha.ABC.Logisticts.Repositry;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alpha.ABC.Logisticts.Entity.Carrier;

@Repository
public interface CarrierRespository extends JpaRepository<Carrier, Integer>{

	
}
