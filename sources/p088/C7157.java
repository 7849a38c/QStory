package p088;

import kotlin.jvm.internal.AbstractC4394;
import kotlinx.serialization.json.internal.AbstractC5484;
import p091.InterfaceC7187;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲楪子.飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7157 extends AbstractC7144 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final InterfaceC7187 f19133;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final String f19134;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final boolean f19135;

    public C7157(Object obj, boolean z, InterfaceC7187 interfaceC7187) {
        obj.getClass();
        this.f19135 = z;
        this.f19133 = interfaceC7187;
        this.f19134 = obj.toString();
        if (interfaceC7187 == null || interfaceC7187.isInline()) {
            return;
        }
        C5880.m11230("Failed requirement.");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7157.class != obj.getClass()) {
            return false;
        }
        C7157 c7157 = (C7157) obj;
        return this.f19135 == c7157.f19135 && AbstractC4394.m8917(this.f19134, c7157.f19134);
    }

    public final int hashCode() {
        return this.f19134.hashCode() + (Boolean.hashCode(this.f19135) * 31);
    }

    @Override // p088.AbstractC7144
    public final String toString() {
        boolean z = this.f19135;
        String str = this.f19134;
        if (!z) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        AbstractC5484.m10638(sb, str);
        return sb.toString();
    }

    @Override // p088.AbstractC7144
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final boolean mo12396() {
        return this.f19135;
    }

    @Override // p088.AbstractC7144
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final String mo12397() {
        return this.f19134;
    }
}
