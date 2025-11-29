<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ page import="com.codesoft.model.GameModel" %>
        <% GameModel gameModel=(GameModel) session.getAttribute("gameModel"); if (gameModel==null) {
            response.sendRedirect("index.jsp"); return; } %>
            <!DOCTYPE html>
            <html>

            <head>
                <title>GuessIt! - Play</title>
                <link rel="stylesheet" type="text/css" href="css/style.css">
            </head>

            <body>
                <div class="shape"></div>
                <div class="shape"></div>
                <div class="container">
                    <h1>Round <%= gameModel.getRound() %>
                    </h1>
                    <p>
                        <%= gameModel.getMessage() %>
                    </p>

                    <form action="game" method="post">
                        <input type="number" name="guess" placeholder="Enter your guess" required min="1" max="100"
                            autofocus>
                        <br>
                        <button type="submit" class="btn">Submit Guess</button>
                    </form>

                    <a href="index.jsp" class="btn secondary-btn" style="margin-top: 15px; display: inline-block;">Main
                        Menu</a>

                    <div class="score-board">
                        <p>Attempts Remaining: <%= gameModel.getAttemptsRemaining() %>
                        </p>
                        <p>Current Score: <%= gameModel.getScore() %>
                        </p>
                    </div>
                </div>
            </body>

            </html>