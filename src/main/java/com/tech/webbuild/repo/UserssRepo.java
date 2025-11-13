package com.tech.webbuild.repo;

import com.tech.webbuild.entity.Userss;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserssRepo extends JpaRepository<Userss,Integer> {

}
