<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ page import="com.codesoft.model.GameModel" %>
        <%@ page import="java.util.List" %>
            <%@ page import="com.codesoft.model.Score" %>
                <% GameModel gameModel=(GameModel) session.getAttribute("gameModel"); if (gameModel==null) {
                    response.sendRedirect("index.jsp"); return; } %>
                    <!DOCTYPE html>
                    <html>

                    <head>
                        <title>GuessIt! - Result</title>
                        <link rel="stylesheet" type="text/css" href="css/style.css">
                    </head>

                    <body>
                        <div class="shape"></div>
                        <div class="shape"></div>
                        <div class="result-wrapper">
                            <div class="result-container">
                                <h1>
                                    <%= gameModel.getMessage() %>
                                </h1>
                                <p style="font-size: 1.5rem; font-weight: 700; color: #FF6B6B;">Your Final Score: <%=
                                        gameModel.getScore() %>
                                </p>

                                <div style="margin-top: 30px;">
                                    <form action="game" method="get" style="display: inline;">
                                        <input type="hidden" name="action" value="next">
                                        <button type="submit" class="btn">Next Round</button>
                                    </form>
                                    <br><br>
                                    <form action="game" method="get" style="display: inline;">
                                        <input type="hidden" name="action" value="reset">
                                        <button type="submit" class="btn secondary-btn">Reset Game</button>
                                    </form>
                                </div>
                            </div>

                            <div class="leaderboard">
                                <h2>🏆 High Scores</h2>
                                <table>
                                    <tr>
                                        <th>Rank</th>
                                        <th>Player</th>
                                        <th>Score</th>
                                    </tr>
                                    <% List<Score> highScores = (List<Score>) application.getAttribute("highScores");
                                            if (highScores != null && !highScores.isEmpty()) {
                                            int rank = 1;
                                            for (Score s : highScores) {
                                            %>
                                            <tr>
                                                <td>
                                                    <%= rank++ %>
                                                </td>
                                                <td>
                                                    <%= s.getPlayerName() %>
                                                </td>
                                                <td>
                                                    <%= s.getScore() %>
                                                </td>
                                            </tr>
                                            <% } } else { %>
                                                <tr>
                                                    <td colspan="3">No scores yet!</td>
                                                </tr>
                                                <% } %>
                                </table>
                            </div>
                        </div>
                    </body>

                    </html>