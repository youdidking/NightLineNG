package p۰۴۰l1;

import V2.d;
import Z0.a;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.inputmethod.EditorInfo;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p۰۳۱j.C۰۵۹۱f;
import p۰۴۴m1.b;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object f۸۸۷۵j = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile i f۸۸۷۶k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantReadWriteLock f۸۸۷۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C۰۵۹۱f f۸۸۷۸b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f۸۸۷۹c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f۸۸۸۰d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f۸۸۸۱e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f۸۸۸۲f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f۸۸۸۳g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f۸۸۸۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d f۸۸۸۵i;

    public i(r rVar) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f۸۸۷۷a = reentrantReadWriteLock;
        this.f۸۸۷۹c = 3;
        h hVar = rVar.f۸۹۱۰a;
        this.f۸۸۸۲f = hVar;
        int i3 = rVar.f۸۹۱۱b;
        this.f۸۸۸۴h = i3;
        this.f۸۸۸۵i = rVar.f۸۹۱۲c;
        this.f۸۸۸۰d = new Handler(Looper.getMainLooper());
        this.f۸۸۷۸b = new C۰۵۹۱f();
        this.f۸۸۸۳g = new d(19);
        f fVar = new f(this);
        this.f۸۸۸۱e = fVar;
        reentrantReadWriteLock.writeLock().lock();
        if (i3 == 0) {
            try {
                this.f۸۸۷۹c = 0;
            } catch (Throwable th) {
                this.f۸۸۷۷a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            try {
                hVar.a(new e(fVar));
            } catch (Throwable th2) {
                e(th2);
            }
        }
    }

    public static i a() {
        i iVar;
        synchronized (f۸۸۷۵j) {
            try {
                iVar = f۸۸۷۶k;
                if (!(iVar != null)) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iVar;
    }

    public static boolean c() {
        return f۸۸۷۶k != null;
    }

    public final int b() {
        this.f۸۸۷۷a.readLock().lock();
        try {
            return this.f۸۸۷۹c;
        } finally {
            this.f۸۸۷۷a.readLock().unlock();
        }
    }

    public final void d() {
        if (!(this.f۸۸۸۴h == 1)) {
            throw new IllegalStateException("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        }
        if (b() == 1) {
            return;
        }
        this.f۸۸۷۷a.writeLock().lock();
        try {
            if (this.f۸۸۷۹c == 0) {
                this.f۸۸۷۷a.writeLock().unlock();
                return;
            }
            this.f۸۸۷۹c = 0;
            this.f۸۸۷۷a.writeLock().unlock();
            f fVar = this.f۸۸۸۱e;
            i iVar = fVar.f۸۸۷۲a;
            try {
                iVar.f۸۸۸۲f.a(new e(fVar));
            } catch (Throwable th) {
                iVar.e(th);
            }
        } catch (Throwable th2) {
            this.f۸۸۷۷a.writeLock().unlock();
            throw th2;
        }
    }

    public final void e(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f۸۸۷۷a.writeLock().lock();
        try {
            this.f۸۸۷۹c = 2;
            arrayList.addAll(this.f۸۸۷۸b);
            this.f۸۸۷۸b.clear();
            this.f۸۸۷۷a.writeLock().unlock();
            this.f۸۸۸۰d.post(new a(arrayList, this.f۸۸۷۹c, th));
        } catch (Throwable th2) {
            this.f۸۸۷۷a.writeLock().unlock();
            throw th2;
        }
    }

    public final void f() {
        ArrayList arrayList = new ArrayList();
        this.f۸۸۷۷a.writeLock().lock();
        try {
            this.f۸۸۷۹c = 1;
            arrayList.addAll(this.f۸۸۷۸b);
            this.f۸۸۷۸b.clear();
            this.f۸۸۷۷a.writeLock().unlock();
            this.f۸۸۸۰d.post(new a(arrayList, this.f۸۸۷۹c, null));
        } catch (Throwable th) {
            this.f۸۸۷۷a.writeLock().unlock();
            throw th;
        }
    }

    public final void g(EditorInfo editorInfo) {
        if (b() != 1 || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        f fVar = this.f۸۸۸۱e;
        fVar.getClass();
        Bundle bundle = editorInfo.extras;
        b bVar = (b) fVar.f۸۸۷۴c.f۳۳۳۵j;
        int iA = bVar.a(4);
        bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iA != 0 ? ((ByteBuffer) bVar.f۷۰۰۴k).getInt(iA + bVar.f۷۰۰۱h) : 0);
        Bundle bundle2 = editorInfo.extras;
        fVar.f۸۸۷۲a.getClass();
        bundle2.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
    }
}
