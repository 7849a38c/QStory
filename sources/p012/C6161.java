package p012;

import androidx.activity.AbstractC0053;
import androidx.appcompat.app.RunnableC0062;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TimeZone;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Logger;
import p007.AbstractC6133;
import p017.AbstractC6230;
import p017.AbstractC6235;
import p017.ThreadFactoryC6229;
import top.suzhelan.qstory.hook.item.C5880;
import top.suzhelan.qstory.hook.item.chat.C5851;

/* JADX INFO: renamed from: 飘花落叶言世兰楪哲子苏.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6161 {

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static final Logger f16791;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public static final C6161 f16792;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public int f16793;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public long f16794;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public boolean f16795;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public int f16796;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Logger f16797;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C5851 f16798;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final ArrayList f16799;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public int f16800;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final ArrayList f16801;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final RunnableC0062 f16802;

    static {
        Logger logger = Logger.getLogger(C6161.class.getName());
        logger.getClass();
        f16791 = logger;
        f16792 = new C6161(new C5851(new ThreadFactoryC6229(AbstractC0053.m146(new StringBuilder(), AbstractC6235.f17188, " TaskRunner"), true)));
    }

    public C6161(C5851 c5851) {
        Logger logger = f16791;
        logger.getClass();
        this.f16798 = c5851;
        this.f16797 = logger;
        this.f16796 = 10000;
        this.f16799 = new ArrayList();
        this.f16801 = new ArrayList();
        this.f16802 = new RunnableC0062(this, 14);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final void m11585(C6161 c6161, AbstractC6164 abstractC6164, long j, boolean z) {
        TimeZone timeZone = AbstractC6235.f17189;
        C6162 c6162 = abstractC6164.f16812;
        c6162.getClass();
        if (c6162.f16805 != abstractC6164) {
            C5880.m11233("Check failed.");
            return;
        }
        boolean z2 = c6162.f16803;
        c6162.f16803 = false;
        c6162.f16805 = null;
        c6161.f16799.remove(c6162);
        if (j != -1 && !z2 && !c6162.f16806) {
            c6162.m11592(abstractC6164, j, true);
        }
        if (c6162.f16804.isEmpty()) {
            return;
        }
        c6161.f16801.add(c6162);
        if (z) {
            return;
        }
        c6161.m11586();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final void m11586() {
        TimeZone timeZone = AbstractC6235.f17189;
        int i = this.f16793;
        if (i > this.f16800) {
            return;
        }
        this.f16793 = i + 1;
        RunnableC0062 runnableC0062 = this.f16802;
        runnableC0062.getClass();
        ((ThreadPoolExecutor) this.f16798.f16007).execute(runnableC0062);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C6162 m11587() {
        int i;
        synchronized (this) {
            i = this.f16796;
            this.f16796 = i + 1;
        }
        return new C6162(this, AbstractC6133.m11556(i, "Q"));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m11588(C6162 c6162) {
        c6162.getClass();
        TimeZone timeZone = AbstractC6235.f17189;
        if (c6162.f16805 == null) {
            boolean zIsEmpty = c6162.f16804.isEmpty();
            ArrayList arrayList = this.f16801;
            if (zIsEmpty) {
                arrayList.remove(c6162);
            } else {
                byte[] bArr = AbstractC6230.f17180;
                arrayList.getClass();
                if (!arrayList.contains(c6162)) {
                    arrayList.add(c6162);
                }
            }
        }
        if (this.f16795) {
            notify();
        } else {
            m11586();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final AbstractC6164 m11589() {
        boolean z;
        TimeZone timeZone = AbstractC6235.f17189;
        while (true) {
            ArrayList arrayList = this.f16801;
            if (arrayList.isEmpty()) {
                break;
            }
            long jNanoTime = System.nanoTime();
            Iterator it = arrayList.iterator();
            long jMin = Long.MAX_VALUE;
            AbstractC6164 abstractC6164 = null;
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                AbstractC6164 abstractC61642 = (AbstractC6164) ((C6162) it.next()).f16804.get(0);
                long jMax = Math.max(0L, abstractC61642.f16811 - jNanoTime);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (abstractC6164 != null) {
                        z = true;
                        break;
                    }
                    abstractC6164 = abstractC61642;
                }
            }
            ArrayList arrayList2 = this.f16799;
            if (abstractC6164 != null) {
                TimeZone timeZone2 = AbstractC6235.f17189;
                abstractC6164.f16811 = -1L;
                C6162 c6162 = abstractC6164.f16812;
                c6162.getClass();
                c6162.f16804.remove(abstractC6164);
                arrayList.remove(c6162);
                c6162.f16805 = abstractC6164;
                arrayList2.add(c6162);
                if (z || (!this.f16795 && !arrayList.isEmpty())) {
                    m11586();
                }
                return abstractC6164;
            }
            if (!this.f16795) {
                this.f16795 = true;
                this.f16794 = jNanoTime + jMin;
                try {
                    try {
                        TimeZone timeZone3 = AbstractC6235.f17189;
                        if (jMin > 0) {
                            long j = jMin / 1000000;
                            long j2 = jMin - (1000000 * j);
                            if (j > 0 || jMin > 0) {
                                wait(j, (int) j2);
                            }
                        }
                    } catch (InterruptedException unused) {
                        TimeZone timeZone4 = AbstractC6235.f17189;
                        for (int size = arrayList2.size() - 1; -1 < size; size--) {
                            ((C6162) arrayList2.get(size)).m11594();
                        }
                        for (int size2 = arrayList.size() - 1; -1 < size2; size2--) {
                            C6162 c61622 = (C6162) arrayList.get(size2);
                            c61622.m11594();
                            if (c61622.f16804.isEmpty()) {
                                arrayList.remove(size2);
                            }
                        }
                    }
                } finally {
                    this.f16795 = false;
                }
            } else if (jMin < this.f16794 - jNanoTime) {
                notify();
            }
        }
        return null;
    }
}
