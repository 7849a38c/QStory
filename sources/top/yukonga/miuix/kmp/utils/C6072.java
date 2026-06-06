package top.yukonga.miuix.kmp.utils;

import androidx.compose.ui.node.AbstractC1785;
import androidx.compose.ui.node.C1748;
import androidx.compose.ui.node.C1751;
import com.alibaba.fastjson2.C2941;
import kotlin.C5175;
import p052.InterfaceC6539;
import top.yukonga.miuix.kmp.basic.AbstractC6009;

/* JADX INFO: renamed from: top.yukonga.miuix.kmp.utils.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6072 implements InterfaceC6539 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C6073 f16621;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f16622;

    public /* synthetic */ C6072(C6073 c6073, int i) {
        this.f16622 = i;
        this.f16621 = c6073;
    }

    @Override // p052.InterfaceC6539
    public final Object invoke() {
        int i = this.f16622;
        C6073 c6073 = this.f16621;
        switch (i) {
            case 0:
                if (AbstractC1785.m3346(c6073, AbstractC6009.f16430) == null) {
                    return null;
                }
                C2941.m6336();
                return null;
            case 1:
                return (C6065) AbstractC1785.m3346(c6073, AbstractC6056.f16573);
            default:
                C1748 c1748M3336 = AbstractC1785.m3336(c6073);
                C1751 c1751 = C1748.f5088;
                c1748M3336.m3215(false);
                return C5175.f14739;
        }
    }
}
