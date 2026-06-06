package androidx.emoji2.text.flatbuffer;

import p009.AbstractC6183;

/* JADX INFO: compiled from: r8-map-id-447c03deab370cabd87f71de7ff996ccc1a6dc9764ce389c731d875d052048e4 */
/* JADX INFO: loaded from: classes.dex */
class Utf8Safe$UnpairedSurrogateException extends IllegalArgumentException {
    public Utf8Safe$UnpairedSurrogateException(int i, int i2) {
        super(AbstractC6183.m11591(i, i2, "Unpaired surrogate at index ", " of "));
    }
}
