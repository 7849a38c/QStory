package androidx.activity.compose;

import androidx.compose.foundation.draganddrop.AbstractC0455;
import androidx.compose.foundation.text.AbstractC0983;
import androidx.compose.foundation.text.selection.C0882;
import androidx.compose.runtime.AbstractC1367;
import androidx.compose.runtime.InterfaceC1373;
import androidx.compose.runtime.internal.C1242;
import kotlin.C5175;
import kotlin.InterfaceC5167;
import p052.InterfaceC6539;
import p052.InterfaceC6550;
import p351.AbstractC8865;

/* JADX INFO: renamed from: androidx.activity.compose.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0001 implements InterfaceC6550 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ boolean f2;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ Object f3;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f4;

    public /* synthetic */ C0001(C0882 c0882, boolean z, int i) {
        this.f4 = 1;
        this.f3 = c0882;
        this.f2 = z;
    }

    @Override // p052.InterfaceC6550
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f4;
        C5175 c5175 = C5175.f14739;
        Object obj3 = this.f3;
        boolean z = this.f2;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                AbstractC0455.m1153(z, (InterfaceC6539) obj3, (InterfaceC1373) obj, AbstractC1367.m2460(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                AbstractC0983.m1879((C0882) obj3, z, (InterfaceC1373) obj, AbstractC1367.m2460(1));
                break;
            default:
                ((Integer) obj2).getClass();
                AbstractC8865.m14512(z, (C1242) obj3, (InterfaceC1373) obj, AbstractC1367.m2460(385));
                break;
        }
        return c5175;
    }

    public /* synthetic */ C0001(boolean z, InterfaceC5167 interfaceC5167, int i, int i2) {
        this.f4 = i2;
        this.f2 = z;
        this.f3 = interfaceC5167;
    }
}
