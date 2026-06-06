package p059;

import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.InterfaceC5086;
import kotlin.reflect.InterfaceC5092;

/* JADX INFO: renamed from: 飘花落叶言世子楪苏哲兰.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6853 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC5086 f18301;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC5092 f18302;

    public C6853(InterfaceC5092 interfaceC5092, InterfaceC5086 interfaceC5086) {
        interfaceC5092.getClass();
        this.f18302 = interfaceC5092;
        this.f18301 = interfaceC5086;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6853)) {
            return false;
        }
        InterfaceC5086 interfaceC5086 = this.f18301;
        if (interfaceC5086 == null) {
            C6853 c6853 = (C6853) obj;
            if (c6853.f18301 == null) {
                return AbstractC4394.m8917(this.f18302, c6853.f18302);
            }
        }
        return AbstractC4394.m8917(interfaceC5086, ((C6853) obj).f18301);
    }

    public final int hashCode() {
        InterfaceC5086 interfaceC5086 = this.f18301;
        return interfaceC5086 != null ? interfaceC5086.hashCode() : this.f18302.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TypeInfo(");
        Object obj = this.f18301;
        if (obj == null) {
            obj = this.f18302;
        }
        sb.append(obj);
        sb.append(')');
        return sb.toString();
    }
}
