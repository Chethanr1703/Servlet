package com.xworkz.iplbidding.dao.impl;

import com.xworkz.iplbidding.constant.DBConstant;
import com.xworkz.iplbidding.dao.PlayerDAO;
import com.xworkz.iplbidding.dto.PlayerDetailsDTO;
import com.xworkz.iplbidding.dto.PlayerTypeDTO;
import com.xworkz.iplbidding.dto.SearchDTO;
import lombok.SneakyThrows;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class PlayerDAOImpl implements PlayerDAO {
    @SneakyThrows
    @Override
    public boolean savePlayer(PlayerDetailsDTO playerDetailsDTO) {
        boolean isSaved = false;

        Class.forName("com.mysql.cj.jdbc.Driver");

        String insert = "insert into PlayerRegister(playerName,age,playerType,state,battingAvg,bowlingAvg,noOfStumps) values (?,?,?,?,?,?,?)";
        try (Connection connection = DriverManager.getConnection(DBConstant.URL.getProperties(), DBConstant.USERNAME.getProperties(), DBConstant.PASSWORD.getProperties());
             PreparedStatement preparedStatement = connection.prepareStatement(insert)) {
            preparedStatement.setString(1, playerDetailsDTO.getPlayerName());
            preparedStatement.setInt(2, playerDetailsDTO.getAge());
            preparedStatement.setString(3, playerDetailsDTO.getPlayerType());
            preparedStatement.setString(4, playerDetailsDTO.getState());
            preparedStatement.setDouble(5, playerDetailsDTO.getBattingAvg());
            preparedStatement.setDouble(6, playerDetailsDTO.getBowlingAvg());
            preparedStatement.setInt(7, playerDetailsDTO.getStumps());

            int rowEffected = preparedStatement.executeUpdate();
            if (rowEffected < 0) {
                isSaved = false;
            } else {
                isSaved = true;
            }
        }
        return isSaved;
    }

    @Override
    @SneakyThrows
    public boolean nameCheck(PlayerDetailsDTO playerDetailsDTO) {
        boolean isPresent = false;

        Class.forName("com.mysql.cj.jdbc.Driver");

        String checkQuery = "SELECT 1 FROM PlayerRegister WHERE playerName = ?";

        try (Connection connection = DriverManager.getConnection(
                DBConstant.URL.getProperties(), DBConstant.USERNAME.getProperties(), DBConstant.PASSWORD.getProperties());
             PreparedStatement preparedStatement = connection.prepareStatement(checkQuery)) {

            preparedStatement.setString(1, playerDetailsDTO.getPlayerName());

            ResultSet rs = preparedStatement.executeQuery();
            if (rs.next()) {
                isPresent = true;
            }
        }
        return isPresent;
    }

    @SneakyThrows
    @Override
    public Optional<SearchDTO> searchByEmail(SearchDTO searchDTO) {
        Class.forName("com.mysql.cj.jdbc.Driver");

        String getCompany = "SELECT * FROM bidingTeam WHERE companyEmail = ?;";


        try (Connection connection = DriverManager.getConnection(
                DBConstant.URL.getProperties(), DBConstant.USERNAME.getProperties(), DBConstant.PASSWORD.getProperties());
             PreparedStatement preparedStatement = connection.prepareStatement(getCompany)) {

            preparedStatement.setString(1, searchDTO.getEmail());

            ResultSet rs = preparedStatement.executeQuery();
            if (rs.next()) {
                String email = rs.getString(2);
                String company = rs.getString(3);

                SearchDTO searchDTO1 = new SearchDTO(email, company);
                System.out.println(searchDTO1);
                return Optional.of(searchDTO1);
            }

        }
        System.out.println("Result Not Found");
        return Optional.empty();
    }

    @SneakyThrows
    @Override
    public List<PlayerDetailsDTO> getPlayerByTypeAndAvg(PlayerTypeDTO playerTypeDTO) {
        Class.forName("com.mysql.cj.jdbc.Driver");
        System.out.println("entering DAO to get player");

        List<PlayerDetailsDTO> playerList = new ArrayList<>();


            String playerSearch = "select * from PlayerRegister where playerType = ? AND battingAvg >=?  and bowlingAvg>= ? and noOfStumps >=?";

            try (Connection connection = DriverManager.getConnection(
                    DBConstant.URL.getProperties(), DBConstant.USERNAME.getProperties(), DBConstant.PASSWORD.getProperties());
                 PreparedStatement preparedStatement = connection.prepareStatement(playerSearch)) {


                preparedStatement.setString(1, playerTypeDTO.getPlayerType());
                preparedStatement.setDouble(2, playerTypeDTO.getBattingAvg());
                preparedStatement.setDouble(3, playerTypeDTO.getBowlingAvg());
                preparedStatement.setInt(4, playerTypeDTO.getNoOfStumps());



                ResultSet playerRS = preparedStatement.executeQuery();
                System.out.println(playerRS);
                while (playerRS.next()) {
                    String name = playerRS.getString(2);
                    Integer age = playerRS.getInt(3);
                    String playerType = playerRS.getString(4);
                    String state = playerRS.getString(5);
                    double batAvg = playerRS.getDouble(6);
                    double bowlAvg = playerRS.getDouble(7);
                    int noOfStumps = playerRS.getInt(8);

                    PlayerDetailsDTO playerDetailsDTO1 = new PlayerDetailsDTO(name, age, playerType, state, batAvg,bowlAvg,noOfStumps);
                    playerList.add(playerDetailsDTO1);
                }

                System.out.println(playerList);
                return playerList;
            }


        }

    }









