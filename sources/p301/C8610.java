package p301;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.android.dx.io.Opcodes;
import com.google.android.material.chip.Chip;
import com.google.android.material.focus.FocusRingDrawable;
import com.google.android.material.internal.C3154;
import com.google.android.material.internal.C3155;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import p305.C8643;
import p305.C8645;
import p305.C8646;
import p305.C8647;
import p305.C8648;
import p307.AbstractC8655;
import p310.C8659;
import p317.C8676;

/* JADX INFO: renamed from: 飘花落叶言楪苏世哲子兰.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8610 extends C8648 implements Drawable.Callback {

    /* JADX INFO: renamed from: 飘花落叶言子兰世哲苏楪, reason: contains not printable characters */
    public static final int[] f24085 = {R.attr.state_enabled};

    /* JADX INFO: renamed from: 飘花落叶言子兰苏楪世哲, reason: contains not printable characters */
    public static final ShapeDrawable f24086 = new ShapeDrawable(new OvalShape());

    /* JADX INFO: renamed from: 飘花落叶言子世兰哲苏楪, reason: contains not printable characters */
    public ColorStateList f24087;

    /* JADX INFO: renamed from: 飘花落叶言子兰世哲楪苏, reason: contains not printable characters */
    public boolean f24088;

    /* JADX INFO: renamed from: 飘花落叶言子兰世楪哲苏, reason: contains not printable characters */
    public TextUtils.TruncateAt f24089;

    /* JADX INFO: renamed from: 飘花落叶言子兰世楪苏哲, reason: contains not printable characters */
    public WeakReference f24090;

    /* JADX INFO: renamed from: 飘花落叶言子兰世苏哲楪, reason: contains not printable characters */
    public int f24091;

    /* JADX INFO: renamed from: 飘花落叶言子兰世苏楪哲, reason: contains not printable characters */
    public boolean f24092;

    /* JADX INFO: renamed from: 飘花落叶言子兰楪世哲苏, reason: contains not printable characters */
    public PorterDuffColorFilter f24093;

    /* JADX INFO: renamed from: 飘花落叶言子兰楪世苏哲, reason: contains not printable characters */
    public ColorFilter f24094;

    /* JADX INFO: renamed from: 飘花落叶言子兰楪哲世苏, reason: contains not printable characters */
    public int[] f24095;

    /* JADX INFO: renamed from: 飘花落叶言子兰楪哲苏世, reason: contains not printable characters */
    public ColorStateList f24096;

    /* JADX INFO: renamed from: 飘花落叶言子兰楪苏世哲, reason: contains not printable characters */
    public ColorStateList f24097;

    /* JADX INFO: renamed from: 飘花落叶言子兰楪苏哲世, reason: contains not printable characters */
    public PorterDuff.Mode f24098;

    /* JADX INFO: renamed from: 飘花落叶言子哲世兰楪苏, reason: contains not printable characters */
    public final Paint.FontMetrics f24099;

    /* JADX INFO: renamed from: 飘花落叶言子哲世兰苏楪, reason: contains not printable characters */
    public final RectF f24100;

    /* JADX INFO: renamed from: 飘花落叶言子哲世楪兰苏, reason: contains not printable characters */
    public float f24101;

    /* JADX INFO: renamed from: 飘花落叶言子哲世楪苏兰, reason: contains not printable characters */
    public float f24102;

    /* JADX INFO: renamed from: 飘花落叶言子哲世苏兰楪, reason: contains not printable characters */
    public final Paint f24103;

    /* JADX INFO: renamed from: 飘花落叶言子哲世苏楪兰, reason: contains not printable characters */
    public final Context f24104;

    /* JADX INFO: renamed from: 飘花落叶言子哲兰世楪苏, reason: contains not printable characters */
    public int f24105;

    /* JADX INFO: renamed from: 飘花落叶言子哲兰世苏楪, reason: contains not printable characters */
    public boolean f24106;

    /* JADX INFO: renamed from: 飘花落叶言子哲兰楪世苏, reason: contains not printable characters */
    public int f24107;

    /* JADX INFO: renamed from: 飘花落叶言子哲兰楪苏世, reason: contains not printable characters */
    public int f24108;

    /* JADX INFO: renamed from: 飘花落叶言子哲兰苏世楪, reason: contains not printable characters */
    public int f24109;

    /* JADX INFO: renamed from: 飘花落叶言子哲兰苏楪世, reason: contains not printable characters */
    public int f24110;

    /* JADX INFO: renamed from: 飘花落叶言子哲楪世兰苏, reason: contains not printable characters */
    public float f24111;

    /* JADX INFO: renamed from: 飘花落叶言子哲楪世苏兰, reason: contains not printable characters */
    public float f24112;

    /* JADX INFO: renamed from: 飘花落叶言子哲楪兰世苏, reason: contains not printable characters */
    public float f24113;

    /* JADX INFO: renamed from: 飘花落叶言子哲楪兰苏世, reason: contains not printable characters */
    public float f24114;

    /* JADX INFO: renamed from: 飘花落叶言子哲楪苏世兰, reason: contains not printable characters */
    public float f24115;

    /* JADX INFO: renamed from: 飘花落叶言子哲楪苏兰世, reason: contains not printable characters */
    public float f24116;

    /* JADX INFO: renamed from: 飘花落叶言子哲苏世兰楪, reason: contains not printable characters */
    public int f24117;

    /* JADX INFO: renamed from: 飘花落叶言子哲苏世楪兰, reason: contains not printable characters */
    public final C3154 f24118;

    /* JADX INFO: renamed from: 飘花落叶言子哲苏兰世楪, reason: contains not printable characters */
    public int f24119;

    /* JADX INFO: renamed from: 飘花落叶言子哲苏兰楪世, reason: contains not printable characters */
    public int f24120;

    /* JADX INFO: renamed from: 飘花落叶言子哲苏楪世兰, reason: contains not printable characters */
    public final PointF f24121;

    /* JADX INFO: renamed from: 飘花落叶言子哲苏楪兰世, reason: contains not printable characters */
    public final Path f24122;

    /* JADX INFO: renamed from: 飘花落叶言子苏世兰哲楪, reason: contains not printable characters */
    public boolean f24123;

    /* JADX INFO: renamed from: 飘花落叶言子苏世兰楪哲, reason: contains not printable characters */
    public float f24124;

    /* JADX INFO: renamed from: 飘花落叶言子苏世哲兰楪, reason: contains not printable characters */
    public ColorStateList f24125;

    /* JADX INFO: renamed from: 飘花落叶言子苏世哲楪兰, reason: contains not printable characters */
    public Drawable f24126;

    /* JADX INFO: renamed from: 飘花落叶言子苏世楪兰哲, reason: contains not printable characters */
    public boolean f24127;

    /* JADX INFO: renamed from: 飘花落叶言子苏世楪哲兰, reason: contains not printable characters */
    public CharSequence f24128;

    /* JADX INFO: renamed from: 飘花落叶言子苏兰世哲楪, reason: contains not printable characters */
    public ColorStateList f24129;

    /* JADX INFO: renamed from: 飘花落叶言子苏兰世楪哲, reason: contains not printable characters */
    public Drawable f24130;

    /* JADX INFO: renamed from: 飘花落叶言子苏兰哲世楪, reason: contains not printable characters */
    public C8676 f24131;

    /* JADX INFO: renamed from: 飘花落叶言子苏兰哲楪世, reason: contains not printable characters */
    public C8676 f24132;

    /* JADX INFO: renamed from: 飘花落叶言子苏兰楪世哲, reason: contains not printable characters */
    public boolean f24133;

    /* JADX INFO: renamed from: 飘花落叶言子苏兰楪哲世, reason: contains not printable characters */
    public boolean f24134;

    /* JADX INFO: renamed from: 飘花落叶言子苏哲世兰楪, reason: contains not printable characters */
    public ColorStateList f24135;

    /* JADX INFO: renamed from: 飘花落叶言子苏哲世楪兰, reason: contains not printable characters */
    public RippleDrawable f24136;

    /* JADX INFO: renamed from: 飘花落叶言子苏哲兰世楪, reason: contains not printable characters */
    public SpannableStringBuilder f24137;

    /* JADX INFO: renamed from: 飘花落叶言子苏哲兰楪世, reason: contains not printable characters */
    public float f24138;

    /* JADX INFO: renamed from: 飘花落叶言子苏哲楪世兰, reason: contains not printable characters */
    public boolean f24139;

    /* JADX INFO: renamed from: 飘花落叶言子苏哲楪兰世, reason: contains not printable characters */
    public Drawable f24140;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪世兰哲, reason: contains not printable characters */
    public float f24141;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪世哲兰, reason: contains not printable characters */
    public ColorStateList f24142;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪兰世哲, reason: contains not printable characters */
    public float f24143;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪兰哲世, reason: contains not printable characters */
    public ColorStateList f24144;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪哲世兰, reason: contains not printable characters */
    public float f24145;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪哲兰世, reason: contains not printable characters */
    public ColorStateList f24146;

    public C8610(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.davemorrissey.labs.subscaleview.R.attr.chipStyle, com.davemorrissey.labs.subscaleview.R.style.Widget_MaterialComponents_Chip_Action);
        this.f24145 = -1.0f;
        this.f24103 = new Paint(1);
        this.f24099 = new Paint.FontMetrics();
        this.f24100 = new RectF();
        this.f24121 = new PointF();
        this.f24122 = new Path();
        this.f24109 = Opcodes.CONST_METHOD_TYPE;
        this.f24098 = PorterDuff.Mode.SRC_IN;
        this.f24090 = new WeakReference(null);
        m14318(context);
        this.f24104 = context;
        C3154 c3154 = new C3154(this);
        this.f24118 = c3154;
        this.f24128 = "";
        c3154.f10502.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = f24085;
        setState(iArr);
        m14247(iArr);
        this.f24092 = true;
        f24086.setTint(-1);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲, reason: contains not printable characters */
    public static boolean m14218(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
    public static boolean m14219(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏世兰哲楪, reason: contains not printable characters */
    public static void m14220(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    @Override // p305.C8648, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i;
        Canvas canvas2;
        int iSaveLayerAlpha;
        float f;
        int i2;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i = this.f24109) == 0) {
            return;
        }
        if (i < 255) {
            canvas2 = canvas;
            iSaveLayerAlpha = canvas2.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, i);
        } else {
            canvas2 = canvas;
            iSaveLayerAlpha = 0;
        }
        boolean z = this.f24088;
        Paint paint = this.f24103;
        RectF rectF = this.f24100;
        if (!z) {
            paint.setColor(this.f24117);
            paint.setStyle(Paint.Style.FILL);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, m14233(), m14233(), paint);
        }
        if (!this.f24088) {
            paint.setColor(this.f24120);
            paint.setStyle(Paint.Style.FILL);
            ColorFilter colorFilter = this.f24094;
            if (colorFilter == null) {
                colorFilter = this.f24093;
            }
            paint.setColorFilter(colorFilter);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, m14233(), m14233(), paint);
        }
        if (this.f24088) {
            super.draw(canvas);
        }
        if (this.f24143 > 0.0f && !this.f24088) {
            paint.setColor(this.f24107);
            paint.setStyle(Paint.Style.STROKE);
            if (!this.f24088) {
                ColorFilter colorFilter2 = this.f24094;
                if (colorFilter2 == null) {
                    colorFilter2 = this.f24093;
                }
                paint.setColorFilter(colorFilter2);
            }
            float f2 = bounds.left;
            float f3 = this.f24143 / 2.0f;
            rectF.set(f2 + f3, bounds.top + f3, bounds.right - f3, bounds.bottom - f3);
            float f4 = this.f24145 - (this.f24143 / 2.0f);
            canvas2.drawRoundRect(rectF, f4, f4, paint);
        }
        paint.setColor(this.f24108);
        paint.setStyle(Paint.Style.FILL);
        rectF.set(bounds);
        if (this.f24088) {
            RectF rectF2 = new RectF(bounds);
            C8645 c8645Mo14271 = this.f24331.f24290.mo14271();
            float[] fArr = this.f24305;
            float f5 = this.f24331.f24299;
            C8647 c8647 = this.f24322;
            C8643 c8643 = this.f24321;
            f = 2.0f;
            Path path = this.f24122;
            c8643.m14297(c8645Mo14271, fArr, f5, rectF2, c8647, path);
            m14307(canvas2, paint, path, this.f24331.f24290.mo14271(), this.f24305, m14325());
        } else {
            canvas2.drawRoundRect(rectF, m14233(), m14233(), paint);
            f = 2.0f;
        }
        if (m14243()) {
            m14236(bounds, rectF);
            float f6 = rectF.left;
            float f7 = rectF.top;
            canvas2.translate(f6, f7);
            this.f24126.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.f24126.draw(canvas2);
            canvas2.translate(-f6, -f7);
        }
        if (m14244()) {
            m14236(bounds, rectF);
            float f8 = rectF.left;
            float f9 = rectF.top;
            canvas2.translate(f8, f9);
            this.f24130.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.f24130.draw(canvas2);
            canvas2.translate(-f8, -f9);
        }
        if (this.f24092 && this.f24128 != null) {
            PointF pointF = this.f24121;
            pointF.set(0.0f, 0.0f);
            Paint.Align align = Paint.Align.LEFT;
            CharSequence charSequence = this.f24128;
            C3154 c3154 = this.f24118;
            if (charSequence != null) {
                float fM14235 = m14235() + this.f24112 + this.f24116;
                if (getLayoutDirection() == 0) {
                    pointF.x = bounds.left + fM14235;
                } else {
                    pointF.x = bounds.right - fM14235;
                    align = Paint.Align.RIGHT;
                }
                float fCenterY = bounds.centerY();
                TextPaint textPaint = c3154.f10502;
                Paint.FontMetrics fontMetrics = this.f24099;
                textPaint.getFontMetrics(fontMetrics);
                pointF.y = fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / f);
            }
            rectF.setEmpty();
            if (this.f24128 != null) {
                float fM142352 = m14235() + this.f24112 + this.f24116;
                float fM14234 = m14234() + this.f24101 + this.f24113;
                int layoutDirection = getLayoutDirection();
                int i3 = bounds.left;
                if (layoutDirection == 0) {
                    rectF.left = i3 + fM142352;
                    rectF.right = bounds.right - fM14234;
                } else {
                    rectF.left = i3 + fM14234;
                    rectF.right = bounds.right - fM142352;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
            C8659 c8659 = c3154.f10497;
            TextPaint textPaint2 = c3154.f10502;
            if (c8659 != null) {
                textPaint2.drawableState = getState();
                c3154.f10497.m14334(this.f24104, textPaint2, c3154.f10501);
            }
            textPaint2.setTextAlign(align);
            boolean z2 = Math.round(c3154.m7190(this.f24128.toString())) > Math.round(rectF.width());
            if (z2) {
                int iSave = canvas2.save();
                canvas2.clipRect(rectF);
                i2 = iSave;
            } else {
                i2 = 0;
            }
            CharSequence charSequenceEllipsize = this.f24128;
            if (z2 && this.f24089 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint2, rectF.width(), this.f24089);
            }
            canvas.drawText(charSequenceEllipsize, 0, charSequenceEllipsize.length(), pointF.x, pointF.y, textPaint2);
            canvas2 = canvas;
            if (z2) {
                canvas2.restoreToCount(i2);
            }
        }
        if (m14242()) {
            rectF.setEmpty();
            if (m14242()) {
                float f10 = this.f24101 + this.f24102;
                if (getLayoutDirection() == 0) {
                    float f11 = bounds.right - f10;
                    rectF.right = f11;
                    rectF.left = f11 - this.f24138;
                } else {
                    float f12 = bounds.left + f10;
                    rectF.left = f12;
                    rectF.right = f12 + this.f24138;
                }
                float fExactCenterY = bounds.exactCenterY();
                float f13 = this.f24138;
                float f14 = fExactCenterY - (f13 / f);
                rectF.top = f14;
                rectF.bottom = f14 + f13;
            }
            float f15 = rectF.left;
            float f16 = rectF.top;
            canvas2.translate(f15, f16);
            this.f24140.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.f24136.setBounds(this.f24140.getBounds());
            this.f24136.jumpToCurrentState();
            this.f24136.draw(canvas2);
            canvas2.translate(-f15, -f16);
        }
        if (this.f24109 < 255) {
            canvas2.restoreToCount(iSaveLayerAlpha);
        }
    }

    @Override // p305.C8648, android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f24109;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.f24094;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.f24141;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return Math.min(Math.round(m14234() + this.f24118.m7190(this.f24128.toString()) + m14235() + this.f24112 + this.f24116 + this.f24113 + this.f24101), this.f24091);
    }

    @Override // p305.C8648, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // p305.C8648, android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        Outline outline2;
        if (this.f24088) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.f24141, this.f24145);
        } else {
            outline.setRoundRect(bounds, this.f24145);
            outline2 = outline;
        }
        outline2.setAlpha(this.f24109 / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // p305.C8648, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        if (m14219(this.f24087) || m14219(this.f24142) || m14219(this.f24146)) {
            return true;
        }
        C8659 c8659 = this.f24118.f10497;
        if (c8659 == null || (colorStateList = c8659.f24396) == null || !colorStateList.isStateful()) {
            return (this.f24134 && this.f24130 != null && this.f24133) || m14218(this.f24126) || m14218(this.f24130) || m14219(this.f24097);
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (m14243()) {
            zOnLayoutDirectionChanged |= this.f24126.setLayoutDirection(i);
        }
        if (m14244()) {
            zOnLayoutDirectionChanged |= this.f24130.setLayoutDirection(i);
        }
        if (m14242()) {
            zOnLayoutDirectionChanged |= this.f24140.setLayoutDirection(i);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        boolean zOnLevelChange = super.onLevelChange(i);
        if (m14243()) {
            zOnLevelChange |= this.f24126.setLevel(i);
        }
        if (m14244()) {
            zOnLevelChange |= this.f24130.setLevel(i);
        }
        if (m14242()) {
            zOnLevelChange |= this.f24140.setLevel(i);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // p305.C8648, android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        if (this.f24088) {
            super.onStateChange(iArr);
        }
        return m14240(iArr, this.f24095);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // p305.C8648, android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.f24109 != i) {
            this.f24109 = i;
            invalidateSelf();
        }
    }

    @Override // p305.C8648, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f24094 != colorFilter) {
            this.f24094 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // p305.C8648, android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        if (this.f24097 != colorStateList) {
            this.f24097 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // p305.C8648, android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        if (this.f24098 != mode) {
            this.f24098 = mode;
            ColorStateList colorStateList = this.f24097;
            this.f24093 = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (m14243()) {
            visible |= this.f24126.setVisible(z, z2);
        }
        if (m14244()) {
            visible |= this.f24130.setVisible(z, z2);
        }
        if (m14242()) {
            visible |= this.f24140.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰哲楪苏, reason: contains not printable characters */
    public final void m14221(float f) {
        if (this.f24102 != f) {
            this.f24102 = f;
            invalidateSelf();
            if (m14242()) {
                m14241();
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰哲苏楪, reason: contains not printable characters */
    public final void m14222(float f) {
        if (this.f24138 != f) {
            this.f24138 = f;
            invalidateSelf();
            if (m14242()) {
                m14241();
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪哲苏, reason: contains not printable characters */
    public final void m14223(ColorStateList colorStateList) {
        if (this.f24146 != colorStateList) {
            this.f24146 = colorStateList;
            if (this.f24088) {
                C8646 c8646 = this.f24331;
                if (c8646.f24287 != colorStateList) {
                    c8646.f24287 = colorStateList;
                    onStateChange(getState());
                }
            }
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪苏哲, reason: contains not printable characters */
    public final void m14224(boolean z) {
        if (this.f24127 != z) {
            boolean zM14243 = m14243();
            this.f24127 = z;
            boolean zM142432 = m14243();
            if (zM14243 != zM142432) {
                Drawable drawable = this.f24126;
                if (zM142432) {
                    m14237(drawable);
                } else {
                    m14220(drawable);
                }
                invalidateSelf();
                m14241();
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏哲楪, reason: contains not printable characters */
    public final void m14225(Drawable drawable) {
        Drawable drawable2 = this.f24140;
        if (drawable2 == null) {
            drawable2 = null;
        }
        if (drawable2 != drawable) {
            float fM14234 = m14234();
            this.f24140 = drawable != null ? drawable.mutate() : null;
            RippleDrawable rippleDrawable = new RippleDrawable(AbstractC8655.m14330(this.f24144), this.f24140, f24086);
            FocusRingDrawable.m7162(this.f24104, rippleDrawable, null);
            this.f24136 = rippleDrawable;
            float fM142342 = m14234();
            m14220(drawable2);
            if (m14242()) {
                m14237(this.f24140);
            }
            invalidateSelf();
            if (fM14234 != fM142342) {
                m14241();
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏楪哲, reason: contains not printable characters */
    public final void m14226(float f) {
        if (this.f24143 != f) {
            this.f24143 = f;
            this.f24103.setStrokeWidth(f);
            if (this.f24088) {
                this.f24331.f24300 = f;
                invalidateSelf();
            }
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲兰楪苏, reason: contains not printable characters */
    public final void m14227(float f) {
        if (this.f24124 != f) {
            float fM14235 = m14235();
            this.f24124 = f;
            float fM142352 = m14235();
            invalidateSelf();
            if (fM14235 != fM142352) {
                m14241();
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲兰苏楪, reason: contains not printable characters */
    public final void m14228(ColorStateList colorStateList) {
        this.f24123 = true;
        if (this.f24125 != colorStateList) {
            this.f24125 = colorStateList;
            if (m14243()) {
                this.f24126.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲楪兰苏, reason: contains not printable characters */
    public final void m14229(boolean z) {
        if (this.f24134 != z) {
            boolean zM14244 = m14244();
            this.f24134 = z;
            boolean zM142442 = m14244();
            if (zM14244 != zM142442) {
                Drawable drawable = this.f24130;
                if (zM142442) {
                    m14237(drawable);
                } else {
                    m14220(drawable);
                }
                invalidateSelf();
                m14241();
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲楪苏兰, reason: contains not printable characters */
    public final void m14230(ColorStateList colorStateList) {
        Drawable drawable;
        if (this.f24129 != colorStateList) {
            this.f24129 = colorStateList;
            if (this.f24134 && (drawable = this.f24130) != null && this.f24133) {
                drawable.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲苏兰楪, reason: contains not printable characters */
    public final void m14231(Drawable drawable) {
        Drawable drawable2 = this.f24126;
        if (drawable2 == null) {
            drawable2 = null;
        }
        if (drawable2 != drawable) {
            float fM14235 = m14235();
            this.f24126 = drawable != null ? drawable.mutate() : null;
            float fM142352 = m14235();
            m14220(drawable2);
            if (m14243()) {
                m14237(this.f24126);
            }
            invalidateSelf();
            if (fM14235 != fM142352) {
                m14241();
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲苏楪兰, reason: contains not printable characters */
    public final void m14232(float f) {
        if (this.f24145 != f) {
            this.f24145 = f;
            setShapeAppearanceModel(m14328().mo14274(f));
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
    public final float m14233() {
        return this.f24088 ? m14326() : this.f24145;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
    public final float m14234() {
        if (m14242()) {
            return this.f24114 + this.f24138 + this.f24102;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public final float m14235() {
        if (!m14243() && !m14244()) {
            return 0.0f;
        }
        float f = this.f24111;
        Drawable drawable = this.f24106 ? this.f24130 : this.f24126;
        float intrinsicWidth = this.f24124;
        if (intrinsicWidth <= 0.0f && drawable != null) {
            intrinsicWidth = drawable.getIntrinsicWidth();
        }
        return intrinsicWidth + f + this.f24115;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public final void m14236(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m14243() || m14244()) {
            float f = this.f24112 + this.f24111;
            Drawable drawable = this.f24106 ? this.f24130 : this.f24126;
            float intrinsicWidth = this.f24124;
            if (intrinsicWidth <= 0.0f && drawable != null) {
                intrinsicWidth = drawable.getIntrinsicWidth();
            }
            if (getLayoutDirection() == 0) {
                float f2 = rect.left + f;
                rectF.left = f2;
                rectF.right = f2 + intrinsicWidth;
            } else {
                float f3 = rect.right - f;
                rectF.right = f3;
                rectF.left = f3 - intrinsicWidth;
            }
            Drawable drawable2 = this.f24106 ? this.f24130 : this.f24126;
            float fCeil = this.f24124;
            if (fCeil <= 0.0f && drawable2 != null) {
                fCeil = (float) Math.ceil(TypedValue.applyDimension(1, 24.0f, this.f24104.getResources().getDisplayMetrics()));
                if (drawable2.getIntrinsicHeight() <= fCeil) {
                    fCeil = drawable2.getIntrinsicHeight();
                }
            }
            float fExactCenterY = rect.exactCenterY() - (fCeil / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fCeil;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public final void m14237(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        drawable.setLayoutDirection(getLayoutDirection());
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.f24140) {
            drawable.setTintList(this.f24135);
            if (drawable.isStateful()) {
                drawable.setState(this.f24095);
                return;
            }
            return;
        }
        Drawable drawable2 = this.f24126;
        if (drawable == drawable2 && this.f24123) {
            drawable2.setTintList(this.f24125);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰哲楪, reason: contains not printable characters */
    public final void m14238(Drawable drawable) {
        if (this.f24130 != drawable) {
            float fM14235 = m14235();
            this.f24130 = drawable;
            float fM142352 = m14235();
            m14220(this.f24130);
            m14237(this.f24130);
            invalidateSelf();
            if (fM14235 != fM142352) {
                m14241();
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰楪哲, reason: contains not printable characters */
    public final void m14239(boolean z) {
        if (this.f24133 != z) {
            this.f24133 = z;
            float fM14235 = m14235();
            if (!z && this.f24106) {
                this.f24106 = false;
            }
            float fM142352 = m14235();
            invalidateSelf();
            if (fM14235 != fM142352) {
                m14241();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00a0  */
    /* JADX INFO: renamed from: 飘花落叶言子世苏哲兰楪, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m14240(int[] r10, int[] r11) {
        /*
            Method dump skipped, instruction units count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p301.C8610.m14240(int[], int[]):boolean");
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲楪兰, reason: contains not printable characters */
    public final void m14241() {
        Chip chip = (Chip) this.f24090.get();
        if (chip != null) {
            chip.m7102(chip.f10222);
            chip.requestLayout();
            chip.invalidateOutline();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏世兰楪哲, reason: contains not printable characters */
    public final boolean m14242() {
        return this.f24139 && this.f24140 != null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏世哲兰楪, reason: contains not printable characters */
    public final boolean m14243() {
        return this.f24127 && this.f24126 != null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏世哲楪兰, reason: contains not printable characters */
    public final boolean m14244() {
        return this.f24134 && this.f24130 != null && this.f24106;
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏世楪兰哲, reason: contains not printable characters */
    public final void m14245(C8659 c8659) {
        C3154 c3154 = this.f24118;
        C3155 c3155 = c3154.f10501;
        TextPaint textPaint = c3154.f10502;
        if (c3154.f10497 != c8659) {
            c3154.f10497 = c8659;
            if (c8659 != null) {
                Context context = this.f24104;
                c8659.m14333(context, textPaint, c3155);
                C8610 c8610 = (C8610) c3154.f10498.get();
                if (c8610 != null) {
                    textPaint.drawableState = c8610.getState();
                }
                c8659.m14334(context, textPaint, c3155);
                c3154.f10499 = true;
            }
            C8610 c86102 = (C8610) c3154.f10498.get();
            if (c86102 != null) {
                c86102.m14241();
                c86102.invalidateSelf();
                c86102.onStateChange(c86102.getState());
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏世楪哲兰, reason: contains not printable characters */
    public final void m14246(ColorStateList colorStateList) {
        if (this.f24144 != colorStateList) {
            this.f24144 = colorStateList;
            this.f24096 = null;
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏楪世兰哲, reason: contains not printable characters */
    public final boolean m14247(int[] iArr) {
        if (Arrays.equals(this.f24095, iArr)) {
            return false;
        }
        this.f24095 = iArr;
        if (m14242()) {
            return m14240(getState(), iArr);
        }
        return false;
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏楪世哲兰, reason: contains not printable characters */
    public final void m14248(float f) {
        if (this.f24114 != f) {
            this.f24114 = f;
            invalidateSelf();
            if (m14242()) {
                m14241();
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏楪兰世哲, reason: contains not printable characters */
    public final void m14249(float f) {
        if (this.f24115 != f) {
            float fM14235 = m14235();
            this.f24115 = f;
            float fM142352 = m14235();
            invalidateSelf();
            if (fM14235 != fM142352) {
                m14241();
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏楪兰哲世, reason: contains not printable characters */
    public final void m14250(float f) {
        if (this.f24111 != f) {
            float fM14235 = m14235();
            this.f24111 = f;
            float fM142352 = m14235();
            invalidateSelf();
            if (fM14235 != fM142352) {
                m14241();
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏楪哲世兰, reason: contains not printable characters */
    public final void m14251(ColorStateList colorStateList) {
        if (this.f24135 != colorStateList) {
            this.f24135 = colorStateList;
            if (m14242()) {
                this.f24140.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏楪哲兰世, reason: contains not printable characters */
    public final void m14252(boolean z) {
        if (this.f24139 != z) {
            boolean zM14242 = m14242();
            this.f24139 = z;
            boolean zM142422 = m14242();
            if (zM14242 != zM142422) {
                Drawable drawable = this.f24140;
                if (zM142422) {
                    m14237(drawable);
                } else {
                    m14220(drawable);
                }
                invalidateSelf();
                m14241();
            }
        }
    }
}
