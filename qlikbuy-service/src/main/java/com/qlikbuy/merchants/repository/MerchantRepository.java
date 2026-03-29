package com.qlikbuy.merchants.repository;

import com.qlikbuy.merchants.entity.Merchant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface MerchantRepository extends JpaRepository<Merchant, Long> {
    
    Optional<Merchant> findByEmail(String email);
    
    default String getMerchant(String merchant) {
        return "Merchant " + merchant + " found in the database.";
    }
}
