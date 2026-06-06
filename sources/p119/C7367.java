package p119;

import androidx.compose.foundation.draganddrop.AbstractC0455;
import androidx.compose.foundation.text.AbstractC0983;
import androidx.compose.ui.text.AbstractC2048;
import androidx.compose.ui.text.C2031;
import androidx.compose.ui.text.C2054;
import androidx.compose.ui.text.InterfaceC2063;
import androidx.compose.ui.text.font.InterfaceC1996;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.collections.EmptyList;
import p193.C7816;
import p205.AbstractC7892;
import p205.C7893;
import p205.InterfaceC7891;
import p316.C8672;

/* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7367 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public int f19937;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public boolean f19938;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public int f19939;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public InterfaceC1996 f19940;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public C2031 f19941;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public String f19942;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public long f19943;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public InterfaceC2063 f19944;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public C7370 f19945;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public LayoutDirection f19948;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public int f19951;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public boolean f19952;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public InterfaceC7891 f19954;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public C2054 f19955;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public long f19950 = AbstractC7371.f19984;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public long f19953 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public long f19949 = AbstractC7892.m13285(0, 0, 0, 0);

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public int f19946 = -1;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public int f19947 = -1;

    public C7367(String str, C2031 c2031, InterfaceC1996 interfaceC1996, int i, boolean z, int i2, int i3) {
        this.f19942 = str;
        this.f19941 = c2031;
        this.f19940 = interfaceC1996;
        this.f19939 = i;
        this.f19938 = z;
        this.f19937 = i2;
        this.f19951 = i3;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static long m12518(C7367 c7367, long j, LayoutDirection layoutDirection) {
        C2031 c2031 = c7367.f19941;
        C7370 c7370 = c7367.f19945;
        InterfaceC7891 interfaceC7891 = c7367.f19954;
        interfaceC7891.getClass();
        C7370 c7370M14363 = C8672.m14363(c7370, layoutDirection, c2031, interfaceC7891, c7367.f19940);
        c7367.f19945 = c7370M14363;
        return c7370M14363.m12531(c7367.f19951, j);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphLayoutCache(paragraph=");
        sb.append(this.f19955 != null ? "<paragraph>" : "null");
        sb.append(", lastDensity=");
        sb.append((Object) AbstractC7371.m12532(this.f19950));
        sb.append(", history=");
        sb.append(this.f19943);
        sb.append(", constraints=$)");
        return sb.toString();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final void m12519(String str, C2031 c2031, InterfaceC1996 interfaceC1996, int i, boolean z, int i2, int i3) {
        this.f19942 = str;
        this.f19941 = c2031;
        this.f19940 = interfaceC1996;
        this.f19939 = i;
        this.f19938 = z;
        this.f19937 = i2;
        this.f19951 = i3;
        this.f19943 = (this.f19943 << 2) | 2;
        m12522();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final InterfaceC2063 m12520(LayoutDirection layoutDirection) {
        InterfaceC2063 c7816 = this.f19944;
        if (c7816 == null || layoutDirection != this.f19948 || c7816.mo2145()) {
            this.f19948 = layoutDirection;
            String str = this.f19942;
            C2031 c2031M3762 = AbstractC2048.m3762(this.f19941, layoutDirection);
            EmptyList emptyList = EmptyList.INSTANCE;
            InterfaceC7891 interfaceC7891 = this.f19954;
            interfaceC7891.getClass();
            c7816 = new C7816(str, c2031M3762, emptyList, emptyList, this.f19940, interfaceC7891);
        }
        this.f19944 = c7816;
        return c7816;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void m12521(InterfaceC7891 interfaceC7891) {
        long jM12533;
        InterfaceC7891 interfaceC78912 = this.f19954;
        if (interfaceC7891 != null) {
            int i = AbstractC7371.f19983;
            jM12533 = AbstractC7371.m12533(interfaceC7891.mo1246(), interfaceC7891.mo1247());
        } else {
            jM12533 = AbstractC7371.f19984;
        }
        if (interfaceC78912 == null) {
            this.f19954 = interfaceC7891;
            this.f19950 = jM12533;
        } else if (interfaceC7891 == null || this.f19950 != jM12533) {
            this.f19954 = interfaceC7891;
            this.f19950 = jM12533;
            this.f19943 = (this.f19943 << 2) | 1;
            m12522();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m12522() {
        this.f19955 = null;
        this.f19944 = null;
        this.f19948 = null;
        this.f19946 = -1;
        this.f19947 = -1;
        this.f19949 = AbstractC7892.m13285(0, 0, 0, 0);
        this.f19953 = 0L;
        this.f19952 = false;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final boolean m12523(long j, LayoutDirection layoutDirection) {
        InterfaceC2063 interfaceC2063;
        this.f19943 = (this.f19943 << 2) | 3;
        boolean z = true;
        long jM12518 = this.f19951 > 1 ? m12518(this, j, layoutDirection) : j;
        C2054 c2054 = this.f19955;
        boolean z2 = false;
        if (c2054 != null && (interfaceC2063 = this.f19944) != null && !interfaceC2063.mo2145() && layoutDirection == this.f19948 && (C7893.m13294(jM12518, this.f19949) || (C7893.m13296(jM12518) == C7893.m13296(this.f19949) && C7893.m13300(jM12518) == C7893.m13300(this.f19949) && C7893.m13297(jM12518) >= c2054.m3770() && !c2054.f6085.f22004))) {
            if (!C7893.m13294(jM12518, this.f19949)) {
                C2054 c20542 = this.f19955;
                c20542.getClass();
                this.f19953 = AbstractC7892.m13281(jM12518, (((long) AbstractC0983.m1902(Math.min(c20542.f6088.f21355.m13385(), c20542.m3768()))) << 32) | (((long) AbstractC0983.m1902(c20542.m3770())) & 4294967295L));
                if (this.f19939 == 3 || (((int) (r12 >> 32)) >= c20542.m3768() && ((int) (4294967295L & r12)) >= c20542.m3770())) {
                    z = false;
                }
                this.f19952 = z;
                this.f19949 = jM12518;
            }
            return false;
        }
        InterfaceC2063 interfaceC2063M12520 = m12520(layoutDirection);
        long jM1165 = AbstractC0455.m1165(jM12518, this.f19938, this.f19939, interfaceC2063M12520.mo2143());
        boolean z3 = this.f19938;
        int i = this.f19939;
        int i2 = this.f19937;
        C2054 c20543 = new C2054((C7816) interfaceC2063M12520, ((z3 || !(i == 2 || i == 4 || i == 5)) && i2 >= 1) ? i2 : 1, i, jM1165);
        this.f19949 = jM12518;
        this.f19953 = AbstractC7892.m13281(jM12518, (((long) AbstractC0983.m1902(c20543.m3770())) & 4294967295L) | (((long) AbstractC0983.m1902(c20543.m3768())) << 32));
        if (this.f19939 != 3 && (((int) (r1 >> 32)) < c20543.m3768() || ((int) (r1 & 4294967295L)) < c20543.m3770())) {
            z2 = true;
        }
        this.f19952 = z2;
        this.f19955 = c20543;
        return true;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final int m12524(int i, LayoutDirection layoutDirection) {
        int i2 = this.f19946;
        int i3 = this.f19947;
        if (i == i2 && i2 != -1) {
            return i3;
        }
        long jM13284 = AbstractC7892.m13284(0, i, 0, Integer.MAX_VALUE);
        if (this.f19951 > 1) {
            jM13284 = m12518(this, jM13284, layoutDirection);
        }
        InterfaceC2063 interfaceC2063M12520 = m12520(layoutDirection);
        long jM1165 = AbstractC0455.m1165(jM13284, this.f19938, this.f19939, interfaceC2063M12520.mo2143());
        boolean z = this.f19938;
        int i4 = this.f19939;
        int i5 = this.f19937;
        int iM1902 = AbstractC0983.m1902(new C2054((C7816) interfaceC2063M12520, ((z || !(i4 == 2 || i4 == 4 || i4 == 5)) && i5 >= 1) ? i5 : 1, i4, jM1165).m3770());
        int iM13299 = C7893.m13299(jM13284);
        if (iM1902 < iM13299) {
            iM1902 = iM13299;
        }
        this.f19946 = i;
        this.f19947 = iM1902;
        return iM1902;
    }
}
