package p085;

import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.jvm.internal.AbstractC4395;
import p086.C7059;
import p086.InterfaceC7060;

/* JADX INFO: renamed from: 飘花落叶言世楪苏子兰哲.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7055 implements InterfaceC7060 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final C7059 f18961 = new C7059(AbstractC4395.f12971.mo8927(C7055.class));

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final ArrayList f18962 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public boolean f18963;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C7055.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        C7055 c7055 = (C7055) obj;
        return this.f18963 == c7055.f18963 && AbstractC4394.m8917(this.f18962, c7055.f18962);
    }

    @Override // p086.InterfaceC7060
    public final C7059 getType() {
        return f18961;
    }

    public final int hashCode() {
        return this.f18962.hashCode() + (Boolean.hashCode(this.f18963) * 31);
    }
}
