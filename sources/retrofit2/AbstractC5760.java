package retrofit2;

/* JADX INFO: renamed from: retrofit2.飘花落叶言子世哲楪兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5760 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final C5780 f15812;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C5780 f15813;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final ExecutorC5781 f15814;

    static {
        String property = System.getProperty("java.vm.name");
        property.getClass();
        if (property.equals("RoboVM")) {
            f15814 = null;
            f15813 = new C5780(7);
            f15812 = new C5780(6);
        } else if (property.equals("Dalvik")) {
            f15814 = new ExecutorC5781();
            f15813 = new C5763(0);
            f15812 = new C5778(6);
        } else {
            f15814 = null;
            f15813 = new C5763(1);
            f15812 = new C5778(6);
        }
    }
}
