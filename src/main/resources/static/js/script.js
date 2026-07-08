// Sidebar Active Menu

const menuItems = document.querySelectorAll(".sidebar ul li");

menuItems.forEach(item => {

    item.addEventListener("click", function () {

        menuItems.forEach(i => i.classList.remove("active"));

        this.classList.add("active");

    });

});


// Delete Confirmation

function confirmDelete(){

    return confirm("Are you sure you want to delete this student?");

}


// Search Student Table

function searchStudent(){

    let input = document.getElementById("searchInput");

    if(!input) return;

    let filter = input.value.toUpperCase();

    let table = document.getElementById("studentTable");

    let tr = table.getElementsByTagName("tr");

    for(let i=1;i<tr.length;i++){

        let td = tr[i].getElementsByTagName("td")[1];

        if(td){

            let txtValue = td.textContent || td.innerText;

            if(txtValue.toUpperCase().indexOf(filter) > -1){

                tr[i].style.display="";

            }else{

                tr[i].style.display="none";

            }

        }

    }

}


// Form Validation

function validateForm(){

    let name=document.getElementById("name");

    if(name && name.value.trim()==""){

        alert("Student Name is required");

        return false;

    }

    return true;

}


// Welcome Message

window.onload=function(){

    console.log("Student Management System Loaded Successfully");

}