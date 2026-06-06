package p305;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Looper;
import java.util.ArrayList;
import java.util.BitSet;
import p033.AbstractC6321;

/* JADX INFO: renamed from: 飘花落叶言楪苏兰世子哲.飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8643 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C8625[] f24254 = new C8625[4];

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Matrix[] f24253 = new Matrix[4];

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final Matrix[] f24252 = new Matrix[4];

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final PointF f24251 = new PointF();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final Path f24250 = new Path();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final Path f24249 = new Path();

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final C8625 f24256 = new C8625();

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final float[] f24255 = new float[2];

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final float[] f24259 = new float[2];

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final Path f24260 = new Path();

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final Path f24257 = new Path();

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final boolean f24258 = true;

    public C8643() {
        for (int i = 0; i < 4; i++) {
            this.f24254[i] = new C8625();
            this.f24253[i] = new Matrix();
            this.f24252[i] = new Matrix();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static C8643 m14295() {
        return Looper.getMainLooper().getThread() == Thread.currentThread() ? AbstractC8642.f24248 : new C8643();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final boolean m14296(Path path, int i) {
        Path path2 = this.f24257;
        path2.reset();
        this.f24254[i].m14283(this.f24253[i], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m14297(C8645 c8645, float[] fArr, float f, RectF rectF, C8647 c8647, Path path) {
        Matrix[] matrixArr;
        float[] fArr2;
        int i;
        C8625[] c8625Arr;
        Matrix[] matrixArr2;
        char c;
        float f2;
        char c2;
        int i2;
        path.rewind();
        Path path2 = this.f24250;
        path2.rewind();
        Path path3 = this.f24249;
        path3.rewind();
        path3.addRect(rectF, Path.Direction.CW);
        int i3 = 0;
        while (true) {
            matrixArr = this.f24252;
            fArr2 = this.f24255;
            c8625Arr = this.f24254;
            matrixArr2 = this.f24253;
            c = 0;
            if (i3 >= 4) {
                break;
            }
            InterfaceC8630 c8631 = fArr == null ? i3 != 1 ? i3 != 2 ? i3 != 3 ? c8645.f24273 : c8645.f24274 : c8645.f24279 : c8645.f24280 : new C8631(fArr[i3]);
            AbstractC6321 abstractC6321 = i3 != 1 ? i3 != 2 ? i3 != 3 ? c8645.f24277 : c8645.f24278 : c8645.f24275 : c8645.f24276;
            C8625 c8625 = c8625Arr[i3];
            abstractC6321.getClass();
            abstractC6321.mo11876(c8625, f, c8631.mo14292(rectF));
            int i4 = i3 + 1;
            float f3 = (i4 % 4) * 90;
            matrixArr2[i3].reset();
            PointF pointF = this.f24251;
            if (i3 == 1) {
                i2 = i3;
                pointF.set(rectF.right, rectF.bottom);
            } else if (i3 == 2) {
                i2 = i3;
                pointF.set(rectF.left, rectF.bottom);
            } else if (i3 != 3) {
                i2 = i3;
                pointF.set(rectF.right, rectF.top);
            } else {
                i2 = i3;
                pointF.set(rectF.left, rectF.top);
            }
            matrixArr2[i2].setTranslate(pointF.x, pointF.y);
            matrixArr2[i2].preRotate(f3);
            C8625 c86252 = c8625Arr[i2];
            fArr2[0] = c86252.f24217;
            fArr2[1] = c86252.f24216;
            matrixArr2[i2].mapPoints(fArr2);
            matrixArr[i2].reset();
            matrixArr[i2].setTranslate(fArr2[0], fArr2[1]);
            matrixArr[i2].preRotate(f3);
            i3 = i4;
        }
        int i5 = 0;
        for (i = 4; i5 < i; i = 4) {
            C8625 c86253 = c8625Arr[i5];
            c86253.getClass();
            fArr2[c] = 0.0f;
            fArr2[1] = c86253.f24218;
            matrixArr2[i5].mapPoints(fArr2);
            if (i5 == 0) {
                path.moveTo(fArr2[c], fArr2[1]);
            } else {
                path.lineTo(fArr2[c], fArr2[1]);
            }
            c8625Arr[i5].m14283(matrixArr2[i5], path);
            if (c8647 != null) {
                C8625 c86254 = c8625Arr[i5];
                Matrix matrix = matrixArr2[i5];
                C8648 c8648 = c8647.f24301;
                f2 = 0.0f;
                BitSet bitSet = c8648.f24325;
                c86254.getClass();
                bitSet.set(i5, (boolean) c);
                AbstractC8626[] abstractC8626Arr = c8648.f24332;
                c86254.m14284(c86254.f24214);
                abstractC8626Arr[i5] = new C8635(new ArrayList(c86254.f24219), new Matrix(matrix));
            } else {
                f2 = 0.0f;
            }
            int i6 = i5 + 1;
            int i7 = i6 % 4;
            C8625 c86255 = c8625Arr[i5];
            fArr2[0] = c86255.f24217;
            fArr2[1] = c86255.f24216;
            matrixArr2[i5].mapPoints(fArr2);
            C8625 c86256 = c8625Arr[i7];
            c86256.getClass();
            float[] fArr3 = this.f24259;
            fArr3[0] = f2;
            fArr3[1] = c86256.f24218;
            matrixArr2[i7].mapPoints(fArr3);
            Matrix[] matrixArr3 = matrixArr;
            C8625[] c8625Arr2 = c8625Arr;
            float fMax = Math.max(((float) Math.hypot(fArr2[0] - fArr3[0], fArr2[1] - fArr3[1])) - 0.001f, f2);
            C8625 c86257 = c8625Arr2[i5];
            fArr2[0] = c86257.f24217;
            fArr2[1] = c86257.f24216;
            matrixArr2[i5].mapPoints(fArr2);
            if (i5 == 1 || i5 == 3) {
                Math.abs(rectF.centerX() - fArr2[0]);
            } else {
                Math.abs(rectF.centerY() - fArr2[1]);
            }
            C8625 c86258 = this.f24256;
            c86258.m14281(0.0f, 270.0f, 0.0f);
            (i5 != 1 ? i5 != 2 ? i5 != 3 ? c8645.f24284 : c8645.f24283 : c8645.f24282 : c8645.f24281).getClass();
            c86258.m14282(fMax, 0.0f);
            Path path4 = this.f24260;
            path4.reset();
            c86258.m14283(matrixArr3[i5], path4);
            if (this.f24258 && (m14296(path4, i5) || m14296(path4, i7))) {
                path4.op(path4, path3, Path.Op.DIFFERENCE);
                fArr2[0] = 0.0f;
                fArr2[1] = c86258.f24218;
                matrixArr3[i5].mapPoints(fArr2);
                path2.moveTo(fArr2[0], fArr2[1]);
                c86258.m14283(matrixArr3[i5], path2);
            } else {
                c86258.m14283(matrixArr3[i5], path);
            }
            if (c8647 != null) {
                Matrix matrix2 = matrixArr3[i5];
                C8648 c86482 = c8647.f24301;
                c2 = 0;
                c86482.f24325.set(i5 + 4, false);
                AbstractC8626[] abstractC8626Arr2 = c86482.f24326;
                c86258.m14284(c86258.f24214);
                abstractC8626Arr2[i5] = new C8635(new ArrayList(c86258.f24219), new Matrix(matrix2));
            } else {
                c2 = 0;
            }
            matrixArr = matrixArr3;
            i5 = i6;
            c = c2;
            c8625Arr = c8625Arr2;
        }
        path.close();
        path2.close();
        if (path2.isEmpty()) {
            return;
        }
        path.op(path2, Path.Op.UNION);
    }
}
