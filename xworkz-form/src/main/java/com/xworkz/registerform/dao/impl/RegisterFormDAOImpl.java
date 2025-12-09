package com.xworkz.registerform.dao.impl;

import com.xworkz.registerform.constant.DBConstant;
import com.xworkz.registerform.dao.RegisterFormDAO;
import com.xworkz.registerform.dto.FormDTO;
import lombok.SneakyThrows;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Optional;

public class RegisterFormDAOImpl implements RegisterFormDAO {

    @Override
    @SneakyThrows
    public void save(FormDTO formDTO) {

        Class.forName("com.mysql.cj.jdbc.Driver");
        String insert = "Insert into XworkzRegisterForm(FullName,Phone_no,email,USN,Qualification,branch,YOP) values (?,?,?,?,?,?,?)";

        try (Connection connection = DriverManager.getConnection(DBConstant.URL.getPropertis(), DBConstant.USERNAME.getPropertis(), DBConstant.PASSWORD.getPropertis());
             PreparedStatement preparedStatement = connection.prepareStatement(insert)) {

            preparedStatement.setString(1, formDTO.getName());
            preparedStatement.setLong(2, formDTO.getPhoneNumber());
            preparedStatement.setString(3, formDTO.getEmail());
            preparedStatement.setString(4, formDTO.getUsn());
            preparedStatement.setString(5, formDTO.getQualification());
            preparedStatement.setString(6, formDTO.getStream());
            preparedStatement.setInt(7, formDTO.getYearOfPassing());

            preparedStatement.executeUpdate();
            System.out.println(formDTO);


            String fetch = "SELECT * from XworkzRegisterForm";
            preparedStatement.executeQuery(fetch);
            ResultSet resultSet = preparedStatement.getResultSet();
            while (resultSet.next()) {
                System.out.println(
                        resultSet.getString(1) + "   " +
                                resultSet.getLong(2) + "   " +
                                resultSet.getString(3) + "   " +
                                resultSet.getString(4) + "   " +
                                resultSet.getString(5) + "   " +
                                resultSet.getString(6) + "   " +
                                resultSet.getString(7));
            }

        }

    }

    @SneakyThrows
    public boolean emailAndUSNCheck(FormDTO formDTO) {
        boolean isPresent = false;
        Class.forName("com.mysql.cj.jdbc.Driver");
        String checkUsn = "SELECT 1 FROM  XworkzRegisterForm where email= ? AND usn =?";

        try (Connection connection1 = DriverManager.getConnection(DBConstant.URL.getPropertis(), DBConstant.USERNAME.getPropertis(), DBConstant.PASSWORD.getPropertis());
             PreparedStatement preparedStatement = connection1.prepareStatement(checkUsn)) {
            preparedStatement.setString(1, formDTO.getEmail());
            preparedStatement.setString(2, formDTO.getUsn());

            System.out.println("Checking the Duplicate email or usn");
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                isPresent = true;
            }
        }

        return isPresent;
    }

    @Override
    @SneakyThrows
    public Optional<FormDTO> searchByUSN(String usn) {
        String searchByUSN = "SELECT * From XworkzRegisterForm where usn =?";
        System.out.println("Search by USN   :" + searchByUSN);
        Class.forName("com.mysql.cj.jdbc.Driver");
        try (Connection connection = DriverManager.getConnection(DBConstant.URL.getPropertis(), DBConstant.USERNAME.getPropertis(), DBConstant.PASSWORD.getPropertis());
             PreparedStatement statement = connection.prepareStatement(searchByUSN)) {
            System.out.println("Exceuting Search query");
            statement.setString(1, usn);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {

                String name = resultSet.getString(1);
                Long phoneNo = resultSet.getLong(2);
                String email = resultSet.getString(3);
                String usn1 = resultSet.getString(4);
                String qualification = resultSet.getString(5);
                String stream = resultSet.getString(6);
                Integer yop = resultSet.getInt(7);

                FormDTO formDTO = new FormDTO(name,phoneNo,email,usn1,qualification,stream,yop);

                System.out.println("FormDTO from DataBase  :"+formDTO);

                return Optional.of(formDTO);

            }
        }
        System.out.println("Result not found");
        return RegisterFormDAO.super.searchByUSN(usn);
    }


}
