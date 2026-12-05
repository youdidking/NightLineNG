package p۰۱۶f;

import X.d;
import android.content.Context;
import android.content.Intent;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۸۰۷۹a;

    public /* synthetic */ a(int i3) {
        this.f۸۰۷۹a = i3;
    }

    @Override // X.d
    public void B(Context context, Object obj) {
        switch (this.f۸۰۷۹a) {
            case 0:
                j.f(context, "context");
                j.f((String[]) obj, "input");
                break;
            default:
                super.B(context, obj);
                break;
        }
    }

    @Override // X.d
    public final Object I(Intent intent, int i3) {
        switch (this.f۸۰۷۹a) {
            case 0:
                if (i3 != -1) {
                    intent = null;
                }
                if (intent != null) {
                    return intent.getData();
                }
                return null;
            default:
                return new p۰۱۲e.a(intent, i3);
        }
    }

    @Override // X.d
    public final Intent t(Context context, Object obj) {
        switch (this.f۸۰۷۹a) {
            case 0:
                String[] strArr = (String[]) obj;
                j.f(context, "context");
                j.f(strArr, "input");
                Intent type = new Intent("android.intent.action.OPEN_DOCUMENT").putExtra("android.intent.extra.MIME_TYPES", strArr).setType("*/*");
                j.e(type, "Intent(Intent.ACTION_OPE…          .setType(\"*/*\")");
                return type;
            default:
                Intent intent = (Intent) obj;
                j.f(context, "context");
                j.f(intent, "input");
                return intent;
        }
    }
}
