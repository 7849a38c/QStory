package p013;

import android.util.Log;
import androidx.appcompat.app.C0108;
import androidx.compose.foundation.lazy.layout.C0734;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;
import kotlin.AbstractC5186;
import kotlin.reflect.jvm.internal.impl.types.C4870;
import p012.C6161;
import p017.AbstractC6235;
import p230.C8044;
import p230.C8045;
import p230.C8046;
import p230.C8048;
import p230.InterfaceC8047;
import p286.C8393;
import p286.InterfaceC8389;
import p286.InterfaceC8392;
import p288.C8415;
import top.suzhelan.qstory.hook.item.chat.C5851;

/* JADX INFO: renamed from: 飘花落叶言世兰楪哲苏子.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6185 implements InterfaceC6181, InterfaceC8047 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public Object f16927;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final Object f16928;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final Object f16929;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final Object f16930;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public long f16931;

    public C6185(C6176 c6176, C6161 c6161) {
        c6161.getClass();
        this.f16929 = c6176;
        this.f16930 = c6161;
        this.f16931 = Long.MIN_VALUE;
        this.f16928 = new CopyOnWriteArrayList();
        this.f16927 = new LinkedBlockingDeque();
    }

    @Override // p013.InterfaceC6181
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public C6176 mo11198() {
        return (C6176) this.f16929;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public C6172 m11634() {
        InterfaceC6171 c6180;
        C6176 c6176 = (C6176) this.f16929;
        if (c6176.m11626(null)) {
            try {
                c6180 = c6176.m11625();
            } catch (Throwable th) {
                c6180 = new C6180(th);
            }
            if (c6180.isReady()) {
                return new C6172(c6180, (Throwable) null, 6);
            }
            if (c6180 instanceof C6180) {
                return ((C6180) c6180).f16920;
            }
            ((CopyOnWriteArrayList) this.f16928).add(c6180);
            ((C6161) this.f16930).m11587().m11593(new C6184(AbstractC6235.f17188 + " connect " + c6176.f16897.f17053.m11675(), c6180, this), 0L);
        }
        return null;
    }

    @Override // p230.InterfaceC8047
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public void mo11635(InterfaceC8389 interfaceC8389, C0108 c0108) {
        C8046 c8046;
        boolean z;
        String strM13502 = ((C8048) this.f16929).m13502(interfaceC8389);
        C4870 c4870 = (C4870) this.f16928;
        synchronized (c4870) {
            c8046 = (C8046) ((HashMap) c4870.f14160).get(strM13502);
            if (c8046 == null) {
                C8045 c8045 = (C8045) c4870.f14161;
                synchronized (c8045.f22221) {
                    c8046 = (C8046) c8045.f22221.poll();
                }
                if (c8046 == null) {
                    c8046 = new C8046();
                }
                ((HashMap) c4870.f14160).put(strM13502, c8046);
            }
            c8046.f22222++;
        }
        c8046.f22223.lock();
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + strM13502 + " for for Key: " + interfaceC8389);
            }
            try {
                C8415 c8415M11636 = m11636();
                if (c8415M11636.m13969(strM13502) == null) {
                    C0734 c0734M13967 = c8415M11636.m13967(strM13502);
                    if (c0734M13967 == null) {
                        throw new IllegalStateException("Had two simultaneous puts for: ".concat(strM13502));
                    }
                    try {
                        if (((InterfaceC8392) c0108.f319).mo298(c0108.f320, c0734M13967.m1529(), (C8393) c0108.f318)) {
                            C8415.m13958((C8415) c0734M13967.f2068, c0734M13967, true);
                            c0734M13967.f2071 = true;
                        }
                        if (!z) {
                            try {
                                c0734M13967.m1531();
                            } catch (IOException unused) {
                            }
                        }
                    } finally {
                        if (!c0734M13967.f2071) {
                            try {
                                c0734M13967.m1531();
                            } catch (IOException unused2) {
                            }
                        }
                    }
                }
            } catch (IOException e) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e);
                }
            }
        } finally {
            ((C4870) this.f16928).m9761(strM13502);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public synchronized C8415 m11636() {
        try {
            if (((C8415) this.f16927) == null) {
                this.f16927 = C8415.m13961(this.f16931, (File) this.f16930);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (C8415) this.f16927;
    }

    @Override // p013.InterfaceC6181
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public C6178 mo11199() throws IOException {
        C6172 c6172M11634;
        long j;
        C6172 c6172;
        IOException iOException = null;
        while (true) {
            try {
                if (((CopyOnWriteArrayList) this.f16928).isEmpty() && !((C6176) this.f16929).m11626(null)) {
                    m11637();
                    iOException.getClass();
                    throw iOException;
                }
                if (((C6176) this.f16929).f16895.f16872) {
                    throw new IOException("Canceled");
                }
                C5851 c5851 = ((C6161) this.f16930).f16798;
                long jNanoTime = System.nanoTime();
                long j2 = this.f16931 - jNanoTime;
                if (((CopyOnWriteArrayList) this.f16928).isEmpty() || j2 <= 0) {
                    c6172M11634 = m11634();
                    j = 250000000;
                    this.f16931 = jNanoTime + 250000000;
                } else {
                    j = j2;
                    c6172M11634 = null;
                }
                if (c6172M11634 == null) {
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.f16928;
                    if (copyOnWriteArrayList.isEmpty() || (c6172 = (C6172) ((LinkedBlockingDeque) this.f16927).poll(j, timeUnit)) == null) {
                        c6172M11634 = null;
                    } else {
                        copyOnWriteArrayList.remove(c6172.f16856);
                        c6172M11634 = c6172;
                    }
                    if (c6172M11634 == null) {
                    }
                }
                boolean z = false;
                if (c6172M11634.f16855 == null && c6172M11634.f16854 == null) {
                    m11637();
                    if (!c6172M11634.f16856.isReady()) {
                        c6172M11634 = c6172M11634.f16856.mo11600();
                    }
                    if (c6172M11634.f16855 == null && c6172M11634.f16854 == null) {
                        z = true;
                    }
                    if (z) {
                        return c6172M11634.f16856.mo11604();
                    }
                }
                Throwable th = c6172M11634.f16854;
                if (th != null) {
                    if (!(th instanceof IOException)) {
                        throw th;
                    }
                    if (iOException == null) {
                        iOException = (IOException) th;
                    } else {
                        AbstractC5186.m10212(iOException, th);
                    }
                }
                InterfaceC6171 interfaceC6171 = c6172M11634.f16855;
                if (interfaceC6171 != null) {
                    ((C6176) this.f16929).f16892.addFirst(interfaceC6171);
                }
            } finally {
                m11637();
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public void m11637() {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.f16928;
        Iterator it = copyOnWriteArrayList.iterator();
        it.getClass();
        while (it.hasNext()) {
            InterfaceC6171 interfaceC6171 = (InterfaceC6171) it.next();
            interfaceC6171.cancel();
            InterfaceC6171 interfaceC6171Mo11605 = interfaceC6171.mo11605();
            if (interfaceC6171Mo11605 != null) {
                ((C6176) this.f16929).f16892.addLast(interfaceC6171Mo11605);
            }
        }
        copyOnWriteArrayList.clear();
    }

    @Override // p230.InterfaceC8047
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public File mo11638(InterfaceC8389 interfaceC8389) {
        String strM13502 = ((C8048) this.f16929).m13502(interfaceC8389);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + strM13502 + " for for Key: " + interfaceC8389);
        }
        try {
            C8044 c8044M13969 = m11636().m13969(strM13502);
            if (c8044M13969 != null) {
                return ((File[]) c8044M13969.f22219)[0];
            }
            return null;
        } catch (IOException e) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e);
            return null;
        }
    }

    public C6185(File file) {
        this.f16928 = new C4870(29);
        this.f16930 = file;
        this.f16931 = 262144000L;
        this.f16929 = new C8048(0);
    }
}
