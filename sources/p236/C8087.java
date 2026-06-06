package p236;

import io.ktor.util.AbstractC4212;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.AbstractC4344;
import p253.AbstractC8186;

/* JADX INFO: renamed from: 飘花落叶言楪兰世哲子苏.飘花落叶言子世哲苏兰楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8087 implements InterfaceC8089 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C8100 f22323;

    public C8087(C8100 c8100) {
        this.f22323 = c8100;
    }

    @Override // p236.InterfaceC8089
    public final InterfaceC8090 build() {
        return AbstractC8186.m13687(this.f22323);
    }

    @Override // io.ktor.util.InterfaceC4214
    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲 */
    public final void mo2399(String str, List list) {
        str.getClass();
        list.getClass();
        String strM13535 = AbstractC8106.m13535(str, false);
        ArrayList arrayList = new ArrayList(AbstractC4344.m8832(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            str2.getClass();
            arrayList.add(AbstractC8106.m13535(str2, true));
        }
        this.f22323.mo2399(strM13535, arrayList);
    }

    @Override // io.ktor.util.InterfaceC4214
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final Set mo2408() {
        return ((AbstractC4212) AbstractC8186.m13687(this.f22323)).mo8363();
    }

    @Override // io.ktor.util.InterfaceC4214
    /* JADX INFO: renamed from: 飘花落叶言子苏世兰哲楪 */
    public final void mo2413(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f22323.mo2413(AbstractC8106.m13535(str, false), AbstractC8106.m13535(str2, true));
    }
}
