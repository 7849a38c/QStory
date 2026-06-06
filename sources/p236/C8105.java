package p236;

import androidx.appcompat.app.AbstractC0080;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.AbstractC4394;

/* JADX INFO: renamed from: 飘花落叶言楪兰世哲子苏.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8105 extends AbstractC0080 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public static final /* synthetic */ int f22403 = 0;

    static {
        new C8105("file");
        new C8105("mixed");
        new C8105("attachment");
        new C8105("inline");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8105(String str, List list) {
        super(str, list);
        str.getClass();
        list.getClass();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C8105)) {
            return false;
        }
        C8105 c8105 = (C8105) obj;
        return AbstractC4394.m8917((String) this.f231, (String) c8105.f231) && AbstractC4394.m8917((List) this.f232, (List) c8105.f232);
    }

    public final int hashCode() {
        return ((List) this.f232).hashCode() + (((String) this.f231).hashCode() * 31);
    }

    public C8105(String str) {
        this(str, EmptyList.INSTANCE);
    }
}
