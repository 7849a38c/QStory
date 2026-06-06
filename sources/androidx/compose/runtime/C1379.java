package androidx.compose.runtime;

import androidx.activity.AbstractC0053;

/* JADX INFO: renamed from: androidx.compose.runtime.飘花落叶言子苏世楪兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C1379 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f3983;

    public C1379(String str) {
        this.f3983 = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1379) && this.f3983.equals(((C1379) obj).f3983);
    }

    public final int hashCode() {
        return this.f3983.hashCode();
    }

    public final String toString() {
        return AbstractC0053.m155(new StringBuilder("OpaqueKey(key="), this.f3983, ')');
    }
}
