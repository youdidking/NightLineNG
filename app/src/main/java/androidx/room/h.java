package androidx.room;

import android.content.Context;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import p۰۳۸l.H;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f۷۵۶۸a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f۷۵۶۹b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final V2.d f۷۵۷۰c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f۷۵۷۱d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f۷۵۷۲e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f۷۵۷۳f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Executor f۷۵۷۴g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f۷۵۷۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Set f۷۵۷۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f۷۵۷۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f۷۵۷۸k;

    public h(Context context, V2.d dVar, t tVar, ArrayList arrayList, int i3, LinkedHashSet linkedHashSet, ArrayList arrayList2, ArrayList arrayList3) {
        p۰۲۴h.a aVar = p۰۲۴h.b.f۸۴۶۹c;
        p۰۴۵m2.j.f(context, "context");
        p۰۴۵m2.j.f(tVar, "migrationContainer");
        H.e(i3, "journalMode");
        this.f۷۵۶۸a = context;
        this.f۷۵۶۹b = "nightline.db";
        this.f۷۵۷۰c = dVar;
        this.f۷۵۷۱d = tVar;
        this.f۷۵۷۲e = arrayList;
        this.f۷۵۷۳f = i3;
        this.f۷۵۷۴g = aVar;
        this.f۷۵۷۵h = true;
        this.f۷۵۷۶i = linkedHashSet;
        this.f۷۵۷۷j = arrayList2;
        this.f۷۵۷۸k = arrayList3;
    }
}
