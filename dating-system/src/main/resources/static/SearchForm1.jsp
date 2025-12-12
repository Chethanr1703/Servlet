<!DOCTYPE html>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html lang="en" xmlns:c="http://www.w3.org/1999/XSL/Transform">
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
                <li class="nav-item"><a class="nav-link" href="SearchForm1.jsp">SearchName</a></li>
                <li class="nav-item"><a class="nav-link" href="SearchForm.jsp">Search</a></li>
            </ul>
        </div>
    </div>
</nav>
<div class="card-container">
<div class="card shadow-lg p-4" style="width: 90%; max-width: 1100px; background: rgba(255,255,255,0.95);">

    <h2>Search By Name</h2>
    <form action="nameSearch" method="post">
        <div class="mb-3">
            <label for="name" class="form-label">Enter the Name</label>
            <input type="text" class="form-control" name="name" id="name">
        </div>
        <div class="container">
            <div class="row">
                <div class="col">
                    <input type="submit" value="Submit" name="submit" class="btn btn-primary btn-lg"/>
                </div>
                <div class="col">
                    <input type="submit" value="Clear" name="submit" class="btn btn-primary btn-lg"/>
                </div>

            </div>
        </div>


        <table class="table">
            <c:if test ="${formDTO !=null}">
                <tr>
                    <th>Full Name</th>
                    <th>Phone No</th>
                    <th>Gender</th>
                    <th>Age</th>
                    <th>Email</th>
                    <th>Location</th>
                    <th>TypeOfRelation</th>
                </tr>

            </c:if>
            <c:forEach var="dto" items="${formDTO}">
                <tr>
                     <td><Strong>${dto.name}</Strong></td>
                    <td> <Strong>${dto.phoneNo}</Strong></td>
                    <td> <Strong>${dto.gender}</Strong></td>
                    <td> <Strong>${dto.age}</Strong></td>
                    <td> <Strong>${dto.email}</Strong></td>
                    <td>  <Strong>${dto.location}</Strong></td>
                    <td><Strong>${dto.typeOfRelation}</Strong></td>

                    <td>
                            <button class="btn btn-primary btn-lg" ><a href="edit?phoneNo=${dto.phoneNo}" style="color:white; text-decoration:none">Edit</a></button>
</td>

                </tr>
            </c:forEach>
        </table>


        <span style="color:red;">${error}</span>

    </form>
</div>
</div>



<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>


</body>
</html>

