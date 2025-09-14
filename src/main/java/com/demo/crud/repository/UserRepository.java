//package com.demo.crud.repository;
//
//import com.demo.crud.model.User;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.stereotype.Repository;
//
//import java.util.List;
//
//@Repository
//public interface UserRepository extends JpaRepository<User, Long> {
//
//    @Query(value = "select * from users where first_name = :firstName", nativeQuery = true)
//    List<User> findUserByFirstName1(@Param("firstName") String firstName);
//
//    @Query(value = "select * from users where first_name LIKE :prefix%", nativeQuery = true)
//    List<User> findUserByFirstName(@Param("prefix") String prefix);
//}
