package com.xworkz.dating.dao.impl;

import com.xworkz.dating.constant.DBConstant;
import com.xworkz.dating.dao.RegisterDAO;
import com.xworkz.dating.dto.FormDTO;
import lombok.SneakyThrows;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Optional;

public class RegisterDAOImpl implements RegisterDAO {

    @SneakyThrows
    @Override
    public void save(FormDTO formDTO) {
        Class.forName("com.mysql.cj.jdbc.Driver");

        String insert = "Insert into DatingForm (FullName,phoneNo,gender,age,email,location,typeOfRelation) values (?,?,?,?,?,?,?)";
        System.out.println("inserting data");

        try(Connection connection = DriverManager.getConnection(DBConstant.URL.getProperties(),DBConstant.USERNAME.getProperties(), DBConstant.PASSWORD.getProperties());
        PreparedStatement preparedStatement = connection.prepareStatement(insert)){
            preparedStatement.setString(1, formDTO.getName());
            preparedStatement.setLong(2,formDTO.getPhoneNo());
            preparedStatement.setString(3,formDTO.getGender());
            preparedStatement.setInt(4,formDTO.getAge());
            preparedStatement.setString(5,formDTO.getEmail());
            preparedStatement.setString(6, formDTO.getLocation());
            preparedStatement.setString(7, formDTO.getTypeOfRelation());
            preparedStatement.executeUpdate();
        }

    }

        @SneakyThrows
    @Override
    public boolean phoneNumberCheck(FormDTO formDTO) {
        boolean isPresent = false;
        Class.forName("com.mysql.cj.jdbc.Driver");
        String phoneNo = "SELECT 1 from DatingForm where phoneNo =?";

        try(Connection connection = DriverManager.getConnection(DBConstant.URL.getProperties(),DBConstant.USERNAME.getProperties(),DBConstant.PASSWORD.getProperties())
        ;PreparedStatement preparedStatement1 = connection.prepareStatement(phoneNo)){
            preparedStatement1.setLong(1,formDTO.getPhoneNo());

            System.out.println("Checking Duplicate");
            ResultSet resultSet =preparedStatement1.executeQuery();
            while (resultSet.next()){
                isPresent=true;
            }
        }

     return isPresent;
    }


    @Override
    @SneakyThrows

    public Optional<FormDTO> searchByPhoneNumber(long phoneNo){
        String searchByPhoneNo = "Select * from DatingForm where phoneNo =?";

        System.out.println("Searching Started in the database from DAO");
        Class.forName("com.mysql.cj.jdbc.Driver");

        try(Connection connection = DriverManager.getConnection(DBConstant.URL.getProperties(),DBConstant.USERNAME.getProperties(), DBConstant.PASSWORD.getProperties());
        PreparedStatement preparedStatement = connection.prepareStatement(searchByPhoneNo) ){
            preparedStatement.setLong(1,phoneNo);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                String name = resultSet.getString(2);
//                System.out.println(name);
                long phoneNumber = resultSet.getLong(3);
//                System.out.println(phoneNumber);
                String  gender = resultSet.getString(4);
//                System.out.println(gender);
                int age = resultSet.getInt(5);
//                System.out.println(age);
                String email = resultSet.getString(6);
//                System.out.println(email);
                String location = resultSet.getString(7);
//                System.out.println(location);
                String typeOfRelation = resultSet.getString(8);
//                System.out.println(typeOfRelation);

                FormDTO formDTO = new FormDTO(name,phoneNumber,gender,age,email,location,typeOfRelation);

                System.out.println("Form Dto from Database"+formDTO);

                return Optional.of(formDTO);
            }
        }
        System.out.println("Result Not Found");
        return RegisterDAO.super.searchByPhoneNumber(phoneNo);
    }

}

