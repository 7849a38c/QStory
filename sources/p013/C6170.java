package p013;

import androidx.appcompat.app.C0108;
import androidx.compose.foundation.lazy.layout.C0734;
import java.io.IOException;
import p005.C6105;
import p005.C6113;
import p015.C6197;
import p015.C6201;
import p015.InterfaceC6210;
import p015.InterfaceC6211;
import p020.C6249;
import p021.C6256;
import p021.InterfaceC6250;
import p022.C6273;
import p022.C6277;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世兰楪哲苏子.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6170 implements InterfaceC6210 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C6170 f16853 = new C6170();

    @Override // p015.InterfaceC6210
    public final C6201 intercept(InterfaceC6211 interfaceC6211) throws IOException {
        InterfaceC6250 c6249;
        C6256 c6256 = (C6256) interfaceC6211;
        C6174 c6174 = c6256.f17233;
        synchronized (c6174) {
            if (!c6174.f16864) {
                throw new IllegalStateException("released");
            }
            if (c6174.f16867 || c6174.f16868 || c6174.f16865 || c6174.f16866) {
                throw new IllegalStateException("Check failed.");
            }
        }
        InterfaceC6181 interfaceC6181 = c6174.f16878;
        interfaceC6181.getClass();
        C6178 c6178Mo11199 = interfaceC6181.mo11199();
        C6197 c6197 = c6174.f16881;
        c6178Mo11199.getClass();
        c6197.getClass();
        int i = c6256.f17235;
        C0108 c0108 = c6178Mo11199.f16910;
        C6273 c6273 = c6178Mo11199.f16914;
        if (c6273 != null) {
            c6249 = new C6277(c6197, c6178Mo11199, c6256, c6273);
        } else {
            c6178Mo11199.f16901.setSoTimeout(i);
            ((C6105) c0108.f320).f16682.mo10874().mo11462(i);
            ((C6113) c0108.f318).f16697.mo10877().mo11462(c6256.f17234);
            c6249 = new C6249(c6197, c6178Mo11199, c0108);
        }
        C0734 c0734 = new C0734(c6174, interfaceC6181, c6249);
        c6174.f16869 = c0734;
        c6174.f16871 = c0734;
        synchronized (c6174) {
            c6174.f16868 = true;
            c6174.f16867 = true;
        }
        if (!c6174.f16872) {
            return C6256.m11742(c6256, 0, c0734, null, 61).m11743(c6256.f17229);
        }
        C5880.m11229("Canceled");
        return null;
    }
}
