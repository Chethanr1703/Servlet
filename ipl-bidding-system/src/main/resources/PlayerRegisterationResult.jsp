<!DOCTYPE html>
<html lang="en" xmlns:c="http://www.w3.org/1999/XSL/Transform">
<head>
    <meta charset="UTF-8">
    <title>IPL Bidding System</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            margin: 0;
            min-height: 100vh;
            background-image: url("https://images.unsplash.com/photo-1593766788306-28561086694e");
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
                <li class="nav-item"><a class="nav-link" href="bidingTeam.jsp">Start Bidding</a></li>
                <li class="nav-item"><a class="nav-link" href="GetPlayer.jsp">Results</a></li>
                <li class="nav-item"><a class="nav-link" href="Login.jsp">Admin Login</a></li>
            </ul>
        </div>
    </div>
</nav>


<div class="d-flex justify-content-center mt-5">
    <div class="card" style="width: 28rem;">
        <div class="card-body">
            <form>
                <h1>Form Result page </h1>
                <p><b> Name :</b>${playerDTO.playerName}</p>
                <p><b>Age :</b>${playerDTO.age}</p>
                <p><b>PlayerType :</b>${playerDTO.playerType}</p>
                <p><b>State :</b>${playerDTO.state}</p>

                <c:if test ="${playerDTO.battingAvg!=0.0}">
                    <p><b>Batting Avg :</b>${playerDTO.battingAvg}</p>
                </c:if>
                <c:if test ="${playerDTO.bowlingAvg!=0}">
                    <p><b>Bowling Avg :</b>${playerDTO.bowlingAvg}</p>
                </c:if>
                <c:if test ="${playerDTO.stumps!=0}">
                    <p><b>No of Stumps :</b>${playerDTO.stumps}</p>
                </c:if>



                <p style="color:green">${Success}</p>
                <p style="color:red">${fail}</p>

            </form>
        </div>
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
