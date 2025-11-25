<html>
<header>
    <title>
        Matrimony Result
    </title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">

</header>
<body>

<div class="d-flex justify-content-center mt-5">

    <div class="card" style="width: 28rem;">
        <div class="card-body">
            <h1>Running Matrimony Result JSP</h1>
            <h2 class="text-center mb-4" id="valid"></h2>
            <form >
                <p style="color:red;">${DataInvalid}</p>
                <p style="color:green;">${DataValid}</p>

                <p><b>Email :</b> ${Email}</p>
                <p><b>ForWhom:</b> ${ForWhom}</p>
                <p><b>Gender:</b> ${Gender}</p>
                <p><b>DOB:</b> ${DOB}</p>
                <p><b>Mother Tongue:</b> ${MotherTongue}</p>
                <p><b>Religion:</b> ${Religion}</p>
                <p><b>Status :</b> ${Status}</p>
                <p><b>Height:</b> ${Height}</p>





            </form>
        </div>
    </div>
</div>



</body>
</html>