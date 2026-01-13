<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Ajouter Appartement</title>
</head>
<body>

<h2>Ajouter un appartement</h2>

<form action="${pageContext.request.contextPath}/appartement"
      method="post"
      enctype="multipart/form-data">

    <input type="hidden" name="action" value="add">

    Numéro :
    <input type="text" name="numero" required><br>

    Adresse :
    <input type="text" name="adresse" required><br>

    Surface :
    <input type="number" name="surface" required><br>

    Prix :
    <input type="number" name="prix" required><br>

    Image :
    <input type="file" name="image" accept="image/*" required><br><br>

    <button type="submit">Ajouter</button>
</form>

</body>
</html>
