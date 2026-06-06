package lin.xposed.hook.javaplugin.controller;

import java.io.File;
import java.io.FileFilter;
import top.linl.dexparser.DexFinder;

/* JADX INFO: renamed from: lin.xposed.hook.javaplugin.controller.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5531 implements FileFilter {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f15279;

    public /* synthetic */ C5531(int i) {
        this.f15279 = i;
    }

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        switch (this.f15279) {
            case 0:
                return file.isDirectory();
            default:
                return DexFinder.Builder.lambda$getCacheList$0(file);
        }
    }
}
