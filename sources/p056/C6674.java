package p056;

import androidx.activity.AbstractC0053;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p087.AbstractC7140;
import p088.AbstractC7172;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子哲苏世楪兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6674 implements InterfaceC6657 {
    public static final C6678 Companion = new C6678();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final InterfaceC5183[] f18084 = {AbstractC5186.m10211(LazyThreadSafetyMode.PUBLICATION, new C6627(7)), null, null, null};

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final String f18085;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final AbstractC7172 f18086;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f18087;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC6832 f18088;

    public C6674(int i, InterfaceC6832 interfaceC6832, String str, AbstractC7172 abstractC7172, String str2) {
        if (2 != (i & 2)) {
            AbstractC7140.m12394(i, 2, C6677.f18094.getDescriptor());
            throw null;
        }
        if ((i & 1) == 0) {
            AtomicLong atomicLong = AbstractC6600.f17982;
            atomicLong.getClass();
            interfaceC6832 = new C6833(atomicLong.addAndGet(1L));
        }
        this.f18088 = interfaceC6832;
        this.f18087 = str;
        if ((i & 4) == 0) {
            this.f18086 = AbstractC6598.f17980;
        } else {
            this.f18086 = abstractC7172;
        }
        if ((i & 8) == 0) {
            this.f18085 = "2.0";
        } else {
            this.f18085 = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6674)) {
            return false;
        }
        C6674 c6674 = (C6674) obj;
        return AbstractC4394.m8917(this.f18088, c6674.f18088) && AbstractC4394.m8917(this.f18087, c6674.f18087) && AbstractC4394.m8917(this.f18086, c6674.f18086) && AbstractC4394.m8917(this.f18085, c6674.f18085);
    }

    public final int hashCode() {
        return this.f18085.hashCode() + ((this.f18086.hashCode() + AbstractC6133.m11539(this.f18088.hashCode() * 31, 31, this.f18087)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JSONRPCRequest(id=");
        sb.append(this.f18088);
        sb.append(", method=");
        sb.append(this.f18087);
        sb.append(", params=");
        sb.append(this.f18086);
        sb.append(", jsonrpc=");
        return AbstractC0053.m155(sb, this.f18085, ')');
    }

    public C6674(String str, AbstractC7172 abstractC7172) {
        AtomicLong atomicLong = AbstractC6600.f17982;
        atomicLong.getClass();
        C6833 c6833 = new C6833(atomicLong.addAndGet(1L));
        str.getClass();
        this.f18088 = c6833;
        this.f18087 = str;
        this.f18086 = abstractC7172;
        this.f18085 = "2.0";
    }
}
