package vn.edu.haui.studyhub.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;

public class LineChartView extends View {
    private float[] points = new float[]{18f, 34f, 45f, 28f};
    private String[] labels = new String[]{"T1", "T2", "T3", "T4"};

    private final Paint linePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint fillPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint dotPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);

    public LineChartView(Context context) { super(context); init(); }
    public LineChartView(Context context, AttributeSet attrs) { super(context, attrs); init(); }

    private void init() {
        linePaint.setColor(Color.parseColor("#ED5500"));
        linePaint.setStrokeWidth(6f);
        linePaint.setStyle(Paint.Style.STROKE);

        fillPaint.setColor(Color.parseColor("#26ED5500"));
        fillPaint.setStyle(Paint.Style.FILL);

        dotPaint.setColor(Color.parseColor("#ED5500"));
        dotPaint.setStyle(Paint.Style.FILL);

        textPaint.setColor(Color.parseColor("#6E5B50"));
        textPaint.setTextSize(28f);
        textPaint.setTextAlign(Paint.Align.CENTER);
    }

    public void setData(float[] points, String[] labels) {
        this.points = points;
        this.labels = labels;
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (points == null || points.length < 2) return;

        float w = getWidth();
        float h = getHeight();
        float topPad = 42f;
        float bottomPad = 48f;
        float chartH = h - topPad - bottomPad;

        float max = 1f;
        for (float p : points) if (p > max) max = p;

        Path linePath = new Path();
        Path areaPath = new Path();
        float stepX = (w - 80f) / (points.length - 1);

        for (int i = 0; i < points.length; i++) {
            float x = 40f + i * stepX;
            float y = h - bottomPad - (points[i] / max) * (chartH * 0.85f);
            if (i == 0) {
                linePath.moveTo(x, y);
                areaPath.moveTo(x, h - bottomPad);
                areaPath.lineTo(x, y);
            } else {
                linePath.lineTo(x, y);
                areaPath.lineTo(x, y);
            }
            canvas.drawCircle(x, y, 10f, dotPaint);
            canvas.drawText(String.valueOf((int) points[i]), x, y - 18f, textPaint);
            if (labels != null && i < labels.length) {
                canvas.drawText(labels[i], x, h - 14f, textPaint);
            }
        }
        areaPath.lineTo(40f + (points.length - 1) * stepX, h - bottomPad);
        areaPath.close();

        canvas.drawPath(areaPath, fillPaint);
        canvas.drawPath(linePath, linePaint);
    }
}
