package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import androidx.compose.foundation.draganddrop.AbstractC0455;
import androidx.compose.foundation.text.C1012;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.name.C4686;
import kotlin.reflect.jvm.internal.impl.name.C4687;
import kotlin.reflect.jvm.internal.impl.storage.C4847;
import p049.AbstractC6523;
import p079.AbstractC6985;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4834 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final Set f14105;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C4847 f14106;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C4832 f14107;

    static {
        C4686 c4686M9329 = AbstractC6523.f17886.m9329();
        f14105 = AbstractC0455.m1140(new C4687(c4686M9329.m9330(), c4686M9329.f13692.m9328()));
    }

    public C4834(C4832 c4832) {
        this.f14107 = c4832;
        this.f14106 = c4832.f14088.m9588(new C1012(this, 15));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final AbstractC6985 m9577(C4687 c4687, C4830 c4830) {
        c4687.getClass();
        return (AbstractC6985) this.f14106.invoke(new C4833(c4687, c4830));
    }
}
