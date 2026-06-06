package p167;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;
import p075.C6957;

/* JADX INFO: renamed from: 飘花落叶言子哲苏兰楪世.飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7684 implements Spannable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public Spannable f20874;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public boolean f20875 = false;

    public C7684(Spannable spannable) {
        this.f20874 = spannable;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.f20874.charAt(i);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.f20874.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.f20874.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.f20874.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.f20874.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.f20874.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i, int i2, Class cls) {
        return this.f20874.getSpans(i, i2, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f20874.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i, int i2, Class cls) {
        return this.f20874.nextSpanTransition(i, i2, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        m12947();
        this.f20874.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i, int i2, int i3) {
        m12947();
        this.f20874.setSpan(obj, i, i2, i3);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return this.f20874.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f20874.toString();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m12947() {
        Spannable spannable = this.f20874;
        if (!this.f20875) {
            if ((Build.VERSION.SDK_INT < 28 ? new C6957(7) : new C7685(7)).mo12250(spannable)) {
                this.f20874 = new SpannableString(spannable);
            }
        }
        this.f20875 = true;
    }
}
