package com.alpha.ABC.Logisticts.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

public class OrderDto {

	
	private int id;
	@NotNull(message="date should be required")
	@Pattern(regexp = "\\d{4}-\\d{2}-\\d{2}",message = "Date must be in this format YYYY-MM-DD")
	private String orderdate;
	@NotNull(message = "Cargo  required ")
	@Positive
	private int cargoid;
	@NotBlank(message = "email is must required")
	@Email(message = "Email should be validate")
	private String email;
	@NotBlank(message = "Its be requried ")
	private String cargoname;
	@NotBlank(message = "Its be requried ")
	private String cargodescription;
	@NotNull(message = "Cargoweight  required ")
	@Positive
	private int cargoweight;
	@NotNull(message = "Cargocount  required ")
	@Positive
	private int cargocout;
	@NotNull(message = "loadingaddid  required ")
	@Positive
	private int loadingaddid;
	@NotNull(message = "unloadingaddid  required ")
	@Positive
	private int unloadingaddid;
	
	public  int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getOrderdate() {
		return orderdate;
	}
	public void setOrderdate(String orderdate) {
		this.orderdate = orderdate;
	}
	public int getCargoid() {
		return cargoid;
	}
	public void setCargoid(int cargoid) {
		this.cargoid = cargoid;
	}
	public String getCargoname() {
		return cargoname;
	}
	public void setCargoname(String cargoname) {
		this.cargoname = cargoname;
	}
	public String getCargodescription() {
		return cargodescription;
	}
	public void setCargodescription(String cargodescription) {
		this.cargodescription = cargodescription;
	}
	public int getCargoweight() {
		return cargoweight;
	}
	public void setCargoweight(int cargoweight) {
		this.cargoweight = cargoweight;
	}
	public int getCargocout() {
		return cargocout;
	}
	public void setCargocout(int cargocout) {
		this.cargocout = cargocout;
	}
	public int getLoadingaddid() {
		return loadingaddid;
	}
	public void setLoadingaddid(int loadingaddid) {
		this.loadingaddid = loadingaddid;
	}
	public int getUnloadingaddid() {
		return unloadingaddid;
	}
	public void setUnloadingaddid(int unloadingaddid) {
		this.unloadingaddid = unloadingaddid;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public OrderDto(int id, String orderdate, int cargoid, String email, String cargoname, String cargodescription,
			int cargoweight, int cargocout, int loadingaddid, int unloadingaddid) {
		super();
		this.id = id;
		this.orderdate = orderdate;
		this.cargoid = cargoid;
		this.email = email;
		this.cargoname = cargoname;
		this.cargodescription = cargodescription;
		this.cargoweight = cargoweight;
		this.cargocout = cargocout;
		this.loadingaddid = loadingaddid;
		this.unloadingaddid = unloadingaddid;
	}
	public OrderDto() {
		super();
	}
	
	
}
