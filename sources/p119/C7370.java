package p119;

import androidx.compose.ui.text.AbstractC2048;
import androidx.compose.ui.text.C2031;
import androidx.compose.ui.text.font.InterfaceC1996;
import androidx.compose.ui.unit.LayoutDirection;
import p205.AbstractC7892;
import p205.C7890;
import p205.C7893;

/* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7370 {

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static C7370 f19975;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final C2031 f19977;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final InterfaceC1996 f19978;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C7890 f19979;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C2031 f19980;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final LayoutDirection f19981;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public float f19976 = Float.NaN;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public float f19982 = Float.NaN;

    public C7370(LayoutDirection layoutDirection, C2031 c2031, C7890 c7890, InterfaceC1996 interfaceC1996) {
        this.f19981 = layoutDirection;
        this.f19980 = c2031;
        this.f19979 = c7890;
        this.f19978 = interfaceC1996;
        this.f19977 = AbstractC2048.m3762(c2031, layoutDirection);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final long m12531(int i, long j) {
        int iM13299;
        float f = this.f19982;
        float f2 = this.f19976;
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            String str = AbstractC7369.f19974;
            long jM13283 = AbstractC7892.m13283(0, 0, 0, 0, 15);
            C2031 c2031 = this.f19977;
            C7890 c7890 = this.f19979;
            float fM3770 = AbstractC2048.m3761(str, c2031, jM13283, c7890, this.f19978, null, 1, 96).m3770();
            float fM37702 = AbstractC2048.m3761(AbstractC7369.f19973, this.f19977, AbstractC7892.m13283(0, 0, 0, 0, 15), c7890, this.f19978, null, 2, 96).m3770() - fM3770;
            this.f19982 = fM3770;
            this.f19976 = fM37702;
            f2 = fM37702;
            f = fM3770;
        }
        if (i != 1) {
            int iRound = Math.round((f2 * (i - 1)) + f);
            iM13299 = iRound >= 0 ? iRound : 0;
            int iM13297 = C7893.m13297(j);
            if (iM13299 > iM13297) {
                iM13299 = iM13297;
            }
        } else {
            iM13299 = C7893.m13299(j);
        }
        return AbstractC7892.m13284(C7893.m13300(j), C7893.m13296(j), iM13299, C7893.m13297(j));
    }
}
