package p246;

import androidx.activity.AbstractC0053;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.AbstractC4343;
import kotlin.coroutines.AbstractC4358;
import kotlin.jvm.internal.AbstractC4394;
import p075.C6954;

/* JADX INFO: renamed from: 飘花落叶言楪兰哲苏子世.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8149 extends AbstractC4358 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public static final C6954 f22484 = new C6954(19);

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final List f22485;

    public C8149() {
        ArrayList arrayList = new ArrayList();
        super(f22484);
        this.f22485 = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8149) && AbstractC4394.m8917(this.f22485, ((C8149) obj).f22485);
    }

    public final int hashCode() {
        return this.f22485.hashCode();
    }

    public final String toString() {
        return AbstractC0053.m155(new StringBuilder("PluginsTrace("), AbstractC4343.m8813(this.f22485, null, null, null, null, 63), ')');
    }
}
