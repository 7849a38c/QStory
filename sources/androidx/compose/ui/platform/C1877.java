package androidx.compose.ui.platform;

import androidx.appcompat.app.AbstractC0080;

/* JADX INFO: renamed from: androidx.compose.ui.platform.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C1877 extends AbstractC0080 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public static C1877 f5385;

    @Override // androidx.appcompat.app.AbstractC0080
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final int[] mo303(int i) {
        int length = m315().length();
        if (length <= 0 || i >= length) {
            return null;
        }
        if (i < 0) {
            i = 0;
        }
        while (i < length && m315().charAt(i) == '\n' && (m315().charAt(i) == '\n' || (i != 0 && m315().charAt(i - 1) != '\n'))) {
            i++;
        }
        if (i >= length) {
            return null;
        }
        int i2 = i + 1;
        while (i2 < length && !m3476(i2)) {
            i2++;
        }
        return m314(i, i2);
    }

    @Override // androidx.appcompat.app.AbstractC0080
    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏 */
    public final int[] mo307(int i) {
        int length = m315().length();
        if (length <= 0 || i <= 0) {
            return null;
        }
        if (i > length) {
            i = length;
        }
        while (i > 0 && m315().charAt(i - 1) == '\n' && !m3476(i)) {
            i--;
        }
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        while (i2 > 0 && (m315().charAt(i2) == '\n' || (i2 != 0 && m315().charAt(i2 - 1) != '\n'))) {
            i2--;
        }
        return m314(i2, i);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final boolean m3476(int i) {
        if (i <= 0 || m315().charAt(i - 1) == '\n') {
            return false;
        }
        return i == m315().length() || m315().charAt(i) == '\n';
    }
}
