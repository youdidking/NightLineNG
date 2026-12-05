package V2;

import N0.k;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.EnumC۰۵۰۲o;
import c2.h;
import java.io.Serializable;
import java.util.UUID;
import p۰۰۱a0.G;
import p۰۰۱a0.I;
import p۰۰۱a0.O;
import p۰۳۳j1.i;
import p۰۴۵m2.j;
import s1.o;
import s1.u;

/* JADX INFO: loaded from: classes.dex */
public class d implements O, h, p۰۷۰u1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static d f۶۶۱۶i;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۶۶۱۷h;

    public /* synthetic */ d(int i3) {
        this.f۶۶۱۷h = i3;
    }

    public static s1.h a(Context context, u uVar, Bundle bundle, EnumC۰۵۰۲o r12, o oVar) {
        String string = UUID.randomUUID().toString();
        j.e(string, "randomUUID().toString()");
        j.f(uVar, "destination");
        j.f(r12, "hostLifecycleState");
        return new s1.h(context, uVar, bundle, r12, oVar, string, null);
    }

    @Override // p۰۰۱a0.O
    public I b(long j3, k kVar, N0.b bVar) {
        return new G(X.k.g(0L, j3));
    }

    @Override // p۰۷۰u1.c
    public void c(int i3, Serializable serializable) {
        String str;
        switch (this.f۶۶۱۷h) {
            case 25:
                break;
            default:
                switch (i3) {
                    case 1:
                        str = "RESULT_INSTALL_SUCCESS";
                        break;
                    case 2:
                        str = "RESULT_ALREADY_INSTALLED";
                        break;
                    case 3:
                        str = "RESULT_UNSUPPORTED_ART_VERSION";
                        break;
                    case 4:
                        str = "RESULT_NOT_WRITABLE";
                        break;
                    case 5:
                        str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                        break;
                    case i.STRING_SET_FIELD_NUMBER /* 6 */:
                        str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                        break;
                    case i.DOUBLE_FIELD_NUMBER /* 7 */:
                        str = "RESULT_IO_EXCEPTION";
                        break;
                    case i.BYTES_FIELD_NUMBER /* 8 */:
                        str = "RESULT_PARSE_EXCEPTION";
                        break;
                    case 9:
                    default:
                        str = "";
                        break;
                    case 10:
                        str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                        break;
                    case 11:
                        str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                        break;
                }
                if (i3 == 6 || i3 == 7 || i3 == 8) {
                    Log.e("ProfileInstaller", str, (Throwable) serializable);
                } else {
                    Log.d("ProfileInstaller", str);
                }
                break;
        }
    }

    public Signature[] d(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    public boolean e(CharSequence charSequence) {
        return false;
    }

    @Override // p۰۷۰u1.c
    public void f() {
        switch (this.f۶۶۱۷h) {
            case 25:
                break;
            default:
                Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
                break;
        }
    }

    public String toString() {
        switch (this.f۶۶۱۷h) {
            case i.STRING_SET_FIELD_NUMBER /* 6 */:
                return "RectangleShape";
            default:
                return super.toString();
        }
    }

    private final void g() {
    }

    private final void h(int i3, Serializable serializable) {
    }
}
