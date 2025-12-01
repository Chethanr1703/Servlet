package com.xworkz;

import java.sql.*;

public class PresidentMain {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/jdbc";
        String userId = "root";
        String password = "Chethan17@08";

//        String insert = "Insert into president values ()";

        try {
            Connection connection = DriverManager.getConnection(url, userId, password);
            Statement statement = connection.createStatement();
            System.out.println("inserting values to president table");

            String insert = "INSERT INTO president (\n" +
                    "    president_id, first_name, last_name, full_name, country, date_of_birth,\n" +
                    "    place_of_birth, nationality, term_start, term_end, is_current,\n" +
                    "    political_party, achievements, education, contact_email, approval_rating\n" +
                    ") VALUES\n" +
                    "(2,'Maria','Estevez','Maria Estevez','Spain',NULL,'Madrid','Spanish','2008-01-01','2012-01-01',FALSE,'People Party','Cultural expansion','PhD History',NULL,NULL),\n" +
                    "(3,'Kenji','Watanabe','Kenji Watanabe','Japan',NULL,'Tokyo','Japanese','2016-01-01','2020-01-01',FALSE,'Progressive Front','Technology growth','Engineering',NULL,NULL),\n" +
                    "(4,'Lara','Schmidt','Lara Schmidt','Germany',NULL,'Berlin','German','2012-01-01','2016-01-01',FALSE,'Freedom Alliance','Health reforms','Masters Sociology',NULL,NULL),\n" +
                    "(5,'Victor','Oliveira','Victor Oliveira','Brazil',NULL,'Rio','Brazilian','2014-01-01','2018-01-01',FALSE,'Unity Workers','Agriculture boost','MBA Banking',NULL,NULL),\n" +
                    "(6,'Sofia','Romano','Sofia Romano','Italy',NULL,'Rome','Italian','2006-01-01','2010-01-01',FALSE,'National Front','Education upgrade','PhD Philosophy',NULL,NULL),\n" +
                    "(7,'Ivan','Petrov','Ivan Petrov','Russia',NULL,'Moscow','Russian','2011-01-01','2015-01-01',FALSE,'National Unity','Economic balance','Masters Finance',NULL,NULL),\n" +
                    "(8,'Adrian','Clarke','Adrian Clarke','UK',NULL,'London','British','2013-01-01','2017-01-01',FALSE,'Labor Party','Tax reforms','Masters Law',NULL,NULL),\n" +
                    "(9,'Chen','Ming','Chen Ming','China',NULL,'Beijing','Chinese','2007-01-01','2013-01-01',FALSE,'Central Party','Industrial growth','Political Science',NULL,NULL),\n" +
                    "(10,'Arjun','Mehta','Arjun Mehta','India',NULL,'Delhi','Indian','2014-01-01','2019-01-01',FALSE,'Democratic Party','Road development','MBA HR',NULL,NULL),\n" +
                    "(11,'Grace','Walker','Grace Walker','Canada',NULL,'Toronto','Canadian','2015-01-01','2020-01-01',FALSE,'Liberal Group','Social welfare','Masters Psychology',NULL,NULL),\n" +
                    "(12,'Henry','Adams','Henry Adams','Australia',NULL,'Sydney','Australian','2011-01-01','2016-01-01',FALSE,'People Coalition','Water management','Agriculture Science',NULL,NULL),\n" +
                    "(13,'Carlos','Mendes','Carlos Mendes','Portugal',NULL,'Lisbon','Portuguese','2010-01-01','2014-01-01',FALSE,'Green Party','Forest rebuilding','Masters History',NULL,NULL),\n" +
                    "(14,'Nora','Svensson','Nora Svensson','Sweden',NULL,'Stockholm','Swedish','2013-01-01','2018-01-01',FALSE,'People Reform','Gender equality','PhD Literature',NULL,NULL),\n" +
                    "(15,'Ethan','Brooks','Ethan Brooks','USA',NULL,'Chicago','American','2018-01-01','2024-01-01',FALSE,'Unity Party','Defense upgrades','Masters Business',NULL,NULL),\n" +
                    "(16,'Mila','Novak','Mila Novak','Croatia',NULL,'Zagreb','Croatian','2012-01-01','2017-01-01',FALSE,'Democratic Force','Tourism improvement','Masters Law',NULL,NULL),\n" +
                    "(17,'Ruben','Flores','Ruben Flores','Mexico',NULL,'Mexico City','Mexican','2009-01-01','2015-01-01',FALSE,'National Unity','Trade expansion','Masters Economics',NULL,NULL),\n" +
                    "(18,'Tanya','Kovac','Tanya Kovac','Slovenia',NULL,'Ljubljana','Slovenian','2014-01-01','2019-01-01',FALSE,'Reform League','Business support','PhD Economics',NULL,NULL),\n" +
                    "(19,'Jin','Soo Park','Jin Soo Park','South Korea',NULL,'Seoul','Korean','2013-01-01','2017-01-01',FALSE,'Democratic League','Tech innovation','Engineering',NULL,NULL),\n" +
                    "(20,'Olivia','Müller','Olivia Müller','Austria',NULL,'Vienna','Austrian','2011-01-01','2016-01-01',FALSE,'People Party','Arts growth','PhD Music',NULL,NULL),\n" +
                    "(21,'Samir','Khan','Samir Khan','Pakistan',NULL,'Lahore','Pakistani','2008-01-01','2012-01-01',FALSE,'People Movement','Energy expansion','Commerce',NULL,NULL),\n" +
                    "(22,'Hasan','Ali','Hasan Ali','Turkey',NULL,'Ankara','Turkish','2015-01-01','2020-01-01',FALSE,'National Alliance','Military reforms','Political Science',NULL,NULL),\n" +
                    "(23,'Eva','Jansen','Eva Jansen','Netherlands',NULL,'Amsterdam','Dutch','2013-01-01','2018-01-01',FALSE,'Reform Party','Farming growth','PhD Agriculture',NULL,NULL),\n" +
                    "(24,'Leo','Martin','Leo Martin','France',NULL,'Paris','French','2010-01-01','2014-01-01',FALSE,'Republic Group','Railway upgrade','Masters Law',NULL,NULL),\n" +
                    "(25,'Daniel','Hart','Daniel Hart','New Zealand',NULL,'Wellington','Kiwi','2016-01-01','2020-01-01',FALSE,'Liberal League','Clean energy success','PhD Environment',NULL,NULL),\n" +
                    "(26,'Willem','Koch','Willem Koch','Belgium',NULL,'Brussels','Belgian','2007-01-01','2011-01-01',FALSE,'National Reform','Labour reforms','Masters Sociology',NULL,NULL),\n" +
                    "(27,'Chloe','Martin','Chloe Martin','France',NULL,'Lyon','French','2018-01-01','2022-01-01',FALSE,'Republic Group','Equal rights act','PhD Politics',NULL,NULL),\n" +
                    "(28,'Oscar','Pinto','Oscar Pinto','Argentina',NULL,'Buenos Aires','Argentinian','2009-01-01','2014-01-01',FALSE,'Justice Union','Industrial support','Business Studies',NULL,NULL),\n" +
                    "(29,'Maya','Rostov','Maya Rostov','Ukraine',NULL,'Kyiv','Ukrainian','2012-01-01','2016-01-01',FALSE,'People Front','Defense strengthening','Masters Law',NULL,NULL),\n" +
                    "(30,'Stefan','Weber','Stefan Weber','Switzerland',NULL,'Bern','Swiss','2011-01-01','2015-01-01',FALSE,'Federal Unity','Banking reform','Banking',NULL,NULL),\n" +
                    "(31,'Clara','Ruiz','Clara Ruiz','Chile',NULL,'Santiago','Chilean','2015-01-01','2020-01-01',FALSE,'Reform Party','Education act','PhD Sociology',NULL,NULL),\n" +
                    "(32,'Elias','Omar','Elias Omar','Egypt',NULL,'Cairo','Egyptian','2010-01-01','2014-01-01',FALSE,'Unity Front','Transport development','Engineering',NULL,NULL),\n" +
                    "(33,'Victor','Hugo','Victor Hugo','Peru',NULL,'Lima','Peruvian','2008-01-01','2013-01-01',FALSE,'Liberal Front','Mining reforms','Business Admin',NULL,NULL),\n" +
                    "(34,'Lina','Sorenson','Lina Sorenson','Denmark',NULL,'Copenhagen','Danish','2014-01-01','2019-01-01',FALSE,'Reform League','Cultural unity','PhD Humanities',NULL,NULL)," +
                    "(35,'George','West','George West','USA',NULL,'Boston','American','2020-01-01','2024-01-01',FALSE,'Unity Party','Trade boost','MBA Finance',NULL,NULL)," +
                    "(36,'Ahmed','Faisal','Ahmed Faisal','UAE',NULL,'Dubai','Emirati','2011-01-01','2016-01-01',FALSE,'Royal Union','Tourism growth','Masters Business',NULL,NULL)," +
                    "(37,'Rina','Patel','Rina Patel','India',NULL,'Mumbai','Indian','2019-01-01','2024-01-01',FALSE,'Democratic Party','Startup boost','Masters Economics',NULL,NULL)," +
                    "(38,'Gabriel','Costa','Gabriel Costa','Colombia',NULL,'Bogota','Colombian','2010-01-01','2015-01-01',FALSE,'People Action','Healthcare act','Law',NULL,NULL)," +
                    "(39,'Yuichi','Sato','Yuichi Sato','Japan',NULL,'Osaka','Japanese','2017-01-01','2021-01-01',FALSE,'New Vision','Bullet train upgrade','Engineering',NULL,NULL)," +
                    "(40,'Monica','Reis','Monica Reis','Brazil',NULL,'Salvador','Brazilian','2015-01-01','2019-01-01',FALSE,'Workers Front','Women rights act','MBA HR',NULL,NULL);";
//            int rowEffected1=statement.executeUpdate(insert);
//            System.out.println("row effect1 =  "+rowEffected1);
//            System.out.println("Row effected is --- >   "+rowEffected);

            System.out.println("inserting is ended");

            System.out.println("Updating Started");
            String update = "Update President Set first_name= 'Narendra' where president_id=1";
            int u1 = statement.executeUpdate(update);
            System.out.println("Row update is   " + u1);

            String update2 = "Update President Set full_name ='Narendra Modi' where first_name='Narendra'";
            int u2 = statement.executeUpdate(update2);
            System.out.println("Row update2 is  " + u2);

            String update3 = "Update president Set country= 'INDIA' where last_name= 'Modi'";
            int u3 = statement.executeUpdate(update3);
            System.out.println("row Update 3 is  " + u3);
            System.out.println("Updating is ended");

            System.out.println("Deleting started");
            String delete = "DELETE FROM PRESIDENT where president_id=39";
            int d1 = statement.executeUpdate(delete);
            System.out.println("Delete of d1 is  " + d1);
            System.out.println("Deleting is ended");

            System.out.println("--------------------------------");
            System.out.println("fetching started");
            System.out.println("fetching all the rows");
            String fetch1 = "SELECT * from president";
            ResultSet resultSet = statement.executeQuery(fetch1);
//
//            president_id, first_name, last_name, full_name, country, date_of_birth,\n" +
//            "    place_of_birth, nationality, term_start, term_end, is_current,\n" +
//                    "    political_party, achievements, education, contact_email, approval_rating\n"
            while (resultSet.next()) {
                int id = resultSet.getInt("president_id");

                System.out.println(resultSet.getInt("president_id") + "  " +
                        resultSet.getString("first_name") + "  " +
                        resultSet.getString("last_name") + "  " +
                        resultSet.getString("full_name") + "  " +
                        resultSet.getString("country") + "  " +
                        resultSet.getString("date_of_birth") + "  " +
                        resultSet.getString("place_of_birth") + "  " +
                        resultSet.getString("nationality") + "  " +
                        resultSet.getString("term_start") + "  " +
                        resultSet.getString("term_end"));
            }

            System.out.println("---------------------------------------------");
            System.out.println("fetching only one row");
            String fetch2 = "SELECT * from president where first_name ='Narendra'";
            ResultSet resultSet1 = statement.executeQuery(fetch2);
            while (resultSet1.next()) {
                System.out.println(resultSet1.getInt("president_id") + "  " +
                        resultSet1.getString("first_name") + "  " +
                        resultSet1.getString("last_name") + "  " +
                        resultSet1.getString("full_name") + "  " +
                        resultSet1.getString("country") + "  " +
                        resultSet1.getString("date_of_birth") + "  " +
                        resultSet1.getString("place_of_birth") + "  " +
                        resultSet1.getString("nationality") + "  " +
                        resultSet1.getString("term_start") + "  " +
                        resultSet1.getString("term_end"));
                System.out.println("------------------------------------------");
            }
            System.out.println("fetching one row and one column");
            String fetch3 = "SELECT first_name, president_id from president where president_id = 1";
            ResultSet resultSet2 = statement.executeQuery(fetch3);
            while (resultSet2.next()) {
                int id1 = resultSet2.getInt("president_id");
                String fName = resultSet2.getString("first_name");
                System.out.println(id1 + "  " + fName);
            }

            System.out.println("-------------------------------------------");
            System.out.println("select two rows");
            String fetch4 = "SELECT * from president where first_name='Narendra' OR president_id=3";
            ResultSet resultSet3 = statement.executeQuery(fetch4);
            while (resultSet3.next()) {
                System.out.println(resultSet3.getInt("president_id") + "  " +
                        resultSet3.getString("first_name") + "  " +
                        resultSet3.getString("last_name") + "  " +
                        resultSet3.getString("full_name") + "  " +
                        resultSet3.getString("country") + "  " +
                        resultSet3.getString("date_of_birth") + "  " +
                        resultSet3.getString("place_of_birth") + "  " +
                        resultSet3.getString("nationality") + "  " +
                        resultSet3.getString("term_start") + "  " +
                        resultSet3.getString("term_end"));
            }
            System.out.println("-------------------------------");
            System.out.println("three rows");
            String fetch5 = "SELECT * from president where first_name='Narendra' OR president_id=3 OR country='USA'";
            ResultSet resultSet4 = statement.executeQuery(fetch5);
            while (resultSet4.next()) {
                System.out.println(resultSet4.getInt("president_id") + "  " +
                        resultSet4.getString("first_name") + "  " +
                        resultSet4.getString("last_name") + "  " +
                        resultSet4.getString("full_name") + "  " +
                        resultSet4.getString("country") + "  " +
                        resultSet4.getString("date_of_birth") + "  " +
                        resultSet4.getString("place_of_birth") + "  " +
                        resultSet4.getString("nationality") + "  " +
                        resultSet4.getString("term_start") + "  " +
                        resultSet4.getString("term_end"));
            }
            System.out.println("================================");
            System.out.println("fetch one column all the row");
            String fetch6 = "SELECT first_name from president";
            ResultSet resultSet5 = statement.executeQuery(fetch6);
            while (resultSet5.next()) {
                System.out.println(resultSet5.getString("first_name"));
            }
            System.out.println("----------------------------------------");
            System.out.println("fetch distinct element");
            String fetch7 = "SELECT distinct full_name, president_id from president";
            ResultSet resultSet6 = statement.executeQuery(fetch7);
            while (resultSet6.next()) {
                System.out.println(resultSet6.getInt("president_id") + "  " + resultSet6.getString("full_name"));
            }
            System.out.println("----------------------------------------------");
            System.out.println("fetch the count of the row");
            String fetch8 = "SELECT count(*) from president";
            ResultSet resultSet7 = statement.executeQuery(fetch8);
            while (resultSet7.next()) {
                System.out.println(resultSet7.getInt(1));

            }
            System.out.println(" ------------------------------------------------");
            System.out.println("fetch the latest row");
            String fetch9 = "SELECT * from president order by president_id desc limit 1";
            ResultSet resultSet8 = statement.executeQuery(fetch9);
            while (resultSet8.next()){
                System.out.println(resultSet8.getInt("president_id")+"  "+
                        resultSet8.getString("first_name")+"  "+
                        resultSet8.getString("last_name")+"  "+
                        resultSet8.getString("full_name")+"  "+
                        resultSet8.getString("country")+"  "+
                        resultSet8.getString("date_of_birth")+"  "+
                        resultSet8.getString("place_of_birth")+"  "+
                        resultSet8.getString("nationality")+"  "+
                        resultSet8.getString("term_start")+"  "+
                        resultSet8.getString("term_end"));
            }
            System.out.println("-------------------------------------------------------");
            System.out.println("oldest row");
            String fetch10 = "SELECT full_name  from president order by term_start limit 1";
            ResultSet resultSet9 = statement.executeQuery(fetch10);
            while (resultSet9.next()){
                System.out.println("Oldest president is     "+resultSet9.getString("full_name"));
            }
            System.out.println("-------------------------------------------------");
            System.out.println("fetch all the row desc");
            String  fetch11 = "SELECT * from president order by president_id desc";
            ResultSet resultSet10 = statement.executeQuery(fetch11);
            while (resultSet10.next()){
                System.out.println(resultSet10.getInt("president_id")+"  "+
                        resultSet10.getString("first_name")+"  "+
                        resultSet10.getString("last_name")+"  "+
                        resultSet10.getString("full_name")+"  "+
                        resultSet10.getString("country")+"  "+
                        resultSet10.getString("date_of_birth")+"  "+
                        resultSet10.getString("place_of_birth")+"  "+
                        resultSet10.getString("nationality")+"  "+
                        resultSet10.getString("term_start")+"  "+
                        resultSet10.getString("term_end"));

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
