package com.alpha.ABC.Logisticts.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.ABC.Logisticts.DTO.DriverDto;
import com.alpha.ABC.Logisticts.DTO.LoadingDto;
import com.alpha.ABC.Logisticts.DTO.ResponseStructure;
import com.alpha.ABC.Logisticts.DTO.TruckDto;
import com.alpha.ABC.Logisticts.DTO.UnLoadingDto;
import com.alpha.ABC.Logisticts.Entity.Address;
import com.alpha.ABC.Logisticts.Entity.Carrier;
import com.alpha.ABC.Logisticts.Entity.Driver;
import com.alpha.ABC.Logisticts.Entity.Order;
import com.alpha.ABC.Logisticts.Entity.Truck;
import com.alpha.ABC.Logisticts.Service.AddressService;
import com.alpha.ABC.Logisticts.Service.CarrierService;
import com.alpha.ABC.Logisticts.Service.DriverService;
import com.alpha.ABC.Logisticts.Service.OrderService;
import com.alpha.ABC.Logisticts.Service.TruckService;

@RestController
@RequestMapping("/admin")
public class AdminController {
	@Autowired
	AddressService addressService;
	@Autowired
	CarrierService carrierService;
	@Autowired
	TruckService truckService;
	@Autowired
	DriverService driverService;
	@Autowired
	OrderService orderService;

	@PostMapping("/SaveAddress")
	public ResponseEntity<ResponseStructure<Address>> saveAddress(@RequestBody Address address) {

		return addressService.saveAddress(address);
	}

	@PostMapping("/findAddressById/{id}")
	public ResponseEntity<ResponseStructure<Address>> findAddressById(@PathVariable int id) {
		return addressService.findAddressById(id);
	}

	@PostMapping("/deleteAddressBy/{id}")
	public ResponseEntity<ResponseStructure<Address>> deleteAddressById(@PathVariable int id) {
		return addressService.deleteAddressById(id);
	}

	@PostMapping("/saveCarrier")
	public ResponseEntity<ResponseStructure<Carrier>> saveCarrier(@RequestBody Carrier carrier) {

		return carrierService.saveCarrier(carrier);
	}

	@PostMapping("/findCarrierById/{id}")
	public ResponseEntity<ResponseStructure<Carrier>> findCarrierById(@PathVariable int id) {
		return carrierService.findCarrierById(id);
	}

	@PostMapping("/deleteCarrierById/{id}")
	public ResponseEntity<ResponseStructure<Carrier>> deleteCarrierById(@PathVariable int id) {
		return carrierService.deleteCarrierById(id);
	}

	@PostMapping("/saveTruck")
	public ResponseEntity<ResponseStructure<Truck>> saveTruck(@RequestBody TruckDto truckDto) {
		return truckService.savetruck(truckDto);
	}

	@PostMapping("/findTruckById/{id}")
	public ResponseEntity<ResponseStructure<Truck>> findTruckById(@PathVariable int id) {
		return truckService.findtruckById(id);
	}

	@PostMapping("/deleteTruckByid/{id}")
	public ResponseEntity<ResponseStructure<Truck>> deletetruckByid(@PathVariable int id) {
		return truckService.deletetruck(id);
	}

	@PostMapping("/saveDriver")
	public ResponseEntity<ResponseStructure<Driver>> saveDriver(@RequestBody DriverDto driverDto) {
		return driverService.saveDriver(driverDto);
	}

	@PostMapping("/findDriverById/{id}")
	public ResponseEntity<ResponseStructure<Driver>> finddriverById(@PathVariable int id) {
		return driverService.findDriverById(id);
	}

	@PostMapping("/deleteDriverByid/{id}")
	public ResponseEntity<ResponseStructure<Driver>> deletedriver(@PathVariable int id) {
		return driverService.deleteDriver(id);
	}

	@GetMapping("/updatedriver/{driverid}/assigncarrier/{carrierid}/assigntruck/{truckid}")
	public ResponseEntity<ResponseStructure<Driver>> updatedriver(@PathVariable int driverid,
			@PathVariable int carrierid, @PathVariable int truckid) {

		return driverService.updatedriver(driverid, carrierid, truckid);
	}

	@GetMapping("/updateorderbyid/{orderid}/assigncarrier/{truckid}")
	public ResponseEntity<ResponseStructure<Order>> updateorder(@PathVariable int orderid, @PathVariable int truckid) {
		return orderService.updateorder(orderid, truckid);
	}

	@PostMapping("/updateOrder/{orderid}/uploading")
	public ResponseEntity<ResponseStructure<Order>> upadateorderloading(@PathVariable int orderid,
			@RequestBody LoadingDto loadingdto) {
		return orderService.upadateorderloading(orderid, loadingdto);
	}

	@PostMapping("/updateOrder/{orderid}/unloading")
	public ResponseEntity<ResponseStructure<Order>> upadateorderunloading(@PathVariable int orderid,
			@RequestBody UnLoadingDto unloadingdto) {
		return orderService.upadateorderunloading(orderid, unloadingdto);
	}
	
}
