function data(){
var a=document.getElementById("n1").value;
var b=document.getElementById("n2").value;
var c=document.getElementById("n3").value;
var d=document.getElementById("n4").value;

if(a.length>=10 || a.length==0){
    alert("name must be lest than 11 char and more than 0");
    return false;
}
if(!b.includes("@")||!b.includes(".")){
    alert("email is invalid");
    return false;
}
if(c.length!=6){
    alert("password need to be 6 digit");
    return false;
}
if(a>1 && a<80){
    alert("age is not between 1 to 80");
    return false;
}
else{
    return true;
}
}