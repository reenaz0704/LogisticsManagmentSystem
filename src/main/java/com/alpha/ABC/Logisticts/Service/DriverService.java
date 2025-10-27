package com.alpha.ABC.Logisticts.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.ABC.Logisticts.DTO.DriverDto;
import com.alpha.ABC.Logisticts.DTO.ResponseStructure;
import com.alpha.ABC.Logisticts.Entity.Carrier;
import com.alpha.ABC.Logisticts.Entity.Driver;
import com.alpha.ABC.Logisticts.Entity.Truck;
import com.alpha.ABC.Logisticts.Exception.CarrierNotFoundException;
import com.alpha.ABC.Logisticts.Exception.DriverAlreadyNOtPresentException;
import com.alpha.ABC.Logisticts.Exception.DriverAlreadyPresentException;
import com.alpha.ABC.Logisticts.Exception.TruckAlreadyNOtPresentException;
import com.alpha.ABC.Logisticts.Repositry.CarrierRespository;
import com.alpha.ABC.Logisticts.Repositry.DriverRepository;
import com.alpha.ABC.Logisticts.Repositry.TruckRespository;
@Service
public class DriverService {

	@Autowired
	CarrierRespository carrierrepository;
	@Autowired
	TruckRespository truckrepository;
	@Autowired
	DriverRepository driverrepository;
	public ResponseEntity<ResponseStructure<Driver>> saveDriver(DriverDto driverDto) {
		
		Driver driver = new Driver();
		driver.setId(driverDto.getId());
		driver.setName(driverDto.getName());
		driver.setContact(driverDto.getContact());
	

		   Optional<Driver> dopOptional = driverrepository.findById(driverDto.getId());
		   if(dopOptional.isPresent()) {
			  throw new DriverAlreadyPresentException();
		}
			Driver saveDriver = driverrepository.save(driver);
			ResponseStructure<Driver> responseStructure = new ResponseStructure<Driver>();
			responseStructure.setData(saveDriver);
			responseStructure.setMessage("Driver Saved");
			responseStructure.setStatuscode(HttpStatus.CREATED.value());
			return new ResponseEntity<ResponseStructure<Driver>>(responseStructure,HttpStatus.CREATED);
		}

	   public ResponseEntity<ResponseStructure<Driver>> findDriverById(int id) {
		// TODO Auto-generated method stub
		Optional<Driver> dopOptional = driverrepository.findById(id);
		if(!dopOptional.isPresent()) {
			throw new DriverAlreadyPresentException();		
	}
		ResponseStructure<Driver> responseStructure= new ResponseStructure<Driver>();
		responseStructure.setStatuscode(HttpStatus.OK.value());
		responseStructure.setMessage("Driver with id"+id+"found");
		responseStructure.setData(dopOptional.get());
		
		return new ResponseEntity<ResponseStructure<Driver>>(responseStructure,HttpStatus.FOUND);
	}

	public ResponseEntity<ResponseStructure<Driver>> deleteDriver(int id) {
		// TODO Auto-generated method stub
		Optional<Driver> dopOptional = driverrepository.findById(id);
		if(!dopOptional.isPresent()) {
			throw new DriverAlreadyNOtPresentException();		
	}
		driverrepository.deleteById(id);
		ResponseStructure<Driver> responseStructure= new ResponseStructure<Driver>();
		responseStructure.setStatuscode(HttpStatus.OK.value());
		responseStructure.setMessage("Driver with id"+id+"deleted");
		responseStructure.setData(dopOptional.get());
		
		return new ResponseEntity<ResponseStructure<Driver>>(responseStructure,HttpStatus.OK);
}

//	public ResponseEntity<ResponseStructure<Driver>> updatedriver(int carrierid, int truckid, int driverid) {
//	
//		
//		Optional<Driver> driverOptional = driverrepository.findById(driverid);
//		if(!driverOptional.isPresent()) {
//			throw new DriverAlreadyNOtPresentException();
//		}
//		
//		
//		Optional<Truck> truckOptional = truckrepository.findById(truckid);
//		if(!truckOptional.isPresent()) {
//			throw new TruckAlreadyNOtPresentException();
//			
//		}
//		Optional<Carrier> carrierOptional = carrierrepository.findById(carrierid);
//		if(!carrierOptional.isPresent()) {
//			throw new CarrierNotFoundException();
//		}
//	Driver d = driverOptional.get();
//	Truck t = truckOptional.get();
//	Carrier c = carrierOptional.get();
//	d.setTruck(t);
//	d.setCarrier(c);	
//	driverrepository.save(d);
//	
//	ResponseStructure<Driver> responseStructure= new ResponseStructure<Driver>();
//	responseStructure.setStatuscode(HttpStatus.OK.value());
//	responseStructure.setMessage("Driver with id found");
//	responseStructure.setData(d);
//	return new ResponseEntity<ResponseStructure<Driver>>(responseStructure,HttpStatus.ACCEPTED);
//	
//	}
public ResponseEntity<ResponseStructure<Driver>> updatedriver(int driverid, int carrierid, int truckid) {
		
		Driver founddriver=driverrepository.findById(driverid).orElseThrow(()->new DriverAlreadyNOtPresentException());
		Truck foundtruck=truckrepository.findById(truckid).orElseThrow(()->new  TruckAlreadyNOtPresentException());
		Carrier foundcarrier=carrierrepository.findById(carrierid).orElseThrow(()->new CarrierNotFoundException());
		
	
		
		founddriver.setTruck(foundtruck);
		founddriver.setCarrier(foundcarrier);
		
		
		foundtruck.setStatus("inuse");
		foundtruck.setCarrier(foundcarrier);
		truckrepository.save(foundtruck);
			
		
		
		Driver saveddriver=driverrepository.save(founddriver);
		ResponseStructure<Driver> rs=new ResponseStructure<Driver>();
		rs.setStatuscode(HttpStatus.OK.value());
		rs.setMessage("Driver Updated");
		rs.setData(saveddriver);
		return new ResponseEntity<ResponseStructure<Driver>>(rs,HttpStatus.OK);
		
			
	}



}
