<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>School Website</title>
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<style>
*{box-sizing:border-box}
body{margin:0;font-family:Arial;background:#f4f6f9}
header{background:#0a3d62;color:#fff;padding:15px;text-align:center}
nav{background:#1e90ff;display:flex;flex-wrap:wrap;justify-content:center}
nav a{color:white;padding:12px 18px;text-decoration:none;font-weight:bold;cursor:pointer}
nav a:hover{background:#0a3d62}

.container{padding:20px}
.section{display:none;background:#fff;padding:20px;border-radius:8px;margin-bottom:20px}
.section.active{display:block}

.admin{display:none;border:2px dashed #1e90ff;padding:15px;margin-top:15px}

.grid{display:grid;grid-template-columns:repeat(auto-fit,minmax(220px,1fr));gap:15px}
.card{background:#eef3f7;padding:15px;border-radius:8px}

input,textarea,button{width:100%;padding:8px;margin-top:8px}
button{background:#1e90ff;color:white;border:none;border-radius:4px;cursor:pointer}

.director-box{
    display:flex;
    gap:20px;
    align-items:center;
    flex-wrap:wrap;
}
.director-box img{
    width:160px;
    height:200px;
    object-fit:cover;
    border-radius:8px;
    border:2px solid #1e90ff;
}

footer{background:#0a3d62;color:white;text-align:center;padding:15px}

@media(max-width:600px){
    header h1{font-size:22px}
    .director-box{flex-direction:column;text-align:center}
}
</style>
</head>

<body>

<header>
<h1>G.R.M PUBLIC SCHOOL</h1>
<p>Excellence in Education</p>
<button onclick="adminLogin()">Owner Login</button>
</header>

<nav>
<a onclick="showPage('home')">Home</a>
<a onclick="showPage('about')">About</a>
<a onclick="showPage('academics')">Academics</a>
<a onclick="showPage('faculty')">Faculty</a>
<a onclick="showPage('facilities')">Facilities</a>
<a onclick="showPage('student')">Student Corner</a>
<a onclick="showPage('cultural')">Cultural</a>
<a onclick="showPage('contact')">Contact</a>
</nav>

<div class="container">

<div id="home" class="section active">
<h2>Welcome</h2>
<p>Welcome to our school website.</p>
</div>

<!-- ABOUT + DIRECTOR -->
<div id="about" class="section">
<h2>About Us</h2>

<h3>Director’s Message</h3>
<div class="director-box">
    <img id="directorImg" src="" alt="Director Photo">
    <p id="directorText">Education is the most powerful weapon to change the world.</p>
</div>

<div class="admin">
<textarea id="directorMsg" placeholder="Edit Director Thought"></textarea>
<input type="file" id="directorPhoto" accept="image/*">
<button onclick="updateDirector()">Update Thought</button>
<button onclick="uploadDirectorPhoto()">Upload Director Photo</button>
</div>
</div>

<div id="academics" class="section">
<h2>Academics</h2>
<ul id="academicList">
<li>Primary School</li>
<li>Middle School</li>
<li>Senior School</li>
</ul>

<div class="admin">
<input id="newAcademic" placeholder="Add academic detail">
<button onclick="addAcademic()">Add</button>
</div>
</div>

<div id="faculty" class="section">
<h2>Faculty</h2>
<div class="grid" id="facultyGrid"></div>

<div class="admin">
<input type="file" id="facultyPhoto" accept="image/*">
<button onclick="uploadMedia('facultyPhoto','facultyGrid')">Add Faculty Photo</button>
</div>
</div>

<div id="facilities" class="section">
<h2>Facilities</h2>
<ul>
<li>Library</li>
<li>Computer Lab</li>
<li>Sports Ground</li>
</ul>
</div>

<!-- STUDENT CORNER -->
<div id="student" class="section">
<h2>Student Corner</h2>

<h3>📚 Books</h3>
<ul id="bookList">

</ul>

<div class="admin">
<input id="newBook" placeholder="Add Book Detail">
<button onclick="addBook()">Add Book</button>
</div>

<hr>

<h3>👔 Uniform Details</h3>
<ul id="dressList">

</ul>

<div class="admin">
<input id="newDress" placeholder="Add Dress Detail">
<button onclick="addDress()">Add Dress</button>
</div>
</div>

<div id="cultural" class="section">
<h2>Cultural Activities</h2>
<div class="grid" id="gallery"></div>

<div class="admin">
<input type="file" id="culturalMedia" accept="image/*,video/*">
<button onclick="uploadMedia('culturalMedia','gallery')">Upload Media</button>
</div>
</div>

<div id="contact" class="section">
<h2>Contact</h2>
<p><b>Address:</b>MAHARSHI NAGAR,CHHOTA BARIYARPUR,MOTIHARI,EAST CHAMPARAN,PIN CODE-845401,BIHAR,INDIA</p>
<p><b>Phone:</b> +91 8271790556</p>
<p><b>Email:</b> grmpublicschool@gmail.com</p>
</div>

</div>

<footer>
<p>© 2026 GRM PUBLIC SCHOOL</p>
</footer>

<script>
function showPage(id){
    document.querySelectorAll('.section').forEach(s=>s.classList.remove('active'));
    document.getElementById(id).classList.add('active');
}

function adminLogin(){
    const pass=prompt("Enter Owner Password:");
    if(pass==="admin123"){
        localStorage.setItem("admin","true");
        enableAdmin();
        alert("Owner Mode Enabled");
    }else alert("Wrong Password");
}

function enableAdmin(){
    if(localStorage.getItem("admin")==="true"){
        document.querySelectorAll('.admin').forEach(a=>a.style.display="block");
    }
}
enableAdmin();

function updateDirector(){
    if(directorMsg.value){
        directorText.innerText=directorMsg.value;
        directorMsg.value="";
    }
}

function uploadDirectorPhoto(){
    const file=document.getElementById("directorPhoto").files[0];
    if(!file) return;
    const reader=new FileReader();
    reader.onload=()=>directorImg.src=reader.result;
    reader.readAsDataURL(file);
}

function addAcademic(){
    if(newAcademic.value){
        academicList.innerHTML+=`<li>${newAcademic.value}</li>`;
        newAcademic.value="";
    }
}

function addBook(){
    if(newBook.value){
        bookList.innerHTML+=`<li>${newBook.value}</li>`;
        newBook.value="";
    }
}

function addDress(){
    if(newDress.value){
        dressList.innerHTML+=`<li>${newDress.value}</li>`;
        newDress.value="";
    }
}

function uploadMedia(inputId,targetId){
    const file=document.getElementById(inputId).files[0];
    if(!file) return;
    const reader=new FileReader();
    reader.onload=()=>{
        const div=document.createElement("div");
        div.className="card";
        div.innerHTML=file.type.startsWith("image")
            ? `<img src="${reader.result}">`
            : `<video controls src="${reader.result}"></video>`;
        document.getElementById(targetId).appendChild(div);
    };
    reader.readAsDataURL(file);
}
</script>

</body>
</html>

