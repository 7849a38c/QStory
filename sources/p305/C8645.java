package p305;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import p033.AbstractC6321;
import p053.AbstractC6557;
import p314.AbstractC8666;

/* JADX INFO: renamed from: 飘花落叶言楪苏兰世子哲.飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8645 implements InterfaceC8640 {

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public C8628 f24281;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public C8628 f24282;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public C8628 f24283;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public C8628 f24284;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public AbstractC6321 f24278 = new C8641();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public AbstractC6321 f24277 = new C8641();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public AbstractC6321 f24276 = new C8641();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public AbstractC6321 f24275 = new C8641();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public InterfaceC8630 f24274 = new C8633(0.0f);

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public InterfaceC8630 f24273 = new C8633(0.0f);

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public InterfaceC8630 f24280 = new C8633(0.0f);

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public InterfaceC8630 f24279 = new C8633(0.0f);

    public C8645() {
        int i = 0;
        this.f24283 = new C8628(i);
        this.f24284 = new C8628(i);
        this.f24281 = new C8628(i);
        this.f24282 = new C8628(i);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static C8644 m14300(TypedArray typedArray, C8633 c8633) {
        try {
            int i = typedArray.getInt(0, 0);
            int i2 = typedArray.getInt(3, i);
            int i3 = typedArray.getInt(4, i);
            int i4 = typedArray.getInt(2, i);
            int i5 = typedArray.getInt(1, i);
            InterfaceC8630 interfaceC8630M14302 = m14302(typedArray, 5, c8633);
            InterfaceC8630 interfaceC8630M143022 = m14302(typedArray, 8, interfaceC8630M14302);
            InterfaceC8630 interfaceC8630M143023 = m14302(typedArray, 9, interfaceC8630M14302);
            InterfaceC8630 interfaceC8630M143024 = m14302(typedArray, 7, interfaceC8630M14302);
            InterfaceC8630 interfaceC8630M143025 = m14302(typedArray, 6, interfaceC8630M14302);
            C8644 c8644 = new C8644();
            c8644.f24266 = AbstractC6557.m12031(i2);
            c8644.f24262 = interfaceC8630M143022;
            c8644.f24265 = AbstractC6557.m12031(i3);
            c8644.f24261 = interfaceC8630M143023;
            c8644.f24264 = AbstractC6557.m12031(i4);
            c8644.f24268 = interfaceC8630M143024;
            c8644.f24263 = AbstractC6557.m12031(i5);
            c8644.f24267 = interfaceC8630M143025;
            return c8644;
        } finally {
            typedArray.recycle();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static C8644 m14301(Context context, AttributeSet attributeSet, int i, int i2) {
        C8633 c8633 = new C8633(0.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC8666.f24438, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, resourceId);
        if (resourceId2 != 0) {
            contextThemeWrapper.getTheme().applyStyle(resourceId2, true);
        }
        return m14300(contextThemeWrapper.obtainStyledAttributes(AbstractC8666.f24418), c8633);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public static InterfaceC8630 m14302(TypedArray typedArray, int i, InterfaceC8630 interfaceC8630) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue != null) {
            int i2 = typedValuePeekValue.type;
            if (i2 == 5) {
                return new C8633(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i2 == 6) {
                return new C8649(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return interfaceC8630;
    }

    public final String toString() {
        return "[" + this.f24274 + ", " + this.f24273 + ", " + this.f24280 + ", " + this.f24279 + "]";
    }

    @Override // p305.InterfaceC8640
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final boolean mo14269() {
        return false;
    }

    @Override // p305.InterfaceC8640
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final C8645 mo14270(C8649 c8649) {
        C8644 c8644M14303 = m14303();
        c8644M14303.f24262 = c8649;
        c8644M14303.f24261 = c8649;
        c8644M14303.f24268 = c8649;
        c8644M14303.f24267 = c8649;
        return c8644M14303.m14299();
    }

    @Override // p305.InterfaceC8640
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final C8645[] mo14272() {
        return new C8645[]{this};
    }

    @Override // p305.InterfaceC8640
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final C8645 mo14274(float f) {
        C8644 c8644M14303 = m14303();
        c8644M14303.m14298(f);
        return c8644M14303.m14299();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final C8644 m14303() {
        C8644 c8644 = new C8644();
        c8644.f24266 = this.f24278;
        c8644.f24265 = this.f24277;
        c8644.f24264 = this.f24276;
        c8644.f24263 = this.f24275;
        c8644.f24262 = this.f24274;
        c8644.f24261 = this.f24273;
        c8644.f24268 = this.f24280;
        c8644.f24267 = this.f24279;
        c8644.f24271 = this.f24283;
        c8644.f24272 = this.f24284;
        c8644.f24269 = this.f24281;
        c8644.f24270 = this.f24282;
        return c8644;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final boolean m14304(RectF rectF) {
        boolean z = this.f24282.getClass().equals(C8628.class) && this.f24284.getClass().equals(C8628.class) && this.f24283.getClass().equals(C8628.class) && this.f24281.getClass().equals(C8628.class);
        float fMo14292 = this.f24274.mo14292(rectF);
        return z && ((this.f24273.mo14292(rectF) > fMo14292 ? 1 : (this.f24273.mo14292(rectF) == fMo14292 ? 0 : -1)) == 0 && (this.f24279.mo14292(rectF) > fMo14292 ? 1 : (this.f24279.mo14292(rectF) == fMo14292 ? 0 : -1)) == 0 && (this.f24280.mo14292(rectF) > fMo14292 ? 1 : (this.f24280.mo14292(rectF) == fMo14292 ? 0 : -1)) == 0) && (this.f24277 instanceof C8641) && (this.f24278 instanceof C8641) && (this.f24276 instanceof C8641) && (this.f24275 instanceof C8641);
    }

    @Override // p305.InterfaceC8640
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final C8645 mo14271() {
        return this;
    }

    @Override // p305.InterfaceC8640
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final C8645 mo14273(int[] iArr) {
        return this;
    }
}
