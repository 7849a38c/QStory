package top.linl.dexparser.bean.ids;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class DexFieldId extends BaseId {
    public short class_idx;
    public int name_idx;
    public short type_idx;

    public DexFieldId(short s, short s2, int i) {
        this.class_idx = s;
        this.type_idx = s2;
        this.name_idx = i;
    }

    public DexFieldId() {
    }
}
