package com.saulo.cadcontrol.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.saulo.cadcontrol.models.ClientModel;


public interface ClientRepository extends JpaRepository<ClientModel,Long>{

}
