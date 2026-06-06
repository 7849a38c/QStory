package com.google.gson;

import com.google.gson.stream.JsonToken;
import p259.C8240;
import p259.C8241;

/* JADX INFO: renamed from: com.google.gson.飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C3249 extends AbstractC3250 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ AbstractC3250 f10915;

    public C3249(AbstractC3250 abstractC3250) {
        this.f10915 = abstractC3250;
    }

    public final String toString() {
        return "NullSafeTypeAdapter[" + this.f10915 + "]";
    }

    @Override // com.google.gson.AbstractC3250
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final void mo7335(C8240 c8240, Object obj) {
        if (obj == null) {
            c8240.m13760();
        } else {
            this.f10915.mo7335(c8240, obj);
        }
    }

    @Override // com.google.gson.AbstractC3250
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final Object mo7336(C8241 c8241) {
        if (c8241.m13768() != JsonToken.NULL) {
            return this.f10915.mo7336(c8241);
        }
        c8241.m13773();
        return null;
    }
}
