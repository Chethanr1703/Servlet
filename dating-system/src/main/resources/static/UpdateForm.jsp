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
            justify-content: center;
            align-items: center;
            font-family: 'Segoe UI', sans-serif;
            background:  #d63384;;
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
            const phone = document.getElementById("phone").value.trim();
            const email = document.getElementById("email").value.trim();

            const age = document..getElementById("number").value.trim();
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

<div class="card">
    <h1>Dating Registration</h1>

    <form action="dating-register" method="get">


        <div class="mb-3">
            <label class="form-label">Full Name</label>
            <input type="text" class="form-control" id="name" name="name" value="${editDTO.name}" required>
        </div>


        <div class="mb-3">
            <label class="form-label">Phone No</label>
            <input type="number" class="form-control" id="number" name="phoneNo" value="${editDTO.phoneNo}" required>
        </div>




        <div class="mb-3">
            <label class="form-label d-block">Gender</label>

            <div class="d-flex gap-4">
                <div class="form-check">
                    <input class="form-check-input" type="radio" name="gender" value="${Male}" id="genderMale" value="Others" ${editDTO.gender == 'Male' ? 'checked' : ''}>
                    <label class="form-check-label" for="genderMale">Male</label>
                </div>

                <div class="form-check">
                    <input class="form-check-input" type="radio" name="gender" value="${Female}" id="genderFemale" value="Others" ${editDTO.gender == 'Female' ? 'checked' : ''}>
                    <label class="form-check-label" for="genderFemale">Female</label>
                </div>

                <div class="form-check">
                    <input class="form-check-input" type="radio" name="gender"  id="genderOther" value="Others" ${editDTO.gender == 'Others' ? 'checked' : ''}>
                    <label class="form-check-label" for="genderOther">Other</label>
                </div>
            </div>
        </div>
        <div class="mb-3">
            <label class="form-label">Age</label>
            <input type="number" class="form-control" id="age" name="age" value="${editDTO.age}" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Email</label>
            <input type="email" class="form-control" id="email" name="email" value="${editDTO.email}" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Location</label>
            <select class="form-select" id="location" name="location" value="${editDTO.location}" required>
                <option>Select</option>
                <option  value="Bengaluru" ${editDTO.location == 'Bengaluru' ? 'selected' : ''}>Bengaluru</option>
                <option  value="Mumbai" ${editDTO.location == 'Mumbai' ? 'selected' : ''}>Mumbai</option>
                <option  value="Delhi" ${editDTO.location == 'Delhi' ? 'selected' : ''}>Delhi</option>
                <option  value="Hyderabad" ${editDTO.location == 'Hyderabad' ? 'selected' : ''}>Hyderabad</option>
                <option  value="Chennai" ${editDTO.location == 'Chennai' ? 'selected' : ''}>Chennai</option>
            </select>
        </div>



        <div class="mb-3">
            <label class="form-label">Type of Relation</label>
            <select class="form-select" id="typeOfRelation" name="typeOfRelation" value="${editDTO.typeOfRelation}" required>
                <option>Select</option>
                <option  value="Friendship" ${editDTO.typeOfRelation == 'Friendship' ? 'selected' : ''}>Friendship</option>
                <option  value="Casual Dating" ${editDTO.typeOfRelation == 'Casual Dating' ? 'selected' : ''}>Casual Dating</option>
                <option  value="Serious Relationship" ${editDTO.typeOfRelation == 'Serious Relationship' ? 'selected' : ''}>Serious Relationship</option>
                <option  value="Marriage" ${editDTO.typeOfRelation == 'Marriage' ? 'selected' : ''}>Marriage</option>
            </select>
        </div>

        <button type="submit" id="submitBtn" class="btn btn-custom w-100">
            Update
        </button>

    </form>
</div>


<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
