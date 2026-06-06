package p015;

import androidx.compose.foundation.lazy.layout.C0734;
import java.io.Closeable;
import okhttp3.Protocol;
import p005.InterfaceC6106;

/* JADX INFO: renamed from: 飘花落叶言世兰楪子苏哲.飘花落叶言子世苏哲楪兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6201 implements Closeable {

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
    public final InterfaceC6191 f16996;

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
    public final C0734 f16997;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public final long f16998;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public final long f16999;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public final C6201 f17000;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public final C6201 f17001;

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
    public final boolean f17002;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final C6220 f17003;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final int f17004;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public final InterfaceC6106 f17005;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public final C6201 f17006;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final C6221 f17007;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final AbstractC6198 f17008;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final Protocol f17009;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final String f17010;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C6195 f17011;

    public C6201(C6195 c6195, Protocol protocol, String str, int i, C6220 c6220, C6221 c6221, AbstractC6198 abstractC6198, InterfaceC6106 interfaceC6106, C6201 c6201, C6201 c62012, C6201 c62013, long j, long j2, C0734 c0734, InterfaceC6191 interfaceC6191) {
        c6195.getClass();
        protocol.getClass();
        str.getClass();
        abstractC6198.getClass();
        interfaceC6191.getClass();
        this.f17011 = c6195;
        this.f17009 = protocol;
        this.f17010 = str;
        this.f17004 = i;
        this.f17003 = c6220;
        this.f17007 = c6221;
        this.f17008 = abstractC6198;
        this.f17005 = interfaceC6106;
        this.f17006 = c6201;
        this.f17001 = c62012;
        this.f17000 = c62013;
        this.f16999 = j;
        this.f16998 = j2;
        this.f16997 = c0734;
        this.f16996 = interfaceC6191;
        boolean z = false;
        if (200 <= i && i < 300) {
            z = true;
        }
        this.f17002 = z;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f17008.close();
    }

    public final String toString() {
        return "Response{protocol=" + this.f17009 + ", code=" + this.f17004 + ", message=" + this.f17010 + ", url=" + this.f17011.f16954 + '}';
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C6202 m11649() {
        C6202 c6202 = new C6202();
        c6202.f17015 = -1;
        c6202.f17022 = AbstractC6198.f16987;
        c6202.f17020 = InterfaceC6191.f16941;
        c6202.f17017 = this.f17011;
        c6202.f17016 = this.f17009;
        c6202.f17015 = this.f17004;
        c6202.f17014 = this.f17010;
        c6202.f17013 = this.f17003;
        c6202.f17012 = this.f17007.m11678();
        c6202.f17022 = this.f17008;
        c6202.f17021 = this.f17005;
        c6202.f17025 = this.f17006;
        c6202.f17026 = this.f17001;
        c6202.f17023 = this.f17000;
        c6202.f17024 = this.f16999;
        c6202.f17019 = this.f16998;
        c6202.f17018 = this.f16997;
        c6202.f17020 = this.f16996;
        return c6202;
    }
}
