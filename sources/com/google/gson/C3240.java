package com.google.gson;

import p259.C8240;
import p259.C8241;
import p271.AbstractC8290;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: com.google.gson.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class C3240 extends AbstractC8290 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public AbstractC3250 f10906 = null;

    @Override // p271.AbstractC8290
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final AbstractC3250 mo7341() {
        AbstractC3250 abstractC3250 = this.f10906;
        if (abstractC3250 != null) {
            return abstractC3250;
        }
        C5880.m11233("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        return null;
    }

    @Override // com.google.gson.AbstractC3250
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final void mo7335(C8240 c8240, Object obj) {
        AbstractC3250 abstractC3250 = this.f10906;
        if (abstractC3250 != null) {
            abstractC3250.mo7335(c8240, obj);
        } else {
            C5880.m11233("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }
    }

    @Override // com.google.gson.AbstractC3250
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final Object mo7336(C8241 c8241) {
        AbstractC3250 abstractC3250 = this.f10906;
        if (abstractC3250 != null) {
            return abstractC3250.mo7336(c8241);
        }
        C5880.m11233("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        return null;
    }
}
