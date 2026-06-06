package p046;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.name.C4686;
import kotlin.reflect.jvm.internal.impl.types.C4898;

/* JADX INFO: renamed from: 飘花落叶言世子兰哲苏楪.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6480 implements InterfaceC6477 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final C4898 f17773;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final InterfaceC6477 f17774;

    public C6480(InterfaceC6477 interfaceC6477, C4898 c4898) {
        this.f17774 = interfaceC6477;
        this.f17773 = c4898;
    }

    @Override // p046.InterfaceC6477
    public final boolean isEmpty() {
        InterfaceC6477 interfaceC6477 = this.f17774;
        if ((interfaceC6477 instanceof Collection) && ((Collection) interfaceC6477).isEmpty()) {
            return false;
        }
        Iterator it = interfaceC6477.iterator();
        while (it.hasNext()) {
            C4686 c4686Mo9188 = ((InterfaceC6474) it.next()).mo9188();
            if (c4686Mo9188 != null && ((Boolean) this.f17773.invoke(c4686Mo9188)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.f17774) {
            C4686 c4686Mo9188 = ((InterfaceC6474) obj).mo9188();
            if (c4686Mo9188 != null && ((Boolean) this.f17773.invoke(c4686Mo9188)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList.iterator();
    }

    @Override // p046.InterfaceC6477
    /* JADX INFO: renamed from: 飘花落叶言子世哲苏兰楪 */
    public final InterfaceC6474 mo9527(C4686 c4686) {
        c4686.getClass();
        if (((Boolean) this.f17773.invoke(c4686)).booleanValue()) {
            return this.f17774.mo9527(c4686);
        }
        return null;
    }

    @Override // p046.InterfaceC6477
    /* JADX INFO: renamed from: 飘花落叶言子世苏兰楪哲 */
    public final boolean mo9528(C4686 c4686) {
        c4686.getClass();
        if (((Boolean) this.f17773.invoke(c4686)).booleanValue()) {
            return this.f17774.mo9528(c4686);
        }
        return false;
    }
}
