package top.linl.dexparser.process;

import top.linl.dexparser.DexParser;
import top.linl.dexparser.util.ByteReader;

/* JADX INFO: compiled from: r8-map-id-cb39a6809a634dd4ad3d163e22b2e3b526599fa3253f8854b17de2b335a1a776 */
/* JADX INFO: loaded from: classes2.dex */
public class DexClassParser {
    private final DexParser dexParser;
    private final ByteReader reader;

    public DexClassParser(DexParser dexParser, ByteReader byteReader) {
        this.dexParser = dexParser;
        this.reader = byteReader;
    }
}
