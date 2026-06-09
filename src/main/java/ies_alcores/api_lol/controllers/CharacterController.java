package ies_alcores.api_lol.controllers;

import ies_alcores.api_lol.persistence.model.Character;
import ies_alcores.api_lol.services.CharacterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("api/characters")
public class CharacterController {

    @Autowired
    private CharacterService characterService;

    @GetMapping
    public ResponseEntity<List<Character>> getAll() {
        return ResponseEntity.ok(this.characterService.findAll());
    }

    @GetMapping("{id}")
    public ResponseEntity<Character> getOne(@PathVariable final String id) {
        return this.characterService.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Character> save(@RequestBody final Character character) {
        return this.characterService.save(character)
                .map(saved -> ResponseEntity.status(HttpStatus.CREATED).body(saved))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Character> delete(@PathVariable final String id) {
        return characterService.delete(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("{id}")
    public ResponseEntity<Character> update(@PathVariable final String id, @RequestBody final Character character) {
        Optional<Character> updated = this.characterService.update(id, character);
        return updated.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/filter/multirole")
    public ResponseEntity<List<Character>> filterMultirole() {
        return ResponseEntity.ok(this.characterService.findCharacterMultirole());
    }

    @GetMapping("/filter/tank")
    public ResponseEntity<List<Character>> filterTank() {
        return ResponseEntity.ok(this.characterService.findCharacterTank());
     }

}