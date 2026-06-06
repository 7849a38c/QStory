package io.ktor.util;

import kotlin.text.AbstractC5143;
import p059.C6853;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: io.ktor.util.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4208 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C6853 f12694;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f12695;

    public C4208(String str, C6853 c6853) {
        this.f12695 = str;
        this.f12694 = c6853;
        if (AbstractC5143.m10164(str)) {
            C5880.m11230("Name can't be blank");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4208)) {
            return false;
        }
        C4208 c4208 = (C4208) obj;
        return this.f12695.equals(c4208.f12695) && this.f12694.equals(c4208.f12694);
    }

    public final int hashCode() {
        return this.f12694.hashCode() + (this.f12695.hashCode() * 31);
    }

    public final String toString() {
        return "AttributeKey: ".concat(this.f12695);
    }
}
