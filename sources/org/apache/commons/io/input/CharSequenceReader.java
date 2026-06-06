package org.apache.commons.io.input;

import androidx.profileinstaller.AbstractC2442;
import com.alibaba.fastjson2.C2941;
import java.io.Reader;
import java.io.Serializable;
import java.util.Objects;
import p007.AbstractC6133;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class CharSequenceReader extends Reader implements Serializable {
    private static final long serialVersionUID = 3724187752191401220L;
    private final CharSequence charSequence;
    private final Integer end;
    private int idx;
    private int mark;
    private final int start;

    public CharSequenceReader(String str, int i, int i2) {
        if (i < 0) {
            C5880.m11230(AbstractC6133.m11556(i, "Start index is less than zero: "));
            throw null;
        }
        if (i2 < i) {
            C5880.m11230(AbstractC6133.m11559(i, i2, "End index is less than start ", ": "));
            throw null;
        }
        this.charSequence = str == null ? "" : str;
        this.start = i;
        this.end = Integer.valueOf(i2);
        this.idx = i;
        this.mark = i;
    }

    private int end() {
        int length = this.charSequence.length();
        Integer num = this.end;
        return Math.min(length, num == null ? Integer.MAX_VALUE : num.intValue());
    }

    private int start() {
        return Math.min(this.charSequence.length(), this.start);
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        int i = this.start;
        this.idx = i;
        this.mark = i;
    }

    @Override // java.io.Reader
    public void mark(int i) {
        this.mark = this.idx;
    }

    @Override // java.io.Reader
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i, int i2) {
        if (this.idx >= end()) {
            return -1;
        }
        Objects.requireNonNull(cArr, "array");
        if (i2 < 0 || i < 0 || i + i2 > cArr.length) {
            C2941.m6348("Array Size=", cArr.length, ", offset=", i, ", length=", i2);
            return 0;
        }
        CharSequence charSequence = this.charSequence;
        if (charSequence instanceof String) {
            int iMin = Math.min(i2, end() - this.idx);
            String str = (String) this.charSequence;
            int i3 = this.idx;
            str.getChars(i3, i3 + iMin, cArr, i);
            this.idx += iMin;
            return iMin;
        }
        if (charSequence instanceof StringBuilder) {
            int iMin2 = Math.min(i2, end() - this.idx);
            StringBuilder sb = (StringBuilder) this.charSequence;
            int i4 = this.idx;
            sb.getChars(i4, i4 + iMin2, cArr, i);
            this.idx += iMin2;
            return iMin2;
        }
        if (charSequence instanceof StringBuffer) {
            int iMin3 = Math.min(i2, end() - this.idx);
            StringBuffer stringBuffer = (StringBuffer) this.charSequence;
            int i5 = this.idx;
            stringBuffer.getChars(i5, i5 + iMin3, cArr, i);
            this.idx += iMin3;
            return iMin3;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < i2; i7++) {
            int i8 = read();
            if (i8 == -1) {
                break;
            }
            cArr[i + i7] = (char) i8;
            i6++;
        }
        return i6;
    }

    @Override // java.io.Reader
    public boolean ready() {
        return this.idx < end();
    }

    @Override // java.io.Reader
    public void reset() {
        this.idx = this.mark;
    }

    @Override // java.io.Reader
    public long skip(long j) {
        if (j < 0) {
            C5880.m11230(AbstractC2442.m4572(j, "Number of characters to skip is less than zero: "));
            return 0L;
        }
        if (this.idx >= end()) {
            return 0L;
        }
        int iMin = (int) Math.min(end(), ((long) this.idx) + j);
        int i = iMin - this.idx;
        this.idx = iMin;
        return i;
    }

    public String toString() {
        return this.charSequence.subSequence(start(), end()).toString();
    }

    public CharSequenceReader(CharSequence charSequence, int i) {
        this(charSequence, i, Integer.MAX_VALUE);
    }

    public CharSequenceReader(CharSequence charSequence) {
        this(charSequence, 0);
    }

    @Override // java.io.Reader
    public int read() {
        if (this.idx >= end()) {
            return -1;
        }
        CharSequence charSequence = this.charSequence;
        int i = this.idx;
        this.idx = i + 1;
        return charSequence.charAt(i);
    }
}
