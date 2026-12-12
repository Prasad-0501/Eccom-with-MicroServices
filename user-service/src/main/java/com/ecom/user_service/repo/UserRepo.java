package com.ecom.user_service.repo;

import com.ecom.user_service.entity.User;
import org.bouncycastle.jcajce.provider.asymmetric.rsa.CipherSpi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<User,Long> {

boolean existsByEmail(String email);

Optional<User> findByEmail(String email);

}
