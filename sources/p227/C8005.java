package p227;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bumptech.glide.AbstractC3064;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC2961;
import com.bumptech.glide.load.data.InterfaceC2962;
import java.io.File;
import java.io.FileNotFoundException;
import p228.C8031;
import p228.InterfaceC8028;
import p286.C8393;

/* JADX INFO: renamed from: 飘花落叶言楪世子兰苏哲.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8005 implements InterfaceC2961 {

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public static final String[] f22120 = {"_data"};

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public volatile InterfaceC2961 f22121;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final int f22122;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final Uri f22123;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public final Class f22124;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public volatile boolean f22125;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final int f22126;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final C8393 f22127;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final InterfaceC8028 f22128;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final InterfaceC8028 f22129;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final Context f22130;

    public C8005(Context context, InterfaceC8028 interfaceC8028, InterfaceC8028 interfaceC80282, Uri uri, int i, int i2, C8393 c8393, Class cls) {
        this.f22130 = context.getApplicationContext();
        this.f22128 = interfaceC8028;
        this.f22129 = interfaceC80282;
        this.f22123 = uri;
        this.f22122 = i;
        this.f22126 = i2;
        this.f22127 = c8393;
        this.f22124 = cls;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC2961
    public final void cancel() {
        this.f22125 = true;
        InterfaceC2961 interfaceC2961 = this.f22121;
        if (interfaceC2961 != null) {
            interfaceC2961.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC2961
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final void mo6372(Priority priority, InterfaceC2962 interfaceC2962) throws Throwable {
        try {
            InterfaceC2961 interfaceC2961M13463 = m13463();
            if (interfaceC2961M13463 == null) {
                interfaceC2962.mo6377(new IllegalArgumentException("Failed to build fetcher for: " + this.f22123));
            } else {
                this.f22121 = interfaceC2961M13463;
                if (this.f22125) {
                    cancel();
                } else {
                    interfaceC2961M13463.mo6372(priority, interfaceC2962);
                }
            }
        } catch (FileNotFoundException e) {
            interfaceC2962.mo6377(e);
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC2961
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final DataSource mo6373() {
        return DataSource.LOCAL;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final InterfaceC2961 m13463() throws Throwable {
        C8031 c8031Mo13462;
        Throwable th;
        boolean zIsExternalStorageLegacy = Environment.isExternalStorageLegacy();
        Cursor cursor = null;
        Context context = this.f22130;
        C8393 c8393 = this.f22127;
        int i = this.f22126;
        int i2 = this.f22122;
        if (zIsExternalStorageLegacy) {
            Uri uri = this.f22123;
            try {
                Cursor cursorQuery = context.getContentResolver().query(uri, f22120, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                            if (TextUtils.isEmpty(string)) {
                                throw new FileNotFoundException("File path was empty in media store for: " + uri);
                            }
                            File file = new File(string);
                            cursorQuery.close();
                            c8031Mo13462 = this.f22128.mo13462(file, i2, i, c8393);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = cursorQuery;
                        if (cursor == null) {
                            throw th;
                        }
                        cursor.close();
                        throw th;
                    }
                }
                throw new FileNotFoundException("Failed to media store entry for: " + uri);
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            int i3 = Build.VERSION.SDK_INT;
            InterfaceC8028 interfaceC8028 = this.f22129;
            Uri requireOriginal = this.f22123;
            if (i3 >= 30) {
                c8031Mo13462 = interfaceC8028.mo13462(requireOriginal, i2, i, c8393);
                break;
            }
            if (AbstractC3064.m6779(requireOriginal)) {
                for (String str : requireOriginal.getPathSegments()) {
                    if (str != null && str.startsWith("picker")) {
                        c8031Mo13462 = interfaceC8028.mo13462(requireOriginal, i2, i, c8393);
                        break;
                    }
                }
            }
            if (context.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0) {
                requireOriginal = MediaStore.setRequireOriginal(requireOriginal);
            }
            c8031Mo13462 = interfaceC8028.mo13462(requireOriginal, i2, i, c8393);
        }
        if (c8031Mo13462 != null) {
            return c8031Mo13462.f22187;
        }
        return null;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC2961
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final void mo6374() {
        InterfaceC2961 interfaceC2961 = this.f22121;
        if (interfaceC2961 != null) {
            interfaceC2961.mo6374();
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC2961
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final Class mo6375() {
        return this.f22124;
    }
}
