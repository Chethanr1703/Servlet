<!doctype html>
<html lang="en">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Personal Information Form</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { background:#f6f8fb; }
        .section-card { margin-bottom:1.25rem; }
        .section-title { font-weight:600; }
    </style>
</head>
<body>
<div class="container py-4">
    <h2 class="mb-4">Personal Information Form</h2>

    <form id="personalInfoForm" action="survey" method="post">
        <div class="card section-card" style="background:#f0f7ff;">
            <div class="card-body">
                <h5 class="section-title" style="background:#007bff; color:white; padding:8px; border-radius:6px;">1. Personal Information</h5>
                <div class="row g-3 mt-2">
                    <div class="col-md-4"><label class="form-label">Name</label><input type="text" class="form-control" name="name"></div>
                    <div class="col-md-4"><label class="form-label">Age</label><input type="number" class="form-control" name="age"></div>
                    <div class="col-md-4"><label class="form-label">Date of Birth</label><input type="date" class="form-control" name="dob"></div>
                    <div class="col-md-4"><label class="form-label">Native Place</label><input type="text" class="form-control" name="nativePlace"></div>
                    <div class="col-md-4"><label class="form-label">Mother Tongue</label><input type="text" class="form-control" name="motherTongue"></div>
                    <div class="col-md-4"><label class="form-label">Complexion</label><input type="text" class="form-control" name="complexion"></div>
                </div>
            </div>
        </div>

        <div class="card section-card" style="background:#f0f7ff;">
            <div class="card-body">
                <h5 class="section-title" style="background:#007bff; color:white; padding:8px; border-radius:6px;">2. Contact Information</h5>
                <div class="row g-3 mt-2">
                    <div class="col-md-4"><label class="form-label">Mobile Number</label><input type="tel" class="form-control" name="mobile" pattern="[0-9]{10}"></div>
                    <div class="col-md-4"><label class="form-label">Email</label><input type="email" class="form-control" name="email"></div>
                </div>
            </div>
        </div>

        <div class="card section-card" style="background:#f0f7ff;">
            <div class="card-body">
                <h5 class="section-title" style="background:#007bff; color:white; padding:8px; border-radius:6px;">3. Identity Documents</h5>
                <div class="row g-3 mt-2">
                    <div class="col-md-4"><label class="form-label">Aadhaar Number</label><input type="text" class="form-control" name="aadhaar"></div>
                    <div class="col-md-4"><label class="form-label">PAN Card</label><input type="text" class="form-control" name="pan"></div>
                    <div class="col-md-4"><label class="form-label">Voter ID</label><input type="text" class="form-control" name="voterId"></div>
                    <div class="col-md-4"><label class="form-label">Passport Number</label><input type="text" class="form-control" name="passport"></div>
                    <div class="col-md-4"><label class="form-label">Ration Card No</label><input type="text" class="form-control" name="ration"></div>
                </div>
            </div>
        </div>


        <div class="card section-card" style="background:#f0f7ff;">
            <div class="card-body">
                <h5 class="section-title" style="background:#007bff; color:white; padding:8px; border-radius:6px;">4. Family Details</h5>
                <div class="row g-3 mt-2">
                    <div class="col-md-4"><label class="form-label">Father Name</label><input type="text" class="form-control" name="fatherName"></div>
                    <div class="col-md-4"><label class="form-label">Mother Name</label><input type="text" class="form-control" name="motherName"></div>
                    <div class="col-md-4"><label class="form-label">Married</label>
                        <input type="text" class="form-control" name="married">
                    </div>
                    <div class="col-md-4"><label class="form-label">Spouse Name</label><input type="text" class="form-control" name="spouseName"></div>
                    <div class="col-md-4"><label class="form-label">No of Children</label><input type="number" class="form-control" name="children"></div>
                    <div class="col-md-4"><label class="form-label">No of Family Members</label><input type="number" class="form-control" name="familyMembers"></div>
                </div>
            </div>
        </div>


        <div class="card section-card" style="background:#f0f7ff;">
            <div class="card-body">
                <h5 class="section-title" style="background:#007bff; color:white; padding:8px; border-radius:6px;">5. Education & Occupation</h5>
                <div class="row g-3 mt-2">
                    <div class="col-md-4"><label class="form-label">Education</label><input type="text" class="form-control" name="education"></div>
                    <div class="col-md-4"><label class="form-label">Occupation</label><input type="text" class="form-control" name="occupation"></div>
                    <div class="col-md-4"><label class="form-label">Income (yearly)</label><input type="number" class="form-control" name="income"></div>
                    <div class="col-md-4"><label class="form-label">Government Employee</label>
                        <input type="text" class="form-control" name="government">
                    </div>
                </div>
            </div>
        </div>


        <div class="card section-card" style="background:#f0f7ff;">
            <div class="card-body">
                <h5 class="section-title" style="background:#007bff; color:white; padding:8px; border-radius:6px;">6. Physical Details</h5>
                <div class="row g-3 mt-2">
                    <div class="col-md-4"><label class="form-label">Height (cm)</label><input type="number" class="form-control" name="height"></div>
                    <div class="col-md-4"><label class="form-label">Weight (kg)</label><input type="number" class="form-control" name="weight"></div>
                    <div class="col-md-4"><label class="form-label">Blood Group</label><input type="text" class="form-control" name="bloodGroup"></div>
                    <div class="col-md-4"><label class="form-label">Known Diseases</label><input type="text" class="form-control" name="diseases"></div>
                    <div class="col-md-4"><label class="form-label">Disabled</label>
                        <input type="text" class="form-control" name="disable">
                    </div>
                </div>
            </div>
        </div>

        <div class="card section-card" style="background:#f0f7ff;">
            <div class="card-body">
                <h5 class="section-title" style="background:#007bff; color:white; padding:8px; border-radius:6px;">7. Vehicle Details</h5>
                <div class="row g-3 mt-2">
                    <div class="col-md-4"><label class="form-label">Bike Number</label><input type="text" class="form-control" name="bikeNumber"></div>
                    <div class="col-md-4"><label class="form-label">Car Number</label><input type="text" class="form-control" name="carNumber"></div>
                    <div class="col-md-4"><label class="form-label">No of Cycles</label><input type="number" class="form-control" name="cycleCount"></div>
                </div>
            </div>
        </div>

        <div class="card section-card" style="background:#f0f7ff;">
            <div class="card-body">
                <h5 class="section-title" style="background:#007bff; color:white; padding:8px; border-radius:6px;">8. Property & Land Details</h5>
                <div class="row g-3 mt-2">
                    <div class="col-md-4"><label class="form-label">Land (acres)</label><input type="number" step="0.01" class="form-control" name="landAcres"></div>
                    <div class="col-md-4"><label class="form-label">Total Sites</label><input type="number" class="form-control" name="totalSites"></div>
                    <div class="col-md-4"><label class="form-label">RTC Number</label><input type="text" class="form-control" name="rtcNumber"></div>
                    <div class="col-md-4"><label class="form-label">Taxes Paid</label>
                        <input type="text" class="form-control" name="tax">
                    </div>
                </div>
            </div>
        </div>

        <div class="card section-card" style="background:#f0f7ff;">
            <div class="card-body">
                <h5 class="section-title" style="background:#007bff; color:white; padding:8px; border-radius:6px;">9. Financial & Insurance Details</h5>
                <div class="row g-3 mt-2">
                    <div class="col-md-4"><label class="form-label">Bank Account</label><input type="text" class="form-control" name="bankAccount"></div>
                    <div class="col-md-4"><label class="form-label">Insurance Company</label><input type="text" class="form-control" name="insuranceCompany"></div>
                    <div class="col-md-4"><label class="form-label">Insurance Number</label><input type="text" class="form-control" name="insuranceNo"></div>
                    <div class="col-md-4"><label class="form-label">Loan Number</label><input type="text" class="form-control" name="loanNo"></div>
                    <div class="col-md-4"><label class="form-label">Loan Balance</label><input type="number" class="form-control" name="loanBalance"></div>
                    <div class="col-md-4"><label class="form-label">Loan Type</label><input type="text" class="form-control" name="loanType"></div>
                    <div class="col-md-4"><label class="form-label">Share Holding</label><input type="text" class="form-control" name="shareHolding"></div>
                </div>
            </div>
        </div>

        <div class="card section-card" style="background:#f0f7ff;">
            <div class="card-body">
                <h5 class="section-title" style="background:#007bff; color:white; padding:8px; border-radius:6px;">10. Household & Personal Items</h5>
                <div class="row g-3 mt-2">
                    <div class="col-md-4"><label class="form-label">Laptop Model</label><input type="text" class="form-control" name="laptopModel"></div>
                    <div class="col-md-4"><label class="form-label">TV Model</label><input type="text" class="form-control" name="tvModel"></div>
                    <div class="col-md-4"><label class="form-label">Number of Shoes</label><input type="number" class="form-control" name="shoeCount"></div>
                    <div class="col-md-4"><label class="form-label">Shoe Size</label><input type="number" class="form-control" name="shoeSize"></div>
                    <div class="col-md-4"><label class="form-label">Electricity Bill No</label><input type="text" class="form-control" name="electricityBill"></div>
                    <div class="col-md-4"><label class="form-label">Water Bill No</label><input type="text" class="form-control" name="waterBill"></div>
                    <div class="col-md-4"><label class="form-label">Building Owner Name</label><input type="text" class="form-control" name="buildingOwner"></div>
                    <div class="col-md-8"><label class="form-label">Friends Names </label><input type="text" class="form-control" name="friends"></div>
                </div>
            </div>
        </div>

        <div class="card section-card" style="background:#f0f7ff;">
            <div class="card-body">
                <h5 class="section-title" style="background:#007bff; color:white; padding:8px; border-radius:6px;">11. Agriculture & Assets</h5>
                <div class="row g-3 mt-2">
                    <div class="col-md-4"><label class="form-label">Crop</label><input type="text" class="form-control" name="crop"></div>
                    <div class="col-md-4"><label class="form-label">Gold (grams)</label><input type="number" step="0.01" class="form-control" name="goldGrams"></div>
                    <div class="col-md-4"><label class="form-label">Silver (grams)</label><input type="number" step="0.01" class="form-control" name="silverGrams"></div>
                    <div class="col-md-4"><label class="form-label">Pet Name</label><input type="text" class="form-control" name="petName"></div>
                    <div class="col-md-4"><label class="form-label">No of Cows</label><input type="number" class="form-control" name="cowCount"></div>
                </div>
            </div>
        </div>

        <div class="d-flex justify-content-center mb-4">
            <button type="submit" class="btn btn-primary">Submit</button>
        </div>

    </form>
</div>


</body>
</html>
