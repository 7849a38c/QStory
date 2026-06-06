package org.luckypray.dexkit.wrap;

import kotlin.jvm.internal.AbstractC4394;
import org.luckypray.dexkit.util.AbstractC5730;

/* JADX INFO: renamed from: org.luckypray.dexkit.wrap.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5735 implements InterfaceC5732 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f15727;

    public C5735(String str) {
        str.getClass();
        this.f15727 = AbstractC5730.m11073(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5735)) {
            return false;
        }
        return AbstractC4394.m8917(this.f15727, ((C5735) obj).f15727);
    }

    public final int hashCode() {
        return this.f15727.hashCode();
    }

    public final String toString() {
        return AbstractC5730.m11071(this.f15727);
    }
}
