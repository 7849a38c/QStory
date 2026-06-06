package com.google.gson.internal;

import java.lang.reflect.Method;
import p232.C8060;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: com.google.gson.internal.飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C3233 extends AbstractC3226 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final /* synthetic */ Object f10887;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ Method f10888;

    public C3233(Method method, Object obj) {
        this.f10888 = method;
        this.f10887 = obj;
    }

    @Override // com.google.gson.internal.AbstractC3226
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final Object mo7337(Class cls) {
        String strM13507 = C8060.m13507(cls);
        if (strM13507 == null) {
            return this.f10888.invoke(this.f10887, cls);
        }
        C5880.m11224("UnsafeAllocator is used for non-instantiable type: ".concat(strM13507));
        return null;
    }
}
