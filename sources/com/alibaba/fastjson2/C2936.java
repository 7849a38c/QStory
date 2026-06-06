package com.alibaba.fastjson2;

import androidx.collection.C0276;
import java.util.List;
import java.util.Random;

/* JADX INFO: renamed from: com.alibaba.fastjson2.飘花落叶言子苏世哲兰楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C2936 extends AbstractC2951 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C2936 f9309 = new C2936();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public Random f9310;

    @Override // com.alibaba.fastjson2.AbstractC2951
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final void mo5908(C2925 c2925) {
        C2925 c29252 = c2925.f9271;
        Object obj = c29252 == null ? c2925.f9268 : c29252.f9267;
        if (obj instanceof List) {
            List list = (List) obj;
            if (list.isEmpty()) {
                return;
            }
            if (this.f9310 == null) {
                this.f9310 = new Random();
            }
            c2925.f9267 = list.get(Math.abs(this.f9310.nextInt()) % list.size());
            c2925.f9273 = true;
            return;
        }
        if (!(obj instanceof Object[])) {
            C0276.m849("TODO");
            return;
        }
        Object[] objArr = (Object[]) obj;
        if (objArr.length == 0) {
            return;
        }
        if (this.f9310 == null) {
            this.f9310 = new Random();
        }
        c2925.f9267 = objArr[this.f9310.nextInt() % objArr.length];
        c2925.f9273 = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00c7, code lost:
    
        if (r5.f9310 != null) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00c9, code lost:
    
        r5.f9310 = new java.util.Random();
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00d0, code lost:
    
        r7.f9267 = r0.get(java.lang.Math.abs(r5.f9310.nextInt()) % r0.size());
        r7.f9273 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e7, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a7  */
    @Override // com.alibaba.fastjson2.AbstractC2951
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo5909(com.alibaba.fastjson2.AbstractC2898 r6, com.alibaba.fastjson2.C2925 r7) {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.C2936.mo5909(com.alibaba.fastjson2.飘花落叶言子哲楪世兰苏, com.alibaba.fastjson2.飘花落叶言子楪哲兰苏世):void");
    }
}
