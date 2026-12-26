function data(){
var a=document.getElementById("n1").value;
var b=document.getElementById("n2").value;
var c=document.getElementById("n3").value;

var branch=prompt("course");
document.getElementById("name").innerHTML=a;
document.getElementById("roll").innerHTML=b;
document.getElementById("gender").innerHTML=c;
document.getElementById("course").innerHTML=branch;



return false;


}