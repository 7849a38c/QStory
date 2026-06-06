package p286;

import android.text.TextUtils;
import androidx.activity.AbstractC0053;
import p075.C6954;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言楪子兰哲苏世.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8394 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final C6954 f23272 = new C6954(21);

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public volatile byte[] f23273;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final String f23274;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC8387 f23275;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Object f23276;

    public C8394(String str, Object obj, InterfaceC8387 interfaceC8387) {
        if (TextUtils.isEmpty(str)) {
            C5880.m11230("Must not be null or empty");
            throw null;
        }
        this.f23274 = str;
        this.f23276 = obj;
        this.f23275 = interfaceC8387;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static C8394 m13946(Object obj, String str) {
        return new C8394(str, obj, f23272);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C8394) {
            return this.f23274.equals(((C8394) obj).f23274);
        }
        return false;
    }

    public final int hashCode() {
        return this.f23274.hashCode();
    }

    public final String toString() {
        return AbstractC0053.m146(new StringBuilder("Option{key='"), this.f23274, "'}");
    }
}
