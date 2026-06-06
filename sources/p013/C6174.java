package p013;

import androidx.compose.animation.core.C0325;
import androidx.compose.foundation.lazy.layout.C0734;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.collections.AbstractC4343;
import kotlin.jvm.internal.AbstractC4394;
import p012.C6162;
import p015.C6195;
import p015.C6197;
import p015.C6201;
import p015.InterfaceC6206;
import p016.C6228;
import p017.AbstractC6230;
import p017.AbstractC6235;
import p019.AbstractC6238;
import p021.C6253;
import p021.C6255;
import p021.C6256;
import p021.InterfaceC6250;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世兰楪哲苏子.飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6174 implements Cloneable {

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
    public boolean f16864;

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
    public boolean f16865;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public boolean f16866;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public boolean f16867;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public boolean f16868;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public C0734 f16869;

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲楪兰, reason: contains not printable characters */
    public final CopyOnWriteArrayList f16870;

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲, reason: contains not printable characters */
    public volatile C0734 f16871;

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
    public volatile boolean f16872;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final AtomicBoolean f16873;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final C6175 f16874;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public C6178 f16875;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public boolean f16876;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public Object f16877;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public InterfaceC6181 f16878;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final C6195 f16879;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final C6179 f16880;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C6197 f16881;

    public C6174(C6197 c6197, C6195 c6195) {
        c6197.getClass();
        this.f16881 = c6197;
        this.f16879 = c6195;
        this.f16880 = (C6179) c6197.f16957.f16007;
        c6197.f16965.getClass();
        C6175 c6175 = new C6175(this);
        c6175.mo11462(c6197.f16974);
        this.f16874 = c6175;
        this.f16873 = new AtomicBoolean();
        this.f16864 = true;
        this.f16870 = new CopyOnWriteArrayList();
        new AtomicReference(c6195.f16950);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final String m11613(C6174 c6174) {
        StringBuilder sb = new StringBuilder();
        sb.append(c6174.f16872 ? "canceled " : "");
        sb.append("call");
        sb.append(" to ");
        sb.append(c6174.f16879.f16954.m11675());
        return sb.toString();
    }

    public final void cancel() {
        if (this.f16872) {
            return;
        }
        this.f16872 = true;
        C0734 c0734 = this.f16871;
        if (c0734 != null) {
            ((InterfaceC6250) c0734.f2068).cancel();
        }
        Iterator it = this.f16870.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((InterfaceC6171) it.next()).cancel();
        }
    }

    public final Object clone() {
        return new C6174(this.f16881, this.f16879);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final void m11614(boolean z) {
        C0734 c0734;
        synchronized (this) {
            if (!this.f16864) {
                throw new IllegalStateException("released");
            }
        }
        if (z && (c0734 = this.f16871) != null) {
            ((InterfaceC6250) c0734.f2068).cancel();
            ((C6174) c0734.f2070).m11622(c0734, true, true, true, true, null);
        }
        this.f16869 = null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final C6201 m11615() {
        if (!this.f16873.compareAndSet(false, true)) {
            C5880.m11233("Already Executed");
            return null;
        }
        this.f16874.m11501();
        AbstractC6238 abstractC6238 = AbstractC6238.f17193;
        this.f16877 = AbstractC6238.f17193.mo11720();
        try {
            C0325 c0325 = this.f16881.f16968;
            synchronized (c0325) {
                ((ArrayDeque) c0325.f1093).add(this);
            }
            return m11620();
        } finally {
            C0325 c03252 = this.f16881.f16968;
            c03252.getClass();
            C0325.m955(c03252, null, this, null, 5);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void m11616(InterfaceC6206 interfaceC6206) {
        if (!this.f16873.compareAndSet(false, true)) {
            C5880.m11233("Already Executed");
            return;
        }
        AbstractC6238 abstractC6238 = AbstractC6238.f17193;
        this.f16877 = AbstractC6238.f17193.mo11720();
        C0325 c0325 = this.f16881.f16968;
        RunnableC6182 runnableC6182 = new RunnableC6182(this, interfaceC6206);
        c0325.getClass();
        C0325.m955(c0325, runnableC6182, null, null, 6);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final IOException m11617(IOException iOException) {
        IOException interruptedIOException;
        Socket socketM11619;
        TimeZone timeZone = AbstractC6235.f17189;
        C6178 c6178 = this.f16875;
        if (c6178 != null) {
            synchronized (c6178) {
                socketM11619 = m11619();
            }
            if (this.f16875 == null) {
                if (socketM11619 != null) {
                    AbstractC6235.m11704(socketM11619);
                }
            } else if (socketM11619 != null) {
                C5880.m11233("Check failed.");
                return null;
            }
        }
        if (!this.f16876 && this.f16874.m11502()) {
            interruptedIOException = new InterruptedIOException("timeout");
            if (iOException != null) {
                interruptedIOException.initCause(iOException);
            }
        } else {
            interruptedIOException = iOException;
        }
        if (iOException != null) {
            interruptedIOException.getClass();
        }
        return interruptedIOException;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m11618(C6178 c6178) {
        c6178.getClass();
        TimeZone timeZone = AbstractC6235.f17189;
        if (this.f16875 != null) {
            C5880.m11233("Check failed.");
        } else {
            this.f16875 = c6178;
            c6178.f16909.add(new C6183(this, this.f16877));
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public final Socket m11619() {
        C6178 c6178 = this.f16875;
        c6178.getClass();
        TimeZone timeZone = AbstractC6235.f17189;
        ArrayList arrayList = c6178.f16909;
        Iterator it = arrayList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (AbstractC4394.m8917(((Reference) it.next()).get(), this)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            C5880.m11233("Check failed.");
            return null;
        }
        arrayList.remove(i);
        this.f16875 = null;
        if (!arrayList.isEmpty()) {
            return null;
        }
        c6178.f16907 = System.nanoTime();
        C6179 c6179 = this.f16880;
        ConcurrentLinkedQueue concurrentLinkedQueue = c6179.f16916;
        TimeZone timeZone2 = AbstractC6235.f17189;
        if (!c6178.f16915) {
            c6179.f16918.m11593(c6179.f16917, 0L);
            return null;
        }
        c6178.f16915 = true;
        concurrentLinkedQueue.remove(c6178);
        if (concurrentLinkedQueue.isEmpty()) {
            C6162 c6162 = c6179.f16918;
            synchronized (c6162.f16808) {
                if (c6162.m11594()) {
                    c6162.f16808.m11588(c6162);
                }
            }
        }
        return c6178.f16901;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final C6201 m11620() {
        ArrayList arrayList = new ArrayList();
        AbstractC4343.m8794(this.f16881.f16967, arrayList);
        arrayList.add(new C6255(this.f16881));
        arrayList.add(new C6255(this.f16881.f16986));
        this.f16881.getClass();
        arrayList.add(new C6228(0));
        arrayList.add(C6170.f16853);
        AbstractC4343.m8794(this.f16881.f16966, arrayList);
        arrayList.add(C6253.f17225);
        C6195 c6195 = this.f16879;
        C6197 c6197 = this.f16881;
        try {
            try {
                C6201 c6201M11743 = new C6256(this, arrayList, 0, null, c6195, c6197.f16971, c6197.f16972, c6197.f16962).m11743(c6195);
                if (this.f16872) {
                    AbstractC6230.m11690(c6201M11743);
                    throw new IOException("Canceled");
                }
                m11621(null);
                return c6201M11743;
            } catch (IOException e) {
                IOException iOExceptionM11621 = m11621(e);
                iOExceptionM11621.getClass();
                throw iOExceptionM11621;
            }
        } catch (Throwable th) {
            if (0 == 0) {
                m11621(null);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final IOException m11621(IOException iOException) {
        boolean z;
        synchronized (this) {
            z = false;
            if (this.f16864) {
                this.f16864 = false;
                if (!this.f16868 && !this.f16867 && !this.f16866) {
                    if (!this.f16865) {
                        z = true;
                    }
                }
            }
        }
        return z ? m11617(iOException) : iOException;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final IOException m11622(C0734 c0734, boolean z, boolean z2, boolean z3, boolean z4, IOException iOException) {
        boolean z5;
        boolean z6;
        c0734.getClass();
        if (c0734.equals(this.f16871)) {
            synchronized (this) {
                z5 = false;
                if (z) {
                    try {
                        if (!this.f16868) {
                            if ((z2 || !this.f16867) && ((!z4 || !this.f16866) && (!z3 || !this.f16865))) {
                            }
                        }
                        if (z) {
                            this.f16868 = false;
                        }
                        if (z2) {
                            this.f16867 = false;
                        }
                        if (z4) {
                            this.f16866 = false;
                        }
                        if (z3) {
                            this.f16865 = false;
                        }
                        boolean z7 = (this.f16868 || this.f16867 || this.f16866 || this.f16865) ? false : true;
                        if (z7) {
                            if (!this.f16864) {
                                z5 = true;
                            }
                        }
                        boolean z8 = z5;
                        z5 = z7;
                        z6 = z8;
                    } catch (Throwable th) {
                        throw th;
                    }
                } else {
                    z6 = z2 ? false : false;
                }
            }
            if (z5) {
                this.f16871 = null;
                C6178 c6178 = this.f16875;
                if (c6178 != null) {
                    synchronized (c6178) {
                        c6178.f16906++;
                    }
                }
            }
            if (z6) {
                return m11617(iOException);
            }
        }
        return iOException;
    }
}
