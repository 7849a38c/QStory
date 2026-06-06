package androidx.compose.foundation;

import androidx.compose.runtime.AbstractC1347;
import androidx.compose.ui.layout.InterfaceC1695;
import kotlin.C5175;
import p052.InterfaceC6539;
import p112.C7325;

/* JADX INFO: renamed from: androidx.compose.foundation.飘花落叶言子苏世楪兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1078 implements InterfaceC6539 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C1076 f3205;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f3206;

    public /* synthetic */ C1078(C1076 c1076, int i) {
        this.f3206 = i;
        this.f3205 = c1076;
    }

    @Override // p052.InterfaceC6539
    public final Object invoke() {
        int i = this.f3206;
        C1076 c1076 = this.f3205;
        switch (i) {
            case 0:
                c1076.m1986();
                return C5175.f14739;
            case 1:
                return new C7325(c1076.f3193);
            default:
                InterfaceC1695 interfaceC1695 = (InterfaceC1695) ((AbstractC1347) c1076.f3198).getValue();
                return new C7325(interfaceC1695 != null ? interfaceC1695.mo3066(0L) : 9205357640488583168L);
        }
    }
}
