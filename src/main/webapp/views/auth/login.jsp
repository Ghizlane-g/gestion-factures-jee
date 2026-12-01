<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Connexion - Gestion des Factures</title>
    <style>
        * { box-sizing: border-box; }

        body {
            margin: 0;
            min-height: 100vh;
            font-family: "Segoe UI", Arial, sans-serif;
            display: flex;
            align-items: center;
            justify-content: center;
            background: linear-gradient(135deg, #dbe8ff 0%, #f2f5fb 55%, #c7dbff 100%);
            color: #26354a;
        }

        .wrapper {
            display: flex;
            align-items: center;
            gap: 70px;
            padding: 30px;
        }

        .visual { text-align: center; max-width: 320px; }
        .visual .doc {
            width: 170px;
            height: 210px;
            margin: 0 auto 20px;
            background: #fff;
            border-radius: 14px;
            box-shadow: 0 12px 30px rgba(20, 40, 75, .18);
            transform: rotate(-6deg);
            padding: 22px 18px;
            text-align: left;
        }
        .visual .doc b {
            display: block;
            color: #2f6fed;
            font-size: 22px;
            letter-spacing: 1px;
            margin-bottom: 16px;
        }
        .visual .doc i {
            display: block;
            height: 8px;
            background: #e0e6f0;
            border-radius: 4px;
            margin-bottom: 10px;
        }
        .visual .doc i:nth-child(3) { width: 70%; }
        .visual .doc i:nth-child(5) { width: 50%; }
        .visual h1 { margin: 0 0 6px; font-size: 24px; color: #14284b; }
        .visual p  { margin: 0; color: #6b7a90; font-size: 14px; }

        .container {
            background: #fff;
            padding: 34px 32px;
            width: 360px;
            border-radius: 14px;
            box-shadow: 0 10px 30px rgba(20, 40, 75, .15);
            text-align: center;
        }
        .logo {
            width: 54px; height: 54px;
            margin: 0 auto 10px;
            background: #14284b;
            color: #fff;
            border-radius: 12px;
            display: flex; align-items: center; justify-content: center;
            font-size: 26px;
        }
        h2 { margin: 0 0 20px; color: #14284b; }

        form { text-align: left; }
        label { display: block; margin: 14px 0 6px; font-weight: 600; font-size: 14px; }
        input {
            width: 100%;
            padding: 11px 12px;
            border: 1px solid #ccd5e0;
            border-radius: 6px;
            font-size: 14px;
        }
        input:focus {
            outline: none;
            border-color: #2f6fed;
            box-shadow: 0 0 0 3px rgba(47, 111, 237, .15);
        }
        button {
            width: 100%;
            margin-top: 22px;
            padding: 12px;
            background: #2f6fed;
            color: #fff;
            border: none;
            border-radius: 6px;
            font-size: 15px;
            font-weight: 600;
            cursor: pointer;
        }
        button:hover { background: #2559c4; }

        .erreur {
            background: #fdecee;
            color: #a1202e;
            border: 1px solid #f5c2c7;
            padding: 10px 14px;
            border-radius: 6px;
            font-size: 14px;
            margin: 0 0 6px;
            text-align: left;
        }

        @media (max-width: 800px) {
            .visual { display: none; }
        }
    </style>
</head>

<body>

<div class="wrapper">

    <div class="visual">
        <div class="doc">
            <b>FACTURE</b>
            <i></i><i></i><i></i><i></i><i></i>
        </div>
        <h1>Gestion des Factures</h1>
        <p>Gérez vos clients et vos factures simplement.</p>
    </div>

    <div class="container">

        <div class="logo">🧾</div>
        <h2>Connexion</h2>

        <% if (request.getAttribute("erreur") != null) { %>
            <p class="erreur"><%= request.getAttribute("erreur") %></p>
        <% } %>

        <form action="<%= request.getContextPath() %>/login" method="post">

            <label>Email</label>
            <input type="email" name="email" placeholder="Votre email" required>

            <label>Mot de passe</label>
            <input type="password" name="motDePasse" placeholder="Votre mot de passe" required>

            <button type="submit">Se connecter</button>

        </form>

    </div>

</div>

</body>
</html>