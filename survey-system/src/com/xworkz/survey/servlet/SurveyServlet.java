package com.xworkz.survey.servlet;

import com.xworkz.survey.dto.SurveyFormDTO;
import com.xworkz.survey.exception.DataInvalidException;
import com.xworkz.survey.service.SurveyService;
import com.xworkz.survey.service.impl.SurveyServiceImpl;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(urlPatterns = "/survey",loadOnStartup = 1)
public class SurveyServlet extends HttpServlet {

    public SurveyServlet() {
        System.out.println("Survey servlet is created");
    }

    private SurveyService service = new SurveyServiceImpl();
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        String age = req.getParameter("age");
        String dob = req.getParameter("dob");
        String nativePlace = req.getParameter("nativePlace");
        String motherTongue = req.getParameter("motherTongue");
        String complexion = req.getParameter("complexion");

        String mobile = req.getParameter("mobile");
        String email = req.getParameter("email");

        String aadhaar = req.getParameter("aadhaar");
        String pan = req.getParameter("pan");
        String voterId = req.getParameter("voterId");
        String passport = req.getParameter("passport");
        String ration = req.getParameter("ration");

        String fatherName = req.getParameter("fatherName");
        String motherName = req.getParameter("motherName");
        String married = req.getParameter("married");
        String spouseName = req.getParameter("spouseName");
        String children = req.getParameter("children");
        String familyMembers = req.getParameter("familyMembers");

        String education = req.getParameter("education");
        String occupation = req.getParameter("occupation");
        String income = req.getParameter("income");
        String govEmployee = req.getParameter("government");

        String height = req.getParameter("height");
        String weight = req.getParameter("weight");
        String bloodGroup = req.getParameter("bloodGroup");
        String diseases = req.getParameter("diseases");
        String disabled = req.getParameter("disable");

        String bikeNumber = req.getParameter("bikeNumber");
        String carNumber = req.getParameter("carNumber");
        String cycleCount = req.getParameter("cycleCount");

        String landAcres = req.getParameter("landAcres");
        String totalSites = req.getParameter("totalSites");
        String rtcNumber = req.getParameter("rtcNumber");
        String taxesPaid = req.getParameter("tax");

        String bankAccount = req.getParameter("bankAccount");
        String insuranceCompany = req.getParameter("insuranceCompany");
        String insuranceNo = req.getParameter("insuranceNo");
        String loanNo = req.getParameter("loanNo");
        String loanBalance = req.getParameter("loanBalance");
        String loanType = req.getParameter("loanType");
        String shareHolding = req.getParameter("shareHolding");

        String laptopModel = req.getParameter("laptopModel");
        String tvModel = req.getParameter("tvModel");
        String shoeCount = req.getParameter("shoeCount");
        String shoeSize = req.getParameter("shoeSize");
        String electricityBill = req.getParameter("electricityBill");
        String waterBill = req.getParameter("waterBill");
        String buildingOwner = req.getParameter("buildingOwner");
        String friends = req.getParameter("friends");

        String crop = req.getParameter("crop");
        String goldGrams = req.getParameter("goldGrams");
        String silverGrams = req.getParameter("silverGrams");
        String petName = req.getParameter("petName");
        String cowCount = req.getParameter("cowCount");

        SurveyFormDTO surveyFormDTO = new SurveyFormDTO(name,Integer.parseInt(age),dob,nativePlace,motherTongue,complexion,Long.parseLong(mobile),email,Long.parseLong(aadhaar),pan,voterId,passport,ration,fatherName,motherName,married,spouseName,Integer.parseInt(children), Integer.parseInt(familyMembers),education,occupation,Double.parseDouble(income),govEmployee,Integer.parseInt(height),Integer.parseInt(weight),bloodGroup,diseases,disabled,bikeNumber,carNumber,Integer.parseInt(cycleCount),Integer.parseInt(landAcres),Integer.parseInt(totalSites),Integer.parseInt(rtcNumber),taxesPaid,bankAccount,insuranceCompany,insuranceNo,loanNo,Double.parseDouble(loanBalance),loanType,shareHolding,laptopModel,tvModel,Integer.parseInt(shoeCount),Integer.parseInt(shoeSize),electricityBill,waterBill,buildingOwner,friends,crop,Integer.parseInt(goldGrams),Integer.parseInt(silverGrams),petName,Integer.parseInt(cowCount));
        System.out.println(surveyFormDTO);


        try{

        service.validateAndSave(surveyFormDTO);

        req.setAttribute("Name",name);
        req.setAttribute("Age", age);
        req.setAttribute("Dob", dob);
        req.setAttribute("NativePlace", nativePlace);
        req.setAttribute("MotherTongue", motherTongue);
        req.setAttribute("Complexion", complexion);

        req.setAttribute("Mobile", mobile);
        req.setAttribute("Email", email);

        req.setAttribute("Aadhaar", aadhaar);
        req.setAttribute("Pan", pan);
        req.setAttribute("VoterId", voterId);
        req.setAttribute("Passport", passport);
        req.setAttribute("Ration", ration);

        req.setAttribute("FatherName", fatherName);
        req.setAttribute("MotherName", motherName);
        req.setAttribute("Married", married);
        req.setAttribute("SpouseName", spouseName);
        req.setAttribute("Children", children);
        req.setAttribute("FamilyMembers", familyMembers);

        req.setAttribute("Education", education);
        req.setAttribute("Occupation", occupation);
        req.setAttribute("Income", income);
        req.setAttribute("GovEmployee", govEmployee);

        req.setAttribute("Height", height);
        req.setAttribute("Weight", weight);
        req.setAttribute("BloodGroup", bloodGroup);
        req.setAttribute("Diseases", diseases);
        req.setAttribute("Disabled", disabled);

        req.setAttribute("BikeNumber", bikeNumber);
        req.setAttribute("CarNumber", carNumber);
        req.setAttribute("CycleCount", cycleCount);

        req.setAttribute("LandAcres", landAcres);
        req.setAttribute("TotalSites", totalSites);
        req.setAttribute("RtcNumber", rtcNumber);
        req.setAttribute("TaxesPaid", taxesPaid);

        req.setAttribute("BankAccount", bankAccount);
        req.setAttribute("InsuranceCompany", insuranceCompany);
        req.setAttribute("InsuranceNo", insuranceNo);
        req.setAttribute("LoanNo", loanNo);
        req.setAttribute("LoanBalance", loanBalance);
        req.setAttribute("LoanType", loanType);
        req.setAttribute("ShareHolding", shareHolding);

        req.setAttribute("LaptopModel", laptopModel);
        req.setAttribute("TvModel", tvModel);
        req.setAttribute("ShoeCount", shoeCount);
        req.setAttribute("ShoeSize", shoeSize);
        req.setAttribute("ElectricityBill", electricityBill);
        req.setAttribute("WaterBill", waterBill);
        req.setAttribute("BuildingOwner", buildingOwner);
        req.setAttribute("Friends", friends);

        req.setAttribute("Crop", crop);
        req.setAttribute("GoldGrams", goldGrams);
        req.setAttribute("SilverGrams", silverGrams);
        req.setAttribute("PetName", petName);
        req.setAttribute("CowCount", cowCount);

            req.setAttribute("DataValid", "the given data is valid and it is  stored");;
            System.out.println("Running try block");

        }catch (DataInvalidException e) {
            System.out.println("Running catch block");
            req.setAttribute("DataInvalid","the given data is invalid and it is not stored");
        }


        RequestDispatcher requestDispatcher = req.getRequestDispatcher("SurveyResult.jsp");

       requestDispatcher.forward(req,resp);
    }
}
