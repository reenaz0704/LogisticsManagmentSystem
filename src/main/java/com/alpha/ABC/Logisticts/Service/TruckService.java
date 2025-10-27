package com.alpha.ABC.Logisticts.Service;



import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.ABC.Logisticts.DTO.ResponseStructure;
import com.alpha.ABC.Logisticts.DTO.TruckDto;
import com.alpha.ABC.Logisticts.Entity.Truck;
import com.alpha.ABC.Logisticts.Exception.TruckAlreadyNOtPresentException;
import com.alpha.ABC.Logisticts.Exception.TruckAlreadyPresentException;
import com.alpha.ABC.Logisticts.Repositry.TruckRespository;
@Service
public class TruckService {

	@Autowired
	TruckRespository truckrespository;
	public ResponseEntity<ResponseStructure<Truck>> savetruck(TruckDto truckDto) {
	
		Truck truck = new Truck();
		
		truck.setId(truckDto.getId());
		truck.setName(truckDto.getName());
		truck.setNumber(truckDto.getNumber());
		truck.setCapacity(truckDto.getCapacity());
		truck.setStatus(truckDto.getStatus());
	

		
				
				   Optional<Truck> truckOptional = truckrespository.findById(truckDto.getId());
				   if(truckOptional.isPresent()) {
					  throw new TruckAlreadyPresentException();
				}
					Truck saveTruck = truckrespository.save(truck);
					ResponseStructure<Truck> responseStructure = new ResponseStructure<Truck>();
					responseStructure.setData(saveTruck);
					responseStructure.setMessage("Truck Saved");
					responseStructure.setStatuscode(HttpStatus.CREATED.value());
					return new ResponseEntity<ResponseStructure<Truck>>(responseStructure,HttpStatus.CREATED);
				}

			   public ResponseEntity<ResponseStructure<Truck>> findtruckById(int id) {
				// TODO Auto-generated method stub
				Optional<Truck> truckOptional = truckrespository.findById(id);
				if(!truckOptional.isPresent()) {
					throw new TruckAlreadyPresentException();		
			}
				ResponseStructure<Truck> responseStructure= new ResponseStructure<Truck>();
				responseStructure.setStatuscode(HttpStatus.OK.value());
				responseStructure.setMessage("Truck with id"+id+"found");
				responseStructure.setData(truckOptional.get());
				
				return new ResponseEntity<ResponseStructure<Truck>>(responseStructure,HttpStatus.FOUND);
			}

			public ResponseEntity<ResponseStructure<Truck>> deletetruck(int id) {
				// TODO Auto-generated method stub
				Optional<Truck> truckOptional = truckrespository.findById(id);
				if(!truckOptional.isPresent()) {
					throw new TruckAlreadyNOtPresentException();		
			}
				truckrespository.deleteById(id);
				ResponseStructure<Truck> responseStructure= new ResponseStructure<Truck>();
				responseStructure.setStatuscode(HttpStatus.OK.value());
				responseStructure.setMessage("Truck with id"+id+"deleted");
				responseStructure.setData(truckOptional.get());
				
				return new ResponseEntity<ResponseStructure<Truck>>(responseStructure,HttpStatus.OK);
		  }
		
	
	}





