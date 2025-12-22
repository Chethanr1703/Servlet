<!DOCTYPE html>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html lang="en" xmlns:c="http://www.w3.org/1999/XSL/Transform">
<head>
    <meta charset="UTF-8">
    <title>IPL Bidding System</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            margin: 0;
            min-height: 100vh;
<!--            background-image: url("https://images.unsplash.com/photo-1593766788306-28561086694e");-->
            background-size: cover;
            background-position: center;
            background-repeat: no-repeat;
            background-attachment: fixed;
        }

        .hero {
            min-height: 90vh;
            display: flex;
            align-items: center;
            justify-content: center;
            text-align: center;
            background: rgba(0, 0, 0, 0.6);
            color: #fff;
        }

        .hero h1 {
            font-size: 3rem;
            font-weight: bold;
        }

        .hero p {
            font-size: 1.2rem;
        }
    </style>
</head>

<body>


<nav class="navbar navbar-expand-lg navbar-dark bg-primary shadow-sm">
    <div class="container">
        <a class="navbar-brand fw-bold" href="#">IPL Auction</a>

        <button class="navbar-toggler" type="button" data-bs-toggle="collapse"
                data-bs-target="#navbarNav">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse justify-content-end" id="navbarNav">
            <ul class="navbar-nav">
                <li class="nav-item"><a class="nav-link active" href="index.jsp">Home</a></li>
                <li class="nav-item"><a class="nav-link" href="TeamRegister.jsp">Team Register</a></li>
                <li class="nav-item"><a class="nav-link" href="PlayerRegister.jsp">Player Register</a></li>
                <li class="nav-item"><a class="nav-link" href="bidingTeam.jsp">Bidding Team</a></li>
                <li class="nav-item"><a class="nav-link" href="GetPlayer.jsp">Results</a></li>
                <li class="nav-item"><a class="nav-link" href="Login.jsp">Admin Login</a></li>
            </ul>
        </div>
    </div>
</nav>
<br>

<table class="table">
    <c:if test="${Players !=null}">
        <tr>
            <th>Player Name</th>
            <th>Age</th>
            <th>Player type</th>
            <th>State</th>
            <th>Batting Avg</th>
            <th>Bowling Avg</th>
            <th>No Of Stumps</th>
        </tr>

    </c:if>
    <c:forEach var="PlayerDetailsDtO" items="${Players}">
        <tr>
            <td><Strong>${PlayerDetailsDtO.playerName}</Strong></td>
            <td><Strong>${PlayerDetailsDtO.age}</Strong></td>
            <td><Strong>${PlayerDetailsDtO.playerType}</Strong></td>
            <td><Strong>${PlayerDetailsDtO.state}</Strong></td>
            <td><Strong>${PlayerDetailsDtO.battingAvg}</Strong></td>
            <td><Strong>${PlayerDetailsDtO.bowlingAvg}</Strong></td>
            <td><Strong>${PlayerDetailsDtO.stumps}</Strong></td>

            <td>
                <button class="btn btn-primary btn-lg"><a href="playerBidding?playerName=${PlayerDetailsDtO.playerName}"
                                                          style="color:white; text-decoration:none">Place Bid</a>
                </button>
            </td>

        </tr>
    </c:forEach>
</table>



<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
