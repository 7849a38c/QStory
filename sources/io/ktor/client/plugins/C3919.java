package io.ktor.client.plugins;

import io.ktor.http.content.AbstractC3995;
import p236.AbstractC8104;
import p236.C8120;

/* JADX INFO: renamed from: io.ktor.client.plugins.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C3919 extends AbstractC3995 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final /* synthetic */ Object f12127;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final long f12128;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C8120 f12129;

    public C3919(C8120 c8120, Object obj) {
        this.f12127 = obj;
        if (c8120 == null) {
            C8120 c81202 = AbstractC8104.f22399;
            c8120 = AbstractC8104.f22395;
        }
        this.f12129 = c8120;
        this.f12128 = ((byte[]) obj).length;
    }

    @Override // io.ktor.http.content.AbstractC3986
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final C8120 mo8293() {
        return this.f12129;
    }

    @Override // io.ktor.http.content.AbstractC3986
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final Long mo8294() {
        return Long.valueOf(this.f12128);
    }

    @Override // io.ktor.http.content.AbstractC3995
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final byte[] mo8297() {
        return (byte[]) this.f12127;
    }
}
