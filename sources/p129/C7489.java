package p129;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import androidx.appcompat.widget.C0137;
import androidx.collection.C0257;
import com.android.dx.io.Opcodes;
import java.util.ArrayList;
import p164.C7659;

/* JADX INFO: renamed from: 飘花落叶言子兰世哲苏楪.飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7489 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public static final Matrix f20312 = new Matrix();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public PathMeasure f20313;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public Paint f20314;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public Paint f20315;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final Matrix f20316;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Path f20317;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Path f20318;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public Boolean f20319;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public String f20320;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public final C0257 f20321;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public float f20322;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final C7497 f20323;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public float f20324;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public int f20325;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public float f20326;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public float f20327;

    public C7489(C7489 c7489) {
        this.f20316 = new Matrix();
        this.f20322 = 0.0f;
        this.f20326 = 0.0f;
        this.f20327 = 0.0f;
        this.f20324 = 0.0f;
        this.f20325 = Opcodes.CONST_METHOD_TYPE;
        this.f20320 = null;
        this.f20319 = null;
        C0257 c0257 = new C0257(0);
        this.f20321 = c0257;
        this.f20323 = new C7497(c7489.f20323, c0257);
        this.f20318 = new Path(c7489.f20318);
        this.f20317 = new Path(c7489.f20317);
        this.f20322 = c7489.f20322;
        this.f20326 = c7489.f20326;
        this.f20327 = c7489.f20327;
        this.f20324 = c7489.f20324;
        this.f20325 = c7489.f20325;
        this.f20320 = c7489.f20320;
        String str = c7489.f20320;
        if (str != null) {
            c0257.put(str, this);
        }
        this.f20319 = c7489.f20319;
    }

    public float getAlpha() {
        return getRootAlpha() / 255.0f;
    }

    public int getRootAlpha() {
        return this.f20325;
    }

    public void setAlpha(float f) {
        setRootAlpha((int) (f * 255.0f));
    }

    public void setRootAlpha(int i) {
        this.f20325 = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m12690(C7497 c7497, Matrix matrix, Canvas canvas, int i, int i2) {
        int i3;
        float f;
        int i4;
        float f2;
        Matrix matrix2 = c7497.f20358;
        ArrayList arrayList = c7497.f20357;
        matrix2.set(matrix);
        Matrix matrix3 = c7497.f20358;
        matrix3.preConcat(c7497.f20363);
        canvas.save();
        char c = 0;
        int i5 = 0;
        while (i5 < arrayList.size()) {
            AbstractC7494 abstractC7494 = (AbstractC7494) arrayList.get(i5);
            if (abstractC7494 instanceof C7497) {
                m12690((C7497) abstractC7494, matrix3, canvas, i, i2);
            } else if (abstractC7494 instanceof AbstractC7495) {
                AbstractC7495 abstractC7495 = (AbstractC7495) abstractC7494;
                float f3 = i / this.f20327;
                float f4 = i2 / this.f20324;
                float fMin = Math.min(f3, f4);
                Matrix matrix4 = this.f20316;
                matrix4.set(matrix3);
                matrix4.postScale(f3, f4);
                float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                matrix3.mapVectors(fArr);
                float fHypot = (float) Math.hypot(fArr[c], fArr[1]);
                boolean z = c;
                i3 = i5;
                float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                float f5 = (fArr[z ? 1 : 0] * fArr[3]) - (fArr[1] * fArr[2]);
                float fMax = Math.max(fHypot, fHypot2);
                float fAbs = fMax > 0.0f ? Math.abs(f5) / fMax : 0.0f;
                if (fAbs != 0.0f) {
                    Path path = this.f20318;
                    path.reset();
                    C7659[] c7659Arr = abstractC7495.f20341;
                    if (c7659Arr != null) {
                        C7659.m12894(c7659Arr, path);
                    }
                    Path path2 = this.f20317;
                    path2.reset();
                    if (abstractC7495 instanceof C7492) {
                        path2.setFillType(abstractC7495.f20339 == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                        path2.addPath(path, matrix4);
                        canvas.clipPath(path2);
                    } else {
                        C7496 c7496 = (C7496) abstractC7495;
                        float f6 = c7496.f20351;
                        if (f6 != 0.0f || c7496.f20352 != 1.0f) {
                            float f7 = c7496.f20349;
                            float f8 = (f6 + f7) % 1.0f;
                            float f9 = (c7496.f20352 + f7) % 1.0f;
                            if (this.f20313 == null) {
                                this.f20313 = new PathMeasure();
                            }
                            this.f20313.setPath(path, z);
                            float length = this.f20313.getLength();
                            float f10 = f8 * length;
                            float f11 = f9 * length;
                            path.reset();
                            PathMeasure pathMeasure = this.f20313;
                            if (f10 > f11) {
                                pathMeasure.getSegment(f10, length, path, true);
                                f = 0.0f;
                                this.f20313.getSegment(0.0f, f11, path, true);
                            } else {
                                f = 0.0f;
                                pathMeasure.getSegment(f10, f11, path, true);
                            }
                            path.rLineTo(f, f);
                        }
                        path2.addPath(path, matrix4);
                        C0137 c0137 = c7496.f20342;
                        if (((Shader) c0137.f595) == null && c0137.f596 == 0) {
                            f2 = 255.0f;
                            i4 = 16777215;
                        } else {
                            if (this.f20314 == null) {
                                i4 = 16777215;
                                Paint paint = new Paint(1);
                                this.f20314 = paint;
                                paint.setStyle(Paint.Style.FILL);
                            } else {
                                i4 = 16777215;
                            }
                            Paint paint2 = this.f20314;
                            Shader shader = (Shader) c0137.f595;
                            if (shader != null) {
                                shader.setLocalMatrix(matrix4);
                                paint2.setShader(shader);
                                paint2.setAlpha(Math.round(c7496.f20347 * 255.0f));
                                f2 = 255.0f;
                            } else {
                                paint2.setShader(null);
                                paint2.setAlpha(Opcodes.CONST_METHOD_TYPE);
                                int i6 = c0137.f596;
                                float f12 = c7496.f20347;
                                PorterDuff.Mode mode = C7491.f20329;
                                f2 = 255.0f;
                                paint2.setColor((i6 & i4) | (((int) (Color.alpha(i6) * f12)) << 24));
                            }
                            paint2.setColorFilter(null);
                            path2.setFillType(c7496.f20339 == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            canvas.drawPath(path2, paint2);
                        }
                        C0137 c01372 = c7496.f20344;
                        if (((Shader) c01372.f595) != null || c01372.f596 != 0) {
                            if (this.f20315 == null) {
                                Paint paint3 = new Paint(1);
                                this.f20315 = paint3;
                                paint3.setStyle(Paint.Style.STROKE);
                            }
                            Paint paint4 = this.f20315;
                            Paint.Join join = c7496.f20346;
                            if (join != null) {
                                paint4.setStrokeJoin(join);
                            }
                            Paint.Cap cap = c7496.f20350;
                            if (cap != null) {
                                paint4.setStrokeCap(cap);
                            }
                            paint4.setStrokeMiter(c7496.f20345);
                            Shader shader2 = (Shader) c01372.f595;
                            if (shader2 != null) {
                                shader2.setLocalMatrix(matrix4);
                                paint4.setShader(shader2);
                                paint4.setAlpha(Math.round(c7496.f20348 * f2));
                            } else {
                                paint4.setShader(null);
                                paint4.setAlpha(Opcodes.CONST_METHOD_TYPE);
                                int i7 = c01372.f596;
                                float f13 = c7496.f20348;
                                PorterDuff.Mode mode2 = C7491.f20329;
                                paint4.setColor((i7 & i4) | (((int) (Color.alpha(i7) * f13)) << 24));
                            }
                            paint4.setColorFilter(null);
                            paint4.setStrokeWidth(c7496.f20343 * fMin * fAbs);
                            canvas.drawPath(path2, paint4);
                        }
                    }
                }
                i5 = i3 + 1;
                c = 0;
            }
            i3 = i5;
            i5 = i3 + 1;
            c = 0;
        }
        canvas.restore();
    }

    public C7489() {
        this.f20316 = new Matrix();
        this.f20322 = 0.0f;
        this.f20326 = 0.0f;
        this.f20327 = 0.0f;
        this.f20324 = 0.0f;
        this.f20325 = Opcodes.CONST_METHOD_TYPE;
        this.f20320 = null;
        this.f20319 = null;
        this.f20321 = new C0257(0);
        this.f20323 = new C7497();
        this.f20318 = new Path();
        this.f20317 = new Path();
    }
}
