package com.alpha.ABC.Logisticts.Service;


import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.ABC.Logisticts.DTO.ResponseStructure;

import com.alpha.ABC.Logisticts.Entity.Carrier;
import com.alpha.ABC.Logisticts.Exception.AddressNotFoundException;
import com.alpha.ABC.Logisticts.Exception.CarrierNotFoundException;
import com.alpha.ABC.Logisticts.Exception.CarrierisAlreadyIsProcced;

import com.alpha.ABC.Logisticts.Repositry.CarrierRespository;
@Service
public class CarrierService {

	
	@Autowired
	CarrierRespository carrierRespository;
	public ResponseEntity<ResponseStructure<Carrier>> saveCarrier(Carrier carrier) {
	
	Optional<Carrier> cOptional = carrierRespository.findById(carrier.getId());
	
	if(cOptional.isPresent())
	{
		throw new CarrierisAlreadyIsProcced();
		
	}
	else {
		ResponseStructure<Carrier> responseStructure = new ResponseStructure<Carrier>();
		Carrier savecarrier = carrierRespository.save(carrier);
		responseStructure.setStatuscode(HttpStatus.CREATED.value());
		responseStructure.setMessage("Carrier started");
		responseStructure.setData(savecarrier);
		return new ResponseEntity<ResponseStructure<Carrier>>(responseStructure,HttpStatus.CREATED);
	} 
		

	
	}
	public ResponseEntity<ResponseStructure<Carrier>>  findCarrierById(int id) {
	
Optional<Carrier> optinaladdress=carrierRespository.findById(id);
		
		if(!optinaladdress.isPresent()) {
			throw new CarrierNotFoundException();
		}else {
			
			ResponseStructure<Carrier> responseStructure = new ResponseStructure<Carrier>();
			responseStructure.setStatuscode(HttpStatus.FOUND.value());
			responseStructure.setMessage("Address with id "+id+" is Found");
			responseStructure.setData(optinaladdress.get());
			
			return new ResponseEntity<ResponseStructure<Carrier>>(responseStructure,HttpStatus.FOUND);
		}
	}
	public ResponseEntity<ResponseStructure<Carrier>> deleteCarrierById(int id) {
		

		Carrier  carrierFound= carrierRespository.findById(id).orElseThrow(()->new AddressNotFoundException());
		
		carrierRespository.delete(carrierFound);
		
		ResponseStructure<Carrier> resStructure = new ResponseStructure<Carrier>();
		resStructure.setStatuscode(HttpStatus.FOUND.value());
		resStructure.setMessage("carrier with id :" + id +" is deleted");
	    resStructure.setData(carrierFound);
		
		return new ResponseEntity<ResponseStructure<Carrier>>(resStructure,HttpStatus.FOUND);
	}

}
