package com.tech.webbuild.repo;

import com.tech.webbuild.entity.Customer;
import com.tech.webbuild.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepo extends JpaRepository<Customer,Integer> {
    boolean existsByEmail(String email);
    boolean existsByFullName(String username);
    boolean existsByPhoneNumber(String phone);
    @Query("""
            SELECT u FROM User u
            WHERE (:keyword IS NULL OR LOWER(u.fullName) LIKE LOWER(CONCAT('%', :keyword, '%')))
               OR (:keyword IS NULL OR LOWER(u.email) LIKE LOWER(CONCAT('%', :keyword, '%')))
               OR (:keyword IS NULL OR LOWER(u.username) LIKE LOWER(CONCAT('%', :keyword, '%')))
        """)
    Page<Customer> searchCustomer(String keyword, Pageable pageable);
    Page<Customer> findAll (Pageable pageable);
}
