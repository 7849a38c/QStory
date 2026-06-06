package kotlin.reflect.jvm.internal.impl.km;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.AbstractC4344;
import kotlin.jvm.internal.AbstractC4394;
import p000.AbstractC6084;
import p085.C7050;
import p085.C7055;
import p086.C7057;
import p086.InterfaceC7056;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.km.飘花落叶言子世苏兰哲楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4533 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public C4538 f13199;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public C4533 f13200;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public C4533 f13201;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final ArrayList f13202 = new ArrayList(0);

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public AbstractC6084 f13203;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public int f13204;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final ArrayList f13205;

    public C4533(int i) {
        this.f13204 = i;
        InterfaceC7056.f18964.getClass();
        List listM12352 = C7057.m12352();
        ArrayList arrayList = new ArrayList(AbstractC4344.m8832(listM12352, 10));
        Iterator it = listM12352.iterator();
        while (it.hasNext()) {
            ((C7050) ((InterfaceC7056) it.next())).getClass();
            arrayList.add(new C7055());
        }
        this.f13205 = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C4533.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        C4533 c4533 = (C4533) obj;
        return this.f13204 == c4533.f13204 && m9141().equals(c4533.m9141()) && AbstractC4394.m8917(this.f13202, c4533.f13202) && AbstractC4394.m8917(this.f13200, c4533.f13200) && AbstractC4394.m8917(this.f13201, c4533.f13201) && AbstractC4394.m8917(this.f13199, c4533.f13199) && AbstractC4394.m8917(this.f13205, c4533.f13205);
    }

    public final int hashCode() {
        return this.f13202.hashCode() + ((m9141().hashCode() + (this.f13204 * 31)) * 31);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final AbstractC6084 m9141() {
        AbstractC6084 abstractC6084 = this.f13203;
        if (abstractC6084 != null) {
            return abstractC6084;
        }
        AbstractC4394.m8918("classifier");
        throw null;
    }
}
