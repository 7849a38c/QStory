package p310;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import androidx.compose.foundation.draganddrop.AbstractC0455;
import p161.AbstractC7641;
import p188.AbstractC7768;
import p200.AbstractC7866;
import p253.AbstractC8186;
import p314.AbstractC8666;
import p392.AbstractC9121;

/* JADX INFO: renamed from: 飘花落叶言楪苏哲兰世子.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8659 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final float f24384;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final int f24385;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final int f24386;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public String f24387;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f24388;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final ColorStateList f24389;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public final int f24391;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public Typeface f24393;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final float f24394;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final float f24395;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final ColorStateList f24396;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public float f24397;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final boolean f24398;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final float f24399;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public boolean f24390 = false;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public boolean f24392 = false;

    public C8659(Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, AbstractC7768.f21096);
        this.f24397 = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        this.f24396 = AbstractC8186.m13677(context, typedArrayObtainStyledAttributes, 3);
        AbstractC8186.m13677(context, typedArrayObtainStyledAttributes, 4);
        AbstractC8186.m13677(context, typedArrayObtainStyledAttributes, 5);
        this.f24386 = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.f24385 = typedArrayObtainStyledAttributes.getInt(1, 1);
        int i2 = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
        this.f24391 = typedArrayObtainStyledAttributes.getResourceId(i2, 0);
        this.f24388 = typedArrayObtainStyledAttributes.getString(i2);
        typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.f24389 = AbstractC8186.m13677(context, typedArrayObtainStyledAttributes, 6);
        this.f24384 = typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
        this.f24395 = typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
        this.f24394 = typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i, AbstractC8666.f24423);
        this.f24398 = typedArrayObtainStyledAttributes2.hasValue(0);
        this.f24399 = typedArrayObtainStyledAttributes2.getFloat(0, 0.0f);
        this.f24387 = typedArrayObtainStyledAttributes2.getString(typedArrayObtainStyledAttributes2.hasValue(3) ? 3 : 1);
        typedArrayObtainStyledAttributes2.recycle();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final void m14332(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface typefaceM1158 = AbstractC0455.m1158(context.getResources().getConfiguration(), typeface);
        if (typefaceM1158 != null) {
            typeface = typefaceM1158;
        }
        textPaint.setTypeface(typeface);
        int i = (~typeface.getStyle()) & this.f24386;
        textPaint.setFakeBoldText((i & 1) != 0);
        textPaint.setTextSkewX((i & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f24397);
        textPaint.setFontVariationSettings(null);
        textPaint.setFontVariationSettings(this.f24387);
        if (this.f24398) {
            textPaint.setLetterSpacing(this.f24399);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final void m14333(Context context, TextPaint textPaint, AbstractC9121 abstractC9121) {
        Typeface typeface;
        if (m14335(context) && this.f24390 && (typeface = this.f24393) != null) {
            m14332(context, textPaint, typeface);
            return;
        }
        m14337();
        m14332(context, textPaint, this.f24393);
        m14336(context, new C8660(this, context, textPaint, abstractC9121));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void m14334(Context context, TextPaint textPaint, AbstractC9121 abstractC9121) {
        m14333(context, textPaint, abstractC9121);
        ColorStateList colorStateList = this.f24396;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        ColorStateList colorStateList2 = this.f24389;
        textPaint.setShadowLayer(this.f24394, this.f24384, this.f24395, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final boolean m14335(Context context) throws Exception {
        Context context2;
        Typeface typefaceM12870;
        String string;
        Typeface typefaceCreate;
        XmlResourceParser xml;
        if (this.f24390) {
            return true;
        }
        int i = this.f24391;
        if (i != 0) {
            ThreadLocal threadLocal = AbstractC7641.f20759;
            Typeface typefaceCreate2 = null;
            if (context.isRestricted()) {
                context2 = context;
                typefaceM12870 = null;
            } else {
                context2 = context;
                typefaceM12870 = AbstractC7641.m12870(context2, i, new TypedValue(), 0, null, false, true);
            }
            if (typefaceM12870 != null) {
                this.f24393 = typefaceM12870;
                this.f24390 = true;
                return true;
            }
            if (!this.f24392) {
                this.f24392 = true;
                Resources resources = context2.getResources();
                int i2 = this.f24391;
                if (i2 == 0 || !resources.getResourceTypeName(i2).equals("font")) {
                    string = null;
                    if (string != null && (typefaceCreate = Typeface.create(string, 0)) != Typeface.DEFAULT) {
                        typefaceCreate2 = Typeface.create(typefaceCreate, this.f24386);
                    }
                } else {
                    try {
                        xml = resources.getXml(i2);
                    } catch (Throwable unused) {
                    }
                    while (xml.getEventType() != 1) {
                        if (xml.getEventType() == 2 && xml.getName().equals("font-family")) {
                            TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xml), AbstractC7866.f21649);
                            string = typedArrayObtainAttributes.getString(7);
                            typedArrayObtainAttributes.recycle();
                            break;
                        }
                        xml.next();
                        string = null;
                    }
                    string = null;
                    if (string != null) {
                        typefaceCreate2 = Typeface.create(typefaceCreate, this.f24386);
                    }
                }
            }
            if (typefaceCreate2 != null) {
                this.f24393 = typefaceCreate2;
                this.f24390 = true;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m14336(Context context, AbstractC9121 abstractC9121) {
        if (!m14335(context)) {
            m14337();
        }
        int i = this.f24391;
        if (i == 0) {
            this.f24390 = true;
        }
        if (this.f24390) {
            abstractC9121.mo7192(this.f24393, true);
            return;
        }
        try {
            C8661 c8661 = new C8661(this, abstractC9121);
            ThreadLocal threadLocal = AbstractC7641.f20759;
            if (context.isRestricted()) {
                c8661.m12866(-4);
            } else {
                AbstractC7641.m12870(context, i, new TypedValue(), 0, c8661, false, false);
            }
        } catch (Resources.NotFoundException unused) {
            this.f24390 = true;
            abstractC9121.mo7193(1);
        } catch (Exception e) {
            Log.d("TextAppearance", "Error loading font " + this.f24388, e);
            this.f24390 = true;
            abstractC9121.mo7193(-3);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m14337() {
        String str;
        Typeface typeface = this.f24393;
        int i = this.f24386;
        if (typeface == null && (str = this.f24388) != null) {
            this.f24393 = Typeface.create(str, i);
        }
        if (this.f24393 == null) {
            int i2 = this.f24385;
            if (i2 == 1) {
                this.f24393 = Typeface.SANS_SERIF;
            } else if (i2 == 2) {
                this.f24393 = Typeface.SERIF;
            } else if (i2 != 3) {
                this.f24393 = Typeface.DEFAULT;
            } else {
                this.f24393 = Typeface.MONOSPACE;
            }
            this.f24393 = Typeface.create(this.f24393, i);
        }
    }
}
