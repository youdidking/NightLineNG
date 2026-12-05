package p۰۷۰u1;

import K1.h;
import android.content.res.AssetManager;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f۱۱۵۶۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f۱۱۵۶۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f۱۱۵۶۳c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f۱۱۵۶۴d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f۱۱۵۶۵e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f۱۱۵۶۶f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b[] f۱۱۵۶۷g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f۱۱۵۶۸h;

    public a(AssetManager assetManager, Executor executor, c cVar, String str, File file) {
        this.f۱۱۵۶۱a = executor;
        this.f۱۱۵۶۲b = cVar;
        this.f۱۱۵۶۵e = str;
        this.f۱۱۵۶۴d = file;
        int i3 = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i3 <= 34) {
            switch (i3) {
                case 24:
                case 25:
                    bArr = d.f۱۱۵۸۵h;
                    break;
                case 26:
                    bArr = d.f۱۱۵۸۴g;
                    break;
                case 27:
                    bArr = d.f۱۱۵۸۳f;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = d.f۱۱۵۸۲e;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = d.f۱۱۵۸۱d;
                    break;
            }
        }
        this.f۱۱۵۶۳c = bArr;
    }

    public final FileInputStream a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e3) {
            String message = e3.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f۱۱۵۶۲b.f();
            }
            return null;
        }
    }

    public final void b(int i3, Serializable serializable) {
        this.f۱۱۵۶۱a.execute(new h(this, i3, serializable, 2));
    }
}
