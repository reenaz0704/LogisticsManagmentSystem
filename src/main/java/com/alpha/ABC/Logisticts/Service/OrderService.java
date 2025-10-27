package com.alpha.ABC.Logisticts.Service;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.ABC.Logisticts.DTO.LoadingDto;
import com.alpha.ABC.Logisticts.DTO.OrderDto;
import com.alpha.ABC.Logisticts.DTO.ResponseStructure;
import com.alpha.ABC.Logisticts.DTO.UnLoadingDto;
import com.alpha.ABC.Logisticts.Entity.Address;
import com.alpha.ABC.Logisticts.Entity.Cargo;
import com.alpha.ABC.Logisticts.Entity.Loading;
import com.alpha.ABC.Logisticts.Entity.Order;
import com.alpha.ABC.Logisticts.Entity.Truck;
import com.alpha.ABC.Logisticts.Entity.Unloading;
import com.alpha.ABC.Logisticts.Exception.CargoWeightIsMoreThanTruckCapacityException;
import com.alpha.ABC.Logisticts.Exception.LoadingAddressNotPresenting;
import com.alpha.ABC.Logisticts.Exception.OrderAlreadyCancelException;
import com.alpha.ABC.Logisticts.Exception.OrderIdNotPresentException;
import com.alpha.ABC.Logisticts.Exception.SameAddressNotPossibleException;
import com.alpha.ABC.Logisticts.Exception.TruckNotPresent;
import com.alpha.ABC.Logisticts.Exception.UnloadingAddressNotPresenting;
import com.alpha.ABC.Logisticts.Exception.carrierNotAssignedToOrder;
import com.alpha.ABC.Logisticts.Exception.loadingIsNotAssignedToOrder;
import com.alpha.ABC.Logisticts.Repositry.AddressRespository;
import com.alpha.ABC.Logisticts.Repositry.OrderRespository;
import com.alpha.ABC.Logisticts.Repositry.TruckRespository;

@Service
public class OrderService {

	@Autowired
	AddressRespository addressRespository;
	@Autowired
	OrderRespository orderrespository;
	@Autowired
	TruckRespository truckRespository;
	@Autowired
	MailService mailService;
	
	public ResponseEntity<ResponseStructure<Order>> placeuserorder(OrderDto orderDto) {
	
		
		Order order = new Order();
		order.setId(orderDto.getId());
		order.setOrderdate(orderDto.getOrderdate());
		int cost = 10*(orderDto.getCargoweight()*orderDto.getCargocout());
		order.setCost(cost);
		Cargo cargo = new Cargo();
		cargo.setId(orderDto.getCargoid());
		cargo.setName(orderDto.getCargoname());
		cargo.setDescription(orderDto.getCargodescription());
		cargo.setWeight(orderDto.getCargoweight());
		cargo.setCount(orderDto.getCargocout()); 
		order.setCargo(cargo);
		order.setEmail(orderDto.getEmail());
		
		Loading loading = new Loading();
		Address loadaddress = addressRespository.findById(orderDto.getLoadingaddid()).orElseThrow(()->new LoadingAddressNotPresenting());
		loading.setAddress(loadaddress);
		order.setLoading(loading);
	  Unloading unloading = new Unloading();
		
		Address unloadadd = addressRespository.findById(orderDto.getUnloadingaddid()).orElseThrow(()-> new UnloadingAddressNotPresenting());
		unloading.setAddress(unloadadd);
		order.setUnloading(unloading);
		if(loadaddress==unloadadd) {
			throw new SameAddressNotPossibleException();
		}
					
		Order or = orderrespository.save(order);
	
		
		
		
		ResponseStructure<Order> responseStructure = new ResponseStructure<Order>();
		responseStructure.setStatuscode(HttpStatus.CREATED.value());
		responseStructure.setMessage("ORDER PLACED SUCCESSFULLY");
		responseStructure.setData(or);
		
		
		String tomail = or.getEmail();
		String subject = "Order Placed ";
		String content = "your order placed from " + order.getLoading().getAddress().getCity()+"To"+ order.getUnloading().getAddress().getCity() + "For the cost of $" + order.getCost();
		
		
		
		
		
		mailService.sendMail(tomail, subject, content);
		
		
		return new ResponseEntity<ResponseStructure<Order>>(responseStructure,HttpStatus.CREATED);
		
	}
	
	
	
//updateorder------------------------------------------------------------------
	
	
public ResponseEntity<ResponseStructure<Order>> updateorder(int orderid, int truckid) {
		
		Order order=orderrespository.findById(orderid).orElseThrow(()-> new OrderIdNotPresentException());
		if(order.getStatus() =="cancelOrder"){
			
			throw new OrderAlreadyCancelException();
		}
		Truck truck=truckRespository.findById(truckid).orElseThrow(()->new TruckNotPresent());
		
		Cargo cargo=order.getCargo();
		
		int TotalWeightOfOrder = (cargo.getWeight()*cargo.getCount());
		int truckcapacity = truck.getCapacity();
		
		if(truckcapacity>=TotalWeightOfOrder)
		{
	
			order.setCarrier(truck.getCarrier());
			int totalcapacity = truckcapacity-TotalWeightOfOrder;
			truck.setCapacity(totalcapacity);
			truckRespository.save(truck);
			
		}
		else
		{
			throw new CargoWeightIsMoreThanTruckCapacityException();
			
			
		}
		
		Order updatedorder=orderrespository.save(order);
		
		ResponseStructure<Order> rs= new ResponseStructure<Order>();
		
		
		rs.setStatuscode(HttpStatus.OK.value());
		rs.setMessage("Order Updated");
		rs.setData(updatedorder);
		String tomail = updatedorder.getEmail();
		String subject = "Carrier is Assigned from Order ";
		String content = "Details od the carrier"+updatedorder.getCarrier().getName() + "Assign to your order";
		mailService.sendMail(tomail, subject, content);
		return new ResponseEntity<ResponseStructure<Order>>(rs,HttpStatus.OK);
	}



public ResponseEntity<ResponseStructure<Order>>  upadateorderloading(int orderid, LoadingDto loadingdto) {
	
	Order order = orderrespository.findById(orderid).orElseThrow(()-> new OrderIdNotPresentException());
	if(order.getCarrier()==null){
		
		throw new carrierNotAssignedToOrder();
	}
	order.getLoading().setDate(loadingdto.getDate());
	order.getLoading().setTime(loadingdto.getTime());
	order.setStatus("pending");
	orderrespository.save(order);

	ResponseStructure<Order> responseStructure = new ResponseStructure<Order>();
	responseStructure.setStatuscode(HttpStatus.CREATED.value());
	responseStructure.setMessage("ORDER PENNIG");
	responseStructure.setData(order);
	
	String tomail = order.getEmail();
	String subject = "Order is Penning ";
	String content =  order.getCargo().getName()+"Now from warmhouse is Starting Loading " + order.getLoading().getDate() +"time of the Loading  " +order.getLoading().getTime();
	mailService.sendMail(tomail, subject, content);
	return new ResponseEntity<ResponseStructure<Order>>(responseStructure,HttpStatus.CREATED);
	
}
public ResponseEntity<ResponseStructure<Order>>  upadateorderunloading(int orderid, UnLoadingDto unloadingdto) {
	
	Order order = orderrespository.findById(orderid).orElseThrow(()-> new OrderIdNotPresentException());
	
	if(!order.getStatus().equals("pending")) {
		throw new loadingIsNotAssignedToOrder();
	}
	order.getUnloading().setDate(unloadingdto.getDate());
	order.getUnloading().setTime(unloadingdto.getTime());
	order.setStatus("ORDER  DELIVERY");
	orderrespository.save(order);

	ResponseStructure<Order> responseStructure = new ResponseStructure<Order>();
	responseStructure.setStatuscode(HttpStatus.ACCEPTED.value());
	responseStructure.setMessage("ORDER DELIVERY");
	responseStructure.setData(order);
	String tomail = order.getEmail();
	String Subject ="Order Delivery";
	String content = order.getCargo().getName()+"Now from warmhouse is Starting Unloading " + order.getUnloading().getDate() +"time of the UnLoading"+order.getUnloading().getTime();
	mailService.sendMail(tomail, Subject, content);
	return new ResponseEntity<ResponseStructure<Order>>(responseStructure,HttpStatus.ACCEPTED);
	
}



public ResponseEntity<ResponseStructure<Order>> cancelorder(int orderid) {
	Order order = orderrespository.findById(orderid).orElseThrow(()->new OrderIdNotPresentException());
	
		if (order.getStatus().equals("placed")) {
			
				order.setStatus("cancelOrder");
				orderrespository.save(order);
		}
		ResponseStructure<Order> responseStructure = new ResponseStructure<Order>();
		responseStructure.setStatuscode(HttpStatus.ACCEPTED.value());
		responseStructure.setMessage("ORDER CANCEL");
		responseStructure.setData(order);
		String tomail = order.getEmail();
		String Subject ="Order Cancel";
		String content = order.getCargo().getName() +"Order Cancel ";	
				mailService.sendMail(tomail, Subject, content);
		return new ResponseEntity<ResponseStructure<Order>>(responseStructure,HttpStatus.ACCEPTED);
		
}




}

