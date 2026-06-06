package io.ktor.http.content;

import p243.AbstractC8145;
import p243.C8142;

/* JADX INFO: renamed from: io.ktor.http.content.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C3977 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C8142 f12222;

    public C3977(C8142 c8142) {
        this.f12222 = c8142;
        AbstractC8145.m13560(c8142.f22472, c8142.f22470, c8142.f22471, c8142.f22464, c8142.f22469, c8142.f22466);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3977) && this.f12222.equals(((C3977) obj).f12222);
    }

    public final int hashCode() {
        return this.f12222.hashCode();
    }

    public final String toString() {
        return "LastModifiedVersion(lastModified=" + this.f12222 + ')';
    }
}
