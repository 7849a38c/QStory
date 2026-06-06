package p305;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import p308.C8656;

/* JADX INFO: renamed from: 飘花落叶言楪苏兰世子哲.飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8634 extends AbstractC8626 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C8639 f24232;

    public C8634(C8639 c8639) {
        this.f24232 = c8639;
    }

    @Override // p305.AbstractC8626
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo14285(Matrix matrix, C8656 c8656, int i, Canvas canvas) {
        C8639 c8639 = this.f24232;
        float f = c8639.f24242;
        float f2 = c8639.f24247;
        RectF rectF = new RectF(c8639.f24246, c8639.f24245, c8639.f24244, c8639.f24243);
        Paint paint = c8656.f24356;
        boolean z = f2 < 0.0f;
        Path path = c8656.f24359;
        int[] iArr = C8656.f24348;
        if (z) {
            iArr[0] = 0;
            iArr[1] = c8656.f24352;
            iArr[2] = c8656.f24353;
            iArr[3] = c8656.f24354;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f, f2);
            path.close();
            float f3 = -i;
            rectF.inset(f3, f3);
            iArr[0] = 0;
            iArr[1] = c8656.f24354;
            iArr[2] = c8656.f24353;
            iArr[3] = c8656.f24352;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f4 = 1.0f - (i / fWidth);
        float[] fArr = C8656.f24349;
        fArr[1] = f4;
        fArr[2] = ((1.0f - f4) / 2.0f) + f4;
        paint.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, iArr, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, c8656.f24358);
        }
        canvas.drawArc(rectF, f, f2, true, paint);
        canvas.restore();
    }
}
