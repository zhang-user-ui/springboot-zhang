package org.example.jdbcexamples.respository;

import org.example.jdbcexamples.dto.AddressUserDTO;
import org.example.jdbcexamples.mapper.AddressRowMapper;
import org.springframework.boot.autoconfigure.amqp.RabbitConnectionDetails;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import org.example.jdbcexamples.dox.Address;

import java.util.List;

@Repository
public interface AddressRepository extends CrudRepository<RabbitConnectionDetails.Address,String> {
    @Query("select * from address a where a.user_id=:userId")
    List<Address> find(String userId);

    @Query(value = "select * from user u,address a where a.user_id=u.id and a.id=:aid",rowMapperClass = AddressRowMapper.class)
    AddressUserDTO findByAId(String aid);
}
