package com.xworkz.iplbidding.service;

import com.xworkz.iplbidding.dto.PlayerDetailsDTO;
import com.xworkz.iplbidding.dto.PlayerTypeDTO;
import com.xworkz.iplbidding.dto.SearchDTO;
import com.xworkz.iplbidding.exception.DataAlreadyPresentException;

import java.util.List;
import java.util.Optional;

public interface PlayerService {
    boolean validatePlayer(PlayerDetailsDTO playerDetailsDTO) throws DataAlreadyPresentException;

    Optional<SearchDTO> validateEmail(SearchDTO searchDTO);

    List<PlayerDetailsDTO> getPlayer(PlayerTypeDTO playerTypeDTO);
}
