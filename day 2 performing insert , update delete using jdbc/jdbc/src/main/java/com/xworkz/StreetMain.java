package com.xworkz;

import java.sql.*;

public class StreetMain {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/jdbc";
        String userId = "root";
        String password = "Chethan17@08";

        try {
            Connection connection = DriverManager.getConnection(url, userId, password);
            Statement statement = connection.createStatement();
            System.out.println("Inserting  started");
            String insert = " INSERT INTO Street (street_id, street_name, area, city, state, country, pin_code, street_type, length_km, number_of_houses, landmark, maintenance_authority, is_active) VALUES (101,'MG Road','Central Zone','Bangalore','Karnataka','India','560001','Commercial',3.50,120,'Brigade Road','BBMP',TRUE)," +
                    "(2,'Church Street','Central Zone','Bangalore','Karnataka','India','560001','Commercial',1.20,45,'Hard Rock Cafe','BBMP',TRUE)," +
                    "(3,'Jayanagar 4th Block','Jayanagar','Bangalore','Karnataka','India','560041','Residential',2.90,200,'Jayanagar Complex','BBMP',TRUE)," +
                    "(4,'BTM Layout 1st Stage','BTM','Bangalore','Karnataka','India','560076','Mixed',3.70,300,'BTM Lake','BBMP',TRUE)," +
                    "(5,'Bannerghatta Road','BG Road','Bangalore','Karnataka','India','560029','Highway',9.50,150,'IIM Bangalore','NHAI',TRUE)," +
                    "(6,'Sarjapur Main Road','Sarjapur','Bangalore','Karnataka','India','560102','Highway',7.80,210,'RGA Tech Park','NHAI',TRUE)," +
                    "(7,'Koramangala 5th Block','Koramangala','Bangalore','Karnataka','India','560034','Commercial',2.20,190,'Forum Mall','BBMP',TRUE)," +
                    "(8,'Whitefield Main Road','Whitefield','Bangalore','Karnataka','India','560066','Mixed',10.20,310,'ITPL','BBMP',TRUE)," +
                    "(9,'Indiranagar 100ft Road','Indiranagar','Bangalore','Karnataka','India','560038','Commercial',2.40,140,'Toit Pub','BBMP',TRUE)," +
                    "(10,'Richmond Road','Richmond Town','Bangalore','Karnataka','India','560025','Commercial',3.00,55,'Lifestyle Mall','BBMP',TRUE)," +
                    "(11,'Park Street','Midtown','Kolkata','West Bengal','India','700016','Commercial',3.10,110,'Park Hotel','KMC',TRUE)," +
                    "(12,'Salt Lake Sector V','SaltLake','Kolkata','West Bengal','India','700091','Commercial',5.50,300,'Tech Hub','KMC',TRUE)," +
                    "(13,'Esplanade Road','Esplanade','Kolkata','West Bengal','India','700069','Market',2.10,160,'New Market','KMC',TRUE)," +
                    "(14,'Howrah Station Road','Howrah','Kolkata','West Bengal','India','711101','Transport',1.80,70,'Howrah Junction','Railways',TRUE)," +
                    "(15,'VIP Road','LakeTown','Kolkata','West Bengal','India','700055','Highway',12.00,230,'Airport Junction','NHAI',TRUE)," +
                    "(16,'Ballygunge Circular Road','Ballygunge','Kolkata','West Bengal','India','700019','Residential',4.60,140,'Police Station','KMC',TRUE)," +
                    "(17,'Gariahat Road','Gariahat','Kolkata','West Bengal','India','700019','Market',6.20,260,'Gariahat Market','KMC',TRUE)," +
                    "(18,'Shyambazar Crossing','Shyambazar','Kolkata','West Bengal','India','700004','Market',1.40,65,'Five Point Circle','KMC',TRUE)," +
                    "(19,'Chandni Chowk Street','Chandni','Delhi','Delhi','India','110006','Market',1.70,200,'Red Fort','NDMC',TRUE)," +
                    "(20,'Saket Main Road','Saket','Delhi','Delhi','India','110017','Residential',4.10,180,'Select City Mall','NDMC',TRUE)," +
                    "(21,'Karol Bagh Road','Karol Bagh','Delhi','Delhi','India','110005','Market',3.80,350,'Gaffar Market','NDMC',TRUE)," +
                    "(22,'Connaught Circle','CP','Delhi','Delhi','India','110001','Commercial',2.30,100,'Central Park','NDMC',TRUE)," +
                    "(23,'Dwarka Sector 6 Road','Dwarka','Delhi','Delhi','India','110075','Residential',7.00,400,'Metro Station','DDA',TRUE)," +
                    "(24,'Rohini Sector 15 Road','Rohini','Delhi','Delhi','India','110085','Residential',5.90,330,'Adventure Island','DDA',TRUE)," +
                    "(25,'Model Town Main Street','Model Town','Delhi','Delhi','India','110009','Residential',3.50,160,'Community Center','NDMC',TRUE)," +
                    "(26,'Ashok Vihar Road','Ashok Vihar','Delhi','Delhi','India','110052','Residential',4.80,280,'Public Park','NDMC',TRUE)," +
                    "(27,'Anna Salai','T Nagar','Chennai','Tamil Nadu','India','600018','Commercial',8.40,180,'Express Avenue Mall','CMC',TRUE)," +
                    "(28,'OMR IT Expressway','Navalur','Chennai','Tamil Nadu','India','600130','Highway',22.50,140,'IT Corridor','NHAI',TRUE)," +
                    "(29,'Marina Beach Road','Marina','Chennai','Tamil Nadu','India','600005','Tourism',3.20,70,'Marina Beach','CMC',TRUE)," +
                    "(30,'Velachery Main Road','Velachery','Chennai','Tamil Nadu','India','600042','Mixed',6.30,210,'Phoenix Mall','CMC',TRUE)," +
                    "(31,'Pondy Bazaar Road','T Nagar','Chennai','Tamil Nadu','India','600017','Market',3.90,220,'Shopping Lane','CMC',TRUE)," +
                    "(32,'ECR Road','Injambakkam','Chennai','Tamil Nadu','India','600041','Highway',30.00,90,'Beach Resorts','NHAI',TRUE)," +
                    "(33,'FC Road','Shivaji Nagar','Pune','Maharashtra','India','411005','Commercial',2.90,130,'GoodLuck Cafe','PMC',TRUE)," +
                    "(34,'JM Road','Shivaji Nagar','Pune','Maharashtra','India','411004','Commercial',3.40,160,'Deccan Mall','PMC',TRUE)," +
                    "(35,'Hinjawadi Phase 1 Road','Hinjawadi','Pune','Maharashtra','India','411057','Commercial',10.50,300,'IT Park','MIDC',TRUE)," +
                    "(36,'Baner Road','Baner','Pune','Maharashtra','India','411045','Mixed',6.20,220,'Balewadi Stadium','PMC',TRUE)," +
                    "(37,'Satara Road','Bibwewadi','Pune','Maharashtra','India','411037','Highway',15.30,400,'Market Yard','PMC',TRUE)," +
                    "(38,'Lower Parel Street','Lower Parel','Mumbai','Maharashtra','India','400013','Commercial',2.50,90,'Phoenix Mall','BMC',TRUE)," +
                    "(39,'Marine Drive','Marine Lines','Mumbai','Maharashtra','India','400002','Tourism',3.60,40,'Queens Necklace','BMC',TRUE)," +
                    "(40,'Linking Road','Bandra','Mumbai','Maharashtra','India','400050','Market',6.70,190,'Hill Road Junction','BMC',TRUE)," +
                    "(41,'SV Road','Andheri West','Mumbai','Maharashtra','India','400053','Mixed',12.40,260,'Metro Station','BMC',TRUE)," +
                    "(42,'Colaba Causeway','Colaba','Mumbai','Maharashtra','India','400001','Market',1.90,100,'Gateway of India','BMC',TRUE)," +
                    "(43,'Electronic City Phase 1','E City','Bangalore','Karnataka','India','560100','IT Zone',9.80,350,'Infosys Campus','BBMP',TRUE)," +
                    "(44,'Hoodi Junction Road','Hoodi','Bangalore','Karnataka','India','560048','Residential',5.50,220,'Railway Crossing','BBMP',TRUE)," +
                    "(45,'Peenya Industrial Area','Peenya','Bangalore','Karnataka','India','560058','Industrial',12.90,90,'Bosch Factory','BBMP',TRUE)," +
                    "(46,'Thanisandra Main Road','Thanisandra','Bangalore','Karnataka','India','560077','Mixed',8.10,300,'Manyata Tech Park','BBMP',TRUE)," +
                    "(47,'Basavanagudi Bull Temple Road','Basavanagudi','Bangalore','Karnataka','India','560004','Religious',2.20,80,'Bull Temple','BBMP',TRUE)," +
                    "(48,'Malleswaram 8th Cross','Malleswaram','Bangalore','Karnataka','India','560003','Market',3.30,190,'Flower Market','BBMP',TRUE)," +
                    "(49,'Yelahanka New Town Road','Yelahanka','Bangalore','Karnataka','India','560064','Residential',11.20,260,'Air Force Station','BBMP',TRUE)," +
                    "(50,'KR Puram Bridge Road','KR Puram','Bangalore','Karnataka','India','560036','Transport',4.70,130,'Cable Bridge','BBMP',TRUE)";

//            int rowEffected = statement.executeUpdate(insert);
//            System.out.println("row effected are -->"+rowEffected);
            System.out.println("inserting ended");
            System.out.println("updating started");

            String update = "UPDATE Street SET Street_name ='Laggere main Road' where street_id =101";
            int u1 = statement.executeUpdate(update);
            System.out.println("update the u1 -->" + u1);

            String update1 = "UPDATE STREET SET street_type ='local' where street_name ='laggere main road'";
            int u2 = statement.executeUpdate(update1);
            System.out.println("update the u1 -->" + u2);

            System.out.println("update is ended");

            System.out.println("deleting started");
            String delete = "DELETE from Street  where street_id=101";
            int d1 = statement.executeUpdate(delete);
            System.out.println("deleting row affect  -->" + d1);

            String delete1 = "DELETE from Street  where street_id between 41 and 50";
            int d2 = statement.executeUpdate(delete1);
            System.out.println("No of rows affected by is   -->" + d2);

            System.out.println("delete is ended");
            System.out.println("----------------------------------------------------");
            System.out.println("fetching started");
            System.out.println("fetch all the rows");
            String fetch = "SELECT * from Street";
            ResultSet resultSet = statement.executeQuery(fetch);
            while (resultSet.next()) {
                System.out.println(resultSet.getInt(1) + "  " +
                        resultSet.getString(2) + "  " +
                        resultSet.getString(3) + "  " +
                        resultSet.getString(4) + "  " +
                        resultSet.getString(5) + "   " +
                        resultSet.getString(6) + "   " +
                        resultSet.getString(7) + "  " +
                        resultSet.getString(8) + "  " +
                        resultSet.getDouble(9) + "  " +
                        resultSet.getInt(10) + "  " +
                        resultSet.getString(11) + "  " +
                        resultSet.getString(12) + "  " +
                        resultSet.getString(13));
            }

            System.out.println("-------------------------------------------");
            System.out.println("fetch  one row ");
            String fetch1 = "SELECT * from street where street_name = 'Church Street'";
            ResultSet resultSet1 = statement.executeQuery(fetch1);
            while (resultSet1.next()) {
                System.out.println(resultSet1.getInt(1) + "  " +
                        resultSet1.getString(2) + "  " +
                        resultSet1.getString(3) + "  " +
                        resultSet1.getString(4) + "  " +
                        resultSet1.getString(5) + "   " +
                        resultSet1.getString(6) + "   " +
                        resultSet1.getString(7) + "  " +
                        resultSet1.getString(8) + "  " +
                        resultSet1.getDouble(9) + "  " +
                        resultSet1.getInt(10) + "  " +
                        resultSet1.getString(11) + "  " +
                        resultSet1.getString(12) + "  " +
                        resultSet1.getString(13));
            }

            System.out.println("-------------------------------------------");
            System.out.println("fetch  one row one column");
            String fetch2 = "Select street_name from street where street_id=2";
            ResultSet resultSet2 = statement.executeQuery(fetch2);
            while (resultSet2.next()) {
                System.out.println("Street Name -->" + resultSet2.getString("street_name"));
            }


            System.out.println("-------------------------------------------");
            System.out.println("fetch  two row ");
            String fetch3 = "Select street_name from street where street_id=2 OR area='jayanagar'";
            ResultSet resultSet3 = statement.executeQuery(fetch3);
            while (resultSet3.next()) {
                System.out.println("Street Name -->" + resultSet3.getString("street_name"));
            }

            System.out.println("-------------------------------------------");
            System.out.println("fetch  three row ");
            String fetch4 = "Select street_name from street where street_id=2 OR area='jayanagar' oR pin_code=560025";
            ResultSet resultSet4 = statement.executeQuery(fetch4);
            while (resultSet4.next()) {
                System.out.println("Street Name -->" + resultSet4.getString("street_name"));
            }


            System.out.println("-------------------------------------------");
            System.out.println("fetch  all row one column");
            String fetch5 ="SELECT street_name from street ";
            ResultSet resultSet5 = statement.executeQuery(fetch5);
            while (resultSet5.next()) {
                System.out.println("Street Name -->" + resultSet5.getString("street_name"));
            }


            System.out.println("-------------------------------------------");
            System.out.println("fetch  distinct");
            String fetch6 = "SELECT distinct state from street";
            ResultSet resultSet6 = statement.executeQuery(fetch6);
            while (resultSet6.next())
            {
                System.out.println(resultSet6.getString("state"));
            }

            System.out.println("-------------------------------------------");
            System.out.println("fetch  count");
            String fetch7= "SELECT count(*) from street";
            ResultSet resultSet7 = statement.executeQuery(fetch7);
            while (resultSet7.next()){
                System.out.println(resultSet7.getInt(1));
            }


            System.out.println("-------------------------------------------");
            System.out.println("fetch  latest");
            String fetch8 ="SELECT * from street order by street_id limit 1";
            ResultSet resultSet8 = statement.executeQuery(fetch8);
            while (resultSet8.next()){
                System.out.println(resultSet8.getInt(1) + "  " +
                        resultSet8.getString(2) + "  " +
                        resultSet8.getString(3) + "  " +
                        resultSet8.getString(4) + "  " +
                        resultSet8.getString(5) + "   " +
                        resultSet8.getString(6) + "   " +
                        resultSet8.getString(7) + "  " +
                        resultSet8.getString(8) + "  " +
                        resultSet8.getDouble(9) + "  " +
                        resultSet8.getInt(10) + "  " +
                        resultSet8.getString(11) + "  " +
                        resultSet8.getString(12) + "  " +
                        resultSet8.getString(13));

            }

            System.out.println("-------------------------------------------");
            System.out.println("fetch  oldest");
            String fetch10 ="SELECT * from street order by street_id desc limit 1";
            ResultSet resultSet10 = statement.executeQuery(fetch10);
            while (resultSet10.next()){
                System.out.println(resultSet10.getInt(1) + "  " +
                        resultSet10.getString(2) + "  " +
                        resultSet10.getString(3) + "  " +
                        resultSet10.getString(4) + "  " +
                        resultSet10.getString(5) + "   " +
                        resultSet10.getString(6) + "   " +
                        resultSet10.getString(7) + "  " +
                        resultSet10.getString(8) + "  " +
                        resultSet10.getDouble(9) + "  " +
                        resultSet10.getInt(10) + "  " +
                        resultSet10.getString(11) + "  " +
                        resultSet10.getString(12) + "  " +
                        resultSet10.getString(13));

            }


            System.out.println("-------------------------------------------");
            System.out.println("fetch 2 max");
            String fetch11 = "SELECT max(city) from street limit 3 ";
            ResultSet resultSet11 = statement.executeQuery(fetch11);
            while (resultSet11.next()){
                System.out.println(resultSet11.getString(1));
            }


            System.out.println("-------------------------------------------");
            System.out.println("fetch 5 min");
            String fetch112 = "SELECT min(city) from street limit 5 ";
            ResultSet resultSet112 = statement.executeQuery(fetch112);
            while (resultSet112.next()){
                System.out.println(resultSet112.getString(1));
            }

            System.out.println("-------------------------------------------");
            System.out.println("fetch  all row order by id des");
            String fetch9 ="SELECT * from street order by street_id  desc";
            ResultSet resultSet9 = statement.executeQuery(fetch9);
            while (resultSet9.next()){
                System.out.println(resultSet9.getInt(1) + "  " +
                        resultSet9.getString(2) + "  " +
                        resultSet9.getString(3) + "  " +
                        resultSet9.getString(4) + "  " +
                        resultSet9.getString(5) + "   " +
                        resultSet9.getString(6) + "   " +
                        resultSet9.getString(7) + "  " +
                        resultSet9.getString(8) + "  " +
                        resultSet9.getDouble(9) + "  " +
                        resultSet9.getInt(10) + "  " +
                        resultSet9.getString(11) + "  " +
                        resultSet9.getString(12) + "  " +
                        resultSet9.getString(13));

            }

            System.out.println("-------------------------------------------");


        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
