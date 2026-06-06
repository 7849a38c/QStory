package p038;

import androidx.compose.runtime.internal.C1245;
import bsh.C2632;
import com.bumptech.glide.AbstractC3056;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;
import java.util.Timer;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p010.AbstractC6151;
import p032.AbstractC6313;
import p032.AbstractC6314;
import p032.C6312;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏子兰.飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC6396 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public static Field f17551;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public static final AtomicReference f17552 = new AtomicReference();

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public static Class f17553;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ C6400 f17554;

    public RunnableC6396(C6400 c6400) {
        this.f17554 = c6400;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static Method m11924(Object obj) {
        AtomicReference atomicReference = f17552;
        if (atomicReference.get() != null) {
            return (Method) atomicReference.get();
        }
        Class clsM11925 = m11925(obj);
        if (clsM11925 == null) {
            C2632.m5294(AbstractC3056.m6668(-3540510833662774963L));
            return null;
        }
        C6312 c6312M11821 = C6312.m11821(clsM11925);
        Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540508870862720691L));
        Class cls = Integer.TYPE;
        Class[] clsArr = {cls, Object.class, clsM11833, cls};
        C1245 c1245 = c6312M11821.f17407;
        c1245.f3618 = clsArr;
        c1245.f3616 = Void.TYPE;
        atomicReference.set(c6312M11821.m11822());
        return (Method) atomicReference.get();
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
    
        p038.RunnableC6396.f17553 = r3.getType();
     */
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Class m11925(java.lang.Object r7) {
        /*
            java.lang.Class r0 = p038.RunnableC6396.f17553
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.Class r0 = r7.getClass()
            java.lang.reflect.Field[] r0 = r0.getDeclaredFields()
            int r1 = r0.length
            r2 = 0
        Lf:
            if (r2 >= r1) goto L45
            r3 = r0[r2]
            r4 = 1
            r3.setAccessible(r4)     // Catch: java.lang.IllegalAccessException -> L3f
            java.lang.Object r4 = r3.get(r7)     // Catch: java.lang.IllegalAccessException -> L3f
            if (r4 != 0) goto L1e
            goto L3c
        L1e:
            java.lang.Class r4 = r4.getClass()     // Catch: java.lang.IllegalAccessException -> L3f
            java.lang.String r4 = r4.getName()     // Catch: java.lang.IllegalAccessException -> L3f
            r5 = -3540518809417043635(0xcedd8ce6bc1bb14d, double:-8.157973432025027E71)
            java.lang.String r5 = com.bumptech.glide.AbstractC3056.m6668(r5)     // Catch: java.lang.IllegalAccessException -> L3f
            boolean r4 = r4.startsWith(r5)     // Catch: java.lang.IllegalAccessException -> L3f
            if (r4 == 0) goto L3c
            java.lang.Class r7 = r3.getType()     // Catch: java.lang.IllegalAccessException -> L3f
            p038.RunnableC6396.f17553 = r7     // Catch: java.lang.IllegalAccessException -> L3f
            goto L45
        L3c:
            int r2 = r2 + 1
            goto Lf
        L3f:
            r7 = move-exception
            top.suzhelan.qstory.hook.item.C5880.m11235(r7)
            r7 = 0
            return r7
        L45:
            java.lang.Class r7 = p038.RunnableC6396.f17553
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p038.RunnableC6396.m11925(java.lang.Object):java.lang.Class");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
    
        r3.setAccessible(true);
        p038.RunnableC6396.f17551 = r3;
     */
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object m11926(java.lang.Object r8) {
        /*
            java.lang.reflect.Field r0 = p038.RunnableC6396.f17551
            if (r0 == 0) goto L9
            java.lang.Object r8 = r0.get(r8)
            return r8
        L9:
            java.lang.Class r0 = r8.getClass()
            java.lang.reflect.Field[] r0 = r0.getDeclaredFields()
            int r1 = r0.length
            r2 = 0
        L13:
            if (r2 >= r1) goto L44
            r3 = r0[r2]
            r4 = 1
            r3.setAccessible(r4)     // Catch: java.lang.IllegalAccessException -> L3e
            java.lang.Object r5 = r3.get(r8)     // Catch: java.lang.IllegalAccessException -> L3e
            if (r5 != 0) goto L22
            goto L3b
        L22:
            java.lang.String r5 = r5.toString()     // Catch: java.lang.IllegalAccessException -> L3e
            r6 = -3540509128560758451(0xcedd95b4bc1bb14d, double:-8.167468388241864E71)
            java.lang.String r6 = com.bumptech.glide.AbstractC3056.m6668(r6)     // Catch: java.lang.IllegalAccessException -> L3e
            boolean r5 = r5.contains(r6)     // Catch: java.lang.IllegalAccessException -> L3e
            if (r5 == 0) goto L3b
            r3.setAccessible(r4)     // Catch: java.lang.IllegalAccessException -> L3e
            p038.RunnableC6396.f17551 = r3     // Catch: java.lang.IllegalAccessException -> L3e
            goto L44
        L3b:
            int r2 = r2 + 1
            goto L13
        L3e:
            r8 = move-exception
            top.suzhelan.qstory.hook.item.C5880.m11235(r8)
            r8 = 0
            return r8
        L44:
            java.lang.reflect.Field r0 = p038.RunnableC6396.f17551
            java.lang.Object r8 = r0.get(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p038.RunnableC6396.m11926(java.lang.Object):java.lang.Object");
    }

    @Override // java.lang.Runnable
    public final void run() {
        C6400 c6400 = this.f17554;
        ConcurrentHashMap concurrentHashMap = c6400.f17561;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        new Timer().schedule(new C6397(atomicBoolean, 0), 1000L);
        AbstractC6151.m11561(AbstractC3056.m6668(-3540519170194296499L));
        while (!atomicBoolean.get()) {
            if (concurrentHashMap.size() == 0) {
                try {
                    TimeUnit.MILLISECONDS.sleep(50L);
                } catch (InterruptedException e) {
                    C5880.m11235(e);
                    return;
                }
            } else {
                Iterator it = concurrentHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    try {
                        Object key = entry.getKey();
                        Object objM11825 = AbstractC6313.m11825(m11925(key), key);
                        Integer num = (Integer) entry.getValue();
                        num.getClass();
                        m11924(key).invoke(objM11825, num, m11926(key), AbstractC6313.m11828(key.getClass(), AbstractC6314.m11833(AbstractC3056.m6668(-3540508870862720691L))).get(key), Integer.valueOf(c6400.f17562));
                    } catch (Exception unused) {
                    }
                    it.remove();
                }
            }
        }
        AbstractC6151.m11561(AbstractC3056.m6668(-3540519148719460019L));
    }
}
