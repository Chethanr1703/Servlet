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

     .card-container {
    display: flex;
    justify-content: center;
    align-items: center;
    min-height: calc(100vh - 70px); /* navbar height */
    margin-top: 70px;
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

<div class="card-container">
    <div class="card shadow-lg p-4" style="width: 28rem; background: rgba(255,255,255,0.85);">
        <div class="card-body">
            <h5 class="card-title text-center mb-4">Player Biding</h5>

            <form action="searchEmail" method="get" class="needs-validation" novalidate>

                <div class="mb-3">
                    <label class="form-label required">Email</label>
                    <input type="email" class="form-control" name="email" required>
                    <div class="invalid-feedback">Please enter Email</div>
                </div>

                    <div class="d-grid">
                        <button type="submit" class="btn btn-primary">Start Search</button>
                    </div>

            </form>
        </div>
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
