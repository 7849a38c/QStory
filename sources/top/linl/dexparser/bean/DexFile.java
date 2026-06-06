package top.linl.dexparser.bean;

import top.linl.dexparser.DexParser;
import top.linl.dexparser.util.FileUtils;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class DexFile {
    public static void writeLocallyAndFreeMemory(String str, DexParser dexParser) {
        FileUtils.writeObjectToFile(str, dexParser);
    }
}
