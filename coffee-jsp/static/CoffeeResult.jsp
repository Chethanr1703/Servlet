<html>
<header>
    <title>
        Coffee Result
    </title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">

</header>
<body>

<div class="d-flex justify-content-center mt-5">

    <div class="card" style="width: 28rem;">
        <div class="card-body">
            <h1>Running Coffee Result JSP</h1>
            <h2 class="text-center mb-4">Coffee Details</h2>
            <form >
                    <p><b>Type Of Coffee:</b> ${coffeeType}</p>
                    <p><b>Coffee Quantity:</b> ${CoffeeQuantity}</p>
                    <p><b>Farmer Name:</b> ${farmer}</p>
                    <p><b>Location:</b> ${location}</p>
                    <p><b>Total Price:</b> ${coffeePrice * CoffeeQuantity}</p>

            </form>
        </div>
    </div>
</div>

</body>
</html>