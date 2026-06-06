package kotlin.collections;

import androidx.core.view.C2268;
import java.util.Iterator;
import kotlin.sequences.InterfaceC5126;
import p052.InterfaceC6539;
import p054.InterfaceC6563;
import p087.C7104;
import p091.InterfaceC7187;

/* JADX INFO: renamed from: kotlin.collections.飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4341 implements Iterable, InterfaceC6563 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final Object f12921;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f12922;

    public /* synthetic */ C4341(Object obj, int i) {
        this.f12922 = i;
        this.f12921 = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int i = this.f12922;
        Object obj = this.f12921;
        switch (i) {
            case 0:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                return new C2268(objArr);
            case 1:
                return new C4337((Iterator) ((InterfaceC6539) obj).invoke());
            case 2:
                return ((InterfaceC5126) obj).iterator();
            case 3:
                return new C2268((InterfaceC7187) obj);
            default:
                return new C2268((C7104) obj);
        }
    }
}
