package p305;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import androidx.activity.AbstractC0053;
import com.alibaba.fastjson2.C2941;
import com.android.dx.io.Opcodes;
import java.util.BitSet;
import java.util.Objects;
import p007.AbstractC6133;
import p164.AbstractC7662;
import p165.C7672;
import p165.C7673;
import p299.AbstractC8602;
import p299.AbstractC8603;
import p308.C8656;
import p312.C8664;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言楪苏兰世子哲.飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class C8648 extends Drawable implements InterfaceC8624 {

    /* JADX INFO: renamed from: 飘花落叶言子世兰哲楪苏, reason: contains not printable characters */
    public static final C8651[] f24302;

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏哲楪, reason: contains not printable characters */
    public static final Paint f24303;

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪哲苏, reason: contains not printable characters */
    public float[] f24304;

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪苏哲, reason: contains not printable characters */
    public float[] f24305;

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏楪哲, reason: contains not printable characters */
    public InterfaceC8650 f24306;

    /* JADX INFO: renamed from: 飘花落叶言子世哲兰楪苏, reason: contains not printable characters */
    public C7672 f24307;

    /* JADX INFO: renamed from: 飘花落叶言子世哲兰苏楪, reason: contains not printable characters */
    public final C7673[] f24308;

    /* JADX INFO: renamed from: 飘花落叶言子世哲楪兰苏, reason: contains not printable characters */
    public boolean f24309;

    /* JADX INFO: renamed from: 飘花落叶言子世哲楪苏兰, reason: contains not printable characters */
    public final RectF f24310;

    /* JADX INFO: renamed from: 飘花落叶言子世哲苏兰楪, reason: contains not printable characters */
    public C8645 f24311;

    /* JADX INFO: renamed from: 飘花落叶言子世哲苏楪兰, reason: contains not printable characters */
    public boolean f24312;

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
    public final Paint f24313;

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
    public final Region f24314;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public final Region f24315;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public final RectF f24316;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public final RectF f24317;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public final Path f24318;

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰哲楪, reason: contains not printable characters */
    public PorterDuffColorFilter f24319;

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰楪哲, reason: contains not printable characters */
    public PorterDuffColorFilter f24320;

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲兰楪, reason: contains not printable characters */
    public final C8643 f24321;

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲楪兰, reason: contains not printable characters */
    public final C8647 f24322;

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲, reason: contains not printable characters */
    public final C8656 f24323;

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
    public final Paint f24324;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final BitSet f24325;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final AbstractC8626[] f24326;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public final Matrix f24327;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public final Path f24328;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public boolean f24329;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public boolean f24330;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public C8646 f24331;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final AbstractC8626[] f24332;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C8647 f24333;

    static {
        Paint paint = new Paint(1);
        f24303 = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        f24302 = new C8651[4];
        int i = 0;
        while (true) {
            C8651[] c8651Arr = f24302;
            if (i >= c8651Arr.length) {
                return;
            }
            c8651Arr[i] = new C8651(i);
            i++;
        }
    }

    public C8648(C8646 c8646) {
        this.f24333 = new C8647(this);
        this.f24332 = new AbstractC8626[4];
        this.f24326 = new AbstractC8626[4];
        this.f24325 = new BitSet(8);
        this.f24327 = new Matrix();
        this.f24328 = new Path();
        this.f24318 = new Path();
        this.f24317 = new RectF();
        this.f24316 = new RectF();
        this.f24315 = new Region();
        this.f24314 = new Region();
        Paint paint = new Paint(1);
        this.f24313 = paint;
        Paint paint2 = new Paint(1);
        this.f24324 = paint2;
        this.f24323 = new C8656();
        this.f24321 = C8643.m14295();
        this.f24310 = new RectF();
        this.f24309 = true;
        this.f24312 = true;
        this.f24308 = new C7673[4];
        this.f24331 = c8646;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        m14315();
        m14317(getState());
        this.f24322 = new C8647(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Paint paint;
        PorterDuffColorFilter porterDuffColorFilter = this.f24320;
        Paint paint2 = this.f24313;
        paint2.setColorFilter(porterDuffColorFilter);
        int alpha = paint2.getAlpha();
        int i = this.f24331.f24297;
        paint2.setAlpha(((i + (i >>> 7)) * alpha) >>> 8);
        PorterDuffColorFilter porterDuffColorFilter2 = this.f24319;
        Paint paint3 = this.f24324;
        paint3.setColorFilter(porterDuffColorFilter2);
        paint3.setStrokeWidth(this.f24331.f24300);
        int alpha2 = paint3.getAlpha();
        int i2 = this.f24331.f24297;
        paint3.setAlpha(((i2 + (i2 >>> 7)) * alpha2) >>> 8);
        boolean z = m14327() || !m14322();
        Paint.Style style = this.f24331.f24294;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            boolean z2 = this.f24329;
            paint = paint2;
            Path path = this.f24328;
            if (z2) {
                if (z) {
                    m14311(m14325(), path);
                }
                this.f24329 = false;
            }
            if (m14327()) {
                canvas.save();
                canvas.translate((int) (((double) this.f24331.f24293) * Math.sin(Math.toRadians(0.0d))), (int) (Math.cos(Math.toRadians(0.0d)) * ((double) this.f24331.f24293)));
                if (this.f24309) {
                    Rect bounds = getBounds();
                    RectF rectF = this.f24310;
                    int iWidth = (int) (rectF.width() - bounds.width());
                    int iHeight = (int) (rectF.height() - bounds.height());
                    if (iWidth < 0 || iHeight < 0) {
                        C2941.m6349(rectF, AbstractC0053.m151(iWidth, iHeight, "Invalid shadow bounds. Check that the treatments result in a valid path. extra width: ", " extra height: ", " path bounds: "));
                        return;
                    }
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(AbstractC6133.m11541(this.f24331.f24291, 2, (int) rectF.width(), iWidth), AbstractC6133.m11541(this.f24331.f24291, 2, (int) rectF.height(), iHeight), Bitmap.Config.ARGB_8888);
                    Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                    int i3 = bounds.left;
                    int i4 = this.f24331.f24291;
                    float f = (i3 - i4) - iWidth;
                    float f2 = (bounds.top - i4) - iHeight;
                    canvas2.translate(-f, -f2);
                    m14308(canvas2);
                    canvas.drawBitmap(bitmapCreateBitmap, f, f2, (Paint) null);
                    bitmapCreateBitmap.recycle();
                    canvas.restore();
                } else {
                    m14308(canvas);
                    canvas.restore();
                }
            }
            m14307(canvas, paint, path, this.f24331.f24290.mo14271(), this.f24305, m14325());
        } else {
            paint = paint2;
        }
        if (m14319()) {
            if (this.f24330) {
                C8645 c8645M14328 = m14328();
                C8644 c8644M14303 = c8645M14328.m14303();
                InterfaceC8630 interfaceC8630 = c8645M14328.f24274;
                C8647 c8647 = this.f24333;
                c8644M14303.f24262 = c8647.m14305(interfaceC8630);
                c8644M14303.f24261 = c8647.m14305(c8645M14328.f24273);
                c8644M14303.f24267 = c8647.m14305(c8645M14328.f24279);
                c8644M14303.f24268 = c8647.m14305(c8645M14328.f24280);
                this.f24311 = c8644M14303.m14299();
                float[] fArr = this.f24305;
                if (fArr != null) {
                    if (this.f24304 == null) {
                        this.f24304 = new float[fArr.length];
                    }
                    float fM14329 = m14329();
                    int i5 = 0;
                    while (true) {
                        float[] fArr2 = this.f24305;
                        if (i5 >= fArr2.length) {
                            break;
                        }
                        this.f24304[i5] = Math.max(0.0f, fArr2[i5] - fM14329);
                        i5++;
                    }
                } else {
                    this.f24304 = null;
                }
                if (z) {
                    C8645 c8645 = this.f24311;
                    float[] fArr3 = this.f24304;
                    float f3 = this.f24331.f24299;
                    RectF rectFM14325 = m14325();
                    RectF rectF2 = this.f24316;
                    rectF2.set(rectFM14325);
                    float fM143292 = m14329();
                    rectF2.inset(fM143292, fM143292);
                    this.f24321.m14297(c8645, fArr3, f3, rectF2, null, this.f24318);
                }
                this.f24330 = false;
            }
            mo7288(canvas);
        }
        paint.setAlpha(alpha);
        paint3.setAlpha(alpha2);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f24331.f24297;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f24331;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        this.f24331.getClass();
        RectF rectFM14325 = m14325();
        if (rectFM14325.isEmpty()) {
            return;
        }
        float fM14310 = m14310(rectFM14325, this.f24331.f24290.mo14271(), this.f24305);
        if (fM14310 >= 0.0f) {
            outline.setRoundRect(getBounds(), fM14310 * this.f24331.f24299);
            return;
        }
        boolean z = this.f24329;
        Path path = this.f24328;
        if (z) {
            m14311(rectFM14325, path);
            this.f24329 = false;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            AbstractC8602.m14213(outline, path);
            return;
        }
        if (i >= 29) {
            try {
                AbstractC8603.m14214(outline, path);
            } catch (IllegalArgumentException unused) {
            }
        } else if (path.isConvex()) {
            AbstractC8603.m14214(outline, path);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.f24331.f24296;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.f24315;
        region.set(bounds);
        RectF rectFM14325 = m14325();
        Path path = this.f24328;
        m14311(rectFM14325, path);
        Region region2 = this.f24314;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.f24329 = true;
        this.f24330 = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.f24331.f24286;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        this.f24331.getClass();
        ColorStateList colorStateList2 = this.f24331.f24287;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.f24331.f24288;
        return (colorStateList3 != null && colorStateList3.isStateful()) || this.f24331.f24290.mo14269();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f24331 = new C8646(this.f24331);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f24329 = true;
        this.f24330 = true;
        super.onBoundsChange(rect);
        if (!this.f24331.f24290.mo14269() || rect.isEmpty()) {
            return;
        }
        int[] state = getState();
        C7673[] c7673Arr = this.f24308;
        int length = c7673Arr.length;
        boolean z = false;
        int i = 0;
        while (true) {
            if (i < length) {
                C7673 c7673 = c7673Arr[i];
                if (c7673 != null && c7673.f20822) {
                    z = true;
                    break;
                }
                i++;
            } else {
                break;
            }
        }
        m14314(state, true ^ z);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        if (this.f24331.f24290.mo14269()) {
            m14314(iArr, false);
        }
        boolean z = m14317(iArr) || m14315();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        C8646 c8646 = this.f24331;
        if (c8646.f24297 != i) {
            c8646.f24297 = i;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f24331.getClass();
        super.invalidateSelf();
    }

    public void setOnCornerSizeChangeListener(InterfaceC8650 interfaceC8650) {
        this.f24306 = interfaceC8650;
    }

    @Override // p305.InterfaceC8624
    public final void setShapeAppearanceModel(C8645 c8645) {
        this.f24331.f24290 = c8645;
        this.f24305 = null;
        this.f24304 = null;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f24331.f24286 = colorStateList;
        m14315();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        C8646 c8646 = this.f24331;
        if (c8646.f24285 != mode) {
            c8646.f24285 = mode;
            m14315();
            super.invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public final void m14306() {
        C8646 c8646 = this.f24331;
        float f = c8646.f24292 + 0.0f;
        c8646.f24291 = (int) Math.ceil(0.75f * f);
        this.f24331.f24293 = (int) Math.ceil(f * 0.25f);
        m14315();
        if (m14327() || !m14322()) {
            invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public void mo7288(Canvas canvas) {
        C8645 c8645 = this.f24311;
        float[] fArr = this.f24304;
        RectF rectFM14325 = m14325();
        RectF rectF = this.f24316;
        rectF.set(rectFM14325);
        float fM14329 = m14329();
        rectF.inset(fM14329, fM14329);
        m14307(canvas, this.f24324, this.f24318, c8645, fArr, rectF);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final void m14307(Canvas canvas, Paint paint, Path path, C8645 c8645, float[] fArr, RectF rectF) {
        float fM14310 = m14310(rectF, c8645, fArr);
        if (fM14310 < 0.0f) {
            canvas.drawPath(path, paint);
        } else {
            float f = fM14310 * this.f24331.f24299;
            canvas.drawRoundRect(rectF, f, f, paint);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void m14308(Canvas canvas) {
        if (this.f24325.cardinality() > 0) {
            Log.w("飘花落叶言子楪苏兰世哲", "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        int i = this.f24331.f24293;
        Path path = this.f24328;
        C8656 c8656 = this.f24323;
        if (i != 0) {
            canvas.drawPath(path, c8656.f24357);
        }
        for (int i2 = 0; i2 < 4; i2++) {
            AbstractC8626 abstractC8626 = this.f24332[i2];
            int i3 = this.f24331.f24291;
            Matrix matrix = AbstractC8626.f24220;
            abstractC8626.mo14285(matrix, c8656, i3, canvas);
            this.f24326[i2].mo14285(matrix, c8656, this.f24331.f24291, canvas);
        }
        if (this.f24309) {
            int iSin = (int) (Math.sin(Math.toRadians(0.0d)) * ((double) this.f24331.f24293));
            int iCos = (int) (Math.cos(Math.toRadians(0.0d)) * ((double) this.f24331.f24293));
            canvas.translate(-iSin, -iCos);
            canvas.drawPath(path, f24303);
            canvas.translate(iSin, iCos);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int m14309(int i) {
        C8646 c8646 = this.f24331;
        float f = c8646.f24292 + 0.0f + c8646.f24298;
        C8664 c8664 = c8646.f24289;
        return (c8664 != null && c8664.f24417 && AbstractC7662.m12931(i, Opcodes.CONST_METHOD_TYPE) == c8664.f24414) ? c8664.m14338(f, i) : i;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final float m14310(RectF rectF, C8645 c8645, float[] fArr) {
        if (fArr == null) {
            if (c8645.m14304(rectF)) {
                return c8645.f24274.mo14292(rectF);
            }
            return -1.0f;
        }
        if (this.f24312) {
            return fArr[0];
        }
        return -1.0f;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m14311(RectF rectF, Path path) {
        this.f24321.m14297(this.f24331.f24290.mo14271(), this.f24305, this.f24331.f24299, rectF, this.f24322, path);
        if (this.f24331.f24295 != 1.0f) {
            Matrix matrix = this.f24327;
            matrix.reset();
            float f = this.f24331.f24295;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.f24310, true);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final void m14312() {
        this.f24323.m14331(-12303292);
        this.f24331.getClass();
        super.invalidateSelf();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final void m14313(float f) {
        C8646 c8646 = this.f24331;
        if (c8646.f24299 != f) {
            c8646.f24299 = f;
            this.f24329 = true;
            this.f24330 = true;
            invalidateSelf();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053 A[EDGE_INSN: B:55:0x0053->B:27:0x0053 BREAK  A[LOOP:0: B:18:0x003a->B:23:0x0044]] */
    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m14314(int[] r9, boolean r10) {
        /*
            r8 = this;
            android.graphics.RectF r0 = r8.m14325()
            飘花落叶言楪苏兰世子哲.飘花落叶言子楪苏世兰哲 r1 = r8.f24331
            飘花落叶言楪苏兰世子哲.飘花落叶言子楪哲世兰苏 r1 = r1.f24290
            boolean r1 = r1.mo14269()
            if (r1 == 0) goto L98
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L16
            goto L98
        L16:
            飘花落叶言子哲苏世兰楪.飘花落叶言子楪苏世兰哲 r1 = r8.f24307
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L1e
            r1 = r3
            goto L1f
        L1e:
            r1 = r2
        L1f:
            r10 = r10 | r1
            float[] r1 = r8.f24305
            r4 = 4
            if (r1 != 0) goto L29
            float[] r1 = new float[r4]
            r8.f24305 = r1
        L29:
            飘花落叶言楪苏兰世子哲.飘花落叶言子楪苏世兰哲 r1 = r8.f24331
            飘花落叶言楪苏兰世子哲.飘花落叶言子楪哲世兰苏 r1 = r1.f24290
            飘花落叶言楪苏兰世子哲.飘花落叶言子楪哲苏兰世 r9 = r1.mo14273(r9)
            float[] r1 = r8.f24305
            int r5 = r1.length
            if (r5 > r3) goto L37
            goto L47
        L37:
            r5 = r1[r2]
            r6 = r3
        L3a:
            int r7 = r1.length
            if (r6 >= r7) goto L47
            r7 = r1[r6]
            int r7 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r7 == 0) goto L44
            goto L53
        L44:
            int r6 = r6 + 1
            goto L3a
        L47:
            android.graphics.RectF r1 = r8.m14325()
            boolean r1 = r9.m14304(r1)
            if (r1 == 0) goto L53
            r1 = r3
            goto L54
        L53:
            r1 = r2
        L54:
            r8.f24312 = r1
            if (r1 != 0) goto L5c
            r8.f24329 = r3
            r8.f24330 = r3
        L5c:
            if (r2 >= r4) goto L93
            飘花落叶言楪苏兰世子哲.飘花落叶言子楪哲兰苏世 r1 = r8.f24321
            r1.getClass()
            if (r2 == r3) goto L74
            r1 = 2
            if (r2 == r1) goto L71
            r1 = 3
            if (r2 == r1) goto L6e
            飘花落叶言楪苏兰世子哲.飘花落叶言子楪世哲兰苏 r1 = r9.f24273
            goto L76
        L6e:
            飘花落叶言楪苏兰世子哲.飘花落叶言子楪世哲兰苏 r1 = r9.f24274
            goto L76
        L71:
            飘花落叶言楪苏兰世子哲.飘花落叶言子楪世哲兰苏 r1 = r9.f24279
            goto L76
        L74:
            飘花落叶言楪苏兰世子哲.飘花落叶言子楪世哲兰苏 r1 = r9.f24280
        L76:
            float r1 = r1.mo14292(r0)
            if (r10 == 0) goto L80
            float[] r5 = r8.f24305
            r5[r2] = r1
        L80:
            飘花落叶言子哲苏世兰楪.飘花落叶言子楪苏世哲兰[] r5 = r8.f24308
            r6 = r5[r2]
            if (r6 == 0) goto L90
            r6.m12943(r1)
            if (r10 == 0) goto L90
            r1 = r5[r2]
            r1.m12942()
        L90:
            int r2 = r2 + 1
            goto L5c
        L93:
            if (r10 == 0) goto L98
            r8.invalidateSelf()
        L98:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p305.C8648.m14314(int[], boolean):void");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public final boolean m14315() {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f24320;
        PorterDuffColorFilter porterDuffColorFilter3 = this.f24319;
        C8646 c8646 = this.f24331;
        ColorStateList colorStateList = c8646.f24286;
        PorterDuff.Mode mode = c8646.f24285;
        if (colorStateList == null || mode == null) {
            int color = this.f24313.getColor();
            int iM14309 = m14309(color);
            porterDuffColorFilter = iM14309 != color ? new PorterDuffColorFilter(iM14309, PorterDuff.Mode.SRC_IN) : null;
        } else {
            porterDuffColorFilter = new PorterDuffColorFilter(m14309(colorStateList.getColorForState(getState(), 0)), mode);
        }
        this.f24320 = porterDuffColorFilter;
        this.f24331.getClass();
        this.f24319 = null;
        this.f24331.getClass();
        return (Objects.equals(porterDuffColorFilter2, this.f24320) && Objects.equals(porterDuffColorFilter3, this.f24319)) ? false : true;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final void m14316(InterfaceC8640 interfaceC8640) {
        if (interfaceC8640 instanceof C8645) {
            setShapeAppearanceModel((C8645) interfaceC8640);
            return;
        }
        C8622 c8622 = (C8622) interfaceC8640;
        C8646 c8646 = this.f24331;
        if (c8646.f24290 != c8622) {
            c8646.f24290 = c8622;
            m14314(getState(), true);
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final boolean m14317(int[] iArr) {
        boolean z;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.f24331.f24288 == null || color2 == (colorForState2 = this.f24331.f24288.getColorForState(iArr, (color2 = (paint2 = this.f24313).getColor())))) {
            z = false;
        } else {
            paint2.setColor(colorForState2);
            z = true;
        }
        if (this.f24331.f24287 == null || color == (colorForState = this.f24331.f24287.getColorForState(iArr, (color = (paint = this.f24324).getColor())))) {
            return z;
        }
        paint.setColor(colorForState);
        return true;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public final void m14318(Context context) {
        this.f24331.f24289 = new C8664(context);
        m14306();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public final boolean m14319() {
        Paint.Style style = this.f24331.f24294;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f24324.getStrokeWidth() > 0.0f;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final void m14320(float f) {
        C8646 c8646 = this.f24331;
        if (c8646.f24292 != f) {
            c8646.f24292 = f;
            m14306();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final void m14321(ColorStateList colorStateList) {
        C8646 c8646 = this.f24331;
        if (c8646.f24288 != colorStateList) {
            c8646.f24288 = colorStateList;
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public final boolean m14322() {
        if (this.f24331.f24290.mo14273(getState()).m14304(m14325())) {
            return this.f24305 == null || this.f24312;
        }
        return false;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final void m14323(C7672 c7672) {
        if (this.f24307 == c7672) {
            return;
        }
        this.f24307 = c7672;
        int i = 0;
        while (true) {
            C7673[] c7673Arr = this.f24308;
            if (i >= c7673Arr.length) {
                m14314(getState(), true);
                invalidateSelf();
                return;
            }
            if (c7673Arr[i] == null) {
                c7673Arr[i] = new C7673(this, f24302[i]);
            }
            C7673 c7673 = c7673Arr[i];
            C7672 c76722 = new C7672();
            float f = (float) c7672.f20846;
            if (f < 0.0f) {
                C5880.m11230("Damping ratio must be non-negative");
                return;
            }
            c76722.f20846 = f;
            c76722.f20845 = false;
            double d = c7672.f20847;
            float f2 = (float) (d * d);
            if (f2 <= 0.0f) {
                C5880.m11230("Spring stiffness constant must be positive.");
                return;
            }
            c76722.f20847 = Math.sqrt(f2);
            c76722.f20845 = false;
            c7673.f20853 = c76722;
            i++;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final float m14324() {
        float[] fArr = this.f24305;
        if (fArr != null) {
            return (((fArr[3] + fArr[2]) - fArr[1]) - fArr[0]) / 2.0f;
        }
        RectF rectFM14325 = m14325();
        C8645 c8645M14328 = m14328();
        C8643 c8643 = this.f24321;
        c8643.getClass();
        float fMo14292 = c8645M14328.f24274.mo14292(rectFM14325);
        C8645 c8645M143282 = m14328();
        c8643.getClass();
        float fMo142922 = c8645M143282.f24279.mo14292(rectFM14325) + fMo14292;
        C8645 c8645M143283 = m14328();
        c8643.getClass();
        float fMo142923 = fMo142922 - c8645M143283.f24280.mo14292(rectFM14325);
        C8645 c8645M143284 = m14328();
        c8643.getClass();
        return (fMo142923 - c8645M143284.f24273.mo14292(rectFM14325)) / 2.0f;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final RectF m14325() {
        Rect bounds = getBounds();
        RectF rectF = this.f24317;
        rectF.set(bounds);
        return rectF;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final float m14326() {
        float[] fArr = this.f24305;
        return fArr != null ? fArr[3] : this.f24331.f24290.mo14271().f24274.mo14292(m14325());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final boolean m14327() {
        C8646 c8646 = this.f24331;
        c8646.getClass();
        return c8646.f24291 > 0 && !m14322() && !this.f24328.isConvex() && Build.VERSION.SDK_INT < 29;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final C8645 m14328() {
        return this.f24331.f24290.mo14271();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final float m14329() {
        if (m14319()) {
            return this.f24324.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    public C8648(Context context, AttributeSet attributeSet, int i, int i2) {
        this(C8645.m14301(context, attributeSet, i, i2).m14299());
    }

    public C8648(C8645 c8645) {
        this(new C8646(c8645));
    }

    public C8648(InterfaceC8640 interfaceC8640) {
        this(new C8646(interfaceC8640));
    }

    public C8648() {
        this(new C8645());
    }
}
