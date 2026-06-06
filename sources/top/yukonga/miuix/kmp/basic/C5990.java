package top.yukonga.miuix.kmp.basic;

import androidx.compose.foundation.layout.InterfaceC0608;
import androidx.compose.runtime.AbstractC1367;
import androidx.compose.runtime.C1324;
import androidx.compose.runtime.InterfaceC1373;
import androidx.compose.runtime.internal.C1242;
import kotlin.C5175;
import p052.InterfaceC6550;

/* JADX INFO: renamed from: top.yukonga.miuix.kmp.basic.飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5990 implements InterfaceC6550 {

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC0608 f16354;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ C1242 f16355;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC6550 f16356;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC6550 f16357;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public final /* synthetic */ int f16358;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC6550 f16359;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final /* synthetic */ int f16360;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC6550 f16361;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC6550 f16362;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC6550 f16363;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f16364 = 0;

    public /* synthetic */ C5990(InterfaceC6550 interfaceC6550, InterfaceC6550 interfaceC65502, InterfaceC6550 interfaceC65503, InterfaceC6550 interfaceC65504, int i, InterfaceC6550 interfaceC65505, int i2, InterfaceC6550 interfaceC65506, InterfaceC0608 interfaceC0608, C1242 c1242, int i3) {
        this.f16362 = interfaceC6550;
        this.f16363 = interfaceC65502;
        this.f16357 = interfaceC65503;
        this.f16356 = interfaceC65504;
        this.f16360 = i;
        this.f16361 = interfaceC65505;
        this.f16358 = i2;
        this.f16359 = interfaceC65506;
        this.f16354 = interfaceC0608;
        this.f16355 = c1242;
    }

    @Override // p052.InterfaceC6550
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f16364;
        C5175 c5175 = C5175.f14739;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                AbstractC6023.m11324(this.f16362, this.f16363, this.f16357, this.f16356, this.f16360, this.f16361, this.f16358, this.f16359, this.f16354, this.f16355, (InterfaceC1373) obj, AbstractC1367.m2460(1));
                break;
            default:
                C6016 c6016 = (C6016) this.f16354;
                InterfaceC1373 interfaceC1373 = (InterfaceC1373) obj;
                int iIntValue = ((Integer) obj2).intValue();
                C1324 c1324 = (C1324) interfaceC1373;
                if (!c1324.m2333(1 & iIntValue, (iIntValue & 3) != 2)) {
                    c1324.m2329();
                } else {
                    AbstractC6023.m11324(this.f16362, this.f16363, this.f16357, this.f16356, this.f16360, this.f16361, this.f16358, this.f16359, c6016, this.f16355, c1324, 0);
                }
                break;
        }
        return c5175;
    }

    public /* synthetic */ C5990(InterfaceC6550 interfaceC6550, InterfaceC6550 interfaceC65502, InterfaceC6550 interfaceC65503, InterfaceC6550 interfaceC65504, int i, InterfaceC6550 interfaceC65505, int i2, InterfaceC6550 interfaceC65506, C6016 c6016, C1242 c1242) {
        this.f16362 = interfaceC6550;
        this.f16363 = interfaceC65502;
        this.f16357 = interfaceC65503;
        this.f16356 = interfaceC65504;
        this.f16360 = i;
        this.f16361 = interfaceC65505;
        this.f16358 = i2;
        this.f16359 = interfaceC65506;
        this.f16354 = c6016;
        this.f16355 = c1242;
    }
}
