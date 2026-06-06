package p302;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.core.view.C2266;
import com.android.dx.io.Opcodes;
import com.davemorrissey.labs.subscaleview.R;
import com.google.android.material.focus.FocusRingDrawable;
import kotlin.reflect.jvm.internal.impl.types.C4870;
import p033.AbstractC6321;
import p175.AbstractC7734;
import p182.AbstractC7756;
import p186.AbstractC7765;
import p186.C7766;
import p305.C8629;
import p305.C8641;
import p305.C8644;
import p305.C8645;
import p305.C8648;
import p305.InterfaceC8640;
import p317.AbstractC8677;

/* JADX INFO: renamed from: 飘花落叶言楪苏世子兰哲.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8614 {

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public static final ColorDrawable f24156;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public static final double f24157 = Math.cos(Math.toRadians(45.0d));

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public int f24159;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public float f24160;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C8648 f24161;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C8648 f24162;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final AbstractC8616 f24164;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public boolean f24165;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public final int f24167;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public final int f24168;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public ValueAnimator f24169;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final TimeInterpolator f24170;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public InterfaceC8640 f24171;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public ColorStateList f24172;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public LayerDrawable f24173;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public C8648 f24174;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public ColorStateList f24175;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public RippleDrawable f24176;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public int f24177;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public int f24178;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public Drawable f24179;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public ColorStateList f24180;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public int f24181;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public Drawable f24182;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Rect f24163 = new Rect();

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public boolean f24166 = false;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public float f24158 = 0.0f;

    static {
        f24156 = Build.VERSION.SDK_INT <= 28 ? new ColorDrawable() : null;
    }

    public C8614(AbstractC8616 abstractC8616, AttributeSet attributeSet) {
        this.f24160 = -1.0f;
        this.f24164 = abstractC8616;
        TypedArray typedArrayObtainStyledAttributes = abstractC8616.getContext().obtainStyledAttributes(attributeSet, AbstractC7756.f21051, R.attr.materialCardViewStyle, R.style.CardView);
        C8648 c8648 = new C8648(abstractC8616.getContext(), attributeSet, R.attr.materialCardViewStyle, R.style.Widget_MaterialComponents_CardView);
        this.f24162 = c8648;
        c8648.m14318(abstractC8616.getContext());
        c8648.m14312();
        C8644 c8644M14303 = c8648.m14328().m14303();
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            float dimension = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
            this.f24160 = dimension;
            c8644M14303.m14298(dimension);
        }
        this.f24161 = new C8648();
        m14260(c8644M14303.m14299());
        this.f24170 = AbstractC7734.m13014(abstractC8616.getContext(), R.attr.motionEasingLinearInterpolator, AbstractC8677.f24474);
        this.f24167 = AbstractC7734.m13011(abstractC8616.getContext(), R.attr.motionDurationShort2, 300);
        this.f24168 = AbstractC7734.m13011(abstractC8616.getContext(), R.attr.motionDurationShort1, 300);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static float m14253(AbstractC6321 abstractC6321, float f) {
        if (abstractC6321 instanceof C8641) {
            return (float) ((1.0d - f24157) * ((double) f));
        }
        if (abstractC6321 instanceof C8629) {
            return f / 2.0f;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final void m14254(boolean z, boolean z2) {
        Drawable drawable = this.f24179;
        if (drawable != null) {
            if (!z2) {
                drawable.setAlpha(z ? Opcodes.CONST_METHOD_TYPE : 0);
                this.f24158 = z ? 1.0f : 0.0f;
                return;
            }
            float f = z ? 1.0f : 0.0f;
            float f2 = this.f24158;
            if (z) {
                f2 = 1.0f - f2;
            }
            ValueAnimator valueAnimator = this.f24169;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f24169 = null;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f24158, f);
            this.f24169 = valueAnimatorOfFloat;
            valueAnimatorOfFloat.addUpdateListener(new C2266(this, 2));
            this.f24169.setInterpolator(this.f24170);
            this.f24169.setDuration((long) ((z ? this.f24167 : this.f24168) * f2));
            this.f24169.start();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final void m14255(int i, int i2) {
        int iCeil;
        int iCeil2;
        int i3;
        int i4;
        if (this.f24173 != null) {
            AbstractC8616 abstractC8616 = this.f24164;
            if (abstractC8616.getUseCompatPadding()) {
                iCeil = (int) Math.ceil(((abstractC8616.getMaxCardElevation() * 1.5f) + (m14264() ? m14258() : 0.0f)) * 2.0f);
                iCeil2 = (int) Math.ceil((abstractC8616.getMaxCardElevation() + (m14264() ? m14258() : 0.0f)) * 2.0f);
            } else {
                iCeil = 0;
                iCeil2 = 0;
            }
            int i5 = this.f24177;
            boolean z = (i5 & 8388613) == 8388613;
            int i6 = this.f24159;
            int i7 = z ? ((i - i6) - this.f24178) - iCeil2 : i6;
            int i8 = (i5 & 80) == 80 ? i6 : ((i2 - i6) - this.f24178) - iCeil;
            int i9 = (i5 & 8388613) == 8388613 ? i6 : ((i - i6) - this.f24178) - iCeil2;
            if ((i5 & 80) == 80) {
                i6 = ((i2 - i6) - this.f24178) - iCeil;
            }
            int i10 = i6;
            if (abstractC8616.getLayoutDirection() == 1) {
                i4 = i9;
                i3 = i7;
            } else {
                i3 = i9;
                i4 = i7;
            }
            this.f24173.setLayerInset(2, i4, i10, i3, i8);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C8615 m14256(Drawable drawable) {
        int iCeil;
        int i;
        if (this.f24164.getUseCompatPadding()) {
            int iCeil2 = (int) Math.ceil((r0.getMaxCardElevation() * 1.5f) + (m14264() ? m14258() : 0.0f));
            iCeil = (int) Math.ceil(r0.getMaxCardElevation() + (m14264() ? m14258() : 0.0f));
            i = iCeil2;
        } else {
            iCeil = 0;
            i = 0;
        }
        return new C8615(drawable, iCeil, i, iCeil, i);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final LayerDrawable m14257() {
        if (this.f24176 == null) {
            this.f24174 = new C8648(this.f24171);
            this.f24176 = new RippleDrawable(this.f24180, null, this.f24174);
        }
        if (this.f24173 == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.f24176, this.f24161, this.f24179});
            FocusRingDrawable.m7162(this.f24164.getContext(), layerDrawable, this.f24174);
            layerDrawable.setId(2, R.id.mtrl_card_checked_layer_id);
            this.f24173 = layerDrawable;
        }
        return this.f24173;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final float m14258() {
        float fMax = 0.0f;
        for (C8645 c8645 : this.f24171.mo14272()) {
            if (c8645 != null) {
                AbstractC6321 abstractC6321 = c8645.f24278;
                C8648 c8648 = this.f24162;
                float fM14253 = m14253(abstractC6321, c8648.m14326());
                AbstractC6321 abstractC63212 = c8645.f24277;
                float[] fArr = c8648.f24305;
                float fMax2 = Math.max(fM14253, m14253(abstractC63212, fArr != null ? fArr[0] : c8648.f24331.f24290.mo14271().f24273.mo14292(c8648.m14325())));
                AbstractC6321 abstractC63213 = c8645.f24276;
                float[] fArr2 = c8648.f24305;
                float fM142532 = m14253(abstractC63213, fArr2 != null ? fArr2[1] : c8648.f24331.f24290.mo14271().f24280.mo14292(c8648.m14325()));
                AbstractC6321 abstractC63214 = c8645.f24275;
                float[] fArr3 = c8648.f24305;
                fMax = Math.max(fMax, Math.max(fMax2, Math.max(fM142532, m14253(abstractC63214, fArr3 != null ? fArr3[2] : c8648.f24331.f24290.mo14271().f24279.mo14292(c8648.m14325())))));
            }
        }
        return fMax;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public final void m14259() {
        boolean z = this.f24166;
        AbstractC8616 abstractC8616 = this.f24164;
        if (!z) {
            abstractC8616.setBackgroundInternal(m14256(this.f24162));
        }
        abstractC8616.setForeground(m14256(this.f24182));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final void m14260(InterfaceC8640 interfaceC8640) {
        this.f24171 = interfaceC8640;
        C8648 c8648 = this.f24162;
        c8648.m14316(interfaceC8640);
        this.f24161.m14316(interfaceC8640);
        C8648 c86482 = this.f24174;
        if (c86482 != null) {
            c86482.m14316(interfaceC8640);
        }
        c8648.f24309 = !c8648.m14322();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final void m14261(Drawable drawable) {
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.f24179 = drawableMutate;
            drawableMutate.setTintList(this.f24172);
            m14254(this.f24164.f24189, false);
        } else {
            this.f24179 = f24156;
        }
        LayerDrawable layerDrawable = this.f24173;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(R.id.mtrl_card_checked_layer_id, this.f24179);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final void m14262() {
        Drawable drawable = this.f24182;
        Drawable drawableM14257 = m14265() ? m14257() : this.f24161;
        this.f24182 = drawableM14257;
        if (drawable != drawableM14257) {
            AbstractC8616 abstractC8616 = this.f24164;
            if (abstractC8616.getForeground() instanceof InsetDrawable) {
                ((InsetDrawable) abstractC8616.getForeground()).setDrawable(drawableM14257);
            } else {
                abstractC8616.setForeground(m14256(drawableM14257));
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final void m14263() {
        AbstractC8616 abstractC8616 = this.f24164;
        float cardViewRadius = 0.0f;
        float fM14258 = ((!abstractC8616.getPreventCornerOverlap() || this.f24162.m14322()) && !m14264()) ? 0.0f : m14258();
        if (abstractC8616.getPreventCornerOverlap() && abstractC8616.getUseCompatPadding()) {
            cardViewRadius = (float) ((1.0d - f24157) * ((double) abstractC8616.getCardViewRadius()));
        }
        int i = (int) (fM14258 - cardViewRadius);
        Rect rect = this.f24163;
        abstractC8616.f872.set(rect.left + i, rect.top + i, rect.right + i, rect.bottom + i);
        C4870 c4870 = abstractC8616.f869;
        if (!((CardView) c4870.f14161).getUseCompatPadding()) {
            c4870.m9760(0, 0, 0, 0);
            return;
        }
        C7766 c7766 = (C7766) c4870.f14160;
        float f = c7766.f21070;
        float f2 = c7766.f21074;
        int iCeil = (int) Math.ceil(AbstractC7765.m13079(f, f2, r0.getPreventCornerOverlap()));
        int iCeil2 = (int) Math.ceil(AbstractC7765.m13078(f, f2, r0.getPreventCornerOverlap()));
        c4870.m9760(iCeil, iCeil2, iCeil, iCeil2);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final boolean m14264() {
        AbstractC8616 abstractC8616 = this.f24164;
        return abstractC8616.getPreventCornerOverlap() && this.f24162.m14322() && abstractC8616.getUseCompatPadding();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final boolean m14265() {
        View view = this.f24164;
        if (view.isClickable()) {
            return true;
        }
        while (view.isDuplicateParentStateEnabled() && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        return view.isClickable();
    }
}
