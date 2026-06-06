package androidx.compose.foundation.lazy;

import p052.InterfaceC6539;

/* JADX INFO: renamed from: androidx.compose.foundation.lazy.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0744 implements InterfaceC6539 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C0741 f2130;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f2131;

    public /* synthetic */ C0744(C0741 c0741, int i) {
        this.f2131 = i;
        this.f2130 = c0741;
    }

    @Override // p052.InterfaceC6539
    public final Object invoke() {
        int iM1550;
        int i = this.f2131;
        C0741 c0741 = this.f2130;
        switch (i) {
            case 0:
                iM1550 = c0741.m1541().f2205;
                break;
            default:
                iM1550 = c0741.f2104.m1550();
                break;
        }
        return Integer.valueOf(iM1550);
    }
}
