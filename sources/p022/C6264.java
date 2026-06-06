package p022;

import kotlin.jvm.internal.AbstractC4394;
import okio.ByteString;
import p005.C6120;

/* JADX INFO: renamed from: 飘花落叶言世兰苏楪子哲.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6264 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static final ByteString f17260;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final ByteString f17261;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final ByteString f17262;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static final ByteString f17263;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static final ByteString f17264;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public static final ByteString f17265;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int f17266;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final ByteString f17267;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final ByteString f17268;

    static {
        ByteString.Companion.getClass();
        f17262 = C6120.m11517(":");
        f17261 = C6120.m11517(":status");
        f17260 = C6120.m11517(":method");
        f17264 = C6120.m11517(":path");
        f17263 = C6120.m11517(":scheme");
        f17265 = C6120.m11517(":authority");
    }

    public C6264(ByteString byteString, ByteString byteString2) {
        byteString.getClass();
        byteString2.getClass();
        this.f17268 = byteString;
        this.f17267 = byteString2;
        this.f17266 = byteString2.size() + byteString.size() + 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6264)) {
            return false;
        }
        C6264 c6264 = (C6264) obj;
        return AbstractC4394.m8917(this.f17268, c6264.f17268) && AbstractC4394.m8917(this.f17267, c6264.f17267);
    }

    public final int hashCode() {
        return this.f17267.hashCode() + (this.f17268.hashCode() * 31);
    }

    public final String toString() {
        return this.f17268.utf8() + ": " + this.f17267.utf8();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C6264(String str, String str2) {
        this(C6120.m11517(str), C6120.m11517(str2));
        ByteString.Companion.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C6264(String str, ByteString byteString) {
        this(byteString, C6120.m11517(str));
        byteString.getClass();
        str.getClass();
        ByteString.Companion.getClass();
    }
}
