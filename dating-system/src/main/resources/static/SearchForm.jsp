<!DOCTYPE html>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html lang="en" >
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title> Search</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>        .form-container {
            background: rgba(255, 255, 255, 0.95);
            padding: 30px;
            border-radius: 15px;
            max-width: 600px;
            margin: 50px auto;
            box-shadow: 0 8px 16px rgba(0,0,0,0.3);
        }
        h2 {
            text-align: center;
            margin-bottom: 25px;
        }
    </style>
</head>
<body>

<nav class="navbar navbar-expand-lg navbar-dark bg-primary shadow-sm">
    <div class="container">
        <a class="navbar-brand fw-bold" href="#">LoveMeet</a>
        <div class="collapse navbar-collapse justify-content-end" id="navbarNav">
            <ul class="navbar-nav">
                <li class="nav-item"><a class="nav-link active" href="#">Home</a></li>
                <li class="nav-item"><a class="nav-link" href="DatingForm.jsp">Register</a></li>
                <li class="nav-item"><a class="nav-link" href="">Login</a></li>
                <li class="nav-item"><a class="nav-link" href="">Matches</a></li>
                <li class="nav-item"><a class="nav-link" href="SearchForm1.jsp">SearchByName</a></li>
                <li class="nav-item"><a class="nav-link" href="SearchForm.jsp">Search</a></li>
            </ul>
        </div>
    </div>
</nav>

<div class="form-container">
    <h2> Form Search</h2>
    <form action="dating-register" method="get">
        <div class="mb-3">
            <label for="number" class="form-label">Phone Number:</label>
            <input type="number" class="form-control" name="phoneNo" id="number" >
        </div>
        <div class="container">
            <div class="row">
                <div class="col">
                    <input type="submit" value="Submit" name="submit" class="btn btn-primary btn-lg"/>
                </div>
                <div class="col">
                    <input type="submit" value="Clear" name="submit" class="btn btn-primary btn-lg"/>
                </div>
                <div class="col">
                    <div class="col">
                        <button class="btn btn-primary btn-lg" ><a href="edit?phoneNo=${formDTO.phoneNo}" style="color:white; text-decoration:none">Update</a></button>
                    </div>
                </div>
            </div>
        </div>

        <c:if test ="${formDTO !=null}">

            <Strong>Name  : ${formDTO.name}</Strong><br>
            <Strong>Phone No  : ${formDTO.phoneNo}</Strong><br>
            <Strong>Gender  : ${formDTO.gender}</Strong><br>
            <Strong>Age  : ${formDTO.age}</Strong><br>
            <Strong>Email  : ${formDTO.email}</Strong><br>
            <Strong>Location  : ${formDTO.location}</Strong><br>
            <Strong>TypeOfRelationShip  : ${formDTO.typeOfRelation}</Strong><br>
        </c:if>

        <span style="color:red;">${message}</span>

    </form>
</div>



<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>


</body>
</html>

