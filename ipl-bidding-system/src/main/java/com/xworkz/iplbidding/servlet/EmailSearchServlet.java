package com.xworkz.iplbidding.servlet;

import com.xworkz.iplbidding.dto.SearchDTO;
import com.xworkz.iplbidding.service.PlayerService;
import com.xworkz.iplbidding.service.impl.PlayerServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Optional;

@WebServlet(urlPatterns = "/searchEmail", loadOnStartup = 1)



public class EmailSearchServlet extends HttpServlet {

    PlayerService playerService = new PlayerServiceImpl();

    public EmailSearchServlet(){
        System.out.println("Email SearchServlet object is created");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String email=req.getParameter("email");


        SearchDTO searchDTO = new SearchDTO(email);

        System.out.println("sending email to service");
        searchDTO.setEmail(email);
       Optional<SearchDTO> searchDTO1 =playerService.validateEmail(searchDTO);

       req.setAttribute("company",searchDTO1.get());
        req.getRequestDispatcher("GetPlayer.jsp").forward(req,resp);

    }
}
