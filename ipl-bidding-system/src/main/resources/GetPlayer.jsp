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
<!--             .card {-->
<!--    display: flex;-->
<!--    justify-content: center;-->
<!--    align-items: center;-->

<!--    margin-top: 70px;-->
}

    </style>
    <script>
            function updatePlayerLabel() {
        const playerType = document.getElementById("playerType").value;
        const label = document.getElementById("dynamicLabel");
        const field = document.getElementById("dynamicField");
        const input = document.getElementById("dynamicInput");

        if (!playerType) {
            field.style.display = "none";
            input.value = "";
            return;
        }

        field.style.display = "block";

        if (playerType === "Batter") {
            label.innerHTML = "Batting Average";
        } else if (playerType === "Bowler") {
            label.innerHTML = "Bowling Economy";
        } else if (playerType === "Allrounder") {
            label.innerHTML = "Batting  Average";
        } else if (playerType === "Keeper") {
            label.innerHTML = "Total Dismissals";
        }
    }


    </script>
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
                <li class="nav-item"> <a class="nav-link">Franchise Name :  <b>${company.companyName}</b></a></li>

            </ul>
        </div>
    </div>
</nav>
<div class="d-flex justify-content-center mt-5">
    <div class="card" style="width: 28rem;">
        <div class="card-body">



            <form action="getPlayerList" method="get">
                <p><b>Franchise Name :</b> <b>${company.companyName}</b></p>

                <div class="mb-3">
                    <label class="form-label">Player Type</label>
                    <select class="form-select"
                            name="playerType"
                            id="playerType"
                            required
                            onchange="updatePlayerLabel()">
                        <option value="">Select</option>
                        <option value="Batter">Batter</option>
                        <option value="Bowler">Bowler</option>
                        <option value="Allrounder">Allrounder</option>
                        <option value="Keeper">Keeper</option>
                    </select>
                </div>


                <div class="mb-3" id="dynamicField" style="display:none;">
                    <label class="form-label" id="dynamicLabel"></label>
                    <input type="number"
                           class="form-control"
                           id="dynamicInput"
                           name="Avg"
                           required>
                </div>

                <div class="d-grid">
                    <button type="submit" class="btn btn-primary">
                        Start Search
                    </button>
                </div>
            </form>

        </div>
    </div>
</div>




<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
