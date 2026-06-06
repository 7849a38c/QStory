package top.suzhelan.qstory.hook.item.mcp.config;

import androidx.profileinstaller.AbstractC2442;
import com.bumptech.glide.AbstractC3056;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.C5175;
import p052.InterfaceC6554;
import p325.AbstractC8754;
import p325.C8755;
import p325.C8763;
import p325.InterfaceC8758;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.mcp.config.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5869 implements InterfaceC6554 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f16039;

    public /* synthetic */ C5869(int i) {
        this.f16039 = i;
    }

    @Override // p052.InterfaceC6554
    public final Object invoke(Object obj) {
        int i = this.f16039;
        C5175 c5175 = C5175.f14739;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                C8763 c8763 = (C8763) obj;
                AbstractC3056.m6668(-3540533734428397235L);
                c8763.getClass();
                C5866.f16023.getClass();
                ArrayList arrayListM11213 = C5868.m11213();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : arrayListM11213) {
                    if (C5868.m11212(((InterfaceC8758) obj2).getId())) {
                        arrayList.add(obj2);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    c8763.m14434(AbstractC8754.m14431(new C5870((InterfaceC8758) it.next(), 3)));
                }
                break;
            default:
                C8755 c8755 = (C8755) obj;
                c8755.m14432(Boolean.TRUE, AbstractC2442.m4573(-3540602977891143347L, c8755, -3540533025758793395L));
                break;
        }
        return c5175;
    }
}
