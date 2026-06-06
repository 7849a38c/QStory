package p192;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import androidx.appcompat.widget.AbstractC0216;
import bsh.C2632;
import java.io.IOException;
import net.bytebuddy.jar.asm.Opcodes;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p162.AbstractC7648;
import p188.AbstractC7768;
import p190.ActionProviderVisibilityListenerC7787;
import p190.MenuC7797;

/* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7812 extends MenuInflater {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static final Class[] f21327;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final Class[] f21328;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public Object f21329;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final Context f21330;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Object[] f21331;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Object[] f21332;

    static {
        Class[] clsArr = {Context.class};
        f21328 = clsArr;
        f21327 = clsArr;
    }

    public C7812(Context context) {
        super(context);
        this.f21330 = context;
        Object[] objArr = {context};
        this.f21332 = objArr;
        this.f21331 = objArr;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static Object m13137(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? m13137(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i, Menu menu) {
        if (!(menu instanceof MenuC7797)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z = false;
        try {
            try {
                layout = this.f21330.getResources().getLayout(i);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof MenuC7797) {
                    MenuC7797 menuC7797 = (MenuC7797) menu;
                    if (!menuC7797.f21261) {
                        menuC7797.m13118();
                        z = true;
                    }
                }
                m13138(layout, attributeSetAsAttributeSet, menu);
                if (z) {
                    ((MenuC7797) menu).m13120();
                }
                layout.close();
            } catch (IOException e) {
                throw new InflateException("Error inflating menu XML", e);
            } catch (XmlPullParserException e2) {
                throw new InflateException("Error inflating menu XML", e2);
            }
        } catch (Throwable th) {
            if (z) {
                ((MenuC7797) menu).m13120();
            }
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m13138(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        int i;
        XmlPullParser xmlPullParser2;
        ColorStateList colorStateList;
        int resourceId;
        C7808 c7808 = new C7808(this, menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            i = 2;
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    C2632.m5294("Expecting menu, got ".concat(name));
                    return;
                }
                eventType = xmlPullParser.next();
            } else {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        boolean z = false;
        boolean z2 = false;
        String str = null;
        while (!z) {
            if (eventType == 1) {
                C2632.m5294("Unexpected end of document");
                return;
            }
            Menu menu2 = c7808.f21305;
            if (eventType != i) {
                if (eventType != 3) {
                    xmlPullParser2 = xmlPullParser;
                    z = z;
                } else {
                    String name2 = xmlPullParser.getName();
                    if (z2 && name2.equals(str)) {
                        xmlPullParser2 = xmlPullParser;
                        z2 = false;
                        str = null;
                    } else {
                        if (name2.equals("group")) {
                            c7808.f21304 = 0;
                            c7808.f21303 = 0;
                            c7808.f21302 = 0;
                            c7808.f21301 = 0;
                            c7808.f21300 = true;
                            c7808.f21319 = true;
                        } else if (name2.equals("item")) {
                            if (!c7808.f21318) {
                                ActionProviderVisibilityListenerC7787 actionProviderVisibilityListenerC7787 = c7808.f21297;
                                if (actionProviderVisibilityListenerC7787 == null || !actionProviderVisibilityListenerC7787.f21199.hasSubMenu()) {
                                    c7808.f21318 = true;
                                    c7808.m13132(menu2.add(c7808.f21304, c7808.f21322, c7808.f21323, c7808.f21320));
                                } else {
                                    c7808.f21318 = true;
                                    c7808.m13132(menu2.addSubMenu(c7808.f21304, c7808.f21322, c7808.f21323, c7808.f21320).getItem());
                                }
                            }
                        } else if (name2.equals("menu")) {
                            xmlPullParser2 = xmlPullParser;
                            z = true;
                        }
                        xmlPullParser2 = xmlPullParser;
                        z = z;
                    }
                }
                eventType = xmlPullParser2.next();
                i = 2;
                z = z;
                z2 = z2;
            } else {
                if (!z2) {
                    String name3 = xmlPullParser.getName();
                    boolean zEquals = name3.equals("group");
                    Context context = this.f21330;
                    if (zEquals) {
                        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC7768.f21102);
                        c7808.f21304 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                        c7808.f21303 = typedArrayObtainStyledAttributes.getInt(3, 0);
                        c7808.f21302 = typedArrayObtainStyledAttributes.getInt(4, 0);
                        c7808.f21301 = typedArrayObtainStyledAttributes.getInt(5, 0);
                        c7808.f21300 = typedArrayObtainStyledAttributes.getBoolean(2, true);
                        c7808.f21319 = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        typedArrayObtainStyledAttributes.recycle();
                    } else {
                        if (name3.equals("item")) {
                            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC7768.f21099);
                            c7808.f21322 = typedArrayObtainStyledAttributes2.getResourceId(2, 0);
                            c7808.f21323 = (typedArrayObtainStyledAttributes2.getInt(5, c7808.f21303) & Opcodes.V_PREVIEW) | (typedArrayObtainStyledAttributes2.getInt(6, c7808.f21302) & com.android.dx.io.Opcodes.MAX_VALUE);
                            c7808.f21320 = typedArrayObtainStyledAttributes2.getText(7);
                            c7808.f21321 = typedArrayObtainStyledAttributes2.getText(8);
                            c7808.f21313 = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
                            String string = typedArrayObtainStyledAttributes2.getString(9);
                            c7808.f21312 = string == null ? (char) 0 : string.charAt(0);
                            c7808.f21316 = typedArrayObtainStyledAttributes2.getInt(16, 4096);
                            String string2 = typedArrayObtainStyledAttributes2.getString(10);
                            c7808.f21317 = string2 == null ? (char) 0 : string2.charAt(0);
                            c7808.f21314 = typedArrayObtainStyledAttributes2.getInt(20, 4096);
                            if (typedArrayObtainStyledAttributes2.hasValue(11)) {
                                c7808.f21315 = typedArrayObtainStyledAttributes2.getBoolean(11, false) ? 1 : 0;
                            } else {
                                c7808.f21315 = c7808.f21301;
                            }
                            c7808.f21307 = typedArrayObtainStyledAttributes2.getBoolean(3, false);
                            c7808.f21306 = typedArrayObtainStyledAttributes2.getBoolean(4, c7808.f21300);
                            c7808.f21310 = typedArrayObtainStyledAttributes2.getBoolean(1, c7808.f21319);
                            c7808.f21311 = typedArrayObtainStyledAttributes2.getInt(21, -1);
                            c7808.f21298 = typedArrayObtainStyledAttributes2.getString(12);
                            c7808.f21308 = typedArrayObtainStyledAttributes2.getResourceId(13, 0);
                            c7808.f21309 = typedArrayObtainStyledAttributes2.getString(15);
                            String string3 = typedArrayObtainStyledAttributes2.getString(14);
                            boolean z3 = string3 != null;
                            if (z3 && c7808.f21308 == 0 && c7808.f21309 == null) {
                                c7808.f21297 = (ActionProviderVisibilityListenerC7787) c7808.m13133(string3, f21327, this.f21331);
                            } else {
                                if (z3) {
                                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                                }
                                c7808.f21297 = null;
                            }
                            c7808.f21296 = typedArrayObtainStyledAttributes2.getText(17);
                            c7808.f21295 = typedArrayObtainStyledAttributes2.getText(22);
                            if (typedArrayObtainStyledAttributes2.hasValue(19)) {
                                c7808.f21293 = AbstractC0216.m721(typedArrayObtainStyledAttributes2.getInt(19, -1), c7808.f21293);
                            } else {
                                c7808.f21293 = null;
                            }
                            if (typedArrayObtainStyledAttributes2.hasValue(18)) {
                                if (!typedArrayObtainStyledAttributes2.hasValue(18) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(18, 0)) == 0 || (colorStateList = AbstractC7648.m12877(context, resourceId)) == null) {
                                    colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(18);
                                }
                                c7808.f21294 = colorStateList;
                            } else {
                                c7808.f21294 = null;
                            }
                            typedArrayObtainStyledAttributes2.recycle();
                            c7808.f21318 = false;
                            xmlPullParser2 = xmlPullParser;
                        } else if (name3.equals("menu")) {
                            c7808.f21318 = true;
                            SubMenu subMenuAddSubMenu = menu2.addSubMenu(c7808.f21304, c7808.f21322, c7808.f21323, c7808.f21320);
                            c7808.m13132(subMenuAddSubMenu.getItem());
                            xmlPullParser2 = xmlPullParser;
                            m13138(xmlPullParser2, attributeSet, subMenuAddSubMenu);
                        } else {
                            xmlPullParser2 = xmlPullParser;
                            str = name3;
                            z2 = true;
                        }
                        eventType = xmlPullParser2.next();
                        i = 2;
                        z = z;
                        z2 = z2;
                    }
                }
                xmlPullParser2 = xmlPullParser;
                z = z;
            }
            eventType = xmlPullParser2.next();
            i = 2;
            z = z;
            z2 = z2;
        }
    }
}
