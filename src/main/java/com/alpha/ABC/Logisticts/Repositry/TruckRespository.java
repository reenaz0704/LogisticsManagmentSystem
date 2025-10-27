package com.alpha.ABC.Logisticts.Repositry;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import com.alpha.ABC.Logisticts.Entity.Truck;

@Repository

public interface TruckRespository extends JpaRepository<Truck, Integer>{

	

}
