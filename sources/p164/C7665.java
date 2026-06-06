package p164;

import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.util.Objects;
import p153.C7597;

/* JADX INFO: renamed from: 飘花落叶言子哲楪苏世兰.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7665 extends C7663 {
    @Override // p164.C7663
    /* JADX INFO: renamed from: 飘花落叶言子世兰哲苏楪 */
    public final Font mo12938(C7597 c7597) {
        Font fontM12890;
        Uri uri = c7597.f20621;
        boolean zEquals = Objects.equals(uri.getScheme(), "systemfont");
        String str = c7597.f20617;
        String authority = zEquals ? uri.getAuthority() : null;
        if (authority != null) {
            Typeface typefaceCreate = Typeface.create(authority, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
                typefaceCreate = null;
            }
            if (typefaceCreate != null && (fontM12890 = AbstractC7658.m12890(typefaceCreate)) != null) {
                if (TextUtils.isEmpty(str)) {
                    return fontM12890;
                }
                try {
                    return new Font.Builder(fontM12890).setFontVariationSettings(str).build();
                } catch (IOException unused) {
                    Log.e("TypefaceCompatApi31Impl", "Failed to clone Font instance. Fall back to provider font.");
                    return null;
                }
            }
        }
        return null;
    }
}
