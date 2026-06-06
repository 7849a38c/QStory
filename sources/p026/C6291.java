package p026;

import de.robv.android.xposed.XC_MethodHook;

/* JADX INFO: renamed from: 飘花落叶言世哲兰苏楪子.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6291 extends XC_MethodHook {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final /* synthetic */ AbstractC6289 f17375;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC6290 f17376;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f17377;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6291(AbstractC6289 abstractC6289, InterfaceC6290 interfaceC6290) {
        super(10);
        this.f17377 = 3;
        this.f17375 = abstractC6289;
        this.f17376 = interfaceC6290;
    }

    public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        int i = this.f17377;
        InterfaceC6290 interfaceC6290 = this.f17376;
        AbstractC6289 abstractC6289 = this.f17375;
        switch (i) {
            case 0:
                if (abstractC6289.f17374.booleanValue()) {
                    try {
                        interfaceC6290.mo1469(methodHookParam);
                    } catch (Throwable th) {
                        abstractC6289.getExceptionCollectionToolInstance().m11799(th);
                        return;
                    }
                }
                break;
            case 3:
                if (abstractC6289.f17374.booleanValue()) {
                    try {
                        interfaceC6290.mo1469(methodHookParam);
                    } catch (Throwable th2) {
                        abstractC6289.getExceptionCollectionToolInstance().m11799(th2);
                        return;
                    }
                }
                break;
            default:
                super.afterHookedMethod(methodHookParam);
                break;
        }
    }

    public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        int i = this.f17377;
        InterfaceC6290 interfaceC6290 = this.f17376;
        AbstractC6289 abstractC6289 = this.f17375;
        switch (i) {
            case 1:
                if (abstractC6289.f17374.booleanValue()) {
                    try {
                        interfaceC6290.mo1469(methodHookParam);
                    } catch (Throwable th) {
                        abstractC6289.getExceptionCollectionToolInstance().m11799(th);
                        return;
                    }
                }
                break;
            case 2:
                if (abstractC6289.f17374.booleanValue()) {
                    try {
                        interfaceC6290.mo1469(methodHookParam);
                    } catch (Throwable th2) {
                        abstractC6289.getExceptionCollectionToolInstance().m11799(th2);
                        return;
                    }
                }
                break;
            default:
                super.beforeHookedMethod(methodHookParam);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6291(AbstractC6289 abstractC6289, int i, InterfaceC6290 interfaceC6290) {
        super(i);
        this.f17377 = 2;
        this.f17375 = abstractC6289;
        this.f17376 = interfaceC6290;
    }

    public /* synthetic */ C6291(AbstractC6289 abstractC6289, InterfaceC6290 interfaceC6290, int i) {
        this.f17377 = i;
        this.f17375 = abstractC6289;
        this.f17376 = interfaceC6290;
    }
}
