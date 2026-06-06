package p153;

import androidx.collection.C0283;
import androidx.core.util.InterfaceC2188;
import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.types.C4870;

/* JADX INFO: renamed from: 飘花落叶言子哲世楪苏兰.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7592 implements InterfaceC2188 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f20597;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f20598;

    public /* synthetic */ C7592(Object obj, int i) {
        this.f20598 = i;
        this.f20597 = obj;
    }

    @Override // androidx.core.util.InterfaceC2188
    public final void accept(Object obj) {
        switch (this.f20598) {
            case 0:
                C7591 c7591 = (C7591) obj;
                if (c7591 == null) {
                    c7591 = new C7591(-3);
                }
                ((C4870) this.f20597).m9759(c7591);
                return;
            default:
                C7591 c75912 = (C7591) obj;
                synchronized (AbstractC7598.f20623) {
                    try {
                        C0283 c0283 = AbstractC7598.f20622;
                        ArrayList arrayList = (ArrayList) c0283.get((String) this.f20597);
                        if (arrayList == null) {
                            return;
                        }
                        c0283.remove((String) this.f20597);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((InterfaceC2188) arrayList.get(i)).accept(c75912);
                        }
                        return;
                    } finally {
                    }
                }
        }
    }
}
