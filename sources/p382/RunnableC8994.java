package p382;

import java.io.File;
import java.util.ArrayList;
import top.linl.dexparser.DexFinder;

/* JADX INFO: renamed from: 飘花落叶言苏楪世哲子兰.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC8994 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final /* synthetic */ String f25284;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f25285;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ DexFinder f25286;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ File f25287;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f25288;

    public /* synthetic */ RunnableC8994(DexFinder dexFinder, File file, ArrayList arrayList, String str, int i) {
        this.f25288 = i;
        this.f25286 = dexFinder;
        this.f25287 = file;
        this.f25285 = arrayList;
        this.f25284 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f25288;
        String str = this.f25284;
        ArrayList arrayList = this.f25285;
        File file = this.f25287;
        DexFinder dexFinder = this.f25286;
        switch (i) {
            case 0:
                dexFinder.lambda$useLocalLookupMethodString$2(file, arrayList, str);
                break;
            default:
                dexFinder.lambda$testFindMethodString$0(file, arrayList, str);
                break;
        }
    }
}
