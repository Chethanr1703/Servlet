<!--2. Coffee Land : Size by Acre, Total Plants, Total Yeild,
 Expenditure, Profit Made, Festilizer Quantity Used-->
<!--display entered info in CoffeeLandResult-->

<html>
<header>
    <title>
        Coffee Land
    </title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">

</header>
<body>
<div class="d-flex justify-content-center mt-5">
    <div class="card" style="width: 28rem;">
        <div class="card-body">
            <div class="center-wrapper">
                <form class="form-box" action="coffeeLand" method="post">
                    <h1 class="text-center mb-4">Coffee Land Details</h1>

                    <div class="mb-3">
                        <label class="form-label">Size Of Land</label>
                        <input type="number" class="form-control" name="size" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Total Plants</label>
                        <input type="number" class="form-control" name="plant" required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Total Yield</label>
                        <input type="number" class="form-control" name="yield" required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Expenditure</label>
                        <input type="number" class="form-control" name="expenditure" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Profit Made</label>
                        <input type="number" class="form-control" name="profit" required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Fertilizer Quantity</label>
                        <input type="number" class="form-control" name="fertilizer" required>
                    </div>
                    <button type="submit" class="btn btn-primary w-100">Send</button>
                </form>
            </div>
        </div>
    </div>
</div>

</body>
</html>