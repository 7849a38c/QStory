package p312;

import android.content.Context;
import android.graphics.Color;
import com.android.dx.io.Opcodes;
import com.davemorrissey.labs.subscaleview.R;
import kotlin.reflect.jvm.internal.types.AbstractC4921;
import p164.AbstractC7662;
import p251.AbstractC8170;

/* JADX INFO: renamed from: 飘花落叶言楪苏哲子世兰.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8664 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static final int f24412 = (int) Math.round(5.1000000000000005d);

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final float f24413;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final int f24414;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int f24415;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int f24416;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final boolean f24417;

    public C8664(Context context) {
        boolean zM13584 = AbstractC8170.m13584(context.getTheme(), R.attr.elevationOverlayEnabled, false);
        Integer numM9893 = AbstractC4921.m9893(context, R.attr.elevationOverlayColor);
        int iIntValue = numM9893 != null ? numM9893.intValue() : 0;
        Integer numM98932 = AbstractC4921.m9893(context, R.attr.elevationOverlayAccentColor);
        int iIntValue2 = numM98932 != null ? numM98932.intValue() : 0;
        Integer numM98933 = AbstractC4921.m9893(context, R.attr.colorSurface);
        int iIntValue3 = numM98933 != null ? numM98933.intValue() : 0;
        float f = context.getResources().getDisplayMetrics().density;
        this.f24417 = zM13584;
        this.f24416 = iIntValue;
        this.f24415 = iIntValue2;
        this.f24414 = iIntValue3;
        this.f24413 = f;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final int m14338(float f, int i) {
        int i2;
        float fMin = (this.f24413 <= 0.0f || f <= 0.0f) ? 0.0f : Math.min(((((float) Math.log1p(f / r0)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int iAlpha = Color.alpha(i);
        int iM9884 = AbstractC4921.m9884(AbstractC7662.m12931(i, Opcodes.CONST_METHOD_TYPE), fMin, this.f24416);
        if (fMin > 0.0f && (i2 = this.f24415) != 0) {
            iM9884 = AbstractC7662.m12933(AbstractC7662.m12931(i2, f24412), iM9884);
        }
        return AbstractC7662.m12931(iM9884, iAlpha);
    }
}
