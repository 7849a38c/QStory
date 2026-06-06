package com.alibaba.fastjson2;

import androidx.compose.ui.graphics.vector.C1562;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p222.C7985;

/* JADX INFO: renamed from: com.alibaba.fastjson2.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class C2928 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final Object f9274;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public long f9275;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final long f9276;

    public C2928() {
        this.f9274 = new C1562(3, false);
        this.f9276 = 15000L;
        this.f9275 = Long.MAX_VALUE;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public synchronized void m6322(long j) {
        while (this.f9275 > j) {
            Iterator it = ((LinkedHashMap) this.f9274).entrySet().iterator();
            Map.Entry entry = (Map.Entry) it.next();
            C7985 c7985 = (C7985) entry.getValue();
            this.f9275 -= (long) c7985.f22073;
            Object key = entry.getKey();
            it.remove();
            mo6324(key, c7985.f22074);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public synchronized Object m6323(Object obj, Object obj2) {
        int iMo6325 = mo6325(obj2);
        long j = iMo6325;
        if (j >= this.f9276) {
            mo6324(obj, obj2);
            return null;
        }
        if (obj2 != null) {
            this.f9275 += j;
        }
        C7985 c7985 = (C7985) ((LinkedHashMap) this.f9274).put(obj, obj2 == null ? null : new C7985(obj2, iMo6325));
        if (c7985 != null) {
            this.f9275 -= (long) c7985.f22073;
            if (!c7985.f22074.equals(obj2)) {
                mo6324(obj, c7985.f22074);
            }
        }
        m6322(this.f9276);
        return c7985 != null ? c7985.f22074 : null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public int mo6325(Object obj) {
        return 1;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public synchronized Object m6326(Object obj) {
        C7985 c7985;
        c7985 = (C7985) ((LinkedHashMap) this.f9274).get(obj);
        return c7985 != null ? c7985.f22074 : null;
    }

    public C2928(long j) {
        this.f9274 = new LinkedHashMap(100, 0.75f, true);
        this.f9276 = j;
    }

    public C2928(long j, long j2, String str) {
        this.f9274 = str;
        this.f9276 = j;
        this.f9275 = j2;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public void mo6324(Object obj, Object obj2) {
    }
}
