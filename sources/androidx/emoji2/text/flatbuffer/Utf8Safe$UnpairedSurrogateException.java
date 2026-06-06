package androidx.emoji2.text.flatbuffer;

import p007.AbstractC6136;

/* JADX INFO: compiled from: r8-map-id-cb39a6809a634dd4ad3d163e22b2e3b526599fa3253f8854b17de2b335a1a776 */
/* JADX INFO: loaded from: classes.dex */
class Utf8Safe$UnpairedSurrogateException extends IllegalArgumentException {
    public Utf8Safe$UnpairedSurrogateException(int i, int i2) {
        super(AbstractC6136.m11559(i, i2, "Unpaired surrogate at index ", " of "));
    }
}
