package p۰۶۵t0;

import B2.p;
import D2.d;
import android.os.Looper;
import android.view.Choreographer;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import io.nekohasekai.libbox.Libbox;
import p۰۳۳j1.i;
import p۰۴۱l2.a;
import p۰۴۵m2.k;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.F;

/* JADX INFO: loaded from: classes.dex */
public final class N extends k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۱۳۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final N f۱۱۱۱۸j = new N(0, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final N f۱۱۱۱۹k = new N(0, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final N f۱۱۱۲۰l = new N(0, 2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final N f۱۱۱۲۱m = new N(0, 3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final N f۱۱۱۲۲n = new N(0, 4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final N f۱۱۱۲۳o = new N(0, 5);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final N f۱۱۱۲۴p = new N(0, 6);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final N f۱۱۱۲۵q = new N(0, 7);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final N f۱۱۱۲۶r = new N(0, 8);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final N f۱۱۱۲۷s = new N(0, 9);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final N f۱۱۱۲۸t = new N(0, 10);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final N f۱۱۱۲۹u = new N(0, 11);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final N f۱۱۱۳۰v = new N(0, 12);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final N f۱۱۱۳۱w = new N(0, 13);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final N f۱۱۱۳۲x = new N(0, 14);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final N f۱۱۱۳۳y = new N(0, 15);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final N f۱۱۱۳۴z = new N(0, 16);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final N f۱۱۱۰۷A = new N(0, 17);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final N f۱۱۱۰۸B = new N(0, 18);
    public static final N C = new N(0, 19);

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final N f۱۱۱۰۹D = new N(0, 20);

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final N f۱۱۱۱۰E = new N(0, 21);

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final N f۱۱۱۱۱F = new N(0, 22);

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final N f۱۱۱۱۲G = new N(0, 23);

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final N f۱۱۱۱۳H = new N(0, 24);

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final N f۱۱۱۱۴I = new N(0, 25);

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final N f۱۱۱۱۵J = new N(0, 26);

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final N f۱۱۱۱۶K = new N(0, 27);

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final N f۱۱۱۱۷L = new N(0, 28);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ N(int i3, int i4) {
        super(i3);
        this.f۱۱۱۳۵i = i4;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        Choreographer choreographer;
        switch (this.f۱۱۱۳۵i) {
            case 0:
                AndroidCompositionLocals_androidKt.b("LocalConfiguration");
                throw null;
            case 1:
                AndroidCompositionLocals_androidKt.b("LocalContext");
                throw null;
            case 2:
                AndroidCompositionLocals_androidKt.b("LocalImageVectorCache");
                throw null;
            case 3:
                AndroidCompositionLocals_androidKt.b("LocalResourceIdCache");
                throw null;
            case 4:
                AndroidCompositionLocals_androidKt.b("LocalSavedStateRegistryOwner");
                throw null;
            case 5:
                AndroidCompositionLocals_androidKt.b("LocalView");
                throw null;
            case i.STRING_SET_FIELD_NUMBER /* 6 */:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    choreographer = Choreographer.getInstance();
                } else {
                    d dVar = F.f۱۱۶۷۶a;
                    choreographer = (Choreographer) AbstractC۰۸۸۳z.u(p.f۶۲۸a, new V(2, null));
                }
                X x3 = new X(choreographer, Y0.d.r(Looper.getMainLooper()));
                return X.k.I(x3, x3.f۱۱۱۹۰s);
            case i.DOUBLE_FIELD_NUMBER /* 7 */:
            case i.BYTES_FIELD_NUMBER /* 8 */:
                return null;
            case 9:
                AbstractC۰۸۲۷j0.b("LocalAutofillTree");
                throw null;
            case 10:
                AbstractC۰۸۲۷j0.b("LocalClipboardManager");
                throw null;
            case 11:
                AbstractC۰۸۲۷j0.b("LocalDensity");
                throw null;
            case 12:
                AbstractC۰۸۲۷j0.b("LocalFocusManager");
                throw null;
            case 13:
                AbstractC۰۸۲۷j0.b("LocalFontFamilyResolver");
                throw null;
            case 14:
                AbstractC۰۸۲۷j0.b("LocalFontLoader");
                throw null;
            case 15:
                AbstractC۰۸۲۷j0.b("LocalGraphicsContext");
                throw null;
            case 16:
                AbstractC۰۸۲۷j0.b("LocalHapticFeedback");
                throw null;
            case 17:
                AbstractC۰۸۲۷j0.b("LocalInputManager");
                throw null;
            case 18:
                AbstractC۰۸۲۷j0.b("LocalLayoutDirection");
                throw null;
            case 19:
                return null;
            case Libbox.NetworkQualityDefaultMaxRuntimeSeconds /* 20 */:
                return Boolean.FALSE;
            case 21:
            case 22:
                return null;
            case 23:
                AbstractC۰۸۲۷j0.b("LocalTextToolbar");
                throw null;
            case 24:
                AbstractC۰۸۲۷j0.b("LocalUriHandler");
                throw null;
            case 25:
                AbstractC۰۸۲۷j0.b("LocalViewConfiguration");
                throw null;
            case 26:
                AbstractC۰۸۲۷j0.b("LocalWindowInfo");
                throw null;
            case 27:
                return Boolean.FALSE;
            default:
                return null;
        }
    }
}
