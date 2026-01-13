<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard</title>

    <!-- CSS -->
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
    

    <!-- Font Awesome -->
    <link rel="stylesheet"
          href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
</head>
<body>

<div class="sidebar">
    <h2 class="logo">ADMIN</h2>
    <ul>
        <li><i class="fa fa-home"></i> Dashboard</li>
        <li><i class="fa fa-building"></i> Appartements</li>
        <li><i class="fa fa-user"></i> Propriétaires</li>
        <li><i class="fa fa-file-contract"></i> Contrats</li>
        <li><i class="fa fa-credit-card"></i> Paiements</li>
        <li class="logout"><i class="fa fa-sign-out-alt"></i> Déconnexion</li>
    </ul>
</div>

<div class="main">
    <h1>Tableau de bord Administrateur</h1>

    <div class="cards">
        <div class="card">
            <i class="fa fa-building card-icon"></i>
            <h3>Appartements</h3>
            <p>12</p>
        </div>

        <div class="card">
            <i class="fa fa-file-contract card-icon"></i>
            <h3>Contrats actifs</h3>
            <p>5</p>
        </div>

        <div class="card">
            <i class="fa fa-credit-card card-icon"></i>
            <h3>Paiements</h3>
            <p>8</p>
        </div>

        <div class="card">
            <i class="fa fa-users card-icon"></i>
            <h3>Locataires</h3>
            <p>20</p>
        </div>
    </div>
</div>

</body>
</html>
