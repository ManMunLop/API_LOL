package ies_alcores.api_lol.persistence.repository;

import ies_alcores.api_lol.persistence.model.Character;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;

public interface CharacterRepository extends MongoRepository<Character, String> {
    @Query("{'role.1':{$exists:true}}")
    List<Character> _findCharacterMultirole();

    @Query("{role: \"Tank\"}")
    List<Character> _findTank();
}
