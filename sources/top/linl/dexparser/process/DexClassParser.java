package top.linl.dexparser.process;

import top.linl.dexparser.DexParser;
import top.linl.dexparser.util.ByteReader;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class DexClassParser {
    private final DexParser dexParser;
    private final ByteReader reader;

    public DexClassParser(DexParser dexParser, ByteReader byteReader) {
        this.dexParser = dexParser;
        this.reader = byteReader;
    }
}
