<html>
<header>
    <title>
        Survey Result
    </title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">

</header>
<body>

<div class="d-flex justify-content-center mt-5">

    <div class="card" style="width: 38rem;">
        <div class="card-body">
            <h1>Running Survey Result JSP</h1>
            <h2 class="text-center mb-4">Survey Personal Details</h2>
            <form  >

                <p style="color:red;">${DataInvalid}</p>
                <p style="color:green;">${DataValid}</p>

                <p><b>Name :</b> ${Name}</p>
                <p><b>Age :</b> ${Age}</p>
                <p><b>DOB :</b> ${Dob}</p>
                <p><b>NativePlace :</b> ${NativePlace}</p>
                <p><b>MotherTongue :</b> ${MotherTongue}</p>
                <p><b>Complexion :</b>${Complexion}</p>

                <p><b>Aadhaar No  :</b>${Aadhaar}</p>
                <p><b>Pan No :</b>${Pan}</p>
                <p><b>VoterId No :</b>${VoterId}</p>
                <p><b>Passport No :</b>${Passport}</p>
                <p><b>Ration Card No :</b>${Ration}</p>

                <p><b>Father Name :</b>${FatherName}</p>
                <p><b>Mother Name :</b>${MotherName}</p>
                <p><b>Married  :</b>${Married}</p>
                <p><b>Spouse Name :</b>${SpouseName}</p>
                <p><b>No Of Children</b>${Children}</p>
                <p><b>No Of Family Member :</b>${FamilyMembers}</p>

                <p><b>Education : </b>${Education}</p>
                <p><b>Education :</b> ${Education}</p>
                <p><b>Occupation :</b> ${Occupation}</p>
                <p><b>Income :</b> ${Income}</p>
                <p><b>Government Employee :</b> ${GovEmployee}</p>


                <p><b>Height :</b> ${Height}</p>
                <p><b>Weight :</b> ${Weight}</p>
                <p><b>Blood Group :</b> ${BloodGroup}</p>
                <p><b>Diseases :</b> ${Diseases}</p>
                <p><b>Disabled :</b> ${Disabled}</p>


                <p><b>Bike Number :</b> ${BikeNumber}</p>
                <p><b>Car Number :</b> ${CarNumber}</p>
                <p><b>No of Cycles :</b> ${CycleCount}</p>


                <p><b>Land (Acres) :</b> ${LandAcres}</p>
                <p><b>Total Sites :</b> ${TotalSites}</p>
                <p><b>RTC Number :</b> ${RtcNumber}</p>
                <p><b>Taxes Paid :</b> ${TaxesPaid}</p>


                <p><b>Bank Account :</b> ${BankAccount}</p>
                <p><b>Insurance Company :</b> ${InsuranceCompany}</p>
                <p><b>Insurance Number :</b> ${InsuranceNo}</p>
                <p><b>Loan Number :</b> ${LoanNo}</p>
                <p><b>Loan Balance :</b> ${LoanBalance}</p>
                <p><b>Loan Type :</b> ${LoanType}</p>
                <p><b>Share Holding :</b> ${ShareHolding}</p>


                <p><b>Laptop Model :</b> ${LaptopModel}</p>
                <p><b>TV Model :</b> ${TvModel}</p>
                <p><b>No of Shoes :</b> ${ShoeCount}</p>
                <p><b>Shoe Size :</b> ${ShoeSize}</p>
                <p><b>Electricity Bill No :</b> ${ElectricityBill}</p>
                <p><b>Water Bill No :</b> ${WaterBill}</p>
                <p><b>Building Owner :</b> ${BuildingOwner}</p>
                <p><b>Friends :</b> ${Friends}</p>


                <p><b>Crop :</b> ${Crop}</p>
                <p><b>Gold (Grams) :</b> ${GoldGrams}</p>
                <p><b>Silver (Grams) :</b> ${SilverGrams}</p>
                <p><b>Pet Name :</b> ${PetName}</p>
                <p><b>Cow Count :</b> ${CowCount}</p>
            </form>
        </div>
    </div>
</div>

</body>
</html>