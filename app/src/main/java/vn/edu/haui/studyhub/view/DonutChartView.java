package vn.edu.haui.studyhub.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

public class DonutChartView extends View {
    private float[] values = new float[]{34f, 4f};
    private int[] colors = new int[]{Color.parseColor("#16A34A"), Color.parseColor("#F59E0B")};
    private String centerBig = "38";
    private String centerSmall = "đơn hàng";

    private final Paint arcPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint bigTextPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint smallTextPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final RectF oval = new RectF();

    public DonutChartView(Context context) { super(context); init(); }
    public DonutChartView(Context context, AttributeSet attrs) { super(context, attrs); init(); }

    private void init() {
        arcPaint.setStyle(Paint.Style.STROKE);
        arcPaint.setStrokeCap(Paint.Cap.BUTT);

        bigTextPaint.setColor(Color.parseColor("#30231C"));
        bigTextPaint.setTextSize(46f);
        bigTextPaint.setFakeBoldText(true);
        bigTextPaint.setTextAlign(Paint.Align.CENTER);

        smallTextPaint.setColor(Color.parseColor("#9D8B80"));
        smallTextPaint.setTextSize(26f);
        smallTextPaint.setTextAlign(Paint.Align.CENTER);
    }

    public void setData(float[] values, int[] colors, String centerBig, String centerSmall) {
        this.values = values;
        this.colors = colors;
        this.centerBig = centerBig;
        this.centerSmall = centerSmall;
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float size = Math.min(getWidth(), getHeight());
        float stroke = size * 0.17f;
        arcPaint.setStrokeWidth(stroke);

        float pad = stroke / 2f + 10f;
        float left = (getWidth() - size) / 2f + pad;
        float top = (getHeight() - size) / 2f + pad;
        oval.set(left, top, left + size - 2 * pad, top + size - 2 * pad);

        float total = 0f;
        for (float v : values) total += v;
        if (total <= 0f) total = 1f;

        float startAngle = -90f;
        for (int i = 0; i < values.length; i++) {
            float sweep = (values[i] / total) * 360f;
            arcPaint.setColor(colors[i % colors.length]);
            canvas.drawArc(oval, startAngle, sweep, false, arcPaint);
            startAngle += sweep;
        }

        float cx = getWidth() / 2f;
        float cy = getHeight() / 2f;
        canvas.drawText(centerBig, cx, cy + 8f, bigTextPaint);
        canvas.drawText(centerSmall, cx, cy + 40f, smallTextPaint);
    }
}
