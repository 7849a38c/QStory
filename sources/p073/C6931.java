package p073;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.AbstractC4338;

/* JADX INFO: renamed from: 飘花落叶言世楪哲子苏兰.飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6931 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final LinkedHashMap f18506;

    public C6931(LinkedHashMap linkedHashMap) {
        this.f18506 = linkedHashMap;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C6931 m12204() {
        LinkedHashMap linkedHashMap = this.f18506;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(AbstractC4338.m8779(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            C6921 c6921 = (C6921) entry.getValue();
            linkedHashMap2.put(key, new C6921(c6921.f18484, c6921.f18483, c6921.f18482, true, true));
        }
        return new C6931(linkedHashMap2);
    }
}
