<!--3. Cafeteria : name, location, Type, price , Franchise Name ,Owner Name, Gst No-->
<!--display entered into in CafeteriaResult.jsp-->

<html>
<header>
    <title>
Cafeteria
    </title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">

</header>
<body>
<div class="d-flex justify-content-center mt-5">
    <div class="card" style="width: 28rem;">
        <div class="card-body">
            <div class="center-wrapper">
                <form class="form-box" action="cafeteria" method="post">
                    <h1 class="text-center mb-4">Cafeteria Page</h1>
                    <div class="mb-3">
                        <label class="form-label">Cafeteria Name</label>
                        <input type="text" class="form-control" name="name" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Location</label>
                        <input type="text" class="form-control" name="location" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Cafeteria Type</label>
                        <select class="form-select" name="type" required>
                            <option selected disabled>Select Type</option>
                            <option value="institute">Institute</option>
                            <option value="school">School</option>
                            <option value="work">Work</option>
                        </select>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Price</label>
                        <input type="number" class="form-control" name="price" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Franchise Name</label>
                        <input type="text" class="form-control" name="franchise" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Owner Name</label>
                        <input type="text" class="form-control" name="owner" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">GST No</label>
                        <input type="number" class="form-control" name="gst" required>
                    </div>
                    <button type="submit" class="btn btn-primary w-100">Send</button>
                </form>
            </div>
        </div>
    </div>
</div>

</body>
</html>