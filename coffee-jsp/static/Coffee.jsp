<!--//1. Coffee : type,price,quantity,farmer,location-->
<!--Display entered info in CoffeeResult.jsp with total Cost-->
<html>
<header>
    <title>Coffee JSP</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
</header>
<body>
<div class="d-flex justify-content-center mt-5">
<div class="card" style="width: 28rem;">
    <div class="card-body">
        <div class="center-wrapper">
            <form class="form-box" action="coffee" method="post">
                <h1>Coffee Page</h1>
                <div class="mb-3">
                    <label for="coffeeType" class="form-label">Type of Coffee</label>
                    <select class="form-select" id="coffeeType" name="type" required>
                        <option value="" selected disabled>Coffee Type</option>
                        <option value="Arabica">Arabica</option>
                        <option value="Robusta">Robusta</option>
                        <option value="Excelsa">Excelsa</option>
                        <option value="Liberica">Liberica</option>
                    </select>
                </div>
                <div class="mb-3">
                    <label for="price" class="form-label">Price</label>
                    <input type="number" class="form-control" id="price" name="price" required>
                </div>


                <div class="mb-3">
                    <label for="qty" class="form-label">Quantity</label>
                    <input type="number" class="form-control" id="qty" name="qty" required>
                </div>
                <div class="mb-3">
                    <label for="farmer" class="form-label">Farmer</label>
                    <input type="text" class="form-control" id="farmer" name="farmer" required>
                </div>
                <div class="mb-3">
                    <label for="location" class="form-label">Location</label>
                    <input type="text" class="form-control" id="location" name="location" required>
                </div>
                <button type="submit" class="btn btn-primary w-100">Send</button>

            </form>
        </div>
    </div>
</div>
</div>

</body>
</html>
