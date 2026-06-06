package top.linl.dexparser.bean.ids;

import top.linl.dexparser.DexParser;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class DexTypeId extends BaseId {
    public int descriptor_idx;

    @Deprecated
    public String string_data;

    public DexTypeId(int i) {
        this.descriptor_idx = i;
    }

    public String getString(DexParser dexParser) {
        return dexParser.dexStringIdsList[this.descriptor_idx].getString(dexParser);
    }

    public String toString() {
        return this.string_data;
    }

    public DexTypeId() {
    }
}
