package p208;

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import androidx.compose.ui.graphics.drawscope.AbstractC1505;
import androidx.compose.ui.graphics.drawscope.C1509;
import androidx.compose.ui.graphics.drawscope.C1510;
import io.ktor.util.C4210;
import kotlin.jvm.internal.AbstractC4394;

/* JADX INFO: renamed from: 飘花落叶言子苏哲楪世兰.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7911 extends CharacterStyle implements UpdateAppearance {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final AbstractC1505 f21934;

    public C7911(AbstractC1505 abstractC1505) {
        this.f21934 = abstractC1505;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        if (textPaint != null) {
            C1510 c1510 = C1510.f4294;
            AbstractC1505 abstractC1505 = this.f21934;
            if (AbstractC4394.m8917(abstractC1505, c1510)) {
                textPaint.setStyle(Paint.Style.FILL);
                return;
            }
            if (!(abstractC1505 instanceof C1509)) {
                C4210.m8621();
                return;
            }
            textPaint.setStyle(Paint.Style.STROKE);
            C1509 c1509 = (C1509) abstractC1505;
            textPaint.setStrokeWidth(c1509.f4293);
            textPaint.setStrokeMiter(c1509.f4292);
            int i = c1509.f4290;
            textPaint.setStrokeJoin(i == 0 ? Paint.Join.MITER : i == 1 ? Paint.Join.ROUND : i == 2 ? Paint.Join.BEVEL : Paint.Join.MITER);
            int i2 = c1509.f4291;
            textPaint.setStrokeCap(i2 == 0 ? Paint.Cap.BUTT : i2 == 1 ? Paint.Cap.ROUND : i2 == 2 ? Paint.Cap.SQUARE : Paint.Cap.BUTT);
            textPaint.setPathEffect(null);
        }
    }
}
