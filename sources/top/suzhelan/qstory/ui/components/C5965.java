package top.suzhelan.qstory.ui.components;

import androidx.compose.foundation.lazy.C0745;
import androidx.compose.runtime.C1324;
import androidx.compose.runtime.C1369;
import androidx.compose.runtime.InterfaceC1373;
import com.bumptech.glide.AbstractC3056;
import java.util.List;
import kotlin.C5175;
import kotlin.reflect.jvm.internal.C5027;
import p007.C6140;
import p052.InterfaceC6539;
import p052.InterfaceC6548;
import p052.InterfaceC6554;

/* JADX INFO: renamed from: top.suzhelan.qstory.ui.components.飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C5965 implements InterfaceC6548 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC6554 f16196;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ List f16197;

    public C5965(List list, InterfaceC6554 interfaceC6554) {
        this.f16197 = list;
        this.f16196 = interfaceC6554;
    }

    @Override // p052.InterfaceC6548
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        C0745 c0745 = (C0745) obj;
        int iIntValue = ((Number) obj2).intValue();
        InterfaceC1373 interfaceC1373 = (InterfaceC1373) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        AbstractC3056.m6668(-3540748787735875251L);
        if ((iIntValue2 & 6) == 0) {
            i = (((C1324) interfaceC1373).m2350(c0745) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= ((C1324) interfaceC1373).m2352(iIntValue) ? 32 : 16;
        }
        C1324 c1324 = (C1324) interfaceC1373;
        if (c1324.m2333(i & 1, (i & 147) != 146)) {
            C6140 c6140 = (C6140) this.f16197.get(iIntValue);
            c1324.m2382(1642834882);
            AbstractC3056.m6668(-3540749440570904243L);
            AbstractC3056.m6668(-3540751888702262963L);
            InterfaceC6554 interfaceC6554 = this.f16196;
            boolean zM2350 = c1324.m2350(interfaceC6554) | c1324.m2368(c6140);
            Object objM2335 = c1324.m2335();
            if (zM2350 || objM2335 == C1369.f3973) {
                objM2335 = new C5027(interfaceC6554, 15, c6140);
                c1324.m2376(objM2335);
            }
            AbstractC5960.m11287(c6140, (InterfaceC6539) objM2335, c1324, 0);
            c1324.m2367(false);
        } else {
            c1324.m2329();
        }
        return C5175.f14739;
    }
}
