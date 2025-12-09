<html>
<header>
    <title>Form Result</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">

</header>
<body>
<div class="d-flex justify-content-center mt-5">
    <div class="card" style="width: 28rem;">
        <div class="card-body">
            <form>
                <h1>Form Result page </h1>
                <p><b> Name :</b>${Name}</p>
                <p><b>Phone no :</b>${PhoneNo}</p>
                <p><b>Gender :</b>${Gender}</p>
                <p><b>Age :</b>${Age}</p>
                <p><b>Email :</b>${Email}</p>
                <p><b>Location :</b>${Location}</p>
                <p><b>Type Of RelationShip :</b>${TypeOfRelation}</p>
                <p style="color:green">${Success}</p>
                <p style="color:red">${fail}</p>

            </form>
        </div>
        <div class="text-center mt-3">
            <a href="DatingForm.jsp" class="btn btn-primary">Register</a>
        </div>
    </div>
</div>



</body>
</html>