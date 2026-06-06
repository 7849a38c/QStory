package com.google.gson;

import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import p259.C8240;
import p259.C8241;

/* JADX INFO: renamed from: com.google.gson.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C3241 extends AbstractC3250 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ AbstractC3250 f10907;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f10908;

    public /* synthetic */ C3241(AbstractC3250 abstractC3250, int i) {
        this.f10908 = i;
        this.f10907 = abstractC3250;
    }

    @Override // com.google.gson.AbstractC3250
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final void mo7335(C8240 c8240, Object obj) throws IOException {
        int i = this.f10908;
        AbstractC3250 abstractC3250 = this.f10907;
        switch (i) {
            case 0:
                abstractC3250.mo7335(c8240, Long.valueOf(((AtomicLong) obj).get()));
                break;
            default:
                AtomicLongArray atomicLongArray = (AtomicLongArray) obj;
                c8240.m13754();
                int length = atomicLongArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    abstractC3250.mo7335(c8240, Long.valueOf(atomicLongArray.get(i2)));
                }
                c8240.m13762();
                break;
        }
    }

    @Override // com.google.gson.AbstractC3250
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final Object mo7336(C8241 c8241) throws IOException {
        int i = this.f10908;
        AbstractC3250 abstractC3250 = this.f10907;
        switch (i) {
            case 0:
                return new AtomicLong(((Number) abstractC3250.mo7336(c8241)).longValue());
            default:
                ArrayList arrayList = new ArrayList();
                c8241.m13777();
                while (c8241.m13782()) {
                    arrayList.add(Long.valueOf(((Number) abstractC3250.mo7336(c8241)).longValue()));
                }
                c8241.m13784();
                int size = arrayList.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i2 = 0; i2 < size; i2++) {
                    atomicLongArray.set(i2, ((Long) arrayList.get(i2)).longValue());
                }
                return atomicLongArray;
        }
    }
}
