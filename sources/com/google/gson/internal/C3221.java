package com.google.gson.internal;

import androidx.profileinstaller.AbstractC2442;
import com.google.gson.AbstractC3250;
import com.google.gson.C3252;
import com.google.gson.InterfaceC3248;
import java.lang.reflect.Modifier;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p175.AbstractC7734;
import p260.C8242;
import p269.AbstractC8264;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: com.google.gson.internal.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C3221 implements InterfaceC3248, Cloneable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public static final C3221 f10867 = new C3221();

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final List f10868;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final List f10869;

    public C3221() {
        List list = Collections.EMPTY_LIST;
        this.f10869 = list;
        this.f10868 = list;
    }

    public final Object clone() {
        try {
            return (C3221) super.clone();
        } catch (CloneNotSupportedException e) {
            C5880.m11224(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final boolean m7333(Class cls, boolean z) {
        if (!z && !Enum.class.isAssignableFrom(cls)) {
            AbstractC7734 abstractC7734 = AbstractC8264.f22883;
            if (!Modifier.isStatic(cls.getModifiers()) && (cls.isAnonymousClass() || cls.isLocalClass())) {
                return true;
            }
        }
        Iterator it = (z ? this.f10869 : this.f10868).iterator();
        if (it.hasNext()) {
            throw AbstractC2442.m4568(it);
        }
        return false;
    }

    @Override // com.google.gson.InterfaceC3248
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final AbstractC3250 mo7334(C3252 c3252, C8242 c8242) {
        Class cls = c8242.f22814;
        boolean zM7333 = m7333(cls, true);
        boolean zM73332 = m7333(cls, false);
        if (zM7333 || zM73332) {
            return new C3222(this, zM73332, zM7333, c3252, c8242);
        }
        return null;
    }
}
