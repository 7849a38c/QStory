package p302;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import com.bumptech.glide.AbstractC3054;
import com.google.android.material.internal.AbstractC3159;
import kotlin.reflect.jvm.internal.types.AbstractC4921;
import p053.AbstractC6557;
import p162.AbstractC7648;
import p165.C7672;
import p175.AbstractC7734;
import p251.AbstractC8170;
import p253.AbstractC8186;
import p268.AbstractC8263;
import p305.C8622;
import p305.C8645;
import p305.C8646;
import p305.C8648;
import p305.InterfaceC8624;
import p314.AbstractC8666;

/* JADX INFO: renamed from: 飘花落叶言楪苏世子兰哲.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8616 extends CardView implements Checkable, InterfaceC8624 {

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public boolean f24187;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public final boolean f24188;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public boolean f24189;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final C8614 f24190;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public static final int[] f24186 = {R.attr.state_checkable};

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public static final int[] f24185 = {R.attr.state_checked};

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public static final int[] f24184 = {com.davemorrissey.labs.subscaleview.R.attr.state_dragged};

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
    public static final int[] f24183 = {R.attr.state_hovered};

    public AbstractC8616(Context context, AttributeSet attributeSet) {
        C8622 c8622M14267;
        super(AbstractC8263.m13811(com.davemorrissey.labs.subscaleview.R.attr.materialCardViewStyle, com.davemorrissey.labs.subscaleview.R.style.Widget_MaterialComponents_CardView, context, attributeSet, new int[0]), attributeSet, com.davemorrissey.labs.subscaleview.R.attr.materialCardViewStyle);
        this.f24189 = false;
        this.f24187 = false;
        this.f24188 = true;
        TypedArray typedArrayM7195 = AbstractC3159.m7195(getContext(), attributeSet, AbstractC8666.f24437, com.davemorrissey.labs.subscaleview.R.attr.materialCardViewStyle, com.davemorrissey.labs.subscaleview.R.style.Widget_MaterialComponents_CardView, new int[0]);
        C8614 c8614 = new C8614(this, attributeSet);
        this.f24190 = c8614;
        ColorStateList cardBackgroundColor = super.getCardBackgroundColor();
        C8648 c8648 = c8614.f24162;
        c8648.m14321(cardBackgroundColor);
        c8614.f24163.set(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        c8614.m14263();
        AbstractC8616 abstractC8616 = c8614.f24164;
        ColorStateList colorStateListM13677 = AbstractC8186.m13677(abstractC8616.getContext(), typedArrayM7195, 11);
        c8614.f24175 = colorStateListM13677;
        if (colorStateListM13677 == null) {
            c8614.f24175 = ColorStateList.valueOf(-1);
        }
        c8614.f24181 = typedArrayM7195.getDimensionPixelSize(12, 0);
        boolean z = typedArrayM7195.getBoolean(0, false);
        c8614.f24165 = z;
        abstractC8616.setLongClickable(z);
        c8614.f24172 = AbstractC8186.m13677(abstractC8616.getContext(), typedArrayM7195, 6);
        c8614.m14261(AbstractC8186.m13682(abstractC8616.getContext(), typedArrayM7195, 2));
        c8614.f24178 = typedArrayM7195.getDimensionPixelSize(5, 0);
        c8614.f24159 = typedArrayM7195.getDimensionPixelSize(4, 0);
        c8614.f24177 = typedArrayM7195.getInteger(3, 8388661);
        ColorStateList colorStateListM136772 = AbstractC8186.m13677(abstractC8616.getContext(), typedArrayM7195, 7);
        c8614.f24180 = colorStateListM136772;
        if (colorStateListM136772 == null) {
            c8614.f24180 = ColorStateList.valueOf(AbstractC4921.m9876(abstractC8616.getContext(), AbstractC8170.m13591(abstractC8616, com.davemorrissey.labs.subscaleview.R.attr.colorControlHighlight)));
        }
        ColorStateList colorStateListM136773 = AbstractC8186.m13677(abstractC8616.getContext(), typedArrayM7195, 1);
        colorStateListM136773 = colorStateListM136773 == null ? ColorStateList.valueOf(0) : colorStateListM136773;
        C8648 c86482 = c8614.f24161;
        c86482.m14321(colorStateListM136773);
        RippleDrawable rippleDrawable = c8614.f24176;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(c8614.f24180);
        }
        c8648.m14320(abstractC8616.getCardElevation());
        float f = c8614.f24181;
        ColorStateList colorStateList = c8614.f24175;
        c86482.f24331.f24300 = f;
        c86482.invalidateSelf();
        C8646 c8646 = c86482.f24331;
        if (c8646.f24287 != colorStateList) {
            c8646.f24287 = colorStateList;
            c86482.onStateChange(c86482.getState());
        }
        abstractC8616.setBackgroundInternal(c8614.m14256(c8648));
        Drawable drawableM14257 = c8614.m14265() ? c8614.m14257() : c86482;
        c8614.f24182 = drawableM14257;
        abstractC8616.setForeground(c8614.m14256(drawableM14257));
        if (c8614.f24160 == -1.0f && (c8622M14267 = C8622.m14267(abstractC8616.getContext(), typedArrayM7195, 8)) != null) {
            C7672 c7672M13013 = AbstractC7734.m13013(abstractC8616.getContext());
            c8648.m14323(c7672M13013);
            c86482.m14323(c7672M13013);
            C8648 c86483 = c8614.f24174;
            if (c86483 != null) {
                c86483.m14323(c7672M13013);
            }
            c8614.m14260(c8622M14267);
        }
        typedArrayM7195.recycle();
    }

    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.f24190.f24162.getBounds());
        return rectF;
    }

    @Override // androidx.cardview.widget.CardView
    public ColorStateList getCardBackgroundColor() {
        return this.f24190.f24162.f24331.f24288;
    }

    public ColorStateList getCardForegroundColor() {
        return this.f24190.f24161.f24331.f24288;
    }

    public float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.f24190.f24179;
    }

    public int getCheckedIconGravity() {
        return this.f24190.f24177;
    }

    public int getCheckedIconMargin() {
        return this.f24190.f24159;
    }

    public int getCheckedIconSize() {
        return this.f24190.f24178;
    }

    public ColorStateList getCheckedIconTint() {
        return this.f24190.f24172;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.f24190.f24163.bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.f24190.f24163.left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.f24190.f24163.right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.f24190.f24163.top;
    }

    public float getProgress() {
        return this.f24190.f24162.f24331.f24299;
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.f24190.f24162.m14326();
    }

    public ColorStateList getRippleColor() {
        return this.f24190.f24180;
    }

    public C8645 getShapeAppearanceModel() {
        return this.f24190.f24171.mo14271();
    }

    @Deprecated
    public int getStrokeColor() {
        ColorStateList colorStateList = this.f24190.f24175;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.f24190.f24175;
    }

    public int getStrokeWidth() {
        return this.f24190.f24181;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f24189;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C8614 c8614 = this.f24190;
        c8614.m14262();
        AbstractC6557.m12001(this, c8614.f24162);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 8);
        C8614 c8614 = this.f24190;
        if (c8614 != null && c8614.f24165) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f24186);
        }
        if (this.f24189) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f24185);
        }
        if (this.f24187) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f24184);
        }
        if (isDuplicateParentStateEnabled()) {
            if (isPressed()) {
                View.mergeDrawableStates(iArrOnCreateDrawableState, FrameLayout.PRESSED_STATE_SET);
            }
            if (isHovered()) {
                View.mergeDrawableStates(iArrOnCreateDrawableState, f24183);
            }
            if (isEnabled()) {
                View.mergeDrawableStates(iArrOnCreateDrawableState, FrameLayout.ENABLED_STATE_SET);
            }
            if (isFocused()) {
                View.mergeDrawableStates(iArrOnCreateDrawableState, FrameLayout.FOCUSED_STATE_SET);
            }
            if (isSelected()) {
                View.mergeDrawableStates(iArrOnCreateDrawableState, FrameLayout.SELECTED_STATE_SET);
            }
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(this.f24189);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        C8614 c8614 = this.f24190;
        accessibilityNodeInfo.setCheckable(c8614 != null && c8614.f24165);
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(this.f24189);
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.f24190.m14255(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.f24188) {
            C8614 c8614 = this.f24190;
            if (!c8614.f24166) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                c8614.f24166 = true;
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(int i) {
        this.f24190.f24162.m14321(ColorStateList.valueOf(i));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f) {
        super.setCardElevation(f);
        C8614 c8614 = this.f24190;
        c8614.f24162.m14320(c8614.f24164.getCardElevation());
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        C8648 c8648 = this.f24190.f24161;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        c8648.m14321(colorStateList);
    }

    public void setCheckable(boolean z) {
        this.f24190.f24165 = z;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.f24189 != z) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.f24190.m14261(drawable);
    }

    public void setCheckedIconGravity(int i) {
        C8614 c8614 = this.f24190;
        if (c8614.f24177 != i) {
            c8614.f24177 = i;
            AbstractC8616 abstractC8616 = c8614.f24164;
            c8614.m14255(abstractC8616.getMeasuredWidth(), abstractC8616.getMeasuredHeight());
        }
    }

    public void setCheckedIconMargin(int i) {
        this.f24190.f24159 = i;
    }

    public void setCheckedIconMarginResource(int i) {
        if (i != -1) {
            this.f24190.f24159 = getResources().getDimensionPixelSize(i);
        }
    }

    public void setCheckedIconResource(int i) {
        this.f24190.m14261(AbstractC3054.m6607(getContext(), i));
    }

    public void setCheckedIconSize(int i) {
        this.f24190.f24178 = i;
    }

    public void setCheckedIconSizeResource(int i) {
        if (i != 0) {
            this.f24190.f24178 = getResources().getDimensionPixelSize(i);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        C8614 c8614 = this.f24190;
        c8614.f24172 = colorStateList;
        Drawable drawable = c8614.f24179;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        }
    }

    @Override // android.view.View
    public void setClickable(boolean z) {
        super.setClickable(z);
        C8614 c8614 = this.f24190;
        if (c8614 != null) {
            c8614.m14262();
        }
    }

    public void setDragged(boolean z) {
        if (this.f24187 != z) {
            this.f24187 = z;
            refreshDrawableState();
            m14266();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f) {
        super.setMaxCardElevation(f);
        this.f24190.m14259();
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z) {
        super.setPreventCornerOverlap(z);
        C8614 c8614 = this.f24190;
        c8614.m14259();
        c8614.m14263();
    }

    public void setProgress(float f) {
        C8614 c8614 = this.f24190;
        c8614.f24162.m14313(f);
        C8648 c8648 = c8614.f24161;
        if (c8648 != null) {
            c8648.m14313(f);
        }
        C8648 c86482 = c8614.f24174;
        if (c86482 != null) {
            c86482.m14313(f);
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f) {
        super.setRadius(f);
        C8614 c8614 = this.f24190;
        c8614.f24160 = f;
        c8614.m14260(c8614.f24171.mo14271().mo14274(f));
        c8614.f24182.invalidateSelf();
        if (c8614.m14264() || (c8614.f24164.getPreventCornerOverlap() && !c8614.f24162.m14322())) {
            c8614.m14263();
        }
        if (c8614.m14264()) {
            c8614.m14259();
        }
    }

    public void setRippleColor(ColorStateList colorStateList) {
        C8614 c8614 = this.f24190;
        c8614.f24180 = colorStateList;
        RippleDrawable rippleDrawable = c8614.f24176;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateList);
        }
    }

    public void setRippleColorResource(int i) {
        ColorStateList colorStateListM12877 = AbstractC7648.m12877(getContext(), i);
        C8614 c8614 = this.f24190;
        c8614.f24180 = colorStateListM12877;
        RippleDrawable rippleDrawable = c8614.f24176;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateListM12877);
        }
    }

    @Override // p305.InterfaceC8624
    public void setShapeAppearanceModel(C8645 c8645) {
        setClipToOutline(c8645.m14304(getBoundsAsRectF()));
        this.f24190.m14260(c8645);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        C8614 c8614 = this.f24190;
        if (c8614.f24175 != colorStateList) {
            c8614.f24175 = colorStateList;
            C8648 c8648 = c8614.f24161;
            c8648.f24331.f24300 = c8614.f24181;
            c8648.invalidateSelf();
            C8646 c8646 = c8648.f24331;
            if (c8646.f24287 != colorStateList) {
                c8646.f24287 = colorStateList;
                c8648.onStateChange(c8648.getState());
            }
        }
        invalidate();
    }

    public void setStrokeWidth(int i) {
        C8614 c8614 = this.f24190;
        if (i != c8614.f24181) {
            c8614.f24181 = i;
            C8648 c8648 = c8614.f24161;
            ColorStateList colorStateList = c8614.f24175;
            c8648.f24331.f24300 = i;
            c8648.invalidateSelf();
            C8646 c8646 = c8648.f24331;
            if (c8646.f24287 != colorStateList) {
                c8646.f24287 = colorStateList;
                c8648.onStateChange(c8648.getState());
            }
        }
        invalidate();
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z) {
        super.setUseCompatPadding(z);
        C8614 c8614 = this.f24190;
        c8614.m14259();
        c8614.m14263();
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        C8614 c8614 = this.f24190;
        if (c8614 != null && c8614.f24165 && isEnabled()) {
            this.f24189 = !this.f24189;
            refreshDrawableState();
            m14266();
            c8614.m14254(this.f24189, true);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m14266() {
        C8614 c8614 = this.f24190;
        RippleDrawable rippleDrawable = c8614.f24176;
        if (rippleDrawable != null) {
            Rect bounds = rippleDrawable.getBounds();
            int i = bounds.bottom;
            c8614.f24176.setBounds(bounds.left, bounds.top, bounds.right, i - 1);
            c8614.f24176.setBounds(bounds.left, bounds.top, bounds.right, i);
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.f24190.f24162.m14321(colorStateList);
    }

    public void setOnCheckedChangeListener(InterfaceC8617 interfaceC8617) {
    }

    public void setStrokeColor(int i) {
        setStrokeColor(ColorStateList.valueOf(i));
    }
}
