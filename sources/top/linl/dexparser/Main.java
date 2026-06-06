package top.linl.dexparser;

import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class Main {
    public static void main(String[] strArr) throws InterruptedException, IOException {
        System.out.println(DexFinder.builder(new File("D:\\JADX\\QQ_8.9.85.apk").getAbsolutePath()).build().testFindMethodString("doOnBackEvent"));
    }
}
