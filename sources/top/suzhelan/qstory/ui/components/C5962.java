package top.suzhelan.qstory.ui.components;

import androidx.compose.runtime.AbstractC1367;
import androidx.compose.runtime.InterfaceC1373;
import com.bumptech.glide.AbstractC3056;
import kotlin.C5175;
import p052.InterfaceC6539;
import p052.InterfaceC6550;
import p088.AbstractC7172;
import p088.C7148;

/* JADX INFO: renamed from: top.suzhelan.qstory.ui.components.飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5962 implements InterfaceC6550 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC6539 f16177;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f16178 = 1;

    public /* synthetic */ C5962(InterfaceC6539 interfaceC6539) {
        this.f16177 = interfaceC6539;
    }

    @Override // p052.InterfaceC6550
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f16178;
        InterfaceC6539 interfaceC6539 = this.f16177;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                AbstractC5960.m11293(interfaceC6539, (InterfaceC1373) obj, AbstractC1367.m2460(7));
                return C5175.f14739;
            default:
                AbstractC7172 abstractC7172 = (AbstractC7172) obj2;
                AbstractC3056.m6668(-3540420927112367795L);
                ((C7148) obj).getClass();
                String strM6668 = (String) interfaceC6539.invoke();
                if (strM6668 == null) {
                    strM6668 = AbstractC3056.m6668(-3540498958078201523L);
                }
                return AbstractC3056.m6699(strM6668, abstractC7172, false);
        }
    }

    public /* synthetic */ C5962(InterfaceC6539 interfaceC6539, int i) {
        this.f16177 = interfaceC6539;
    }
}
