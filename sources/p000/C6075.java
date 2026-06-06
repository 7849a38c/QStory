package p000;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.text.AbstractC5131;
import p019.AbstractC6238;
import p019.C6240;
import p305.C8628;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世兰哲子楪苏.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C6075 implements InterfaceC6080 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final C8628 f16624 = new C8628(23);

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final Method f16625;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final Method f16626;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Method f16627;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Class f16628;

    public C6075(Class cls) throws NoSuchMethodException {
        this.f16628 = cls;
        Method declaredMethod = cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        declaredMethod.getClass();
        this.f16627 = declaredMethod;
        cls.getMethod("setHostname", String.class);
        this.f16626 = cls.getMethod("getAlpnSelectedProtocol", null);
        this.f16625 = cls.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // p000.InterfaceC6080
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void mo11380(SSLSocket sSLSocket, String str, List list) {
        list.getClass();
        if (this.f16628.isInstance(sSLSocket)) {
            try {
                this.f16627.invoke(sSLSocket, Boolean.TRUE);
                Method method = this.f16625;
                AbstractC6238 abstractC6238 = AbstractC6238.f17193;
                method.invoke(sSLSocket, C8628.m14290(list));
            } catch (IllegalAccessException e) {
                C5880.m11224(e);
            } catch (InvocationTargetException e2) {
                C5880.m11224(e2);
            }
        }
    }

    @Override // p000.InterfaceC6080
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final String mo11381(SSLSocket sSLSocket) {
        if (this.f16628.isInstance(sSLSocket)) {
            try {
                byte[] bArr = (byte[]) this.f16626.invoke(sSLSocket, null);
                if (bArr != null) {
                    return new String(bArr, AbstractC5131.f14688);
                }
            } catch (IllegalAccessException e) {
                C5880.m11224(e);
                return null;
            } catch (InvocationTargetException e2) {
                Throwable cause = e2.getCause();
                if (!(cause instanceof NullPointerException) || !AbstractC4394.m8917(((NullPointerException) cause).getMessage(), "ssl == null")) {
                    C5880.m11224(e2);
                    return null;
                }
            }
        }
        return null;
    }

    @Override // p000.InterfaceC6080
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final boolean mo11382(SSLSocket sSLSocket) {
        return this.f16628.isInstance(sSLSocket);
    }

    @Override // p000.InterfaceC6080
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final boolean mo11383() {
        boolean z = C6240.f17194;
        return C6240.f17194;
    }
}
