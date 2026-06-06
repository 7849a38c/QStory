package p021;

import androidx.compose.foundation.lazy.layout.C0734;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC4394;
import p013.C6174;
import p013.C6176;
import p013.InterfaceC6181;
import p015.C6195;
import p015.C6201;
import p015.C6219;
import p015.InterfaceC6210;
import p015.InterfaceC6211;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世兰苏子楪哲.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6256 implements InterfaceC6211 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final int f17228;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final C6195 f17229;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C0734 f17230;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int f17231;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final ArrayList f17232;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C6174 f17233;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final int f17234;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final int f17235;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public int f17236;

    public C6256(C6174 c6174, ArrayList arrayList, int i, C0734 c0734, C6195 c6195, int i2, int i3, int i4) {
        this.f17233 = c6174;
        this.f17232 = arrayList;
        this.f17231 = i;
        this.f17230 = c0734;
        this.f17229 = c6195;
        this.f17228 = i2;
        this.f17235 = i3;
        this.f17234 = i4;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static C6256 m11742(C6256 c6256, int i, C0734 c0734, C6195 c6195, int i2) {
        if ((i2 & 1) != 0) {
            i = c6256.f17231;
        }
        int i3 = i;
        if ((i2 & 2) != 0) {
            c0734 = c6256.f17230;
        }
        C0734 c07342 = c0734;
        if ((i2 & 4) != 0) {
            c6195 = c6256.f17229;
        }
        C6195 c61952 = c6195;
        int i4 = c6256.f17228;
        int i5 = c6256.f17235;
        int i6 = c6256.f17234;
        c61952.getClass();
        return new C6256(c6256.f17233, c6256.f17232, i3, c07342, c61952, i4, i5, i6);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C6201 m11743(C6195 c6195) {
        c6195.getClass();
        ArrayList arrayList = this.f17232;
        int size = arrayList.size();
        int i = this.f17231;
        if (i >= size) {
            C5880.m11233("Check failed.");
            return null;
        }
        this.f17236++;
        C0734 c0734 = this.f17230;
        if (c0734 != null) {
            C6176 c6176Mo11198 = ((InterfaceC6181) c0734.f2069).mo11198();
            C6219 c6219 = c6195.f16954;
            c6176Mo11198.getClass();
            c6219.getClass();
            C6219 c62192 = c6176Mo11198.f16897.f17053;
            if (c6219.f17118 != c62192.f17118 || !AbstractC4394.m8917(c6219.f17119, c62192.f17119)) {
                C5880.m11231(arrayList.get(i - 1), "network interceptor ", " must retain the same host and port");
                return null;
            }
            if (this.f17236 != 1) {
                C5880.m11231(arrayList.get(i - 1), "network interceptor ", " must call proceed() exactly once");
                return null;
            }
        }
        int i2 = i + 1;
        C6256 c6256M11742 = m11742(this, i2, null, c6195, 58);
        InterfaceC6210 interfaceC6210 = (InterfaceC6210) arrayList.get(i);
        C6201 c6201Intercept = interfaceC6210.intercept(c6256M11742);
        if (c6201Intercept == null) {
            throw new NullPointerException("interceptor " + interfaceC6210 + " returned null");
        }
        if (c0734 == null || i2 >= arrayList.size() || c6256M11742.f17236 == 1) {
            return c6201Intercept;
        }
        C5880.m11231(interfaceC6210, "network interceptor ", " must call proceed() exactly once");
        return null;
    }
}
