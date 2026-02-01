package security.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import security.demo.entity.User;

@Repository
public interface AuthRepository extends JpaRepository<User,Long>{

    Optional<User> findByUsername(String username);

}
