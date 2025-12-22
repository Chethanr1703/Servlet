package com.xworkz.iplbidding.dao;

import com.xworkz.iplbidding.dto.PlayerDetailsDTO;
import com.xworkz.iplbidding.dto.PlayerTypeDTO;
import com.xworkz.iplbidding.dto.SearchDTO;

import java.util.List;
import java.util.Optional;

public interface PlayerDAO {
    boolean savePlayer(PlayerDetailsDTO playerDetailsDTO);

    boolean nameCheck(PlayerDetailsDTO playerDetailsDTO );

    Optional<SearchDTO> searchByEmail(SearchDTO searchDTO);

    List<PlayerDetailsDTO> getPlayerByTypeAndAvg(PlayerTypeDTO playerTypeDTO);
}
