<!DOCTYPE html>
<html lang="en">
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
                <li class="nav-item"><a class="nav-link" href="bidingTeam.jsp">Bidding Team</a></li>
                <li class="nav-item"><a class="nav-link" href="GetPlayer.jsp">Get Player</a></li>
                <li class="nav-item"><a class="nav-link" href="Login.jsp">Admin Login</a></li>
            </ul>
        </div>
    </div>
</nav>


<!--<div class="hero">-->
<!--    <div class="container">-->
<!--        <h1>IPL Player Bidding System</h1>-->
<!--        <p>-->
<!--            A web-based platform to manage IPL team registrations, player auctions,-->
<!--            real-time bidding, and final results.-->
<!--        </p>-->

<!--        <div class="mt-4">-->
<!--            <a href="Bid.jsp" class="btn btn-warning btn-lg me-2">Start Auction</a>-->
<!--            <a href="TeamRegister.jsp" class="btn btn-outline-light btn-lg">Register Team</a>-->
<!--        </div>-->
<!--    </div>-->
<!--</div>-->

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
