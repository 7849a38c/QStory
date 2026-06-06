package com.bumptech.glide;

import p222.AbstractC7984;
import p224.C7992;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: com.bumptech.glide.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C3059 implements Cloneable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public C7992 f9766;

    public final boolean equals(Object obj) {
        return (obj instanceof C3059) && m6725(obj);
    }

    public final int hashCode() {
        return m6724();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int m6724() {
        C7992 c7992 = this.f9766;
        if (c7992 != null) {
            return c7992.hashCode();
        }
        return 0;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final boolean m6725(Object obj) {
        if (obj instanceof C3059) {
            return AbstractC7984.m13432(this.f9766, ((C3059) obj).f9766);
        }
        return false;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final C3059 clone() {
        try {
            return (C3059) super.clone();
        } catch (CloneNotSupportedException e) {
            C5880.m11235(e);
            return null;
        }
    }
}
