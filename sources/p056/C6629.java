package p056;

import androidx.window.area.C2558;
import java.util.List;
import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.LazyThreadSafetyMode;
import p087.AbstractC7140;
import p089.InterfaceC7177;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子世苏楪兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6629 {
    public static final C6630 Companion = new C6630();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final InterfaceC5183[] f18024 = {AbstractC5186.m10211(LazyThreadSafetyMode.PUBLICATION, new C2558(28)), null, null};

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final Boolean f18025;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Integer f18026;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final List f18027;

    public /* synthetic */ C6629(int i, List list, Integer num, Boolean bool) {
        if (7 != (i & 7)) {
            AbstractC7140.m12394(i, 7, C6619.f18012.getDescriptor());
            throw null;
        }
        this.f18027 = list;
        this.f18026 = num;
        this.f18025 = bool;
        if (list.size() <= 100) {
            return;
        }
        C5880.m11230("'values' field must not exceed 100 items");
        throw null;
    }
}
