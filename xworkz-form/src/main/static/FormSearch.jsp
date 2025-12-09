<!DOCTYPE html>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html lang="en" >
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title> Registration</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>

        .form-container {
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
<div class="form-container">
    <h2>X-workz Form Search</h2>
    <form action="x-workz" method="get">
        <div class="mb-3">
            <label for="usn" class="form-label">USN:</label>
            <input type="text" class="form-control" name="usn" id="usn">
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

        <c:if test="${dto !=null}">
            <a href="edit?usn=${dto.usn}">Edit</a>

                <span style="color:green;">Name : ${dto.name}</span><br>
                <span style="color:green;">Phone No : ${dto.phoneNumber}</span><br>
                <span style="color:green;">Email : ${dto.email}</span><br>
                <span style="color:green;">USN : ${dto.usn}</span><br>
                <span style="color:green;">Qualification : ${dto.qualification}</span><br>
                <span style="color:green;">Stream : ${dto.stream}</span><br>
                <span style="color:green;">YOP : ${dto.yearOfPassing}</span>

        </c:if>

        <span style="color:red;">${message}</span>

    </form>
</div>



<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>


</body>
</html>
