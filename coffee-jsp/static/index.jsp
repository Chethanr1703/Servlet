<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Coffee Portal</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">


<nav class="navbar navbar-expand-lg navbar-dark bg-primary shadow-sm">
    <div class="container">
        <a class="navbar-brand fw-bold" href="#">Coffee Portal</a>

        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav"
                aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse justify-content-end" id="navbarNav">
            <ul class="navbar-nav">
                <li class="nav-item"><a class="nav-link active" href="#">Home</a></li>
                <li class="nav-item"><a class="nav-link" href="Coffee.jsp">Coffee</a></li>
                <li class="nav-item"><a class="nav-link" href="CoffeeLand.jsp">Coffee Land</a></li>
                <li class="nav-item"><a class="nav-link" href="Cafeteria.jsp">Cafeteria</a></li>
                <li class="nav-item"><a class="nav-link" href="Customer.jsp">Customer</a></li>
                <li class="nav-item"><a class="nav-link" href="CustomerFeedback.jsp">Feedback</a></li>
            </ul>
        </div>
    </div>
</nav>



<div class="container text-center mt-5">
    <div class="card shadow-lg p-4 rounded-4 mx-auto" style="max-width: 30rem;">
        <h3 class="text-primary mb-4 fw-bold">Available Coffee Forms</h3>

        <div class="list-group">

            <a href="Coffee.jsp" class="list-group-item list-group-item-action">
                 Coffee Form
            </a>
            <br>

            <a href="CoffeeLand.jsp" class="list-group-item list-group-item-action">
                 Coffee Land Form
            </a>
            <br>
            <a href="Cafeteria.jsp" class="list-group-item list-group-item-action">
                 Cafeteria Form
            </a>
            <br>
            <a href="Customer.jsp" class="list-group-item list-group-item-action">
                 Customer Details Form
            </a>
            <br>
            <a href="CustomerFeedback.jsp" class="list-group-item list-group-item-action">
                Customer Feedback Form
            </a>

        </div>
    </div>
</div>


<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
