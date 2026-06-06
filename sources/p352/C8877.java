package p352;

import com.bumptech.glide.AbstractC3056;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import p257.C8204;
import p319.C8681;
import p319.C8697;
import p343.C8827;

/* JADX INFO: renamed from: 飘花落叶言苏哲楪世子兰.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8877 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C8204 f25027;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C8827 f25028;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC8876 f25029;

    public C8877(InterfaceC8876 interfaceC8876) {
        AbstractC3056.m6668(-3540769609737326259L);
        interfaceC8876.getClass();
        this.f25029 = interfaceC8876;
        this.f25028 = new C8827();
        C8204 c8204 = new C8204();
        AbstractC3056.m6668(-3540419183355645619L);
        this.f25027 = c8204;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m14518() {
        String strM6668 = AbstractC3056.m6668(-3540769489478241971L);
        C8204 c8204 = this.f25027;
        c8204.f22614 = strM6668;
        c8204.mo13703();
        c8204.f22616 = new C8681(this);
        c8204.mo13703();
        c8204.mo13701(AbstractC3056.m6668(-3540436238670778035L), new C8697(this, 3));
        c8204.m13713();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m14519(ArrayList arrayList) {
        AbstractC3056.m6668(-3540798665191083699L);
        C8827 c8827 = this.f25028;
        c8827.getClass();
        AbstractC3056.m6668(-3540798665191083699L);
        LinkedHashMap linkedHashMap = (LinkedHashMap) c8827.f24836;
        linkedHashMap.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            linkedHashMap.put((String) it.next(), Boolean.TRUE);
        }
        c8827.m4781();
    }
}
