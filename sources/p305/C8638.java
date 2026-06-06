package p305;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import p308.C8656;

/* JADX INFO: renamed from: 飘花落叶言楪苏兰世子哲.飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8638 extends AbstractC8626 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final float f24238;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final float f24239;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C8636 f24240;

    public C8638(C8636 c8636, float f, float f2) {
        this.f24240 = c8636;
        this.f24239 = f;
        this.f24238 = f2;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final float m14294() {
        C8636 c8636 = this.f24240;
        return (float) Math.toDegrees(Math.atan((c8636.f24235 - this.f24238) / (c8636.f24236 - this.f24239)));
    }

    @Override // p305.AbstractC8626
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo14285(Matrix matrix, C8656 c8656, int i, Canvas canvas) {
        C8636 c8636 = this.f24240;
        float f = c8636.f24235;
        float f2 = this.f24238;
        float f3 = c8636.f24236;
        float f4 = this.f24239;
        RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(f - f2, f3 - f4), 0.0f);
        Matrix matrix2 = this.f24221;
        matrix2.set(matrix);
        matrix2.preTranslate(f4, f2);
        matrix2.preRotate(m14294());
        c8656.getClass();
        rectF.bottom += i;
        rectF.offset(0.0f, -i);
        int i2 = c8656.f24352;
        int[] iArr = C8656.f24350;
        iArr[0] = i2;
        iArr[1] = c8656.f24353;
        iArr[2] = c8656.f24354;
        Paint paint = c8656.f24355;
        float f5 = rectF.left;
        paint.setShader(new LinearGradient(f5, rectF.top, f5, rectF.bottom, iArr, C8656.f24351, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawRect(rectF, paint);
        canvas.restore();
    }
}
