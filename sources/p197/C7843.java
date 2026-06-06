package p197;

import android.text.TextPaint;
import io.ktor.client.plugins.AbstractC3932;

/* JADX INFO: renamed from: 飘花落叶言子苏世楪哲兰.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7843 extends AbstractC3932 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final TextPaint f21408;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final CharSequence f21409;

    public C7843(CharSequence charSequence, TextPaint textPaint) {
        this.f21409 = charSequence;
        this.f21408 = textPaint;
    }

    @Override // io.ktor.client.plugins.AbstractC3932
    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏 */
    public final int mo8326(int i) {
        CharSequence charSequence = this.f21409;
        return this.f21408.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 2);
    }

    @Override // io.ktor.client.plugins.AbstractC3932
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世 */
    public final int mo8332(int i) {
        CharSequence charSequence = this.f21409;
        return this.f21408.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 0);
    }
}
