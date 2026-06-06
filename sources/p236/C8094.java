package p236;

import androidx.activity.AbstractC0053;
import java.util.List;
import kotlin.jvm.internal.AbstractC4394;
import p253.AbstractC8186;

/* JADX INFO: renamed from: 飘花落叶言楪兰世哲子苏.飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8094 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static final C8094 f22366;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final C8094 f22367;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final C8094 f22368;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final C8094 f22369;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C8094 f22370;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static final C8094 f22371;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static final C8094 f22372;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public static final List f22373;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f22374;

    static {
        C8094 c8094 = new C8094("GET");
        f22370 = c8094;
        C8094 c80942 = new C8094("POST");
        f22369 = c80942;
        C8094 c80943 = new C8094("PUT");
        f22368 = c80943;
        C8094 c80944 = new C8094("PATCH");
        f22367 = c80944;
        C8094 c80945 = new C8094("DELETE");
        f22366 = c80945;
        C8094 c80946 = new C8094("HEAD");
        f22372 = c80946;
        C8094 c80947 = new C8094("OPTIONS");
        f22371 = c80947;
        f22373 = AbstractC8186.m13658(c8094, c80942, c80943, c80944, c80945, c80946, c80947);
    }

    public C8094(String str) {
        str.getClass();
        this.f22374 = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8094) && AbstractC4394.m8917(this.f22374, ((C8094) obj).f22374);
    }

    public final int hashCode() {
        return this.f22374.hashCode();
    }

    public final String toString() {
        return AbstractC0053.m155(new StringBuilder("HttpMethod(value="), this.f22374, ')');
    }
}
