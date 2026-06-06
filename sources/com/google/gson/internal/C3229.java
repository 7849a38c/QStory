package com.google.gson.internal;

import androidx.collection.C0276;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.google.gson.internal.飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C3229 extends AbstractC3232 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ Method f10882;

    public C3229(Method method) {
        this.f10882 = method;
    }

    @Override // com.google.gson.internal.AbstractC3232
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final boolean mo7338(Object obj, AccessibleObject accessibleObject) {
        try {
            return ((Boolean) this.f10882.invoke(accessibleObject, obj)).booleanValue();
        } catch (Exception e) {
            C0276.m847("Failed invoking canAccess", e);
            return false;
        }
    }
}
