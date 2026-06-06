package p181;

import androidx.compose.ui.graphics.AbstractC1581;
import androidx.compose.ui.graphics.C1576;
import androidx.compose.ui.graphics.C1585;
import androidx.compose.ui.graphics.InterfaceC1569;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.reflect.jvm.internal.AbstractC5061;
import p112.C7322;
import p112.C7323;
import p112.C7324;
import p176.AbstractC7736;
import p205.InterfaceC7891;

/* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7755 implements InterfaceC1569 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final InterfaceC7754 f21047;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final InterfaceC7754 f21048;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC7754 f21049;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC7754 f21050;

    public AbstractC7755(InterfaceC7754 interfaceC7754, InterfaceC7754 interfaceC77542, InterfaceC7754 interfaceC77543, InterfaceC7754 interfaceC77544) {
        this.f21050 = interfaceC7754;
        this.f21049 = interfaceC77542;
        this.f21048 = interfaceC77543;
        this.f21047 = interfaceC77544;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static C7751 m13073(AbstractC7755 abstractC7755, InterfaceC7754 interfaceC7754, InterfaceC7754 interfaceC77542, InterfaceC7754 interfaceC77543, InterfaceC7754 interfaceC77544, int i) {
        if ((i & 1) != 0) {
            interfaceC7754 = abstractC7755.f21050;
        }
        if ((i & 2) != 0) {
            interfaceC77542 = abstractC7755.f21049;
        }
        if ((i & 4) != 0) {
            interfaceC77543 = abstractC7755.f21048;
        }
        if ((i & 8) != 0) {
            interfaceC77544 = abstractC7755.f21047;
        }
        ((C7751) abstractC7755).getClass();
        return new C7751(interfaceC7754, interfaceC77542, interfaceC77543, interfaceC77544);
    }

    @Override // androidx.compose.ui.graphics.InterfaceC1569
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final AbstractC1581 mo1912(long j, LayoutDirection layoutDirection, InterfaceC7891 interfaceC7891) {
        float fMo13072 = this.f21050.mo13072(j, interfaceC7891);
        float fMo130722 = this.f21049.mo13072(j, interfaceC7891);
        float fMo130723 = this.f21048.mo13072(j, interfaceC7891);
        float fMo130724 = this.f21047.mo13072(j, interfaceC7891);
        float fM12488 = C7322.m12488(j);
        float f = fMo13072 + fMo130724;
        if (f > fM12488) {
            float f2 = fM12488 / f;
            fMo13072 *= f2;
            fMo130724 *= f2;
        }
        float f3 = fMo130722 + fMo130723;
        if (f3 > fM12488) {
            float f4 = fM12488 / f3;
            fMo130722 *= f4;
            fMo130723 *= f4;
        }
        if (fMo13072 < 0.0f || fMo130722 < 0.0f || fMo130723 < 0.0f || fMo130724 < 0.0f) {
            AbstractC7736.m13056("Corner size in Px can't be negative(topStart = " + fMo13072 + ", topEnd = " + fMo130722 + ", bottomEnd = " + fMo130723 + ", bottomStart = " + fMo130724 + ")!");
        }
        if (fMo13072 + fMo130722 + fMo130723 + fMo130724 == 0.0f) {
            return new C1585(AbstractC5061.m10034(0L, j));
        }
        C7324 c7324M10034 = AbstractC5061.m10034(0L, j);
        LayoutDirection layoutDirection2 = LayoutDirection.Ltr;
        float f5 = layoutDirection == layoutDirection2 ? fMo13072 : fMo130722;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L);
        if (layoutDirection == layoutDirection2) {
            fMo13072 = fMo130722;
        }
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fMo13072)) << 32) | (((long) Float.floatToRawIntBits(fMo13072)) & 4294967295L);
        float f6 = layoutDirection == layoutDirection2 ? fMo130723 : fMo130724;
        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L);
        if (layoutDirection != layoutDirection2) {
            fMo130724 = fMo130723;
        }
        return new C1576(new C7323(c7324M10034.f19544, c7324M10034.f19543, c7324M10034.f19542, c7324M10034.f19541, jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits3, (((long) Float.floatToRawIntBits(fMo130724)) << 32) | (((long) Float.floatToRawIntBits(fMo130724)) & 4294967295L)));
    }
}
