<%-- 
    Document   : pokemon.jsp
    Created on : 29 oct 2025, 19:38:48
    Author     : norma
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Lista de Pokemones</title>
        <link href="css/styles.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <c:if test="${pokemones == null}">
            <c:redirect url="/index.jsp"/>
        </c:if> 
        <h1>¡Los mejores Pokemones</h1>
        <table>
            <thead>
                <tr>
                    <th>Nombre</th>
                    <th>Número</th>
                    <th>Tipo</th>
                    <th>Imágen</th>
                </tr>
            </thead>
            <tbody>
            <c:forEach var="pokemon" items="${pokemones}">
                <tr>
                    <td>
                        <c:out value="${pokemon.nombre}"/>
                    </td>
                    <td>
                        <c:out value="${pokemon.numero}"/>
                    </td>
                    <td>
                        <c:out value="${pokemon.tipo}"/>
                    </td>
                    <td>
                        <img src="${pokemon.urlImagen}" alt="${pokemon.nombre}" />
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </body>
</html>
