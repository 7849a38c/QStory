package org.apache.commons.compress.archivers.zip;

import java.io.Serializable;
import org.apache.commons.lang3.AbstractC5685;
import p376.AbstractC8974;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class ZipShort implements Cloneable, Serializable {
    private static final int SIZE = 2;
    public static final ZipShort ZERO = new ZipShort(0);
    private static final long serialVersionUID = 1;
    private final int value;

    public ZipShort(byte[] bArr, int i) {
        this.value = getValue(bArr, i);
    }

    public static int getValue(byte[] bArr, int i) {
        return (int) AbstractC8974.m14562(i, bArr, 2);
    }

    public static ZipShort lengthOf(byte[] bArr) {
        return new ZipShort(AbstractC5685.m10995(bArr));
    }

    public static void putShort(int i, byte[] bArr, int i2) {
        AbstractC8974.m14560(i, bArr, i2, 2);
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            throw new UnsupportedOperationException(e);
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof ZipShort) && this.value == ((ZipShort) obj).getValue();
    }

    public byte[] getBytes() {
        byte[] bArr = new byte[2];
        AbstractC8974.m14560(this.value, bArr, 0, 2);
        return bArr;
    }

    public int hashCode() {
        return this.value;
    }

    public String toString() {
        return "ZipShort value: " + this.value;
    }

    public static int getValue(byte[] bArr) {
        return getValue(bArr, 0);
    }

    public int getValue() {
        return this.value;
    }

    public ZipShort(byte[] bArr) {
        this(bArr, 0);
    }

    public ZipShort(int i) {
        this.value = i;
    }

    public static byte[] getBytes(int i) {
        byte[] bArr = new byte[2];
        putShort(i, bArr, 0);
        return bArr;
    }
}
