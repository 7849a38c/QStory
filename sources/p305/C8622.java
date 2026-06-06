package p305;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.Xml;
import android.view.ContextThemeWrapper;
import com.davemorrissey.labs.subscaleview.R;
import java.io.IOException;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParserException;
import p015.C6218;
import p314.AbstractC8666;

/* JADX INFO: renamed from: 飘花落叶言楪苏兰世子哲.飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8622 implements InterfaceC8640 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final C8623 f24201;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final C8623 f24202;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C8645[] f24203;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int[][] f24204;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C8645 f24205;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final int f24206;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final C8623 f24207;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final C8623 f24208;

    public C8622(C6218 c6218) {
        this.f24206 = c6218.f17112;
        this.f24205 = (C8645) c6218.f17111;
        this.f24204 = (int[][]) c6218.f17110;
        this.f24203 = (C8645[]) c6218.f17109;
        this.f24202 = (C8623) c6218.f17108;
        this.f24201 = (C8623) c6218.f17115;
        this.f24208 = (C8623) c6218.f17114;
        this.f24207 = (C8623) c6218.f17116;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static C8622 m14267(Context context, TypedArray typedArray, int i) {
        XmlResourceParser xml;
        int next;
        int resourceId = typedArray.getResourceId(i, 0);
        if (resourceId == 0 || !Objects.equals(context.getResources().getResourceTypeName(resourceId), "xml")) {
            return null;
        }
        C6218 c6218 = new C6218(1);
        c6218.m11661();
        try {
            xml = context.getResources().getXml(resourceId);
        } catch (Resources.NotFoundException | IOException | XmlPullParserException unused) {
            c6218.m11661();
        }
        try {
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next != 2) {
                throw new XmlPullParserException("No start tag found");
            }
            if (xml.getName().equals("selector")) {
                m14268(c6218, context, xml, attributeSetAsAttributeSet, context.getTheme());
            }
            xml.close();
            return c6218.m11663();
        } catch (Throwable th) {
            if (xml != null) {
                try {
                    xml.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static void m14268(C6218 c6218, Context context, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlResourceParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth && xmlResourceParser.getName().equals("item")) {
                Resources resources = context.getResources();
                int[] iArr = AbstractC8666.f24438;
                TypedArray typedArrayObtainAttributes = theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
                int resourceId = typedArrayObtainAttributes.getResourceId(0, 0);
                int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                C8633 c8633 = new C8633(0.0f);
                ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, resourceId);
                if (resourceId2 != 0) {
                    contextThemeWrapper.getTheme().applyStyle(resourceId2, true);
                }
                C8645 c8645M14299 = C8645.m14300(contextThemeWrapper.obtainStyledAttributes(AbstractC8666.f24418), c8633).m14299();
                typedArrayObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr2 = new int[attributeCount];
                int i = 0;
                for (int i2 = 0; i2 < attributeCount; i2++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i2);
                    if (attributeNameResource != R.attr.shapeAppearance && attributeNameResource != R.attr.shapeAppearanceOverlay) {
                        int i3 = i + 1;
                        if (!attributeSet.getAttributeBooleanValue(i2, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr2[i] = attributeNameResource;
                        i = i3;
                    }
                }
                c6218.m11665(StateSet.trimStateSet(iArr2, i), c8645M14299);
            }
        }
    }

    @Override // p305.InterfaceC8640
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final boolean mo14269() {
        C8623 c8623;
        C8623 c86232;
        C8623 c86233;
        C8623 c86234;
        return this.f24206 > 1 || ((c8623 = this.f24202) != null && c8623.f24212 > 1) || (((c86232 = this.f24201) != null && c86232.f24212 > 1) || (((c86233 = this.f24208) != null && c86233.f24212 > 1) || ((c86234 = this.f24207) != null && c86234.f24212 > 1)));
    }

    @Override // p305.InterfaceC8640
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final C8645 mo14270(C8649 c8649) {
        return m14275().mo14270(c8649);
    }

    @Override // p305.InterfaceC8640
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C8645 mo14271() {
        return m14275();
    }

    @Override // p305.InterfaceC8640
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C8645[] mo14272() {
        return this.f24203;
    }

    @Override // p305.InterfaceC8640
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C8645 mo14273(int[] iArr) {
        int i;
        int i2;
        int[][] iArr2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i = -1;
            i2 = this.f24206;
            iArr2 = this.f24204;
            if (i4 >= i2) {
                i4 = -1;
                break;
            }
            if (StateSet.stateSetMatches(iArr2[i4], iArr)) {
                break;
            }
            i4++;
        }
        if (i4 < 0) {
            int[] iArr3 = StateSet.WILD_CARD;
            while (true) {
                if (i3 >= i2) {
                    break;
                }
                if (StateSet.stateSetMatches(iArr2[i3], iArr3)) {
                    i = i3;
                    break;
                }
                i3++;
            }
            i4 = i;
        }
        C8645[] c8645Arr = this.f24203;
        C8623 c8623 = this.f24207;
        C8623 c86232 = this.f24208;
        C8623 c86233 = this.f24201;
        C8623 c86234 = this.f24202;
        if (c86234 == null && c86233 == null && c86232 == null && c8623 == null) {
            return c8645Arr[i4];
        }
        C8644 c8644M14303 = c8645Arr[i4].m14303();
        if (c86234 != null) {
            c8644M14303.f24262 = c86234.m14279(iArr);
        }
        if (c86233 != null) {
            c8644M14303.f24261 = c86233.m14279(iArr);
        }
        if (c86232 != null) {
            c8644M14303.f24267 = c86232.m14279(iArr);
        }
        if (c8623 != null) {
            c8644M14303.f24268 = c8623.m14279(iArr);
        }
        return c8644M14303.m14299();
    }

    @Override // p305.InterfaceC8640
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C8645 mo14274(float f) {
        return m14275().mo14274(f);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final C8645 m14275() {
        C8645 c8645 = this.f24205;
        C8623 c8623 = this.f24207;
        C8623 c86232 = this.f24208;
        C8623 c86233 = this.f24201;
        C8623 c86234 = this.f24202;
        if (c86234 == null && c86233 == null && c86232 == null && c8623 == null) {
            return c8645;
        }
        C8644 c8644M14303 = c8645.m14303();
        if (c86234 != null) {
            c8644M14303.f24262 = c86234.f24211;
        }
        if (c86233 != null) {
            c8644M14303.f24261 = c86233.f24211;
        }
        if (c86232 != null) {
            c8644M14303.f24267 = c86232.f24211;
        }
        if (c8623 != null) {
            c8644M14303.f24268 = c8623.f24211;
        }
        return c8644M14303.m14299();
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [int[][], java.io.Serializable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.Serializable, 飘花落叶言楪苏兰世子哲.飘花落叶言子楪哲苏兰世[]] */
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final C6218 m14276() {
        C6218 c6218 = new C6218(1);
        int i = this.f24206;
        c6218.f17112 = i;
        c6218.f17111 = this.f24205;
        int[][] iArr = this.f24204;
        ?? r3 = new int[iArr.length][];
        c6218.f17110 = r3;
        C8645[] c8645Arr = this.f24203;
        c6218.f17109 = new C8645[c8645Arr.length];
        System.arraycopy(iArr, 0, r3, 0, i);
        System.arraycopy(c8645Arr, 0, (C8645[]) c6218.f17109, 0, c6218.f17112);
        c6218.f17108 = this.f24202;
        c6218.f17115 = this.f24201;
        c6218.f17114 = this.f24208;
        c6218.f17116 = this.f24207;
        return c6218;
    }
}
