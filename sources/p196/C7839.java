package p196;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import kotlin.jvm.internal.AbstractC4394;
import p195.AbstractC7829;

/* JADX INFO: renamed from: 飘花落叶言子苏世楪兰哲.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7839 extends ReplacementSpan {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public boolean f21399;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public int f21400;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public int f21401;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public Paint.FontMetricsInt f21402;

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        this.f21399 = true;
        paint.getTextSize();
        this.f21402 = paint.getFontMetricsInt();
        if (m13160().descent <= m13160().ascent) {
            AbstractC7829.m13157("Invalid fontMetrics: line height can not be negative.");
        }
        this.f21400 = (int) Math.ceil(0.0d);
        this.f21401 = (int) Math.ceil(0.0d);
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = m13160().ascent;
            fontMetricsInt.descent = m13160().descent;
            fontMetricsInt.leading = m13160().leading;
            if (fontMetricsInt.ascent > (-m13159())) {
                fontMetricsInt.ascent = -m13159();
            }
            fontMetricsInt.top = Math.min(m13160().top, fontMetricsInt.ascent);
            fontMetricsInt.bottom = Math.max(m13160().bottom, fontMetricsInt.descent);
        }
        return m13158();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int m13158() {
        if (!this.f21399) {
            AbstractC7829.m13156("PlaceholderSpan is not laid out yet.");
        }
        return this.f21400;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int m13159() {
        if (!this.f21399) {
            AbstractC7829.m13156("PlaceholderSpan is not laid out yet.");
        }
        return this.f21401;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Paint.FontMetricsInt m13160() {
        Paint.FontMetricsInt fontMetricsInt = this.f21402;
        if (fontMetricsInt != null) {
            return fontMetricsInt;
        }
        AbstractC4394.m8918("fontMetrics");
        throw null;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
    }
}
