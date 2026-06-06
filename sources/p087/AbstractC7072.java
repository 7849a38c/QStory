package p087;

import androidx.activity.AbstractC0053;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.jvm.internal.types.AbstractC4921;
import kotlin.text.AbstractC5138;
import p035.C6335;
import p091.C7194;
import p091.InterfaceC7187;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子世哲苏楪兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7072 implements InterfaceC7187 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC7187 f18987;

    public AbstractC7072(InterfaceC7187 interfaceC7187) {
        this.f18987 = interfaceC7187;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC7072)) {
            return false;
        }
        AbstractC7072 abstractC7072 = (AbstractC7072) obj;
        return AbstractC4394.m8917(this.f18987, abstractC7072.f18987) && AbstractC4394.m8917(mo12356(), abstractC7072.mo12356());
    }

    @Override // p091.InterfaceC7187
    public final AbstractC4921 getKind() {
        return C7194.f19211;
    }

    public final int hashCode() {
        return mo12356().hashCode() + (this.f18987.hashCode() * 31);
    }

    public final String toString() {
        return mo12356() + '(' + this.f18987 + ')';
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo12353(int i) {
        return String.valueOf(i);
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final int mo12354() {
        return 1;
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final int mo12355(String str) {
        str.getClass();
        Integer numM10136 = AbstractC5138.m10136(str);
        if (numM10136 != null) {
            return numM10136.intValue();
        }
        C5880.m11230(str.concat(" is not a valid list index"));
        return 0;
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲 */
    public final InterfaceC7187 mo12357(int i) {
        if (i >= 0) {
            return this.f18987;
        }
        C6335.m11894(AbstractC0053.m148(i, "Illegal index ", ", "), mo12356(), " expects only non-negative indices");
        return null;
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final List mo12358(int i) {
        if (i >= 0) {
            return EmptyList.INSTANCE;
        }
        C6335.m11894(AbstractC0053.m148(i, "Illegal index ", ", "), mo12356(), " expects only non-negative indices");
        return null;
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public final boolean mo12359(int i) {
        if (i >= 0) {
            return false;
        }
        C6335.m11894(AbstractC0053.m148(i, "Illegal index ", ", "), mo12356(), " expects only non-negative indices");
        return false;
    }
}
