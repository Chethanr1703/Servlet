<!DOCTYPE html>
<html>
<head>
    <title>Registration JSP</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            min-height: vh;
            display: flex;
            justify-content: center;
            align-items: center;
            font-family: 'Segoe UI', sans-serif;
        }

        .card {
            background: #ffffffd9;
            backdrop-filter: blur(8px);
            border-radius: 20px;
            padding: 25px;
            box-shadow: 0px 8px 20px rgba(0,0,0,0.2);
        }

        h1 {
            text-align: center;
            font-weight: bold;
            color: #2C73D2;
        }

        label {
            font-weight: 600;
        }

        .btn-custom {
            background-color: #2C73D2;
            border: none;
            padding: 10px;
            font-size: 18px;
            border-radius: 10px;
            transition: 0.3s;
        }

        .btn-custom:hover {
            background-color: #845EC2;
            transform: scale(1.03);
        }

        select, input {
            border-radius: 8px !important;
        }

        #labelFor {
            color: #5C2E91;
            font-size: 18px;
        }
    </style>

    <script>
        function validateForm() {
            const name = document.getElementById("name").value.trim();
            const number = document.getElementById("number").value.trim();
            const email = document.getElementById("email").value.trim();
            const usn = document.getElementById("usn").value.trim();
            const qualification = document.getElementById("qualification").value;
            const stream = document.getElementById("stream").value;
            const yop = document.getElementById("yop").value;
            const submitBtn = document.getElementById("submitBtn");

            let valid = true;


            const emailReg = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[A-Za-z]{2,}$/;


            const phoneReg = /^[6-9]\d{9}$/;


            if (name.length < 3) valid = false;
            if (!phoneReg.test(number)) valid = false;
            if (!emailReg.test(email)) valid = false;


            if (qualification.trim() === "") valid = false;


            if (stream === "Select") valid = false;
            if (yop === "Select") valid = false;


            if (usn !== "" && usn.length !==10) valid = false;


            submitBtn.disabled = !valid;
        }


        function updateLabel() {

            validateForm();
        }

        window.addEventListener("DOMContentLoaded", validateForm);
    </script>

</head>

<body oninput="updateLabel()" onchange="validateForm()">

<div class="card" style="width: 30rem;">
    <h1>X-workz Registration</h1>

    <form action="formUpdate" method="get">

        <div class="mb-3">
            <label>Full Name</label>
            <input type="text" class="form-control" id="name" name="name" value="${editDTO.name}" required>
        </div>

        <div class="mb-3">
            <label>Contact Number</label>
            <input type="number" class="form-control" id="number" name="number" value="${editDTO.phoneNumber}" required>
        </div>

        <div class="mb-3">
            <label>Email</label>
            <input type="email" class="form-control" id="email" name="email" value="${editDTO.email}" required>
        </div>

        <div class="mb-3">
            <label>USN No</label>
            <input type="text" class="form-control" id="usn" name="usn" value="${editDTO.usn}">
        </div>

        <div class="mb-3">
            <label>Qualification</label>
            <select class="form-select" id="qualification" name ="qualification">
                <option selected disabled> </option>
                <option value="B.E">B.E</option>
                <option value="BCA">BCA</option>
                <option value="MCA">MCA</option>
                <option value="M.tech">M.Tech</option>
                <option value="B.tech">B.Tech</option>
            </select>
        </div>

        <div class="mb-3">
            <label>Stream</label>
            <select class="form-select" id="stream" name="stream" >
                <option selected disabled>Select</option>
                <option value="Computer science">Computer Science Engineering</option>
                <option value="Electronics and communication">Electronics and Communication Engineering</option>
                <option value="Data science">Data Science</option>
                <option value="AIML">Artificial Intelligence and Machine Learning</option>
                <option value="Cyber Security">Cyber Security </option>
                <option value="Civil">Civil Engineering</option>
                <option value="Mechanical">Mechanical Engineering</option>
            </select>
        </div>

        <div class="mb-3">
            <label>YOP(year of passing)</label>
            <select class="form-select" id="yop" name="yop" >
                <option selected disabled>Select</option>
                <option value="2024">2024</option>
                <option value="2025">2025</option>
                <option value="2026">2026</option>
                <option value="2027">2027</option>
                <option value="2028">2028</option>
            </select>
        </div>

        <button type="submit" id="submitBtn"  class="btn btn-custom w-100">Update</button>
    </form>
</div>

</body>
</html>

