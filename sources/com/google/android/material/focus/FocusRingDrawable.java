package com.google.android.material.focus;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.view.animation.OvershootInterpolator;
import androidx.appcompat.widget.C0188;
import java.io.IOException;
import java.lang.ref.WeakReference;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p251.AbstractC8170;
import p305.C8628;
import p305.C8633;
import p305.C8641;
import p305.C8643;
import p305.C8645;
import p305.C8648;
import p305.InterfaceC8640;
import p309.C8657;
import p309.C8658;
import p314.AbstractC8666;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class FocusRingDrawable extends DrawableWrapper {

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
    public C8657 f10390;

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
    public boolean f10391;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public boolean f10392;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public boolean f10393;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public float f10394;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public ObjectAnimator f10395;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final Path f10396;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final Path f10397;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public WeakReference f10398;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public float f10399;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final Matrix f10400;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final C8643 f10401;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final RectF f10402;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final Rect f10403;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final Paint f10404;

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
    public static final ColorDrawable f10389 = new ColorDrawable(0);

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲, reason: contains not printable characters */
    public static final int[] f10388 = {R.attr.state_focused, R.attr.state_window_focused};

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲楪兰, reason: contains not printable characters */
    public static final OvershootInterpolator f10387 = new OvershootInterpolator(4.0f);

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲兰楪, reason: contains not printable characters */
    public static final C8658 f10386 = new C8658("interpolation");

    private FocusRingDrawable(C8657 c8657, Resources resources) {
        super(null);
        Paint paint = new Paint(1);
        this.f10404 = paint;
        this.f10402 = new RectF();
        this.f10403 = new Rect();
        this.f10397 = new Path();
        this.f10396 = new Path();
        this.f10400 = new Matrix();
        this.f10401 = C8643.m14295();
        this.f10399 = -1.0f;
        this.f10394 = 1.0f;
        this.f10392 = false;
        this.f10391 = false;
        C8657 c86572 = new C8657(c8657);
        this.f10390 = c86572;
        Drawable.ConstantState constantState = c86572.f24365;
        if (constantState != null) {
            setDrawable(resources != null ? constantState.newDrawable(resources) : constantState.newDrawable());
        }
        paint.setStyle(Paint.Style.STROKE);
        if (Float.isNaN(this.f10390.f24383)) {
            return;
        }
        paint.setStrokeWidth(this.f10390.f24383);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static float m7161(float f, Resources.Theme theme, int i, TypedArray typedArray, int i2, int i3) {
        if (!Float.isNaN(f)) {
            return f;
        }
        Resources resources = theme.getResources();
        if (i != Float.MIN_VALUE) {
            TypedValue typedValue = new TypedValue();
            if (theme.resolveAttribute(i, typedValue, true)) {
                return typedValue.getDimension(resources.getDisplayMetrics());
            }
        }
        float dimension = typedArray.getDimension(i2, Float.NaN);
        if (!Float.isNaN(dimension)) {
            return dimension;
        }
        if (i3 == 0) {
            return Float.NaN;
        }
        return resources.getDimension(i3);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static FocusRingDrawable m7162(Context context, LayerDrawable layerDrawable, C8648 c8648) {
        if (!AbstractC8170.m13584(context.getTheme(), com.davemorrissey.labs.subscaleview.R.attr.focusRingsEnabled, false)) {
            return null;
        }
        FocusRingDrawable focusRingDrawable = new FocusRingDrawable(context, f10389);
        if (c8648 != null) {
            focusRingDrawable.f10398 = new WeakReference(c8648);
        }
        layerDrawable.addLayer(focusRingDrawable);
        focusRingDrawable.setCallback(layerDrawable);
        return focusRingDrawable;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static int m7163(TypedArray typedArray, int i) {
        if (typedArray.getType(i) != 2) {
            return Integer.MIN_VALUE;
        }
        TypedValue typedValue = new TypedValue();
        if (typedArray.getValue(i, typedValue)) {
            return typedValue.data;
        }
        return Integer.MIN_VALUE;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
        m7164(theme);
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b7  */
    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void draw(android.graphics.Canvas r11) {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.focus.FocusRingDrawable.draw(android.graphics.Canvas):void");
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        C8657 c8657 = this.f10390;
        if (c8657.f24365 == null) {
            return null;
        }
        c8657.f24364 = getChangingConfigurations();
        return this.f10390;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final boolean hasFocusStateSpecified() {
        try {
            if (super.hasFocusStateSpecified()) {
                return true;
            }
            return this.f10390.f24363;
        } catch (NoSuchMethodError unused) {
            return this.f10390.f24363;
        }
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        super.inflate(resources, xmlPullParser, attributeSet, theme);
        int[] iArr = AbstractC8666.f24453;
        TypedArray typedArrayObtainStyledAttributes = theme != null ? theme.obtainStyledAttributes(attributeSet, iArr, 0, 0) : resources.obtainAttributes(attributeSet, iArr);
        this.f10390.f24362 = m7163(typedArrayObtainStyledAttributes, 0);
        if (this.f10390.f24362 == Integer.MIN_VALUE && typedArrayObtainStyledAttributes.hasValue(0)) {
            C8657 c8657 = this.f10390;
            c8657.f24363 = typedArrayObtainStyledAttributes.getBoolean(0, c8657.f24363);
            this.f10390.f24361 = true;
        }
        this.f10390.f24379 = m7163(typedArrayObtainStyledAttributes, 5);
        C8657 c86572 = this.f10390;
        if (c86572.f24379 == Integer.MIN_VALUE) {
            c86572.f24360 = typedArrayObtainStyledAttributes.getColor(5, Integer.MIN_VALUE);
        }
        this.f10390.f24382 = m7163(typedArrayObtainStyledAttributes, 1);
        C8657 c86573 = this.f10390;
        if (c86573.f24382 == Integer.MIN_VALUE) {
            c86573.f24378 = typedArrayObtainStyledAttributes.getColor(1, Integer.MIN_VALUE);
        }
        this.f10390.f24380 = m7163(typedArrayObtainStyledAttributes, 6);
        C8657 c86574 = this.f10390;
        if (c86574.f24380 == Integer.MIN_VALUE) {
            c86574.f24383 = typedArrayObtainStyledAttributes.getDimension(6, Float.NaN);
        }
        this.f10390.f24373 = m7163(typedArrayObtainStyledAttributes, 3);
        C8657 c86575 = this.f10390;
        if (c86575.f24373 == Integer.MIN_VALUE) {
            c86575.f24381 = typedArrayObtainStyledAttributes.getDimension(3, Float.NaN);
        }
        this.f10390.f24373 = m7163(typedArrayObtainStyledAttributes, 3);
        C8657 c86576 = this.f10390;
        if (c86576.f24373 == Integer.MIN_VALUE) {
            c86576.f24381 = typedArrayObtainStyledAttributes.getDimension(3, Float.NaN);
        }
        this.f10390.f24376 = m7163(typedArrayObtainStyledAttributes, 7);
        C8657 c86577 = this.f10390;
        if (c86577.f24376 == Integer.MIN_VALUE) {
            c86577.f24372 = typedArrayObtainStyledAttributes.getDimension(7, Float.NaN);
        }
        this.f10390.f24374 = m7163(typedArrayObtainStyledAttributes, 4);
        C8657 c86578 = this.f10390;
        if (c86578.f24374 == Integer.MIN_VALUE) {
            c86578.f24377 = typedArrayObtainStyledAttributes.getDimension(4, Float.NaN);
        }
        this.f10390.f24367 = m7163(typedArrayObtainStyledAttributes, 2);
        C8657 c86579 = this.f10390;
        if (c86579.f24367 == Integer.MIN_VALUE) {
            c86579.f24375 = typedArrayObtainStyledAttributes.getDimension(2, Float.NaN);
        }
        this.f10390.f24371 = m7163(typedArrayObtainStyledAttributes, 8);
        this.f10390.f24370 = typedArrayObtainStyledAttributes.getType(8) == 1 ? typedArrayObtainStyledAttributes.getResourceId(8, Integer.MIN_VALUE) : Integer.MIN_VALUE;
        typedArrayObtainStyledAttributes.recycle();
        int depth = xmlPullParser.getDepth();
        Drawable drawableCreateFromXmlInner = null;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1 || (next == 3 && xmlPullParser.getDepth() <= depth)) {
                break;
            } else if (next == 2) {
                drawableCreateFromXmlInner = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
            }
        }
        if (drawableCreateFromXmlInner != null) {
            setDrawable(drawableCreateFromXmlInner);
            this.f10390.f24365 = drawableCreateFromXmlInner.getConstantState();
        } else {
            ColorDrawable colorDrawable = f10389;
            setDrawable(colorDrawable);
            this.f10390.f24365 = colorDrawable.getConstantState();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isProjected() {
        Drawable drawable = getDrawable();
        return drawable != null && drawable.isProjected();
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return super.isStateful() || this.f10390.f24363;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        super.jumpToCurrentState();
        ObjectAnimator objectAnimator = this.f10395;
        if (objectAnimator != null) {
            objectAnimator.end();
            this.f10395 = null;
        }
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        if (!this.f10391 && super.mutate() == this) {
            this.f10390 = new C8657(this.f10390);
            Drawable drawable = getDrawable();
            if (drawable != null) {
                this.f10390.f24365 = drawable.getConstantState();
            }
            this.f10391 = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        float[] cornerRadii;
        float cornerRadius;
        C8645 c8645;
        super.onBoundsChange(rect);
        C8657 c8657 = this.f10390;
        if (c8657.f24363) {
            InterfaceC8640 interfaceC8640 = c8657.f24366;
            if (interfaceC8640 != null) {
                m7167(interfaceC8640);
                return;
            }
            Drawable drawable = getDrawable();
            int i = 0;
            InterfaceC8640 interfaceC86402 = null;
            if (drawable instanceof ShapeDrawable) {
                Outline outline = new Outline();
                ((ShapeDrawable) drawable).getOutline(outline);
                if (outline.getRadius() > 0.0f) {
                    C8641 c8641 = new C8641();
                    C8641 c86412 = new C8641();
                    C8641 c86413 = new C8641();
                    C8641 c86414 = new C8641();
                    C8628 c8628 = new C8628(i);
                    C8628 c86282 = new C8628(i);
                    C8628 c86283 = new C8628(i);
                    C8628 c86284 = new C8628(i);
                    float radius = outline.getRadius();
                    C8633 c8633 = new C8633(radius);
                    C8633 c86332 = new C8633(radius);
                    C8633 c86333 = new C8633(radius);
                    C8633 c86334 = new C8633(radius);
                    c8645 = new C8645();
                    c8645.f24278 = c8641;
                    c8645.f24277 = c86412;
                    c8645.f24276 = c86413;
                    c8645.f24275 = c86414;
                    c8645.f24274 = c8633;
                    c8645.f24273 = c86332;
                    c8645.f24280 = c86333;
                    c8645.f24279 = c86334;
                    c8645.f24283 = c8628;
                    c8645.f24284 = c86282;
                    c8645.f24281 = c86283;
                    c8645.f24282 = c86284;
                    interfaceC86402 = c8645;
                }
            } else if (drawable instanceof GradientDrawable) {
                GradientDrawable gradientDrawable = (GradientDrawable) drawable;
                try {
                    cornerRadii = gradientDrawable.getCornerRadii();
                } catch (NullPointerException unused) {
                    cornerRadii = null;
                }
                if (cornerRadii != null) {
                    C8641 c86415 = new C8641();
                    C8641 c86416 = new C8641();
                    C8641 c86417 = new C8641();
                    C8641 c86418 = new C8641();
                    C8628 c86285 = new C8628(i);
                    C8628 c86286 = new C8628(i);
                    C8628 c86287 = new C8628(i);
                    C8628 c86288 = new C8628(i);
                    C8633 c86335 = new C8633(Math.min(cornerRadii[0], cornerRadii[1]));
                    C8633 c86336 = new C8633(Math.min(cornerRadii[2], cornerRadii[3]));
                    C8633 c86337 = new C8633(Math.min(cornerRadii[4], cornerRadii[5]));
                    C8633 c86338 = new C8633(Math.min(cornerRadii[6], cornerRadii[7]));
                    c8645 = new C8645();
                    c8645.f24278 = c86415;
                    c8645.f24277 = c86416;
                    c8645.f24276 = c86417;
                    c8645.f24275 = c86418;
                    c8645.f24274 = c86335;
                    c8645.f24273 = c86336;
                    c8645.f24280 = c86337;
                    c8645.f24279 = c86338;
                    c8645.f24283 = c86285;
                    c8645.f24284 = c86286;
                    c8645.f24281 = c86287;
                    c8645.f24282 = c86288;
                    interfaceC86402 = c8645;
                } else {
                    try {
                        cornerRadius = gradientDrawable.getCornerRadius();
                    } catch (NullPointerException unused2) {
                        cornerRadius = -1.0f;
                    }
                    if (cornerRadius > 0.0f) {
                        C8641 c86419 = new C8641();
                        C8641 c864110 = new C8641();
                        C8641 c864111 = new C8641();
                        C8641 c864112 = new C8641();
                        C8628 c86289 = new C8628(i);
                        C8628 c862810 = new C8628(i);
                        C8628 c862811 = new C8628(i);
                        C8628 c862812 = new C8628(i);
                        C8633 c86339 = new C8633(cornerRadius);
                        C8633 c863310 = new C8633(cornerRadius);
                        C8633 c863311 = new C8633(cornerRadius);
                        C8633 c863312 = new C8633(cornerRadius);
                        C8645 c86452 = new C8645();
                        c86452.f24278 = c86419;
                        c86452.f24277 = c864110;
                        c86452.f24276 = c864111;
                        c86452.f24275 = c864112;
                        c86452.f24274 = c86339;
                        c86452.f24273 = c863310;
                        c86452.f24280 = c863311;
                        c86452.f24279 = c863312;
                        c86452.f24283 = c86289;
                        c86452.f24284 = c862810;
                        c86452.f24281 = c862811;
                        c86452.f24282 = c862812;
                        interfaceC86402 = c86452;
                    }
                }
            }
            if (interfaceC86402 != null) {
                m7167(interfaceC86402);
            } else {
                this.f10399 = -1.0f;
                this.f10396.reset();
            }
        }
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        C8657 c8657 = this.f10390;
        if (!c8657.f24363) {
            this.f10392 = false;
            return super.onStateChange(iArr);
        }
        boolean zStateSetMatches = StateSet.stateSetMatches(c8657.f24369, iArr);
        boolean z = this.f10392 != zStateSetMatches;
        this.f10392 = zStateSetMatches;
        if (z && iArr.length > 0 && !this.f10393) {
            ObjectAnimator objectAnimator = this.f10395;
            if (objectAnimator != null) {
                objectAnimator.cancel();
                this.f10395 = null;
            }
            if (zStateSetMatches) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f10386, 0.0f, 1.0f);
                objectAnimatorOfFloat.setDuration(300L);
                objectAnimatorOfFloat.setInterpolator(f10387);
                objectAnimatorOfFloat.addListener(new C0188(this, 5));
                this.f10395 = objectAnimatorOfFloat;
                objectAnimatorOfFloat.start();
            } else {
                this.f10394 = 1.0f;
            }
        }
        this.f10393 = iArr.length == 0;
        return super.onStateChange(iArr) || z;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0074  */
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m7164(android.content.res.Resources.Theme r9) {
        /*
            Method dump skipped, instruction units count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.focus.FocusRingDrawable.m7164(android.content.res.Resources$Theme):void");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m7165(Canvas canvas, Path path, float f, float f2, int i) {
        RectF rectF = this.f10402;
        m7166(rectF);
        float f3 = f * 2.0f;
        float fWidth = 1.0f - (f3 / rectF.width());
        float fHeight = 1.0f - (f3 / rectF.height());
        Matrix matrix = this.f10400;
        matrix.reset();
        matrix.postScale(fWidth, fHeight, rectF.centerX(), rectF.centerY());
        Path path2 = this.f10397;
        path.transform(matrix, path2);
        float f4 = f2 * this.f10394;
        Paint paint = this.f10404;
        paint.setStrokeWidth(f4);
        paint.setColor(i);
        canvas.drawPath(path2, paint);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m7166(RectF rectF) {
        Rect rect = this.f10390.f24368;
        if (rect != null) {
            rectF.set(rect);
            return;
        }
        WeakReference weakReference = this.f10398;
        if (weakReference != null && weakReference.get() != null) {
            rectF.set(((C8648) this.f10398.get()).getBounds());
            return;
        }
        if (!(getDrawable() instanceof RippleDrawable)) {
            rectF.set(getBounds());
            return;
        }
        RippleDrawable rippleDrawable = (RippleDrawable) getDrawable();
        Rect rect2 = this.f10403;
        rippleDrawable.getHotspotBounds(rect2);
        int radius = rippleDrawable.getRadius();
        if (radius > 0) {
            rect2.inset(Math.max(0, (rect2.width() / 2) - radius), Math.max(0, (rect2.height() / 2) - radius));
        }
        rectF.set(rect2);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final void m7167(InterfaceC8640 interfaceC8640) {
        RectF rectF = this.f10402;
        m7166(rectF);
        C8645 c8645Mo14273 = interfaceC8640.mo14273(f10388);
        boolean zM14304 = c8645Mo14273.m14304(rectF);
        Path path = this.f10396;
        if (!zM14304) {
            this.f10401.m14297(c8645Mo14273, null, 1.0f, rectF, null, path);
            this.f10399 = -1.0f;
            return;
        }
        C8657 c8657 = this.f10390;
        float f = ((c8657.f24383 / 2.0f) * this.f10394) + c8657.f24377;
        rectF.inset(f, f);
        this.f10399 = c8645Mo14273.f24274.mo14292(rectF);
        path.reset();
    }

    public FocusRingDrawable() {
        super(null);
        this.f10404 = new Paint(1);
        this.f10402 = new RectF();
        this.f10403 = new Rect();
        this.f10397 = new Path();
        this.f10396 = new Path();
        this.f10400 = new Matrix();
        this.f10401 = C8643.m14295();
        this.f10399 = -1.0f;
        this.f10394 = 1.0f;
        this.f10392 = false;
        this.f10391 = false;
        this.f10390 = new C8657(null);
    }

    public FocusRingDrawable(Context context, Drawable drawable) {
        super(drawable);
        this.f10404 = new Paint(1);
        this.f10402 = new RectF();
        this.f10403 = new Rect();
        this.f10397 = new Path();
        this.f10396 = new Path();
        this.f10400 = new Matrix();
        this.f10401 = C8643.m14295();
        this.f10399 = -1.0f;
        this.f10394 = 1.0f;
        this.f10392 = false;
        this.f10391 = false;
        C8657 c8657 = new C8657(null);
        this.f10390 = c8657;
        if (drawable != null) {
            c8657.f24365 = drawable.getConstantState();
        }
        m7164(context.getTheme());
    }

    public /* synthetic */ FocusRingDrawable(C8657 c8657, Resources resources, C8658 c8658) {
        this(c8657, resources);
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
