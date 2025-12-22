package com.xworkz.iplbidding.servlet;

import com.xworkz.iplbidding.dao.PlayerDAO;
import com.xworkz.iplbidding.dao.impl.PlayerDAOImpl;
import com.xworkz.iplbidding.dto.PlayerDetailsDTO;
import com.xworkz.iplbidding.dto.PlayerTypeDTO;
import com.xworkz.iplbidding.exception.DataInvalidException;
import com.xworkz.iplbidding.service.PlayerService;
import com.xworkz.iplbidding.service.impl.PlayerServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(value = "/getPlayerList" ,loadOnStartup = 1)

public class GetPlayerListServlet extends HttpServlet {

    PlayerService playerService = new PlayerServiceImpl();

    public GetPlayerListServlet(){
        System.out.println("Get player list Object is create");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String playertype= req.getParameter("playerType");
        String avg = req.getParameter("Avg");

        PlayerTypeDTO playerTypeDTO = new PlayerTypeDTO(playertype,Double.parseDouble(avg));

        System.out.println(playerTypeDTO);

        List<PlayerDetailsDTO> getPlayerForAuction = playerService.getPlayer(playerTypeDTO);

        if(getPlayerForAuction!=null){
            System.out.println("mapping started");
            req.setAttribute("Players",getPlayerForAuction);

            req.getRequestDispatcher("Auction.jsp").forward(req,resp);
            System.out.println("mapping ended");
        }else {
            throw new DataInvalidException("player are not available");
        }

    }
}
