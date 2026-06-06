package p119;

import androidx.compose.foundation.draganddrop.AbstractC0455;
import androidx.compose.foundation.text.AbstractC0983;
import androidx.compose.runtime.internal.C1245;
import androidx.compose.ui.text.AbstractC2048;
import androidx.compose.ui.text.C2031;
import androidx.compose.ui.text.C2033;
import androidx.compose.ui.text.C2034;
import androidx.compose.ui.text.C2062;
import androidx.compose.ui.text.C2068;
import androidx.compose.ui.text.font.InterfaceC1996;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.collections.EmptyList;
import p205.AbstractC7892;
import p205.C7893;
import p205.InterfaceC7891;
import p316.C8672;

/* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7368 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public int f19956;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public int f19957;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public boolean f19958;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public int f19959;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public InterfaceC1996 f19960;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public C2068 f19961;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public C2033 f19962;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public LayoutDirection f19963;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public long f19964;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public C7370 f19967;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public List f19968;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public C2031 f19969;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public C1245 f19970;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public InterfaceC7891 f19972;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public long f19971 = AbstractC7371.f19984;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public int f19965 = -1;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public int f19966 = -1;

    public C7368(C2068 c2068, C2031 c2031, InterfaceC1996 interfaceC1996, int i, boolean z, int i2, int i3, EmptyList emptyList) {
        this.f19961 = c2068;
        this.f19960 = interfaceC1996;
        this.f19959 = i;
        this.f19958 = z;
        this.f19957 = i2;
        this.f19956 = i3;
        this.f19968 = emptyList;
        this.f19969 = c2031;
    }

    public final String toString() {
        C2034 c2034;
        StringBuilder sb = new StringBuilder("MultiParagraphLayoutCache(textLayoutResult=");
        Object c7893 = "null";
        sb.append(this.f19962 != null ? "<TextLayoutResult>" : "null");
        sb.append(", lastDensity=");
        sb.append((Object) AbstractC7371.m12532(this.f19971));
        sb.append(", history=");
        sb.append(this.f19964);
        sb.append(", constraints=");
        C2033 c2033 = this.f19962;
        if (c2033 != null && (c2034 = c2033.f5990) != null) {
            c7893 = new C7893(c2034.f6000);
        }
        sb.append(c7893);
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final C2033 m12525(LayoutDirection layoutDirection, long j, C2062 c2062) {
        float fMin = Math.min(c2062.f6104.mo2143(), c2062.f6101);
        C2068 c2068 = this.f19961;
        C2031 c2031 = this.f19969;
        List list = this.f19968;
        if (list == null) {
            list = EmptyList.INSTANCE;
        }
        int i = this.f19957;
        boolean z = this.f19958;
        int i2 = this.f19959;
        InterfaceC7891 interfaceC7891 = this.f19972;
        interfaceC7891.getClass();
        return new C2033(new C2034(c2068, c2031, list, i, z, i2, interfaceC7891, layoutDirection, this.f19960, j), c2062, AbstractC7892.m13281(j, (((long) AbstractC0983.m1902(fMin)) << 32) | (((long) AbstractC0983.m1902(c2062.f6100)) & 4294967295L)));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final C1245 m12526(LayoutDirection layoutDirection) {
        C1245 c1245 = this.f19970;
        if (c1245 == null || layoutDirection != this.f19963 || c1245.mo2145()) {
            this.f19963 = layoutDirection;
            C2068 c2068 = this.f19961;
            C2031 c2031M3762 = AbstractC2048.m3762(this.f19969, layoutDirection);
            InterfaceC7891 interfaceC7891 = this.f19972;
            interfaceC7891.getClass();
            InterfaceC1996 interfaceC1996 = this.f19960;
            List list = this.f19968;
            if (list == null) {
                list = EmptyList.INSTANCE;
            }
            c1245 = new C1245(c2068, c2031M3762, list, interfaceC7891, interfaceC1996);
        }
        this.f19970 = c1245;
        return c1245;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void m12527(InterfaceC7891 interfaceC7891) {
        long jM12533;
        InterfaceC7891 interfaceC78912 = this.f19972;
        if (interfaceC7891 != null) {
            int i = AbstractC7371.f19983;
            jM12533 = AbstractC7371.m12533(interfaceC7891.mo1246(), interfaceC7891.mo1247());
        } else {
            jM12533 = AbstractC7371.f19984;
        }
        if (interfaceC78912 == null) {
            this.f19972 = interfaceC7891;
            this.f19971 = jM12533;
        } else if (interfaceC7891 == null || this.f19971 != jM12533) {
            this.f19972 = interfaceC7891;
            this.f19971 = jM12533;
            this.f19964 = (this.f19964 << 2) | 1;
            this.f19970 = null;
            this.f19962 = null;
            this.f19966 = -1;
            this.f19965 = -1;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final boolean m12528(long j, LayoutDirection layoutDirection) {
        this.f19964 = (this.f19964 << 2) | 3;
        if (this.f19956 > 1) {
            C7370 c7370 = this.f19967;
            C2031 c2031 = this.f19969;
            InterfaceC7891 interfaceC7891 = this.f19972;
            interfaceC7891.getClass();
            C7370 c7370M14363 = C8672.m14363(c7370, layoutDirection, c2031, interfaceC7891, this.f19960);
            this.f19967 = c7370M14363;
            j = c7370M14363.m12531(this.f19956, j);
        }
        C2033 c2033 = this.f19962;
        if (c2033 != null) {
            C2062 c2062 = c2033.f5989;
            C2034 c2034 = c2033.f5990;
            if (!c2062.f6104.mo2145()) {
                LayoutDirection layoutDirection2 = c2034.f5997;
                long j2 = c2034.f6000;
                if (layoutDirection == layoutDirection2 && (C7893.m13294(j, j2) || (C7893.m13296(j) == C7893.m13296(j2) && C7893.m13300(j) == C7893.m13300(j2) && C7893.m13297(j) >= c2062.f6100 && !c2062.f6102))) {
                    C2033 c20332 = this.f19962;
                    c20332.getClass();
                    if (C7893.m13294(j, c20332.f5990.f6000)) {
                        return false;
                    }
                    C2033 c20333 = this.f19962;
                    c20333.getClass();
                    this.f19962 = m12525(layoutDirection, j, c20333.f5989);
                    return true;
                }
            }
        }
        this.f19962 = m12525(layoutDirection, j, m12529(j, layoutDirection));
        return true;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C2062 m12529(long j, LayoutDirection layoutDirection) {
        C1245 c1245M12526 = m12526(layoutDirection);
        long jM1165 = AbstractC0455.m1165(j, this.f19958, this.f19959, c1245M12526.mo2143());
        boolean z = this.f19958;
        int i = this.f19959;
        int i2 = this.f19957;
        return new C2062(c1245M12526, jM1165, ((z || !(i == 2 || i == 4 || i == 5)) && i2 >= 1) ? i2 : 1, i);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final int m12530(int i, LayoutDirection layoutDirection) {
        int i2 = this.f19965;
        int i3 = this.f19966;
        if (i == i2 && i2 != -1) {
            return i3;
        }
        long jM13284 = AbstractC7892.m13284(0, i, 0, Integer.MAX_VALUE);
        if (this.f19956 > 1) {
            C7370 c7370 = this.f19967;
            C2031 c2031 = this.f19969;
            InterfaceC7891 interfaceC7891 = this.f19972;
            interfaceC7891.getClass();
            C7370 c7370M14363 = C8672.m14363(c7370, layoutDirection, c2031, interfaceC7891, this.f19960);
            this.f19967 = c7370M14363;
            jM13284 = c7370M14363.m12531(this.f19956, jM13284);
        }
        int iM1902 = AbstractC0983.m1902(m12529(jM13284, layoutDirection).f6100);
        int iM13299 = C7893.m13299(jM13284);
        if (iM1902 < iM13299) {
            iM1902 = iM13299;
        }
        this.f19965 = i;
        this.f19966 = iM1902;
        return iM1902;
    }
}
