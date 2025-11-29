package com.xworkz;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class PresidentMain {
    public static void main(String[] args) {
        String url ="jdbc:mysql://localhost:3306/jdbc";
        String userId = "root";
        String password ="Chethan17@08";

//        String insert = "Insert into president values ()";

        try {
           Connection connection = DriverManager.getConnection(url,userId,password);
          Statement statement =connection.createStatement();
            System.out.println("inserting values to president table");
//          int rowEffected =statement.executeUpdate("INSERT INTO President  VALUES (1,'Joe','Biden','Joseph Robinette Biden Jr.','USA','1942-11-20','Pennsylvania','American','2021-01-20',NULL,TRUE,'Democratic Party','Expanded climate policies, infrastructure bill','Law Degree, University of Delaware','president@usa.gov',48.5)");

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
            int u1=statement.executeUpdate(update);
            System.out.println("Row update is   "+u1);

            String update2 = "Update President Set last_name ='Modi' where first_name='Narendra'";
            int u2 = statement.executeUpdate(update2);
            System.out.println("Row update2 is  "+u2);

            String update3 = "Update president Set country= 'INDIA' where last_name= 'Modi'";
            int u3 = statement.executeUpdate(update3);
            System.out.println("row Update 3 is  "+u3);
            System.out.println("Updating is ended");

            System.out.println("Deleting started");
            String delete = "DELETE FROM PRESIDENT where president_id=39";
            int d1 = statement.executeUpdate(delete);
            System.out.println("Delete of d1 is  "+d1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
