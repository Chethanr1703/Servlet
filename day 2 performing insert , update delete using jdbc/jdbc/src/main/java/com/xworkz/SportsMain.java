package com.xworkz;

import java.sql.*;

public class SportsMain {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/jdbc";
        String userId = "root";
        String password ="Chethan17@08";


        try {
           Connection connection = DriverManager.getConnection(url,userId,password);
            System.out.println("Connection is    :"+connection);

            System.out.println("Inserting Started");
//            String insert = "INSERT INTO sports VALUES (1,'Volley Ball','OutDoor','USA',6,'Ball and Net','India',true,1990,5)";
//            String insert1 = "INSERT INTO Sports values (2,'Football','Outdoor','England',11,'Football','FIFA',TRUE,1863,1)";
            String insert2 = "INSERT INTO Sports Values (3,'Cricket','Outdoor','England',11,'Bat and Ball','ICC',TRUE,1780,2)," +
                    "(4,'Basketball','Indoor','USA',5,'Ball and Hoop','FIBA',TRUE,1891,3)," +
                    "(5,'Tennis','Outdoor','France',1,'Racket and Ball','ITF',TRUE,1859,4)," +
                    "(6,'Table Tennis','Indoor','England',2,'Rackets and Ball','ITTF',TRUE,1887,6)," +
                    "(7,'Badminton','Indoor','India',2,'Shuttle and Racket','BWF',TRUE,1873,7)," +
                    "(8,'Baseball','Outdoor','USA',9,'Bat and Ball','MLB',TRUE,1839,8)," +
                    "(9,'Rugby','Outdoor','England',15,'Ball','World Rugby',TRUE,1823,10)," +
                    "(10,'Hockey','Outdoor','Netherlands',11,'Stick and Ball','FIH',TRUE,1876,9)," +
                    "(11,'Swimming','Water','Greece',1,'Pool','FINA',TRUE,1896,11)," +
                    "(12,'Boxing','Indoor','Greece',2,'Gloves','IBA',TRUE,1500,12)," +
                    "(13,'Karate','Martial Art','Japan',1,'Training Gear','WKF',TRUE,1900,13)," +
                    "(14,'Judo','Martial Art','Japan',1,'Uniform','IJF',TRUE,1882,14)," +
                    "(15,'Taekwondo','Martial Art','Korea',1,'Uniform','WTF',TRUE,1945,15)," +
                    "(16,'Wrestling','Martial Art','Greece',1,'Mat','UWW',TRUE,1200,16)," +
                    "(17,'Athletics','Outdoor','Greece',1,'Track and Field Equipment','World Athletics',TRUE,776,17)," +
                    "(18,'Cycling','Outdoor','France',1,'Bicycle','UCI',TRUE,1817,18)," +
                    "(19,'Golf','Outdoor','Scotland',1,'Clubs and Ball','IGF',TRUE,1744,19)," +
                    "(20,'Chess','Indoor','India',2,'Chessboard','FIDE',FALSE,600,20)," +
                    "(21,'Kabaddi','Outdoor','India',7,'None','AKF',TRUE,1920,21)," +
                    "(22,'Kho Kho','Outdoor','India',9,'None','SGFI',FALSE,1936,22)," +
                    "(23,'Snooker','Indoor','India',2,'Cue and Balls','IBSF',FALSE,1875,23)," +
                    "(24,'Darts','Indoor','UK',1,'Board and Darts','WDF',FALSE,1890,24)," +
                    "(25,'Archery','Outdoor','Africa',1,'Bow and Arrow','WA',TRUE,6000,25)," +
                    "(26,'Fencing','Indoor','France',1,'Sword and Gear','FIE',TRUE,1900,26)," +
                    "(27,'Surfing','Water','Hawaii',1,'Surfboard','ISA',TRUE,1920,27)," +
                    "(28,'Skateboarding','Outdoor','USA',1,'Skateboard','World Skate',TRUE,1940,28)," +
                    "(29,'Snowboarding','Outdoor','USA',1,'Snowboard','FIS',TRUE,1965,29)," +
                    "(30,'Skiing','Outdoor','Norway',1,'Skis and Gear','FIS',TRUE,1850,30)," +
                    "(31,'Rowing','Water','UK',9,'Boat and Oars','FISA',TRUE,1828,31)," +
                    "(32,'Kayaking','Water','Canada',1,'Kayak and Paddle','ICF',TRUE,1860,32)," +
                    "(33,'Ice Hockey','Indoor','Canada',6,'Stick and Puck','IIHF',TRUE,1875,33)," +
                    "(34,'Martial Arts Mixed (MMA)','Combat','USA',2,'Gloves and Gear','UFC',FALSE,1993,34)," +
                    "(35,'Softball','Outdoor','USA',9,'Bat and Ball','WBSC',TRUE,1887,35)," +
                    "(36,'Handball','Indoor','Germany',7,'Ball','IHF',TRUE,1917,36)," +
                    "(37,'Polo','Outdoor','Iran',4,'Ball and Horse','FEI',FALSE,525,37)," +
                    "(38,'E-Sports','Indoor','South Korea',1,'Computer','ESL',FALSE,2000,38)," +
                    "(39,'Formula 1 Racing','Outdoor','Italy',1,'Car','FIA',TRUE,1950,39)," +
                    "(40,'Motorsport Rally','Outdoor','France',1,'Car','FIA',FALSE,1911,40);";

            Statement statement = connection.createStatement();

//            int rowAffected=statement.executeUpdate(insert2);
//            System.out.println(rowAffected);

            System.out.println("Inserting Ended");


            System.out.println("Updated Starting");

            String update = "Update Sports SET sport_name = 'Gilli dand' where sport_id = 1";
            int updateEffected = statement.executeUpdate(update);
            System.out.println("Updating -->   "+ updateEffected);

            String update1 = "Update Sports Set sport_name = 'Chess' where sport_id = 2";
            int updateEffect1 = statement.executeUpdate(update1);
            System.out.println("Update 2nd is   "+updateEffect1);

            String update2 = "Update Sports Set category ='indoor' where sport_name = 'Chess'";
            int updateEffect2 = statement.executeUpdate(update2);
            System.out.println("Update Effected by 3rd iss      --  "+updateEffect2);


            String update3 = "Update Sports Set sport_name='Volley Ball' where sport_id = 40";
            int updateEffected3 = statement.executeUpdate(update3);
            System.out.println("Updating 4th time effect by    --  "+updateEffected3);

            System.out.println("updating is Ended ----------");

            System.out.println("Deleting Started");

            String delete1 = "Delete From Sports where sport_id= 30";
            int deleteEffect = statement.executeUpdate(delete1);
            System.out.println("Delete effected by   ==  "+deleteEffect);

            String delete2 = "Delete From sports where sport_name='Chess'";
            int deleteEffect2 = statement.executeUpdate(delete2);
            System.out.println("Delete 2 effected by   ==  "+deleteEffect2);

            System.out.println("Deleting is Ended");


            System.out.println("Retrieving  Starting ");
            System.out.println("Fetching  all the rows");
            String retrive = "Select * from Sports ";
           ResultSet resultSet = statement.executeQuery(retrive);
           while (resultSet.next()){
               int id=resultSet.getInt("sport_id");
               String sportName = resultSet.getString("sport_name");

               System.out.println("id -->   "+id+",Sport Name-->  "+sportName);

           }

            System.out.println("Fetching only one Row based on Condition");
           String fetch1 = "Select * from Sports where sport_name = 'Cricket'";
           ResultSet resultSet1 = statement.executeQuery(fetch1);
           while (resultSet1.next()){
               int id = resultSet1.getInt(1);
               String sportName = resultSet1.getString(2);
               String catageroy= resultSet1.getString(3);
               String origin_country= resultSet1.getString(4);
               int number_of_players= resultSet1.getInt(5);
               String equipment_required= resultSet1.getString(6);
               String governing_body= resultSet1.getString(7);
               boolean olympic_sport= resultSet1.getBoolean(8);
               int year_established= resultSet1.getInt(9);
               int popularity_rank= resultSet1.getInt(10);


               System.out.println("id --  "+id+",  sportName --  "+sportName+",  Catageroy --  "+catageroy+",  origin Country  --  "+origin_country+",No OF Player  --  "+number_of_players+", Equipment Required  --  "+equipment_required
               +", Governing body -- "+governing_body+",  Olympic Sport  --  "+olympic_sport+" ,  year  --  "+year_established+",  popularity  --  "+popularity_rank);
           }

            System.out.println("fetching one row and only one column");
           String fetch2= "Select sport_name from sports where number_of_players=11";
           ResultSet resultSet2=statement.executeQuery(fetch2);
            while (resultSet2.next()){
                String sportName = resultSet2.getString("sport_name");
                System.out.println("Sport Name  --  "+sportName);
            }

            System.out.println("fetching two row ");
            String fetch3 = "Select sport_name from sports where olympic_sport='true' and origin_country = 'INDIA'";
            ResultSet resultSet3 =statement.executeQuery(fetch3);
            while (resultSet3.next()){
                String sportName = resultSet3.getString("sport_name");
                System.out.println("Sport Name  --  "+sportName);
            }
            System.out.println("-------------------------------------------------------------------");

            System.out.println("fetch one column All the row");
            String fetch4 = "Select sport_name from sports";
            ResultSet resultSet4 = statement.executeQuery(fetch4);
            while (resultSet4.next()){
                String sport_name = resultSet4.getString("sport_name");
                System.out.println(" sport Name  -->"+sport_name);
            }
            System.out.println("------------------------------------------------------------------");
            System.out.println("fetch distinct sport name by origin_country ");
            String country = "Select Distinct origin_country from sports ";
            ResultSet resultSet5 = statement.executeQuery(country);
            int count =1;
            while (resultSet5.next()){
//                String sport_name = resultSet5.getString("sport_name");

                String origin_country = resultSet5.getString("origin_country");

                System.out.println( count++ +"  "+origin_country);
            }
            System.out.println("---------------------------------------------");
            System.out.println("counting all the column");

            String fetch6 = "Select count(*) from sports";
            ResultSet resultSet6 = statement.executeQuery(fetch6);
            while (resultSet6.next()){
                int count1 = resultSet6.getRow();
                System.out.println(count1);
            }
            System.out.println(" ============================================");
            System.out.println("SELECT all th rows order by id");
            String fetch7 = "SELECT * from sports order by sport_id desc";
            ResultSet resultSet7 = statement.executeQuery(fetch7);
            while (resultSet7.next()){
                int sport_id = resultSet7.getInt("sport_id");
                String sport_name = resultSet7.getString("sport_name");
                String category = resultSet7.getString("category");
                System.out.println(sport_id+"  "+sport_name+"  "+category);
            }
            System.out.println("===========================");
            System.out.println("Group by category");
            String fetch8 = "SELECT category,count(*) from sports Group by category";
            ResultSet resultSet8 = statement.executeQuery(fetch8);
            while (resultSet8.next()){
//                String sport_name = resultSet8.getString("sport_name");
                String category = resultSet8.getString("category");
                System.out.println(category);
            }

            System.out.println("  ===================================");
            System.out.println("find oddest");
            String odd = "SELECT sport_name, year_established from sports order by year_established desc limit 1";
            ResultSet resultSet9 = statement.executeQuery(odd);
            while (resultSet9.next()){
                String name = resultSet9.getString("sport_name");
                int year = resultSet9.getInt("year_established");
                System.out.println(name+"  "+year);
            }
            System.out.println("======================================");
            System.out.println("Selecting sport which has less no of player");
            String fetch10 ="Select * from sports where number_of_players < 5 limit 5";
            ResultSet resultSet10 = statement.executeQuery(fetch10);
            while (resultSet10.next()){
                int sport_id = resultSet10.getInt("sport_id");
                String sport_name = resultSet10.getString("sport_name");
                int noOfPlayer= resultSet10.getInt("number_of_players");
                System.out.println(sport_id+"  "+sport_name+"  "+noOfPlayer);
            }
//            System.out.println("======================================");
//            System.out.println("Selecting sport which has less no of player");
//            String fetch11 ="Select max(number_of_players) from sports limit 5";
//            ResultSet resultSet11 = statement.executeQuery(fetch11);
//            while (resultSet11.next()){
//                int sport_id = resultSet11.getInt("sport_id");
//                String sport_name = resultSet11.getString("sport_name");
//                int noOfPlayer= resultSet11.getInt("number_of_players");
//                System.out.println(sport_id+"  "+sport_name+"  "+noOfPlayer);
//            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
