package p242;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.collections.AbstractC4338;
import p089.C7176;
import p240.C8130;
import p291.AbstractC8498;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: 飘花落叶言楪兰哲世子苏.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8138 {
    private volatile /* synthetic */ Object current = AbstractC4338.m8781();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f22462 = AtomicReferenceFieldUpdater.newUpdater(C8138.class, Object.class, "current");

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final /* synthetic */ long f22461 = AbstractC8498.f23598.objectFieldOffset(C8138.class.getDeclaredField("current"));

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Object m13556(C8130 c8130) {
        return ((Map) this.current).get(c8130);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Object m13557(C8130 c8130, C7176 c7176) {
        C8138 c8138;
        while (true) {
            Map map = (Map) this.current;
            Object obj = map.get(c8130);
            if (obj != null) {
                return obj;
            }
            HashMap map2 = new HashMap(map);
            Object objInvoke = c7176.invoke(c8130);
            map2.put(c8130, objInvoke);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f22462;
            while (true) {
                atomicReferenceFieldUpdater.getClass();
                Unsafe unsafe = AbstractC8498.f23598;
                long j = f22461;
                c8138 = this;
                if (unsafe.compareAndSwapObject(c8138, j, map, map2)) {
                    return objInvoke;
                }
                if (unsafe.getObjectVolatile(c8138, j) != map) {
                    break;
                }
                this = c8138;
            }
            this = c8138;
        }
    }
}
