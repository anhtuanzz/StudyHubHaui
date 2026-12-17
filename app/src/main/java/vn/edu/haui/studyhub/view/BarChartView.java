package vn.edu.haui.studyhub.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

public class BarChartView extends View {
    private float[] values = new float[]{1.12f, 1.43f, 1.73f, 0.95f};
    private String[] labels = new String[]{"Tuần 1", "Tuần 2", "Tuần 3", "Tuần 4"};
    private String[] topTexts = new String[]{"1,12", "1,43", "1,73", "0,95"};
    private int[] barColors = new int[]{
            Color.parseColor("#ED5500"),
            Color.parseColor("#ED5500"),
            Color.parseColor("#FF7C21"),
            Color.parseColor("#FFA970")
    };

    private final Paint barPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint gridPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final RectF rect = new RectF();

    public BarChartView(Context context) { super(context); init(); }
    public BarChartView(Context context, AttributeSet attrs) { super(context, attrs); init(); }

    private void init() {
        textPaint.setColor(Color.parseColor("#6E5B50"));
        textPaint.setTextSize(30f);
        textPaint.setTextAlign(Paint.Align.CENTER);
        gridPaint.setColor(Color.parseColor("#F2E5DD"));
        gridPaint.setStrokeWidth(2f);
    }

    public void setData(float[] values, String[] labels, String[] topTexts, int[] colors) {
        this.values = values;
        this.labels = labels;
        this.topTexts = topTexts;
        if (colors != null) this.barColors = colors;
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (values == null || values.length == 0) return;

        float w = getWidth();
        float h = getHeight();
        float topPad = 48f;
        float bottomPad = 56f;
        float chartH = h - topPad - bottomPad;
        if (chartH <= 0) return;

        float maxVal = 0.01f;
        for (float v : values) if (v > maxVal) maxVal = v;

        // Baseline
        canvas.drawLine(24f, h - bottomPad, w - 24f, h - bottomPad, gridPaint);

        int n = values.length;
        float slotW = (w - 48f) / n;
        float barW = Math.min(72f, slotW * 0.48f);

        for (int i = 0; i < n; i++) {
            float cx = 24f + slotW * (i + 0.5f);
            float bh = (values[i] / maxVal) * (chartH * 0.88f);
            float left = cx - barW / 2f;
            float right = cx + barW / 2f;
            float bottom = h - bottomPad;
            float top = bottom - Math.max(12f, bh);

            barPaint.setColor(barColors[i % barColors.length]);
            rect.set(left, top, right, bottom);
            canvas.drawRoundRect(rect, 14f, 14f, barPaint);

            if (topTexts != null && i < topTexts.length) {
                textPaint.setFakeBoldText(true);
                canvas.drawText(topTexts[i], cx, top - 12f, textPaint);
            }
            if (labels != null && i < labels.length) {
                textPaint.setFakeBoldText(false);
                canvas.drawText(labels[i], cx, h - 18f, textPaint);
            }
        }
    }
}
