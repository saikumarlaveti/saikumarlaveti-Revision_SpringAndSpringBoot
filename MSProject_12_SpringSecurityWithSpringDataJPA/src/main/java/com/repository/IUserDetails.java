package com.repository;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import com.Model.UserDetails;

public interface IUserDetails extends CrudRepository<UserDetails, Integer> {


Optional<UserDetails> findByName(String name);


}
