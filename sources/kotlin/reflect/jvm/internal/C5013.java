package kotlin.reflect.jvm.internal;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.reflect.InterfaceC5092;
import p052.InterfaceC6554;
import p053.AbstractC6557;
import p087.C7119;
import p087.InterfaceC7132;
import p089.InterfaceC7180;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5013 implements InterfaceC7132 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final ConcurrentHashMap f14442;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final InterfaceC6554 f14443;

    public C5013(InterfaceC6554 interfaceC6554, int i) {
        switch (i) {
            case 1:
                this.f14443 = interfaceC6554;
                this.f14442 = new ConcurrentHashMap();
                break;
            default:
                this.f14443 = interfaceC6554;
                this.f14442 = new ConcurrentHashMap();
                break;
        }
    }

    @Override // p087.InterfaceC7132
    /* JADX INFO: renamed from: 飘花落叶言子哲世楪苏兰 */
    public InterfaceC7180 mo9755(InterfaceC5092 interfaceC5092) {
        Object objPutIfAbsent;
        Class clsM12030 = AbstractC6557.m12030(interfaceC5092);
        ConcurrentHashMap concurrentHashMap = this.f14442;
        Object c7119 = concurrentHashMap.get(clsM12030);
        if (c7119 == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(clsM12030, (c7119 = new C7119((InterfaceC7180) this.f14443.invoke(interfaceC5092))))) != null) {
            c7119 = objPutIfAbsent;
        }
        return ((C7119) c7119).f19064;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public Object m9991(Class cls) {
        cls.getClass();
        ConcurrentHashMap concurrentHashMap = this.f14442;
        Object obj = concurrentHashMap.get(cls);
        if (obj != null) {
            return obj;
        }
        Object objInvoke = this.f14443.invoke(cls);
        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(cls, objInvoke);
        return objPutIfAbsent == null ? objInvoke : objPutIfAbsent;
    }
}
