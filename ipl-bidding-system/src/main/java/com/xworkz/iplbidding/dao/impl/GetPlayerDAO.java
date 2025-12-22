//package com.xworkz.iplbidding.dao.impl;
//
//import com.xworkz.iplbidding.constant.DBConstant;
//import com.xworkz.iplbidding.dao.PlayerDAO;
//import com.xworkz.iplbidding.dto.PlayerDetailsDTO;
//import com.xworkz.iplbidding.dto.PlayerTypeDTO;
//import com.xworkz.iplbidding.dto.SearchDTO;
//import lombok.SneakyThrows;
//
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.util.ArrayList;
//import java.util.Collections;
//import java.util.List;
//import java.util.Optional;
//
//public class GetPlayerDAO implements PlayerDAO {
//    @Override
//    public boolean savePlayer(PlayerDetailsDTO playerDetailsDTO) {
//        return false;
//    }
//
//    @Override
//    public boolean nameCheck(PlayerDetailsDTO playerDetailsDTO) {
//        return false;
//    }
//
//    @Override
//    public Optional<SearchDTO> searchByEmail(SearchDTO searchDTO) {
//        return Optional.empty();
//    }
//
//    @SneakyThrows
//    @Override
//    public List<PlayerDetailsDTO> getPlayerByTypeAndAvg(PlayerTypeDTO playerTypeDTO) {
//        Class.forName("com.mysql.cj.jdbc.Driver");
//
//        List<PlayerDetailsDTO> batterlist = new ArrayList<>();
//
//
//            String battersearch ="select * from playerRegister where playerType = '?' AND battingAvg >=?  and bowlingAvg>=? and noOfStumps >=?";
//
//            try (Connection connection = DriverManager.getConnection(
//                    DBConstant.URL.getProperties(), DBConstant.USERNAME.getProperties(), DBConstant.PASSWORD.getProperties());
//                 PreparedStatement preparedStatement = connection.prepareStatement(battersearch)) {
//
//
//                PlayerDetailsDTO playerDetailsDTO = new PlayerDetailsDTO();
//
//                preparedStatement.setDouble(1, playerDetailsDTO.getBattingAvg());
//                ResultSet battingRS = preparedStatement.executeQuery();
//                while (battingRS.next()) {
//                    String name = battingRS.getString(playerDetailsDTO.getPlayerName());
//                    Integer age = battingRS.getInt(playerDetailsDTO.getAge());
//                    String playerType = battingRS.getString(playerDetailsDTO.getPlayerType());
//                    String state = battingRS.getString(playerDetailsDTO.getState());
//                    double avg = battingRS.getDouble(String.valueOf(playerDetailsDTO.getBattingAvg()));
//
//                    PlayerDetailsDTO playerDetailsDTO1 = new PlayerDetailsDTO(name, age, playerType, state, avg);
//                    batterlist.add(playerDetailsDTO1);
//                    System.out.println(batterlist);
//                }
//            }
//
//            return Collections.emptyList();
//        }
//        return batterlist;
//    }
//}
