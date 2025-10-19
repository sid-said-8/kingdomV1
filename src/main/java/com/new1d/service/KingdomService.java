package com.new1d.service;


import com.new1d.entity.Kingdom;
import com.new1d.exception.ResourceNotFoundException;
import com.new1d.payload.KingdomDto;
import com.new1d.repository.KingdomRepository;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class KingdomService {

    private KingdomRepository kingdomRepository;

    private ModelMapper modelMapper;

    public KingdomService(KingdomRepository kingdomRepository, ModelMapper modelMapper) {
        this.kingdomRepository = kingdomRepository;
        this.modelMapper = modelMapper;
    }

    public List<KingdomDto>getKingdom() {
        List<Kingdom> all = kingdomRepository.findAll();
        List<KingdomDto>allDto=all.stream().map((e)->modelMapper.map(e,KingdomDto.class)).collect(Collectors.toList());
        return allDto;
    }

    public KingdomDto createKingdom(@Valid KingdomDto kingdomDto) {
        Kingdom kingdom=mapToEntity(kingdomDto);
        Kingdom savedEntity = kingdomRepository.save(kingdom);
        return mapToDto(savedEntity);
    }

    Kingdom mapToEntity(KingdomDto kingdomDto){
        Kingdom king = modelMapper.map(kingdomDto, Kingdom.class);
        return king;
    }

    KingdomDto mapToDto(Kingdom kingdom){
        KingdomDto kingDto=modelMapper.map(kingdom,KingdomDto.class);
        return kingDto;
    }

    public void deleteKing(long id) {
        kingdomRepository.deleteById(id);
    }

    public KingdomDto getKingById(long id) {
        Kingdom kingById = kingdomRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Record Not Found"));
        return mapToDto(kingById);
    }

    public KingdomDto updateKing(KingdomDto kingdomDto, long id) {
        Kingdom k = kingdomRepository.findById(id).get();
        k.setName(kingdomDto.getName());
        k.setEmail(kingdomDto.getEmail());
        k.setMobile(kingdomDto.getMobile());
        Kingdom updatedEntity = kingdomRepository.save(k);
        return mapToDto(updatedEntity);

    }
}
