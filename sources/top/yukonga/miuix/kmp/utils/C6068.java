package top.yukonga.miuix.kmp.utils;

import androidx.compose.ui.graphics.C1573;
import androidx.compose.ui.graphics.InterfaceC1580;
import kotlin.C5175;
import kotlinx.coroutines.AbstractC5398;
import p052.InterfaceC6550;
import p052.InterfaceC6554;

/* JADX INFO: renamed from: top.yukonga.miuix.kmp.utils.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6068 implements InterfaceC6554 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C6073 f16600;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f16601;

    public /* synthetic */ C6068(C6073 c6073, int i) {
        this.f16601 = i;
        this.f16600 = c6073;
    }

    @Override // p052.InterfaceC6554
    public final Object invoke(Object obj) {
        int i = this.f16601;
        C6073 c6073 = this.f16600;
        switch (i) {
            case 0:
                InterfaceC6550 interfaceC6550 = (InterfaceC6550) obj;
                interfaceC6550.getClass();
                return AbstractC5398.m10473(c6073.m3857(), null, null, interfaceC6550, 3);
            default:
                InterfaceC1580 interfaceC1580 = (InterfaceC1580) obj;
                interfaceC1580.getClass();
                C6069 c6069 = c6073.f16623;
                C1573 c1573 = (C1573) interfaceC1580;
                c1573.m2847(c6069.f16607);
                c1573.m2848(c6069.f16606);
                c1573.m2842(true);
                return C5175.f14739;
        }
    }
}
