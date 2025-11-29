<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <!DOCTYPE html>
    <html>

    <head>
        <title>GuessIt!</title>
        <link rel="stylesheet" type="text/css" href="css/style.css">
    </head>

    <body>
        <div class="shape"></div>
        <div class="shape"></div>
        <div class="container">
            <h1>GuessIt!</h1>
            <p>Welcome! Can you guess the number between 1 and 100?</p>
            <p>You have 10 attempts per round.</p>
            <form action="game" method="get">
                <input type="text" name="playerName" placeholder="Enter your name" required
                    style="margin-bottom: 1rem; padding: 10px; border-radius: 5px; border: 1px solid #ccc; width: 70%;">
                <br>
                <input type="hidden" name="action" value="reset">
                <button type="submit" class="btn">Start Game</button>
            </form>
        </div>
    </body>

    </html>