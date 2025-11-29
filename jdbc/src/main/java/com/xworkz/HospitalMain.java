package com.xworkz;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class HospitalMain {
    public static void main(String[] args) {
        String url ="jdbc:mysql://localhost:3306/jdbc";
        String userId = "root";
        String password="Chethan17@08";

        try {
           Connection connection = DriverManager.getConnection(url,userId,password);
       Statement  statement=connection.createStatement();

        System.out.println("Inserting Started");


        String insert = "INSERT INTO Hospital ( hospital_id,hospital_name, location, established_year, type, capacity, specialization, contact_number, email, rating\n" + ") VALUES\n" +
                "(1,'City Care Hospital','Mumbai',1998,'Private',250,'Multispeciality','9823456710','info@citycare.com',4.5),\n" +
                "(2,'Sunshine Medical Center','Delhi',2005,'Private',180,'Cardiology','9812345690','contact@sunshinehospital.com',4.2),\n" +
                "(3,'Green Valley Hospital','Chennai',1992,'Government',500,'General Medicine','9874563210','support@greenvalley.gov',4.0),\n" +
                "(4,'Lotus Healthcare','Bangalore',2010,'Private',300,'Neurology','9988776655','services@lotushealth.com',4.6),\n" +
                "(5,'Apollo Life Hospital','Hyderabad',2001,'Private',650,'Multispeciality','9654321789','admin@apollolife.com',4.8),\n" +
                "(6,'Shree Balaji Hospital','Pune',1995,'Trust',220,'Orthopedics','9845612398','help@balajihospital.org',4.3),\n" +
                "(7,'National Health Institute','Kolkata',1980,'Government',1200,'Emergency and Trauma','9123457689','contact@nhikolkata.gov',4.1),\n" +
                "(8,'Mother Teresa Hospital','Goa',2008,'Trust',140,'Gynecology','9087654321','info@mtheresahp.org',4.4),\n" +
                "(9,'Sai Ram Hospital','Nagpur',2014,'Private',170,'Dermatology','9856743201','contact@sairamhealth.com',4.0),\n" +
                "(10,'People’s Care Hospital','Lucknow',1999,'Government',860,'Multispeciality','9988001122','peoplecare@gov.in',3.9),\n" +
                "(11,'Fortis Medical Hub','Chandigarh',2011,'Private',700,'Multispeciality','9797979797','info@fortishub.com',4.7),\n" +
                "(12,'Hopewell Hospital','Indore',2006,'Private',260,'Pediatrics','9898981122','care@hopewellhospital.com',4.3),\n" +
                "(13,'LifeLine Hospital','Surat',2017,'Private',180,'ENT','9776654322','support@lifelinehealth.com',4.1),\n" +
                "(14,'New Era Hospital','Guwahati',2019,'Private',220,'Critical Care','9864321980','info@newerahospital.com',4.6),\n" +
                "(15,'Unity Health Center','Patna',2003,'Government',900,'General Surgery','9333344556','contact@unityhealth.in',4.0),\n" +
                "(16,'Cure & Care Hospital','Mangalore',2010,'Private',210,'Cardiology','9876501234','care@cureandcare.com',4.5),\n" +
                "(17,'Grace Hospital','Mysore',2015,'Trust',120,'Psychiatry','9753108642','info@gracehospital.org',4.2),\n" +
                "(18,'MaxLife Healthcare','Noida',2012,'Private',400,'Multispeciality','9900223344','help@maxlife.com',4.6),\n" +
                "(19,'Global Health Institute','Bhopal',1990,'Government',1500,'General Medicine','9463728192','info@ghi.gov.in',4.3),\n" +
                "(20,'Healing Hands Hospital','Vadodara',2018,'Private',130,'Orthopedics','8899776622','info@healinghands.com',4.4),\n" +
                "(21,'Aster Prime Hospital','Visakhapatnam',2007,'Private',500,'Cardiology','9877634521','prime@asterhealth.com',4.7),\n" +
                "(22,'CarePlus Children Hospital','Jaipur',2016,'Private',90,'Pediatrics','9555678900','contact@carepluskids.com',4.5),\n" +
                "(23,'Royal Oak Hospital','Amritsar',2009,'Private',230,'Urology','9867452309','support@royaloak.org',4.2),\n" +
                "(24,'Omkar Hospital','Ranchi',1998,'Trust',180,'General Medicine','9988211323','info@omkarhospital.org',4.1),\n" +
                "(25,'Star City Hospital','Coimbatore',2020,'Private',260,'Pulmonology','9666654321','contact@starcityhealth.com',4.6),\n" +
                "(26,'Unity Trauma Center','Hubli',2014,'Government',350,'Trauma Care','7889900123','unitytrauma@gov.in',4.2),\n" +
                "(27,'Crystal Heart Hospital','Madurai',2011,'Private',140,'Cardiology','9871234567','info@crystalheart.in',4.5),\n" +
                "(28,'Medicity Super Speciality','Trivandrum',2004,'Private',1000,'Multispeciality','9201345678','support@medicity.in',4.7),\n" +
                "(29,'Sri Krishna Hospital','Udupi',1996,'Trust',200,'General Medicine','9487654321','help@krishnahospital.org',4.0),\n" +
                "(30,'Faith Hospital','Raipur',2013,'Private',150,'Dermatology','9988772211','faith@healthcare.com',4.1),\n" +
                "(31,'Apex Hospital','Kolhapur',2005,'Private',450,'General Surgery','9321456789','info@apexhospital.com',4.4),\n" +
                "(32,'BlueCross Health Center','Jodhpur',2018,'Private',210,'Multispeciality','9555123489','support@bluecross.in',4.5),\n" +
                "(33,'MetroMed Hospital','Warangal',2017,'Private',260,'Neurology','9000012345','care@metromed.in',4.3),\n" +
                "(34,'Silver Oak Cancer Institute','Ahmedabad',2002,'Trust',320,'Oncology','9323232323','info@silveroakcancer.org',4.6),\n" +
                "(35,'Angel Women Hospital','Faridabad',2019,'Private',110,'Gynecology','9666584930','contact@angelwomen.com',4.5),\n" +
                "(36,'LifeCare Cardio Center','Guntur',2010,'Trust',180,'Cardiology','9483720102','support@lifecarecardio.org',4.4),\n" +
                "(37,'Sunrise Specialty Hospital','Tirupati',2015,'Private',240,'ENT','8367890102','help@sunrisehospital.in',4.2),\n"+
            "(38,'MotherCare Maternity','Salem',2020,'Private',130,'Gynecology','9777734561','info@mothercare.org',4.5),\n"+
            "(39,'HealthyLife Hospital','Belgaum',2011,'Private',200,'General Medicine','9002245566','contact@healthylife.com',4.0),\n"+
            "(40,'St. John Medical Center','Kochi',1997,'Trust',600,'General Surgery','9870012345','sjmc@health.org',4.6),\n"+
            "(41,'Hope Cancer Hospital','Nashik',2012,'Private',350,'Oncology','9922445566','care@hopecancer.in',4.4),\n"+
            "(42,'Jeevan Jyoti Hospital','Varanasi',1993,'Trust',300,'General Medicine','9456781234','help@jeevanjyoti.org',4.1),\n"+
            "(43,'Rainbow Children Hospital','Hyderabad',2016,'Private',400,'Pediatrics','7609321789','info@rainbowkids.com',4.7),\n"+
            "(44,'Trinity Neuro Hospital','Bhubaneswar',2018,'Private',210,'Neurology','8263719201','care@trinityneuro.in',4.5),\n"+
            "(45,'Vivekananda Health Mission','Dehradun',2000,'Government',950,'Multispeciality','9817789901','vhmission@gov.in',4.2),\n"+
            "(46,'NewLife Kidney Center','Kanpur',2013,'Private',150,'Nephrology','9321876543','info@newlifekidney.com',4.3),\n"+
            "(47,'Crescent Ortho Hospital','Shillong',2019,'Private',120,'Orthopedics','9678219001','contact@crescentortho.in',4.4),\n"+
            "(48,'Island Medical Center','Port Blair',2005,'Government',500,'Trauma & Emergency','9865123400','imc@gov.in',4.1),\n"+
            "(49,'Wellness World Hospital','Haridwar',2021,'Private',160,'General Medicine','9345678901','info@wellnessworld.in',4.6),\n"+
            "(50,'Prime Heart Care','Agra',2010,'Private',220,'Cardiology','9897654321','admin@primeheart.in',4.5),\n"+
            "(51,'Royal Care Hospital','Rajkot',2014,'Private',240,'Multispeciality','9911778899','support@royalcare.in',4.4)\n";

//            int rowEffect = statement.executeUpdate(insert);
//            System.out.println("Rows Effected are   -->   "+rowEffect);

            System.out.println("inserting stoped");

            System.out.println("updating started");

            String update = "UPDATE HOSPITAL SET hospital_name ='SANJAY GANDHI ' where hospital_id = 1";
            int u1 = statement.executeUpdate(update);
            System.out.println("updating u1 --"+u1);

            String update1 = "UPDATE HOSPITAL SET location ='BENGALURU' where hospital_name ='SANJAY GANDHI ' ";
            int u2 = statement.executeUpdate(update1);
            System.out.println("updating u1 --"+u2);

            System.out.println("updating ended");
            System.out.println("Deleting started");
            String delete = "DELETE FROM HOSPITAL WHERE HOSPITAL_ID = 51";
            int d1 = statement.executeUpdate(delete);
            System.out.println("Delete using deleteeee  ---"+d1);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
