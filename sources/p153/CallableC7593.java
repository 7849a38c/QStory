package p153;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: 飘花落叶言子哲世楪苏兰.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class CallableC7593 implements Callable {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final /* synthetic */ Object f20599;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final /* synthetic */ int f20600;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final /* synthetic */ Context f20601;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ String f20602;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f20603;

    public /* synthetic */ CallableC7593(String str, Context context, Object obj, int i, int i2) {
        this.f20603 = i2;
        this.f20602 = str;
        this.f20601 = context;
        this.f20599 = obj;
        this.f20600 = i;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.f20603;
        int i2 = this.f20600;
        Object obj = this.f20599;
        Context context = this.f20601;
        String str = this.f20602;
        switch (i) {
            case 0:
                Object[] objArr = {(C7594) obj};
                ArrayList arrayList = new ArrayList(1);
                Object obj2 = objArr[0];
                Objects.requireNonNull(obj2);
                arrayList.add(obj2);
                return AbstractC7598.m12786(str, context, Collections.unmodifiableList(arrayList), i2);
            default:
                try {
                    return AbstractC7598.m12786(str, context, (ArrayList) obj, i2);
                } catch (Throwable unused) {
                    return new C7591(-3);
                }
        }
    }
}
