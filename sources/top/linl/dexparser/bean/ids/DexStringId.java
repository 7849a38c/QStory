package top.linl.dexparser.bean.ids;

import top.linl.dexparser.DexParser;
import top.linl.dexparser.util.Utils;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class DexStringId extends BaseId {
    public int string_byte_length;

    @Deprecated
    public String string_data;
    public int string_data_off;

    @Deprecated
    public DexStringId(int i, String str) {
        this.string_data = str;
        this.string_data_off = i;
    }

    public String getString(DexParser dexParser) {
        int i = this.string_byte_length;
        return (i == 0 || this.string_data != null) ? this.string_data : new String(Utils.copyArrays(dexParser.dexData, this.string_data_off + 1, i));
    }

    public String toString() {
        return this.string_data;
    }

    public DexStringId(int i, int i2) {
        this.string_data_off = i;
        this.string_byte_length = i2;
    }

    public DexStringId() {
    }
}
