package com.alpha.ABC.Logisticts.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alpha.ABC.Logisticts.Entity.Address;

@Repository
public interface AddressRepository extends JpaRepository<Address, Integer>{

}
