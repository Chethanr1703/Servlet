package com.xworkz.iplbidding.service.impl;

import com.xworkz.iplbidding.dao.PlayerDAO;
import com.xworkz.iplbidding.dao.impl.PlayerDAOImpl;
import com.xworkz.iplbidding.dto.PlayerDetailsDTO;
import com.xworkz.iplbidding.dto.PlayerTypeDTO;
import com.xworkz.iplbidding.dto.SearchDTO;
import com.xworkz.iplbidding.exception.DataAlreadyPresentException;
import com.xworkz.iplbidding.exception.DataInvalidException;
import com.xworkz.iplbidding.service.PlayerService;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class PlayerServiceImpl implements PlayerService {

    PlayerDAO playerDAO = new PlayerDAOImpl();

    @Override
    public boolean validatePlayer(PlayerDetailsDTO playerDetailsDTO) throws DataAlreadyPresentException {
        boolean validatePlayer = true;
        if (playerDetailsDTO.getPlayerName() == null || playerDetailsDTO.getPlayerType().equals("")) {
            validatePlayer = false;
        } else if (String.valueOf(playerDetailsDTO.getAge()).equals("") || playerDetailsDTO.getAge() < 12) {
            validatePlayer = false;
        } else if (playerDetailsDTO.getPlayerType() == null || playerDetailsDTO.getPlayerType().equals("")) {
            validatePlayer = false;
        } else if (playerDetailsDTO.getState() == null || playerDetailsDTO.getState().equals("")) {
            validatePlayer = false;
        }
//        else if (playerDetailsDTO.getBattingAvg()<20.0 ) {
//            validatePlayer=false;
//        }
//        else if (playerDetailsDTO.getBowlingAvg()<15.0 ){
//            validatePlayer=false;
//        } else if (playerDetailsDTO.getStumps()<10|| playerDetailsDTO.getStumps()==0.0) {
//            validatePlayer=false;
//        }

        if (validatePlayer) {
            System.out.println("all the field is validate and ready to send DAO");
            if (!playerDAO.nameCheck(playerDetailsDTO)) {
                validatePlayer = playerDAO.savePlayer(playerDetailsDTO);
            } else {
                throw new DataAlreadyPresentException("Data is already present");
            }
        } else {
            //exception
        }
        return validatePlayer;
    }

    @Override

    public Optional<SearchDTO> validateEmail(SearchDTO searchDTO)
            throws DataInvalidException {

        boolean isInvalid = false;

        if (searchDTO.getEmail() == null || searchDTO.getEmail().length() < 10) {
            isInvalid = true;
        }
        if (isInvalid) {
            throw new DataInvalidException("Email is Invalid");
        } else {
            System.out.println("email is valid sending to dao");

            Optional<SearchDTO> optional=playerDAO.searchByEmail(searchDTO);
            System.out.println("getting optional form DAO");

           return optional;
        }

    }

    @Override
    public List<PlayerDetailsDTO> getPlayer(PlayerTypeDTO playerTypeDTO) {
        boolean isPlayerInfoValid = true;
        if(playerTypeDTO.getPlayerType()==null || playerTypeDTO.getPlayerType()==""){
            isPlayerInfoValid=false;
        } else if (playerTypeDTO.getBattingAvg()<0.0 ) {
            isPlayerInfoValid=false;
        } else if (playerTypeDTO.getBowlingAvg()<0.0) {
            isPlayerInfoValid=false;
        } else if (playerTypeDTO.getNoOfStumps()<0) {
            isPlayerInfoValid=false;
        }
        if(isPlayerInfoValid){
           List<PlayerDetailsDTO> list = playerDAO.getPlayerByTypeAndAvg(playerTypeDTO);
            System.out.println(list+"list from service");
           return list;
        }else {
            throw new DataInvalidException("Player type or entered data is not valid");
        }
    }
}
