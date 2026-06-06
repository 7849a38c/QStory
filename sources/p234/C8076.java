package p234;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.ComponentCallbacks2C3063;
import com.bumptech.glide.load.engine.InterfaceC2988;
import com.bumptech.glide.load.engine.InterfaceC2999;
import com.bumptech.glide.load.engine.bitmap_recycle.C2973;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC2978;
import p222.AbstractC7984;
import p230.C8048;
import p285.C8383;

/* JADX INFO: renamed from: 飘花落叶言楪世苏哲兰子.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8076 implements InterfaceC2988, InterfaceC2999 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ int f22273;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final Drawable f22274;

    public C8076(Drawable drawable, int i) {
        this.f22273 = i;
        AbstractC7984.m13429(drawable, "Argument must not be null");
        this.f22274 = drawable;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC2988
    public final Object get() {
        Drawable drawable = this.f22274;
        Drawable.ConstantState constantState = drawable.getConstantState();
        return constantState == null ? drawable : constantState.newDrawable();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC2999
    public void initialize() {
        int i = this.f22273;
        Drawable drawable = this.f22274;
        switch (i) {
            case 0:
                ((C8079) ((C8077) drawable).f22284.f20286).f22305.prepareToDraw();
                break;
            default:
                if (drawable instanceof BitmapDrawable) {
                    ((BitmapDrawable) drawable).getBitmap().prepareToDraw();
                } else if (drawable instanceof C8077) {
                    ((C8079) ((C8077) drawable).f22284.f20286).f22305.prepareToDraw();
                }
                break;
        }
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC2988
    public final void recycle() {
        C2973 c2973;
        C2973 c29732;
        C2973 c29733;
        switch (this.f22273) {
            case 0:
                C8077 c8077 = (C8077) this.f22274;
                c8077.stop();
                c8077.f22277 = true;
                C8079 c8079 = (C8079) c8077.f22284.f20286;
                ComponentCallbacks2C3063 componentCallbacks2C3063 = c8079.f22294;
                c8079.f22295.clear();
                Bitmap bitmap = c8079.f22305;
                if (bitmap != null) {
                    c8079.f22293.mo6397(bitmap);
                    c8079.f22305 = null;
                }
                c8079.f22292 = false;
                C8074 c8074 = c8079.f22306;
                if (c8074 != null) {
                    componentCallbacks2C3063.m6750(c8074);
                    c8079.f22306 = null;
                }
                C8074 c80742 = c8079.f22304;
                if (c80742 != null) {
                    componentCallbacks2C3063.m6750(c80742);
                    c8079.f22304 = null;
                }
                C8074 c80743 = c8079.f22299;
                if (c80743 != null) {
                    componentCallbacks2C3063.m6750(c80743);
                    c8079.f22299 = null;
                }
                C8383 c8383 = c8079.f22297;
                C8048 c8048 = c8383.f23225;
                c8383.f23239 = null;
                byte[] bArr = c8383.f23240;
                if (bArr != null && (c29733 = (C2973) c8048.f22224) != null) {
                    c29733.m6391(bArr);
                }
                int[] iArr = c8383.f23241;
                if (iArr != null && (c29732 = (C2973) c8048.f22224) != null) {
                    c29732.m6391(iArr);
                }
                Bitmap bitmap2 = c8383.f23231;
                if (bitmap2 != null) {
                    ((InterfaceC2978) c8048.f22225).mo6397(bitmap2);
                }
                c8383.f23231 = null;
                c8383.f23224 = null;
                c8383.f23229 = null;
                byte[] bArr2 = c8383.f23223;
                if (bArr2 != null && (c2973 = (C2973) c8048.f22224) != null) {
                    c2973.m6391(bArr2);
                }
                c8079.f22307 = true;
                break;
        }
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC2988
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final Class mo6412() {
        switch (this.f22273) {
            case 0:
                return C8077.class;
            default:
                return this.f22274.getClass();
        }
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC2988
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final int mo6413() {
        int i = this.f22273;
        Drawable drawable = this.f22274;
        switch (i) {
            case 0:
                C8079 c8079 = (C8079) ((C8077) drawable).f22284.f20286;
                C8383 c8383 = c8079.f22297;
                return (c8383.f23241.length * 4) + c8383.f23224.limit() + c8383.f23240.length + c8079.f22298;
            default:
                return Math.max(1, drawable.getIntrinsicHeight() * drawable.getIntrinsicWidth() * 4);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    private final void m13518() {
    }
}
