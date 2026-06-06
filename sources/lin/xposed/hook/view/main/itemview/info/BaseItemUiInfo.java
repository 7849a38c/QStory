package lin.xposed.hook.view.main.itemview.info;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseItemUiInfo {
    protected String[] paths;

    public BaseItemUiInfo(String[] strArr) {
        this.paths = strArr;
    }

    public String getItemName() {
        return this.paths[r1.length - 1];
    }

    public final int getType() {
        int length = this.paths.length;
        if (length == 4 || length == 3) {
            return 0;
        }
        if (length == 2) {
            return 1;
        }
        return length == 1 ? -1 : -2;
    }
}
