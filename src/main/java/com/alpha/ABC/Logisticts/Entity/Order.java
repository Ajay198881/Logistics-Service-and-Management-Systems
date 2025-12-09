package com.alpha.ABC.Logisticts.Entity;

import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.CascadeType;
import org.springframework.beans.factory.annotation.Autowired;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "\"order\"")
public class Order {

	@Id
	private int id;
	private String orderdate;
	private String status="Placed";
	private int cost;
	private String mail;
	@Autowired
	@OneToOne
	private Carrier carrier;
	@Autowired
	@ManyToOne
	@Cascade(CascadeType.ALL)
	private Cargo cargo;
	@Autowired
	@ManyToOne
	@Cascade(CascadeType.ALL)
	private Loading loading;
	@Autowired
	@ManyToOne
	@Cascade(CascadeType.ALL)
	private UnLoading unloading;
	public int getId() {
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
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public int getCost() {
		return cost;
	}
	public void setCost(int cost) {
		this.cost = cost;
	}
	public String getMail() {
		return mail;
	}
	public void setMail(String mail) {
		this.mail = mail;
	}
	public Carrier getCarrier() {
		return carrier;
	}
	public void setCarrier(Carrier carrier) {
		this.carrier = carrier;
	}
	public Cargo getCargo() {
		return cargo;
	}
	public void setCargo(Cargo cargo) {
		this.cargo = cargo;
	}
	public Loading getLoading() {
		return loading;
	}
	public void setLoading(Loading loading) {
		this.loading = loading;
	}
	public UnLoading getUnloading() {
		return unloading;
	}
	public void setUnloading(UnLoading unloading) {
		this.unloading = unloading;
	}
	public Order(int id, String orderdate, String status, int cost, String mail, Carrier carrier, Cargo cargo,
			Loading loading, UnLoading unloading) {
		super();
		this.id = id;
		this.orderdate = orderdate;
		this.status = status;
		this.cost = cost;
		this.mail = mail;
		this.carrier = carrier;
		this.cargo = cargo;
		this.loading = loading;
		this.unloading = unloading;
	}
	public Order() {
		super();
	}
	
	
	
	
	
	
}
