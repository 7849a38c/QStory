package p212;

import java.text.CharacterIterator;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言子苏楪兰哲世.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7940 implements CharacterIterator {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final int f21992;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public int f21993 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final CharSequence f21994;

    public C7940(CharSequence charSequence, int i) {
        this.f21994 = charSequence;
        this.f21992 = i;
    }

    @Override // java.text.CharacterIterator
    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.text.CharacterIterator
    public final char current() {
        int i = this.f21993;
        if (i == this.f21992) {
            return (char) 65535;
        }
        return this.f21994.charAt(i);
    }

    @Override // java.text.CharacterIterator
    public final char first() {
        this.f21993 = 0;
        return current();
    }

    @Override // java.text.CharacterIterator
    public final int getBeginIndex() {
        return 0;
    }

    @Override // java.text.CharacterIterator
    public final int getEndIndex() {
        return this.f21992;
    }

    @Override // java.text.CharacterIterator
    public final int getIndex() {
        return this.f21993;
    }

    @Override // java.text.CharacterIterator
    public final char last() {
        int i = this.f21992;
        if (i == 0) {
            this.f21993 = i;
            return (char) 65535;
        }
        int i2 = i - 1;
        this.f21993 = i2;
        return this.f21994.charAt(i2);
    }

    @Override // java.text.CharacterIterator
    public final char next() {
        int i = this.f21993 + 1;
        this.f21993 = i;
        int i2 = this.f21992;
        if (i < i2) {
            return this.f21994.charAt(i);
        }
        this.f21993 = i2;
        return (char) 65535;
    }

    @Override // java.text.CharacterIterator
    public final char previous() {
        int i = this.f21993;
        if (i <= 0) {
            return (char) 65535;
        }
        int i2 = i - 1;
        this.f21993 = i2;
        return this.f21994.charAt(i2);
    }

    @Override // java.text.CharacterIterator
    public final char setIndex(int i) {
        if (i > this.f21992 || i < 0) {
            C5880.m11230("invalid position");
            return (char) 0;
        }
        this.f21993 = i;
        return current();
    }
}
