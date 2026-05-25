package com.joexplore.snake.view;

import com.joexplore.snake.model.GameModel;
import com.joexplore.snake.model.Point;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.effect.DropShadow;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;

import java.util.List;

public class GameRenderer {

    // ---------------------------------------------------------- palette
    private static final Color BG_COLOR   = Color.web("#0d1117");
    private static final Color GRID_COLOR = Color.web("#161b22");
    private static final Color HEAD_COLOR = Color.web("#39ff14");
    private static final Color TAIL_COLOR = Color.web("#0a4a02");
    private static final Color FOOD_COLOR = Color.web("#ff4757");

    private final Canvas         canvas;
    private final GraphicsContext gc;

    // Cached effects
    private final DropShadow foodShadow;
    private final DropShadow headShadow;

    public GameRenderer(Canvas canvas) {
        this.canvas = canvas;
        this.gc     = canvas.getGraphicsContext2D();

        foodShadow = new DropShadow(16, FOOD_COLOR);
        foodShadow.setSpread(0.4);

        headShadow = new DropShadow(12, HEAD_COLOR);
        headShadow.setSpread(0.3);
    }

    // ---------------------------------------------------------------- render

    public void render(GameModel model) {
        double w    = canvas.getWidth();
        double h    = canvas.getHeight();
        double cw   = w / GameModel.COLS;   // cell width
        double ch   = h / GameModel.ROWS;   // cell height

        drawBackground(w, h, cw, ch);
        drawFood(model.getFood(), cw, ch);
        drawSnake(model.getSnake().getBody(), cw, ch);
    }

    // ---------------------------------------------------------- background

    private void drawBackground(double w, double h, double cw, double ch) {
        gc.setFill(BG_COLOR);
        gc.fillRect(0, 0, w, h);

        gc.setStroke(GRID_COLOR);
        gc.setLineWidth(0.5);
        for (int c = 0; c <= GameModel.COLS; c++) {
            gc.strokeLine(c * cw, 0, c * cw, h);
        }
        for (int r = 0; r <= GameModel.ROWS; r++) {
            gc.strokeLine(0, r * ch, w, r * ch);
        }
    }

    // --------------------------------------------------------------- food

    private void drawFood(Point food, double cw, double ch) {
        double margin = 0.15;
        double fx = food.x() * cw + cw * margin;
        double fy = food.y() * ch + ch * margin;
        double fw = cw * (1 - 2 * margin);
        double fh = ch * (1 - 2 * margin);

        gc.setEffect(foodShadow);
        gc.setFill(FOOD_COLOR);
        gc.fillOval(fx, fy, fw, fh);
        gc.setEffect(null);

        // Bright highlight
        gc.setFill(Color.web("#ffcdd2", 0.6));
        gc.fillOval(fx + fw * 0.2, fy + fh * 0.15, fw * 0.3, fh * 0.3);
    }

    // --------------------------------------------------------------- snake

    private void drawSnake(List<Point> body, double cw, double ch) {
        int size = body.size();
        double pad = 1.5;

        for (int i = size - 1; i >= 0; i--) {
            Point p = body.get(i);

            // Color gradient: head = neon green, tail = dark green
            double t     = (double) i / Math.max(1, size - 1); // 0=head, 1=tail
            Color  color = HEAD_COLOR.interpolate(TAIL_COLOR, t);

            double px = p.x() * cw + pad;
            double py = p.y() * ch + pad;
            double pw = cw - 2 * pad;
            double ph = ch - 2 * pad;

            if (i == 0) {
                gc.setEffect(headShadow);
            }
            gc.setFill(color);
            gc.fillRoundRect(px, py, pw, ph, 5, 5);
            gc.setEffect(null);
        }

        // Eyes on the head
        if (!body.isEmpty()) {
            drawEyes(body.get(0), cw, ch);
        }
    }

    private void drawEyes(Point head, double cw, double ch) {
        double eyeR = cw * 0.12;
        double cx   = head.x() * cw + cw / 2.0;
        double cy   = head.y() * ch + ch / 2.0;

        // Position eyes based on direction (offset perpendicular to movement)
        double ox1 = -cw * 0.2, oy1 = -ch * 0.2;
        double ox2 =  cw * 0.2, oy2 = -ch * 0.2;

        gc.setFill(Color.WHITE);
        gc.fillOval(cx + ox1 - eyeR, cy + oy1 - eyeR, eyeR * 2, eyeR * 2);
        gc.fillOval(cx + ox2 - eyeR, cy + oy2 - eyeR, eyeR * 2, eyeR * 2);

        gc.setFill(Color.BLACK);
        gc.fillOval(cx + ox1, cy + oy1, eyeR, eyeR);
        gc.fillOval(cx + ox2, cy + oy2, eyeR, eyeR);
    }

    /** Draws a semi-transparent centered message (used for pause / countdown). */
    public void drawCenteredText(String line1, String line2) {
        double w = canvas.getWidth();
        double h = canvas.getHeight();

        gc.setFill(Color.color(0.05, 0.06, 0.09, 0.75));
        gc.fillRect(0, 0, w, h);

        gc.setTextAlign(TextAlignment.CENTER);
        gc.setFill(HEAD_COLOR);
        gc.setFont(Font.font("Courier New", FontWeight.BOLD, 42));
        gc.fillText(line1, w / 2, h / 2 - 20);

        if (line2 != null && !line2.isEmpty()) {
            gc.setFill(Color.web("#8b949e"));
            gc.setFont(Font.font("Courier New", FontWeight.NORMAL, 18));
            gc.fillText(line2, w / 2, h / 2 + 20);
        }
    }
}

