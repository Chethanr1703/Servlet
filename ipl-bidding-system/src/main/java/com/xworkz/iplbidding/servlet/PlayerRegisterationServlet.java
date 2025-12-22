package com.xworkz.iplbidding.servlet;

import com.xworkz.iplbidding.dto.PlayerDetailsDTO;
import com.xworkz.iplbidding.service.PlayerService;
import com.xworkz.iplbidding.service.impl.PlayerServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(value = "/register",loadOnStartup = 1)
public class PlayerRegisterationServlet extends HttpServlet {

    PlayerService playerService = new PlayerServiceImpl();

    public PlayerRegisterationServlet() {
        System.out.println("PlayerRegisterationServlet object is created");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String playerName = req.getParameter("playerName");
        String age = req.getParameter("age");
        String playerType = req.getParameter("playerType");
        String state = req.getParameter("state");
        String battingAvg = req.getParameter("battingAvg");
        String bowlingAvg = req.getParameter("bowlingAvg");
        String stumps = req.getParameter("stumps");

        PlayerDetailsDTO playerDetailsDTO = new PlayerDetailsDTO(playerName,Integer.parseInt(age),playerType,state,Double.parseDouble(battingAvg),Double.parseDouble(bowlingAvg),Integer.parseInt(stumps));

        System.out.println(playerDetailsDTO);
        System.out.println("Sending dto to service");
          boolean isValid =  playerService.validatePlayer(playerDetailsDTO);
        if(isValid){
            req.setAttribute("playerDTO",playerDetailsDTO);
            req.setAttribute("Success","All Data is Valid");
            req.getRequestDispatcher("PlayerRegisterationResult.jsp").forward(req,resp);
        }else {
            req.setAttribute("fail","Data is Invalid");
            req.getRequestDispatcher("index.jsp").forward(req,resp);
        }

    }
}
