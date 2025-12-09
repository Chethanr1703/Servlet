<html>
<header>
    <title>Form Result</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">

</header>
<body>
<div class="d-flex justify-content-center mt-5">
    <div class="card" style="width: 28rem;">
        <div class="card-body">
            <h1>Running Form Result JSP</h1>
            <form>
                <h1>Form Result page </h1>
                <p><b> Name :</b>${Name}</p>
                <p><b>Phone no :</b>${Phone}</p>
                <p><b>Email :</b>${Email}</p>
                <p><b>USN :</b>${USN}</p>
                <p><b>Qualification :</b>${Qualification}</p>
                <p><b>Stream :</b>${Stream}</p>
                <p><b>Year Of Passing :</b>${YOP}</p>
            </form>
        </div>
    </div>
</div>


</body>
</html>