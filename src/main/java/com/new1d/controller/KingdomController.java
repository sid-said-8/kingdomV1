package com.new1d.controller;

import com.new1d.entity.Kingdom;
import com.new1d.payload.KingdomDto;
import com.new1d.service.KingdomService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/kingdom")
public class KingdomController {

    private KingdomService kingdomService;

    public KingdomController(KingdomService kingdomService) {
        this.kingdomService = kingdomService;
    }

    @GetMapping
    public ResponseEntity<List<KingdomDto>>getAllKingdom(){
        List<KingdomDto> kDto = kingdomService.getKingdom();
        return new ResponseEntity<>(kDto, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?>createKingdoms(@Valid @RequestBody KingdomDto kingdomDto, BindingResult result){
        if(result.hasErrors()){
            return new ResponseEntity<>(result.getFieldError().getDefaultMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
        KingdomDto savedEntity = kingdomService.createKingdom(kingdomDto);
 ']==                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   '        return new ResponseEntity<>(savedEntity,HttpStatus.CREATED);
    }

    @DeleteMapping
    public ResponseEntity<String>deleteKing(@RequestParam long id){
        kingdomService.deleteKing(id);
        return new ResponseEntity<>("DELETED",HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<KingdomDto>updateKings(@RequestBody KingdomDto kingdomDto,@PathVariable long id){
        KingdomDto updatedKing = kingdomService.updateKing(kingdomDto, id);
        return new ResponseEntity<>(updatedKing,HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<KingdomDto>getKingsById(@PathVariable long id){
        KingdomDto updatedKing = kingdomService.getKingById(id);
        return new ResponseEntity<>(updatedKing,HttpStatus.OK);
    }

}
