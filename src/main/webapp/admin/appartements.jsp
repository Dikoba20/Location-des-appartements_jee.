<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.appartement.model.Appartement" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Gestion des appartements</title>

    <!-- CSS -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<h1>Liste des appartements</h1>

<a href="${pageContext.request.contextPath}/admin/ajouter-appartement.jsp">
    ➕ Ajouter un appartement
</a>

<br><br>

<table border="1" cellpadding="10" cellspacing="0">
    <thead>
        <tr>
            <th>Image</th>
            <th>Numéro</th>
            <th>Adresse</th>
            <th>Surface</th>
            <th>Prix</th>
            <th>Statut</th>
        </tr>
    </thead>
    <tbody>

    <%
        List<Appartement> appartements =
                (List<Appartement>) request.getAttribute("appartements");

        if (appartements != null) {
            for (Appartement a : appartements) {
    %>
        <tr>
            <td>
                <img src="<%= request.getContextPath() %>/images/appartements/<%= a.getImage() %>"
                     width="120"
                     style="border-radius:8px;">
            </td>
            <td><%= a.getNumero() %></td>
            <td><%= a.getAdresse() %></td>
            <td><%= a.getSurface() %> m²</td>
            <td><%= a.getPrix() %> MRU</td>
            <td><%= a.getStatut() %></td>
        </tr>
    <%
            }
        }
    %>

    </tbody>
</table>

</body>
</html>
