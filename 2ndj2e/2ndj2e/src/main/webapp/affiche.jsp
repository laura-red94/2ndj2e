<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Affiche log</title>
</head>
<body>
	<h2>Auffichage des infos de login</h2>
	<% String mail =request.getParameter("mail");
		String mdp =request.getParameter("mdp");
	%>
	<b>Identifiant : </b> <%=mail %> <br>
	<b>Mot de passe : </b> <%=mdp %> <br>
</body>
</html>