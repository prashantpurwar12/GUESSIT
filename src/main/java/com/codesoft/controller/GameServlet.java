package com.codesoft.controller;

import com.codesoft.model.GameModel;
import com.codesoft.model.Score;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@WebServlet("/game")
public class GameServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        GameModel gameModel = (GameModel) session.getAttribute("gameModel");

        // Initialize High Scores in ServletContext if not present
        List<Score> highScores = (List<Score>) getServletContext().getAttribute("highScores");
        if (highScores == null) {
            highScores = new ArrayList<>();
            getServletContext().setAttribute("highScores", highScores);
        }

        if (gameModel == null) {
            gameModel = new GameModel();
            session.setAttribute("gameModel", gameModel);
        }

        String action = req.getParameter("action");
        if ("reset".equals(action)) {
            String playerName = req.getParameter("playerName");
            gameModel = new GameModel(); // Full reset
            if (playerName != null && !playerName.trim().isEmpty()) {
                gameModel.setPlayerName(playerName);
            }
            session.setAttribute("gameModel", gameModel);
            resp.sendRedirect("game.jsp");
            return;
        } else if ("next".equals(action)) {
            gameModel.nextRound();
            resp.sendRedirect("game.jsp");
            return;
        }

        // Default to index if no action or just visiting
        resp.sendRedirect("index.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        GameModel gameModel = (GameModel) session.getAttribute("gameModel");

        if (gameModel == null) {
            resp.sendRedirect("index.jsp");
            return;
        }

        try {
            String guessParam = req.getParameter("guess");
            if (guessParam != null && !guessParam.isEmpty()) {
                int guess = Integer.parseInt(guessParam);
                gameModel.checkGuess(guess);
            }
        } catch (NumberFormatException e) {
            // Handle invalid input
        }

        if (gameModel.isGameOver()) {
            // Update High Scores
            List<Score> highScores = (List<Score>) getServletContext().getAttribute("highScores");
            if (highScores != null) {
                highScores.add(new Score(gameModel.getPlayerName(), gameModel.getScore()));
                Collections.sort(highScores);
                // Keep only top 10
                if (highScores.size() > 10) {
                    highScores.remove(highScores.size() - 1);
                }
            }
            resp.sendRedirect("result.jsp");
        } else {
            resp.sendRedirect("game.jsp");
        }
    }
}
