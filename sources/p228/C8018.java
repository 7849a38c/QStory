package p228;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import androidx.core.util.InterfaceC2186;
import com.bumptech.glide.load.data.C2972;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p167.C7707;
import p221.C7971;
import p235.C8083;
import p286.C8393;
import p286.InterfaceC8389;

/* JADX INFO: renamed from: 飘花落叶言楪世子哲兰苏.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8018 implements InterfaceC8028 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final Object f22155;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Object f22156;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f22157;

    public C8018(Context context, C7707 c7707) {
        this.f22157 = 1;
        this.f22156 = context.getApplicationContext();
        this.f22155 = c7707;
    }

    public String toString() {
        switch (this.f22157) {
            case 2:
                return "MultiModelLoader{modelLoaders=" + Arrays.toString(((ArrayList) this.f22156).toArray()) + '}';
            default:
                return super.toString();
        }
    }

    @Override // p228.InterfaceC8028
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final boolean mo13461(Object obj) {
        int i = this.f22157;
        Object obj2 = this.f22156;
        switch (i) {
            case 0:
                Uri uri = (Uri) obj;
                if ("file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0))) {
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                Iterator it = ((ArrayList) obj2).iterator();
                while (it.hasNext()) {
                    if (((InterfaceC8028) it.next()).mo13461(obj)) {
                        break;
                    }
                }
                break;
            case 3:
                break;
            default:
                Uri uri2 = (Uri) obj;
                if ("android.resource".equals(uri2.getScheme()) && ((Context) obj2).getPackageName().equals(uri2.getAuthority())) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // p228.InterfaceC8028
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final C8031 mo13462(Object obj, int i, int i2, C8393 c8393) {
        C2972 c2972;
        C8031 c8031Mo13462;
        Uri uri;
        int i3 = this.f22157;
        C8031 c8031Mo134622 = null;
        Object obj2 = this.f22156;
        Object obj3 = this.f22155;
        switch (i3) {
            case 0:
                Uri uri2 = (Uri) obj;
                String strSubstring = uri2.toString().substring(22);
                C7971 c7971 = new C7971(uri2);
                AssetManager assetManager = (AssetManager) obj2;
                switch (((C8019) obj3).f22159) {
                    case 0:
                        c2972 = new C2972(assetManager, strSubstring, 0);
                        break;
                    default:
                        c2972 = new C2972(assetManager, strSubstring, 1);
                        break;
                }
                return new C8031(c7971, c2972);
            case 1:
                Integer num = (Integer) obj;
                Resources.Theme theme = (Resources.Theme) c8393.m13945(C8083.f22313);
                return new C8031(new C7971(num), new C8015(theme, theme != null ? theme.getResources() : ((Context) obj2).getResources(), (C7707) obj3, num.intValue()));
            case 2:
                ArrayList arrayList = (ArrayList) obj2;
                int size = arrayList.size();
                ArrayList arrayList2 = new ArrayList(size);
                InterfaceC8389 interfaceC8389 = null;
                for (int i4 = 0; i4 < size; i4++) {
                    InterfaceC8028 interfaceC8028 = (InterfaceC8028) arrayList.get(i4);
                    if (interfaceC8028.mo13461(obj) && (c8031Mo13462 = interfaceC8028.mo13462(obj, i, i2, c8393)) != null) {
                        interfaceC8389 = c8031Mo13462.f22189;
                        arrayList2.add(c8031Mo13462.f22187);
                    }
                }
                if (arrayList2.isEmpty() || interfaceC8389 == null) {
                    return null;
                }
                return new C8031(interfaceC8389, new C8024(arrayList2, (InterfaceC2186) obj3));
            case 3:
                Integer num2 = (Integer) obj;
                try {
                    uri = Uri.parse("android.resource://" + ((Resources) obj3).getResourcePackageName(num2.intValue()) + '/' + num2);
                    break;
                } catch (Resources.NotFoundException e) {
                    if (Log.isLoggable("ResourceLoader", 5)) {
                        Log.w("ResourceLoader", "Received invalid resource id: " + num2, e);
                    }
                    uri = null;
                }
                if (uri == null) {
                    return null;
                }
                return ((InterfaceC8028) obj2).mo13462(uri, i, i2, c8393);
            default:
                Uri uri3 = (Uri) obj;
                InterfaceC8028 interfaceC80282 = (InterfaceC8028) obj3;
                List<String> pathSegments = uri3.getPathSegments();
                if (pathSegments.size() == 1) {
                    try {
                        int i5 = Integer.parseInt(uri3.getPathSegments().get(0));
                        if (i5 != 0) {
                            c8031Mo134622 = interfaceC80282.mo13462(Integer.valueOf(i5), i, i2, c8393);
                        } else if (Log.isLoggable("ResourceUriLoader", 5)) {
                            Log.w("ResourceUriLoader", "Failed to parse a valid non-0 resource id from: " + uri3);
                        }
                        return c8031Mo134622;
                    } catch (NumberFormatException e2) {
                        if (!Log.isLoggable("ResourceUriLoader", 5)) {
                            return c8031Mo134622;
                        }
                        Log.w("ResourceUriLoader", "Failed to parse resource id from: " + uri3, e2);
                        return c8031Mo134622;
                    }
                }
                if (pathSegments.size() != 2) {
                    if (!Log.isLoggable("ResourceUriLoader", 5)) {
                        return null;
                    }
                    Log.w("ResourceUriLoader", "Failed to parse resource uri: " + uri3);
                    return null;
                }
                List<String> pathSegments2 = uri3.getPathSegments();
                Context context = (Context) obj2;
                int identifier = context.getResources().getIdentifier(pathSegments2.get(1), pathSegments2.get(0), context.getPackageName());
                if (identifier != 0) {
                    return interfaceC80282.mo13462(Integer.valueOf(identifier), i, i2, c8393);
                }
                if (!Log.isLoggable("ResourceUriLoader", 5)) {
                    return null;
                }
                Log.w("ResourceUriLoader", "Failed to find resource id for: " + uri3);
                return null;
        }
    }

    public C8018(Resources resources, InterfaceC8028 interfaceC8028) {
        this.f22157 = 3;
        this.f22155 = resources;
        this.f22156 = interfaceC8028;
    }

    public /* synthetic */ C8018(Object obj, int i, Object obj2) {
        this.f22157 = i;
        this.f22156 = obj;
        this.f22155 = obj2;
    }

    public C8018(Context context, InterfaceC8028 interfaceC8028) {
        this.f22157 = 4;
        this.f22156 = context.getApplicationContext();
        this.f22155 = interfaceC8028;
    }
}
