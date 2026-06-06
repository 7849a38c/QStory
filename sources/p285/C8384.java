package p285;

import android.util.Log;
import androidx.activity.AbstractC0053;
import com.esotericsoftware.kryo.util.DefaultClassResolver;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言楪子兰哲世苏.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8384 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public C8385 f23243;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public ByteBuffer f23244;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final byte[] f23245 = new byte[256];

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public int f23242 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final void m13939() {
        int iM13942;
        do {
            iM13942 = m13942();
            this.f23244.position(Math.min(this.f23244.position() + iM13942, this.f23244.limit()));
        } while (iM13942 > 0);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final int[] m13940(int i) {
        byte[] bArr = new byte[i * 3];
        int[] iArr = null;
        try {
            this.f23244.get(bArr);
            iArr = new int[256];
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int i4 = bArr[i3] & DefaultClassResolver.NAME;
                int i5 = i3 + 2;
                int i6 = bArr[i3 + 1] & DefaultClassResolver.NAME;
                i3 += 3;
                int i7 = i2 + 1;
                iArr[i2] = (i6 << 8) | (i4 << 16) | (-16777216) | (bArr[i5] & DefaultClassResolver.NAME);
                i2 = i7;
            }
            return iArr;
        } catch (BufferUnderflowException e) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e);
            }
            this.f23243.f23250 = 1;
            return iArr;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void m13941() {
        int iM13942 = m13942();
        this.f23242 = iM13942;
        if (iM13942 <= 0) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                i2 = this.f23242;
                if (i >= i2) {
                    return;
                }
                i2 -= i;
                this.f23244.get(this.f23245, i, i2);
                i += i2;
            } catch (Exception e) {
                if (Log.isLoggable("GifHeaderParser", 3)) {
                    StringBuilder sbM151 = AbstractC0053.m151(i, i2, "Error Reading Block n: ", " count: ", " blockSize: ");
                    sbM151.append(this.f23242);
                    Log.d("GifHeaderParser", sbM151.toString(), e);
                }
                this.f23243.f23250 = 1;
                return;
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int m13942() {
        try {
            return this.f23244.get() & DefaultClassResolver.NAME;
        } catch (Exception unused) {
            this.f23243.f23250 = 1;
            return 0;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C8385 m13943() {
        byte[] bArr;
        if (this.f23244 == null) {
            C5880.m11233("You must call setData() before parseHeader()");
            return null;
        }
        if (m13944()) {
            return this.f23243;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append((char) m13942());
        }
        boolean zStartsWith = sb.toString().startsWith("GIF");
        C8385 c8385 = this.f23243;
        if (zStartsWith) {
            c8385.f23246 = this.f23244.getShort();
            this.f23243.f23253 = this.f23244.getShort();
            int iM13942 = m13942();
            C8385 c83852 = this.f23243;
            c83852.f23252 = (iM13942 & 128) != 0;
            c83852.f23255 = (int) Math.pow(2.0d, (iM13942 & 7) + 1);
            this.f23243.f23256 = m13942();
            C8385 c83853 = this.f23243;
            m13942();
            c83853.getClass();
            if (this.f23243.f23252 && !m13944()) {
                C8385 c83854 = this.f23243;
                c83854.f23251 = m13940(c83854.f23255);
                C8385 c83855 = this.f23243;
                c83855.f23254 = c83855.f23251[c83855.f23256];
            }
        } else {
            c8385.f23250 = 1;
        }
        if (!m13944()) {
            boolean z = false;
            while (!z && !m13944() && this.f23243.f23249 <= Integer.MAX_VALUE) {
                int iM139422 = m13942();
                if (iM139422 == 33) {
                    int iM139423 = m13942();
                    if (iM139423 == 1) {
                        m13939();
                    } else if (iM139423 == 249) {
                        this.f23243.f23248 = new C8386();
                        m13942();
                        int iM139424 = m13942();
                        C8386 c8386 = this.f23243.f23248;
                        int i2 = (iM139424 & 28) >> 2;
                        c8386.f23264 = i2;
                        if (i2 == 0) {
                            c8386.f23264 = 1;
                        }
                        c8386.f23257 = (iM139424 & 1) != 0;
                        short s = this.f23244.getShort();
                        if (s < 2) {
                            s = 10;
                        }
                        C8386 c83862 = this.f23243.f23248;
                        c83862.f23266 = s * 10;
                        c83862.f23263 = m13942();
                        m13942();
                    } else if (iM139423 == 254) {
                        m13939();
                    } else if (iM139423 != 255) {
                        m13939();
                    } else {
                        m13941();
                        StringBuilder sb2 = new StringBuilder();
                        int i3 = 0;
                        while (true) {
                            bArr = this.f23245;
                            if (i3 >= 11) {
                                break;
                            }
                            sb2.append((char) bArr[i3]);
                            i3++;
                        }
                        if (sb2.toString().equals("NETSCAPE2.0")) {
                            do {
                                m13941();
                                if (bArr[0] == 1) {
                                    byte b = bArr[1];
                                    byte b2 = bArr[2];
                                    this.f23243.getClass();
                                }
                                if (this.f23242 > 0) {
                                }
                            } while (!m13944());
                        } else {
                            m13939();
                        }
                    }
                } else if (iM139422 == 44) {
                    C8385 c83856 = this.f23243;
                    if (c83856.f23248 == null) {
                        c83856.f23248 = new C8386();
                    }
                    c83856.f23248.f23262 = this.f23244.getShort();
                    this.f23243.f23248.f23261 = this.f23244.getShort();
                    this.f23243.f23248.f23260 = this.f23244.getShort();
                    this.f23243.f23248.f23259 = this.f23244.getShort();
                    int iM139425 = m13942();
                    boolean z2 = (iM139425 & 128) != 0;
                    int iPow = (int) Math.pow(2.0d, (iM139425 & 7) + 1);
                    C8386 c83863 = this.f23243.f23248;
                    c83863.f23258 = (iM139425 & 64) != 0;
                    if (z2) {
                        c83863.f23265 = m13940(iPow);
                    } else {
                        c83863.f23265 = null;
                    }
                    this.f23243.f23248.f23267 = this.f23244.position();
                    m13942();
                    m13939();
                    if (!m13944()) {
                        C8385 c83857 = this.f23243;
                        c83857.f23249++;
                        c83857.f23247.add(c83857.f23248);
                    }
                } else if (iM139422 != 59) {
                    this.f23243.f23250 = 1;
                } else {
                    z = true;
                }
            }
            C8385 c83858 = this.f23243;
            if (c83858.f23249 < 0) {
                c83858.f23250 = 1;
            }
        }
        return this.f23243;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final boolean m13944() {
        return this.f23243.f23250 != 0;
    }
}
