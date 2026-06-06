package p035;

import java.io.IOException;
import kotlinx.serialization.UnknownFieldException;
import p010.InterfaceC6156;
import p026.InterfaceC6290;
import p128.AbstractC7479;
import p128.InterfaceC7478;
import p128.InterfaceC7481;

/* JADX INFO: renamed from: 飘花落叶言世哲楪子兰苏.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6335 implements InterfaceC6156, InterfaceC6290, InterfaceC7478 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f17457;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static /* synthetic */ void m11890(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3 + obj4);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static /* synthetic */ void m11891(Object obj, String str, Object obj2) {
        throw new AssertionError(str + obj + obj2);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static /* synthetic */ void m11892(Object obj, Object obj2) throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        throw new IOException(sb.toString());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static /* synthetic */ void m11893(int i) {
        throw new UnknownFieldException(i);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static /* synthetic */ void m11894(StringBuilder sb, Object obj, Object obj2) {
        sb.append(obj);
        sb.append(obj2);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    @Override // p128.InterfaceC7478
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public void mo11895(InterfaceC7481 interfaceC7481, AbstractC7479 abstractC7479) {
        switch (this.f17457) {
            case 23:
                interfaceC7481.mo12675(abstractC7479);
                break;
            case 24:
                interfaceC7481.mo12640(abstractC7479);
                break;
            case 25:
                interfaceC7481.mo12641(abstractC7479);
                break;
            case 26:
                interfaceC7481.mo12642();
                break;
            default:
                interfaceC7481.mo12639();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x01d4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01c5  */
    @Override // p010.InterfaceC6156
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo8631(de.robv.android.xposed.XC_MethodHook.MethodHookParam r19) {
        /*
            Method dump skipped, instruction units count: 1264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p035.C6335.mo8631(de.robv.android.xposed.XC_MethodHook$MethodHookParam):void");
    }

    public /* synthetic */ C6335(int i) {
        this.f17457 = i;
    }
}
