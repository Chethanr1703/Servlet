<!DOCTYPE html>
<html lang="en">
<head>
    <title>Dating App Registration</title>
    <meta charset="UTF-8">

    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            min-height: 100vh;
            display: flex;
            flex-direction: column;
            align-items: center;
            font-family: 'Segoe UI', sans-serif;
            background: #d63384;
            padding-top: 80px; /* so form doesn't hide behind navbar */
        }

        .card {
            background: #ffffff;
            border-radius: 20px;
            padding: 25px;
            width: 30rem;
            box-shadow: 0px 8px 20px rgba(0,0,0,0.2);
        }

        h1 {
            text-align: center;
            font-weight: bold;
            color: #dc3545;
        }

        .btn-custom {
            background-color: #dc3545;
            border: none;
            padding: 10px;
            font-size: 18px;
            border-radius: 10px;
        }

        .btn-custom:hover {
            background-color: #b02a37;
        }
    </style>

    <script>
        function validateForm() {
            const name = document.getElementById("name").value.trim();
            const phone = document.getElementById("number").value.trim();
            const email = document.getElementById("email").value.trim();

            const age = document.getElementById("age").value.trim();
            const gender = document.querySelector("input[name='gender']:checked");

            const location = document.getElementById("location").value;
            const typeOfRelation = document.getElementById("typeOfRelation").value;

            const submitBtn = document.getElementById("submitBtn");

            let valid = true;

            const phoneReg = /^[6-9]\d{9}$/;
            const emailReg = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[A-Za-z]{2,}$/;

            if (name.length < 3) valid = false;
            if (!phoneReg.test(phone)) valid = false;
            if (!emailReg.test(email)) valid = false;
            if (!age) valid = false;
            if (!gender) valid = false;
            if (location === "Select") valid = false;
            if (typeOfRelation === "Select") valid = false;

            submitBtn.disabled = !valid;
        }

        window.onload = validateForm;
    </script>
</head>

<body oninput="validateForm()" onchange="validateForm()">

<!-- ✅ NAVBAR ADDED HERE -->
<nav class="navbar navbar-expand-lg navbar-dark bg-primary shadow-sm fixed-top">
    <div class="container">
        <a class="navbar-brand fw-bold" href="#">LoveMeet</a>

        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav"
                aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse justify-content-end" id="navbarNav">
            <ul class="navbar-nav">
                <li class="nav-item"><a class="nav-link active" href="#">Home</a></li>
                <li class="nav-item"><a class="nav-link" href="DatingForm.jsp">Register</a></li>
                <li class="nav-item"><a class="nav-link" href="">Login</a></li>
                <li class="nav-item"><a class="nav-link" href="">Matches</a></li>
                <li class="nav-item"><a class="nav-link" href="SearchForm1.jsp">Search By Name</a></li>
                <li class="nav-item"><a class="nav-link" href="SearchForm.jsp">Search</a></li>
            </ul>
        </div>
    </div>
</nav>
<!-- END NAVBAR -->


<div class="card">
    <h1>Dating Registration</h1>

    <form action="dating-register" method="post">

        <div class="mb-3">
            <label class="form-label">Full Name</label>
            <input type="text" class="form-control" id="name" name="name" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Phone No</label>
            <input type="number" class="form-control" id="number" name="phoneNo" required>
        </div>

        <div class="mb-3">
            <label class="form-label d-block">Gender</label>

            <div class="d-flex gap-4">
                <div class="form-check">
                    <input class="form-check-input" type="radio" name="gender" value="Male" id="genderMale">
                    <label class="form-check-label" for="genderMale">Male</label>
                </div>

                <div class="form-check">
                    <input class="form-check-input" type="radio" name="gender" value="Female" id="genderFemale">
                    <label class="form-check-label" for="genderFemale">Female</label>
                </div>

                <div class="form-check">
                    <input class="form-check-input" type="radio" name="gender" value="Other" id="genderOther">
                    <label class="form-check-label" for="genderOther">Other</label>
                </div>
            </div>
        </div>

        <div class="mb-3">
            <label class="form-label">Age</label>
            <input type="number" class="form-control" id="age" name="age" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Email</label>
            <input type="email" class="form-control" id="email" name="email" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Location</label>
            <select class="form-select" id="location" name="location" required>
                <option>Select</option>
                <option>Bengaluru</option>
                <option>Mumbai</option>
                <option>Delhi</option>
                <option>Hyderabad</option>
                <option>Chennai</option>
            </select>
        </div>

        <div class="mb-3">
            <label class="form-label">Type of Relation</label>
            <select class="form-select" id="typeOfRelation" name="typeOfRelation" required>
                <option>Select</option>
                <option>Friendship</option>
                <option>Casual Dating</option>
                <option>Serious Relationship</option>
                <option>Marriage</option>
            </select>
        </div>

        <button type="submit" id="submitBtn" class="btn btn-custom w-100">
            Register
        </button>

    </form>
</div>


<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
