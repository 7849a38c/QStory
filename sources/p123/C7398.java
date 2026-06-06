package p123;

import androidx.collection.C0265;
import androidx.compose.ui.graphics.vector.C1541;
import bsh.C2632;
import p054.InterfaceC6560;

/* JADX INFO: renamed from: 飘花落叶言子世苏兰楪哲.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7398 extends C0265 implements InterfaceC6560 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public Object f20075;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final C1541 f20076;

    public C7398(C1541 c1541, Object obj, Object obj2) {
        super(obj, 1, obj2);
        this.f20076 = c1541;
        this.f20075 = obj2;
    }

    @Override // androidx.collection.C0265, java.util.Map.Entry
    public final Object getValue() {
        return this.f20075;
    }

    @Override // androidx.collection.C0265, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.f20075;
        this.f20075 = obj;
        C7394 c7394 = (C7394) this.f20076.f4479;
        C7395 c7395 = c7394.f20060;
        Object obj3 = this.f953;
        if (!c7395.containsKey(obj3)) {
            return obj2;
        }
        boolean z = c7394.f20070;
        if (!z) {
            c7395.put(obj3, obj);
        } else {
            if (!z) {
                C2632.m5291();
                return null;
            }
            AbstractC7404 abstractC7404 = c7394.f20071[c7394.f20069];
            Object obj4 = abstractC7404.f20087[abstractC7404.f20086];
            c7395.put(obj3, obj);
            c7394.m12542(obj4 != null ? obj4.hashCode() : 0, c7395.f20067, obj4, 0);
        }
        c7394.f20062 = c7395.f20063;
        return obj2;
    }
}
