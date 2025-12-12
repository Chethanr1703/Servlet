<html>
<header>
    <title>Form Result</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">

</header>
<body>
<nav class="navbar navbar-expand-lg navbar-dark bg-primary shadow-sm">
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
<div class="d-flex justify-content-center mt-5">
    <div class="card" style="width: 28rem;">
        <div class="card-body">
            <form>
                <h1>Form Result page </h1>
                <p><b> Name :</b>${dto.name}</p>
                <p><b>Phone no :</b>${dto.phoneNo}</p>
                <p><b>Gender :</b>${dto.gender}</p>
                <p><b>Age :</b>${dto.age}</p>
                <p><b>Email :</b>${dto.email}</p>
                <p><b>Location :</b>${dto.location}</p>
                <p><b>Type Of RelationShip :</b>${dto.typeOfRelation}</p>
                <p style="color:green">${Success}</p>
                <p style="color:red">${fail}</p>

            </form>
        </div>
        <div class="text-center mt-3">
            <a href="index.jsp" class="btn btn-primary">Back to Home</a>
        </div>
    </div>
</div>



</body>
</html>