package p251;

/* JADX INFO: renamed from: 飘花落叶言楪兰子苏哲世.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8180 extends AbstractC8181 {
    @Override // p251.AbstractC8168
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo13576() {
        Object obj = this.f22556;
        return obj != null ? (String) obj : "";
    }

    @Override // p251.AbstractC8168
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final long mo13577() {
        String str = (String) this.f22556;
        if (str == null || str.isEmpty()) {
            return 0L;
        }
        try {
            return str.contains(".") ? (long) Double.parseDouble(str) : Long.parseLong(str.trim());
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    @Override // p251.AbstractC8168
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final int mo13578() {
        String str = (String) this.f22556;
        if (str == null || str.isEmpty()) {
            return 0;
        }
        try {
            return str.contains(".") ? (int) Double.parseDouble(str) : Integer.parseInt(str.trim());
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    @Override // p251.AbstractC8168
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final float mo13579() {
        String str = (String) this.f22556;
        if (str == null || str.isEmpty()) {
            return 0.0f;
        }
        try {
            return Float.parseFloat(str.trim());
        } catch (NumberFormatException unused) {
            return 0.0f;
        }
    }

    @Override // p251.AbstractC8168
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final boolean mo13580() {
        String str = (String) this.f22556;
        if (str == null) {
            return false;
        }
        return "true".equalsIgnoreCase(str);
    }

    @Override // p251.AbstractC8168
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final byte mo13581() {
        return (byte) 6;
    }
}
