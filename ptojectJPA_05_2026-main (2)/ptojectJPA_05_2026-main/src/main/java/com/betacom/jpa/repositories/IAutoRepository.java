package com.betacom.jpa.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.betacom.jpa.models.Auto;


@Repository
public interface IAutoRepository extends JpaRepository<Auto, Integer> {

	 boolean existsByTarga(String targa);
}
