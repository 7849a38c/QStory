package p342;

import android.content.Context;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationManager;
import android.os.Handler;
import android.os.Looper;
import com.bumptech.glide.AbstractC3056;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.internal.Ref$ObjectRef;
import net.bytebuddy.jar.asm.signature.SignatureVisitor;
import p162.AbstractC7648;

/* JADX INFO: renamed from: 飘花落叶言苏哲世子楪兰.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8813 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final Handler f24800 = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static boolean m14457(Context context) {
        Object systemService = context.getSystemService(AbstractC3056.m6668(-3540416486116183731L));
        AbstractC3056.m6668(-3540718997842710195L);
        systemService.getClass();
        LocationManager locationManager = (LocationManager) systemService;
        return locationManager.isProviderEnabled(AbstractC3056.m6668(-3540719229770944179L)) || locationManager.isProviderEnabled(AbstractC3056.m6668(-3540719212591074995L));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static String m14458(Context context, Location location) throws IOException {
        List<Address> fromLocation = new Geocoder(context, Locale.getDefault()).getFromLocation(location.getLatitude(), location.getLongitude(), 1);
        if (fromLocation == null || fromLocation.isEmpty()) {
            return AbstractC3056.m6668(-3540498958078201523L);
        }
        Address address = fromLocation.get(0);
        return address.getCountryName() + SignatureVisitor.SUPER + address.getAddressLine(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final Location m14459(LocationManager locationManager, String str, long j) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        C8814 c8814 = new C8814(ref$ObjectRef, countDownLatch);
        try {
            try {
                locationManager.requestLocationUpdates(str, 0L, 0.0f, c8814);
                boolean zAwait = countDownLatch.await(j, TimeUnit.MILLISECONDS);
                locationManager.removeUpdates(c8814);
                if (zAwait) {
                    return (Location) ref$ObjectRef.element;
                }
                return null;
            } catch (Exception unused) {
                return null;
            }
            return null;
        } catch (Exception unused2) {
            locationManager.removeUpdates(c8814);
            return null;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static String m14460(Context context) {
        int iM12878 = AbstractC7648.m12878(context, AbstractC3056.m6668(-3540719178231336627L));
        int iM128782 = AbstractC7648.m12878(context, AbstractC3056.m6668(-3540719556188458675L));
        if ((iM12878 != 0 && iM128782 != 0) || !m14457(context)) {
            return AbstractC3056.m6668(-3540498958078201523L);
        }
        Object systemService = context.getSystemService(AbstractC3056.m6668(-3540416486116183731L));
        AbstractC3056.m6668(-3540718997842710195L);
        systemService.getClass();
        LocationManager locationManager = (LocationManager) systemService;
        if (locationManager.isProviderEnabled(AbstractC3056.m6668(-3540719229770944179L))) {
            try {
                Location locationM14459 = m14459(locationManager, AbstractC3056.m6668(-3540719229770944179L), 15000L);
                if (locationM14459 != null) {
                    return m14458(context, locationM14459);
                }
            } catch (TimeoutException unused) {
            }
        }
        if (locationManager.isProviderEnabled(AbstractC3056.m6668(-3540719212591074995L))) {
            try {
                Location locationM144592 = m14459(locationManager, AbstractC3056.m6668(-3540719212591074995L), 5000L);
                if (locationM144592 != null) {
                    return m14458(context, locationM144592);
                }
            } catch (TimeoutException unused2) {
            }
        }
        return AbstractC3056.m6668(-3540498958078201523L);
    }
}
