<%-- 
    Document   : index.jsp
    Created on : 29 oct 2025, 19:34:16
    Author     : norma
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Agregar Pokemon</title>
        <link href="css/styles.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <h1>Agregar un nuevo pokemon</h1>
        <form action="agregar-pokemon" method="POST">
            
            <label>Nombre:</label>
            <input name="nombre" type="text" required/>
            
            <label>Número:</label>
            <input name="numero" type="number" required/>
            
            <label>Tipo:</label>
            <input name="tipo" type="text" required/>
            
            <label>URL de la imágen:</label>
            <input name="urlImagen" type="text" required/>
            
            <input name="Agregar" type="submit"/>
        </form>
        
    <c:if test="${error != null}">
        <span><c:out value="${error}"/></span>
    </c:if>
    </body>
</html>
