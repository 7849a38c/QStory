package top.linl.dexparser.bean.ids;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class DexProtoId extends BaseId {
    int parameters_off;
    int return_type_idx;
    int shorty_idx;

    public DexProtoId(int i, int i2, int i3) {
        this.shorty_idx = i;
        this.return_type_idx = i2;
        this.parameters_off = i3;
    }

    public DexProtoId() {
    }
}
