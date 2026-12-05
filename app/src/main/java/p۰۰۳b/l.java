package p۰۰۳b;

import B.T;
import B.X;
import B.f0;
import E1.m;
import F2.n;
import G0.C۰۱۷۲l;
import T0.d;
import Y1.k;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.Trace;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.C۰۵۰۸v;
import androidx.lifecycle.E;
import androidx.lifecycle.EnumC۰۵۰۱n;
import androidx.lifecycle.EnumC۰۵۰۲o;
import androidx.lifecycle.F;
import androidx.lifecycle.InterfaceC۰۴۹۷j;
import androidx.lifecycle.InterfaceC۰۵۰۶t;
import androidx.lifecycle.J;
import androidx.lifecycle.P;
import androidx.lifecycle.U;
import androidx.lifecycle.V;
import androidx.lifecycle.r;
import com.youdidking.nightlineng.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import p1.c;
import p۰۰۸d.a;
import p۰۳۴j2.i;
import p۰۳۸l.H;
import p۰۴۵m2.j;
import p۰۴۵m2.x;
import p۰۶۷t2.h;
import p۰۸۱x1.b;
import p۰۸۱x1.e;
import p۰۸۱x1.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class l extends d implements V, InterfaceC۰۴۹۷j, f, F {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final /* synthetic */ int f۷۶۷۰A = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f۷۶۷۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final X f۷۶۷۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final T f۷۶۷۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public U f۷۶۷۴l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final i f۷۶۷۵m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final k f۷۶۷۶n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final AtomicInteger f۷۶۷۷o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final j f۷۶۷۸p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final CopyOnWriteArrayList f۷۶۷۹q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final CopyOnWriteArrayList f۷۶۸۰r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final CopyOnWriteArrayList f۷۶۸۱s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final CopyOnWriteArrayList f۷۶۸۲t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final CopyOnWriteArrayList f۷۶۸۳u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final CopyOnWriteArrayList f۷۶۸۴v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f۷۶۸۵w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f۷۶۸۶x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final k f۷۶۸۷y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final k f۷۶۸۸z;

    public l() {
        a aVar = new a();
        this.f۷۶۷۱i = aVar;
        final m mVar = (m) this;
        this.f۷۶۷۲j = new X(19);
        T t3 = new T(this);
        this.f۷۶۷۳k = t3;
        this.f۷۶۷۵m = new i(mVar);
        this.f۷۶۷۶n = X.k.E(new k(mVar, 2));
        this.f۷۶۷۷o = new AtomicInteger();
        this.f۷۶۷۸p = new j(mVar);
        this.f۷۶۷۹q = new CopyOnWriteArrayList();
        this.f۷۶۸۰r = new CopyOnWriteArrayList();
        this.f۷۶۸۱s = new CopyOnWriteArrayList();
        this.f۷۶۸۲t = new CopyOnWriteArrayList();
        this.f۷۶۸۳u = new CopyOnWriteArrayList();
        this.f۷۶۸۴v = new CopyOnWriteArrayList();
        C۰۵۰۸v r3 = this.f۶۴۹۲h;
        if (r3 == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.".toString());
        }
        final int i3 = 0;
        r3.a(new r() { // from class: b.d
            @Override // androidx.lifecycle.r
            public final void e(InterfaceC۰۵۰۶t r4, EnumC۰۵۰۱n r5) {
                Window window;
                View viewPeekDecorView;
                switch (i3) {
                    case 0:
                        l lVar = mVar;
                        j.f(lVar, "this$0");
                        if (r5 == EnumC۰۵۰۱n.ON_STOP && (window = lVar.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                            viewPeekDecorView.cancelPendingInputEvents();
                            break;
                        }
                        break;
                    default:
                        l lVar2 = mVar;
                        j.f(lVar2, "this$0");
                        if (r5 == EnumC۰۵۰۱n.ON_DESTROY) {
                            lVar2.f۷۶۷۱i.f۷۹۳۳b = null;
                            if (!lVar2.isChangingConfigurations()) {
                                lVar2.d().a();
                            }
                            i iVar = lVar2.f۷۶۷۵m;
                            l lVar3 = iVar.f۷۶۵۹k;
                            lVar3.getWindow().getDecorView().removeCallbacks(iVar);
                            lVar3.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(iVar);
                        }
                        break;
                }
            }
        });
        final int i4 = 1;
        this.f۶۴۹۲h.a(new r() { // from class: b.d
            @Override // androidx.lifecycle.r
            public final void e(InterfaceC۰۵۰۶t r4, EnumC۰۵۰۱n r5) {
                Window window;
                View viewPeekDecorView;
                switch (i4) {
                    case 0:
                        l lVar = mVar;
                        j.f(lVar, "this$0");
                        if (r5 == EnumC۰۵۰۱n.ON_STOP && (window = lVar.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                            viewPeekDecorView.cancelPendingInputEvents();
                            break;
                        }
                        break;
                    default:
                        l lVar2 = mVar;
                        j.f(lVar2, "this$0");
                        if (r5 == EnumC۰۵۰۱n.ON_DESTROY) {
                            lVar2.f۷۶۷۱i.f۷۹۳۳b = null;
                            if (!lVar2.isChangingConfigurations()) {
                                lVar2.d().a();
                            }
                            i iVar = lVar2.f۷۶۷۵m;
                            l lVar3 = iVar.f۷۶۵۹k;
                            lVar3.getWindow().getDecorView().removeCallbacks(iVar);
                            lVar3.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(iVar);
                        }
                        break;
                }
            }
        });
        this.f۶۴۹۲h.a(new b(3, mVar));
        t3.f();
        J.f(this);
        ((e) t3.f۲۱۷d).d("android:support:activity-result", new F(1, mVar));
        p۰۰۸d.b bVar = new p۰۰۸d.b() { // from class: b.e
            @Override // p۰۰۸d.b
            public final void a(Context context) {
                l lVar = mVar;
                j.f(lVar, "this$0");
                j.f(context, "it");
                Bundle bundleA = ((e) lVar.f۷۶۷۳k.f۲۱۷d).a("android:support:activity-result");
                if (bundleA != null) {
                    j jVar = lVar.f۷۶۷۸p;
                    jVar.getClass();
                    ArrayList<Integer> integerArrayList = bundleA.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = bundleA.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList == null || integerArrayList == null) {
                        return;
                    }
                    ArrayList<String> stringArrayList2 = bundleA.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                    if (stringArrayList2 != null) {
                        jVar.f۷۶۶۳d.addAll(stringArrayList2);
                    }
                    Bundle bundle = bundleA.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
                    Bundle bundle2 = jVar.f۷۶۶۶g;
                    if (bundle != null) {
                        bundle2.putAll(bundle);
                    }
                    int size = stringArrayList.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        String str = stringArrayList.get(i5);
                        LinkedHashMap linkedHashMap = jVar.f۷۶۶۱b;
                        boolean zContainsKey = linkedHashMap.containsKey(str);
                        LinkedHashMap linkedHashMap2 = jVar.f۷۶۶۰a;
                        if (zContainsKey) {
                            Integer num = (Integer) linkedHashMap.remove(str);
                            if (!bundle2.containsKey(str)) {
                                x.c(linkedHashMap2).remove(num);
                            }
                        }
                        Integer num2 = integerArrayList.get(i5);
                        j.e(num2, "rcs[i]");
                        int iIntValue = num2.intValue();
                        String str2 = stringArrayList.get(i5);
                        j.e(str2, "keys[i]");
                        String str3 = str2;
                        linkedHashMap2.put(Integer.valueOf(iIntValue), str3);
                        linkedHashMap.put(str3, Integer.valueOf(iIntValue));
                    }
                }
            }
        };
        Context context = aVar.f۷۹۳۳b;
        if (context != null) {
            bVar.a(context);
        }
        aVar.f۷۹۳۲a.add(bVar);
        this.f۷۶۸۷y = X.k.E(new k(mVar, 0));
        this.f۷۶۸۸z = X.k.E(new k(mVar, 3));
    }

    @Override // androidx.lifecycle.InterfaceC۰۴۹۷j
    public final c a() {
        c cVar = new c();
        Application application = getApplication();
        LinkedHashMap linkedHashMap = cVar.f۹۹۹۳a;
        if (application != null) {
            V2.d dVar = P.f۷۴۸۵d;
            Application application2 = getApplication();
            j.e(application2, "application");
            linkedHashMap.put(dVar, application2);
        }
        linkedHashMap.put(J.f۷۴۶۸a, this);
        linkedHashMap.put(J.f۷۴۶۹b, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            linkedHashMap.put(J.f۷۴۷۰c, extras);
        }
        return cVar;
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        h();
        View decorView = getWindow().getDecorView();
        j.e(decorView, "window.decorView");
        this.f۷۶۷۵m.a(decorView);
        super.addContentView(view, layoutParams);
    }

    @Override // p۰۰۳b.F
    public final D b() {
        return (D) this.f۷۶۸۸z.getValue();
    }

    @Override // p۰۸۱x1.f
    public final e c() {
        return (e) this.f۷۶۷۳k.f۲۱۷d;
    }

    @Override // androidx.lifecycle.V
    public final U d() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.".toString());
        }
        if (this.f۷۶۷۴l == null) {
            C۰۵۲۲h r3 = (C۰۵۲۲h) getLastNonConfigurationInstance();
            if (r3 != null) {
                this.f۷۶۷۴l = r3.f۷۶۵۵a;
            }
            if (this.f۷۶۷۴l == null) {
                this.f۷۶۷۴l = new U();
            }
        }
        U u3 = this.f۷۶۷۴l;
        j.c(u3);
        return u3;
    }

    @Override // androidx.lifecycle.InterfaceC۰۵۰۶t
    public final C۰۵۰۸v e() {
        return this.f۶۴۹۲h;
    }

    public final void h() {
        View decorView = getWindow().getDecorView();
        j.e(decorView, "window.decorView");
        J.k(decorView, this);
        View decorView2 = getWindow().getDecorView();
        j.e(decorView2, "window.decorView");
        J.l(decorView2, this);
        View decorView3 = getWindow().getDecorView();
        j.e(decorView3, "window.decorView");
        p۰۶۹u0.a.h(decorView3, this);
        View decorView4 = getWindow().getDecorView();
        j.e(decorView4, "window.decorView");
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        j.e(decorView5, "window.decorView");
        decorView5.setTag(R.id.report_drawn, this);
    }

    public final C۰۱۷۲l i(final X.d dVar, final p۰۱۲e.b bVar) {
        Number number;
        int iIntValue;
        LinkedHashMap linkedHashMap;
        final j jVar = this.f۷۶۷۸p;
        j.f(jVar, "registry");
        final String str = "activity_rq#" + this.f۷۶۷۷o.getAndIncrement();
        j.f(str, "key");
        C۰۵۰۸v r3 = this.f۶۴۹۲h;
        if (!(!(r3.f۷۵۱۷c.compareTo(EnumC۰۵۰۲o.f۷۵۰۹k) >= 0))) {
            throw new IllegalStateException(("LifecycleOwner " + this + " is attempting to register while current state is " + r3.f۷۵۱۷c + ". LifecycleOwners must call register before they are STARTED.").toString());
        }
        LinkedHashMap linkedHashMap2 = jVar.f۷۶۶۱b;
        if (((Integer) linkedHashMap2.get(str)) == null) {
            Iterator it = ((p۰۶۷t2.a) h.l(new i(p۰۱۲e.f.f۸۰۷۰i, new f0()))).iterator();
            do {
                if (!it.hasNext()) {
                    throw new NoSuchElementException("Sequence contains no element matching the predicate.");
                }
                number = (Number) it.next();
                iIntValue = number.intValue();
                linkedHashMap = jVar.f۷۶۶۰a;
            } while (!(!linkedHashMap.containsKey(Integer.valueOf(iIntValue))));
            int iIntValue2 = number.intValue();
            linkedHashMap.put(Integer.valueOf(iIntValue2), str);
            linkedHashMap2.put(str, Integer.valueOf(iIntValue2));
        }
        LinkedHashMap linkedHashMap3 = jVar.f۷۶۶۲c;
        p۰۱۲e.e eVar = (p۰۱۲e.e) linkedHashMap3.get(str);
        if (eVar == null) {
            eVar = new p۰۱۲e.e(r3);
        }
        r rVar = new r() { // from class: e.c
            @Override // androidx.lifecycle.r
            public final void e(InterfaceC۰۵۰۶t r11, EnumC۰۵۰۱n r12) {
                Object objA;
                Integer num;
                Object objA2;
                p۰۰۳b.j jVar2 = jVar;
                j.f(jVar2, "this$0");
                String str2 = str;
                j.f(str2, "$key");
                b bVar2 = bVar;
                j.f(bVar2, "$callback");
                X.d dVar2 = dVar;
                j.f(dVar2, "$contract");
                EnumC۰۵۰۱n r4 = EnumC۰۵۰۱n.ON_START;
                LinkedHashMap linkedHashMap4 = jVar2.f۷۶۶۴e;
                LinkedHashMap linkedHashMap5 = jVar2.f۷۶۶۵f;
                Bundle bundle = jVar2.f۷۶۶۶g;
                if (r4 == r12) {
                    linkedHashMap4.put(str2, new d(dVar2, bVar2));
                    if (linkedHashMap5.containsKey(str2)) {
                        Object obj = linkedHashMap5.get(str2);
                        linkedHashMap5.remove(str2);
                        bVar2.c(obj);
                    }
                    if (Build.VERSION.SDK_INT >= 34) {
                        objA2 = Y0.b.a(bundle, str2, a.class);
                    } else {
                        Parcelable parcelable = bundle.getParcelable(str2);
                        objA2 = a.class.isInstance(parcelable) ? parcelable : null;
                    }
                    a aVar = (a) objA2;
                    if (aVar != null) {
                        bundle.remove(str2);
                        bVar2.c(dVar2.I(aVar.f۸۰۶۱i, aVar.f۸۰۶۰h));
                        return;
                    }
                    return;
                }
                if (EnumC۰۵۰۱n.ON_STOP == r12) {
                    linkedHashMap4.remove(str2);
                    return;
                }
                if (EnumC۰۵۰۱n.ON_DESTROY == r12) {
                    if (!jVar2.f۷۶۶۳d.contains(str2) && (num = (Integer) jVar2.f۷۶۶۱b.remove(str2)) != null) {
                        jVar2.f۷۶۶۰a.remove(num);
                    }
                    linkedHashMap4.remove(str2);
                    if (linkedHashMap5.containsKey(str2)) {
                        Log.w("ActivityResultRegistry", "Dropping pending result for request " + str2 + ": " + linkedHashMap5.get(str2));
                        linkedHashMap5.remove(str2);
                    }
                    if (bundle.containsKey(str2)) {
                        if (Build.VERSION.SDK_INT >= 34) {
                            objA = Y0.b.a(bundle, str2, a.class);
                        } else {
                            Parcelable parcelable2 = bundle.getParcelable(str2);
                            objA = a.class.isInstance(parcelable2) ? parcelable2 : null;
                        }
                        Log.w("ActivityResultRegistry", "Dropping pending result for request " + str2 + ": " + ((a) objA));
                        bundle.remove(str2);
                    }
                    LinkedHashMap linkedHashMap6 = jVar2.f۷۶۶۲c;
                    e eVar2 = (e) linkedHashMap6.get(str2);
                    if (eVar2 != null) {
                        ArrayList arrayList = eVar2.f۸۰۶۹b;
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            eVar2.f۸۰۶۸a.f((r) it2.next());
                        }
                        arrayList.clear();
                        linkedHashMap6.remove(str2);
                    }
                }
            }
        };
        eVar.f۸۰۶۸a.a(rVar);
        eVar.f۸۰۶۹b.add(rVar);
        linkedHashMap3.put(str, eVar);
        return new C۰۱۷۲l(jVar, str, dVar, 9);
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i3, int i4, Intent intent) {
        if (this.f۷۶۷۸p.a(i3, i4, intent)) {
            return;
        }
        super.onActivityResult(i3, i4, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        b().d();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        j.f(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        Iterator it = this.f۷۶۷۹q.iterator();
        while (it.hasNext()) {
            ((Z0.c) it.next()).a(configuration);
        }
    }

    @Override // T0.d, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f۷۶۷۳k.g(bundle);
        a aVar = this.f۷۶۷۱i;
        aVar.getClass();
        aVar.f۷۹۳۳b = this;
        Iterator it = aVar.f۷۹۳۲a.iterator();
        while (it.hasNext()) {
            ((p۰۰۸d.b) it.next()).a(this);
        }
        super.onCreate(bundle);
        int i3 = E.f۷۴۵۵i;
        J.j(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i3, Menu menu) {
        j.f(menu, "menu");
        if (i3 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i3, menu);
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.f۷۶۷۲j.f۲۳۱h).iterator();
        if (!it.hasNext()) {
            return true;
        }
        H.h(it.next());
        throw null;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i3, MenuItem menuItem) {
        j.f(menuItem, "item");
        if (super.onMenuItemSelected(i3, menuItem)) {
            return true;
        }
        if (i3 != 0) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) this.f۷۶۷۲j.f۲۳۱h).iterator();
        if (!it.hasNext()) {
            return false;
        }
        H.h(it.next());
        throw null;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z3) {
        if (this.f۷۶۸۵w) {
            return;
        }
        Iterator it = this.f۷۶۸۲t.iterator();
        while (it.hasNext()) {
            ((Z0.c) it.next()).a(new n(19));
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        j.f(intent, "intent");
        super.onNewIntent(intent);
        Iterator it = this.f۷۶۸۱s.iterator();
        while (it.hasNext()) {
            ((Z0.c) it.next()).a(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i3, Menu menu) {
        j.f(menu, "menu");
        Iterator it = ((CopyOnWriteArrayList) this.f۷۶۷۲j.f۲۳۱h).iterator();
        if (it.hasNext()) {
            H.h(it.next());
            throw null;
        }
        super.onPanelClosed(i3, menu);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z3) {
        if (this.f۷۶۸۶x) {
            return;
        }
        Iterator it = this.f۷۶۸۳u.iterator();
        while (it.hasNext()) {
            ((Z0.c) it.next()).a(new n(20));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i3, View view, Menu menu) {
        j.f(menu, "menu");
        if (i3 != 0) {
            return true;
        }
        super.onPreparePanel(i3, view, menu);
        Iterator it = ((CopyOnWriteArrayList) this.f۷۶۷۲j.f۲۳۱h).iterator();
        if (!it.hasNext()) {
            return true;
        }
        H.h(it.next());
        throw null;
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i3, String[] strArr, int[] iArr) {
        j.f(strArr, "permissions");
        j.f(iArr, "grantResults");
        if (this.f۷۶۷۸p.a(i3, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i3, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        C۰۵۲۲h r3;
        U u3 = this.f۷۶۷۴l;
        if (u3 == null && (r3 = (C۰۵۲۲h) getLastNonConfigurationInstance()) != null) {
            u3 = r3.f۷۶۵۵a;
        }
        if (u3 == null) {
            return null;
        }
        C۰۵۲۲h r4 = new C۰۵۲۲h();
        r4.f۷۶۵۵a = u3;
        return r4;
    }

    @Override // T0.d, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        j.f(bundle, "outState");
        C۰۵۰۸v r3 = this.f۶۴۹۲h;
        if (r3 instanceof C۰۵۰۸v) {
            j.d(r3, "null cannot be cast to non-null type androidx.lifecycle.LifecycleRegistry");
            r3.g(EnumC۰۵۰۲o.f۷۵۰۸j);
        }
        super.onSaveInstanceState(bundle);
        this.f۷۶۷۳k.h(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i3) {
        super.onTrimMemory(i3);
        Iterator it = this.f۷۶۸۰r.iterator();
        while (it.hasNext()) {
            ((Z0.c) it.next()).a(Integer.valueOf(i3));
        }
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.f۷۶۸۴v.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (p۰۳۶k0.c.k0()) {
                Trace.beginSection("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            u uVar = (u) this.f۷۶۷۶n.getValue();
            synchronized (uVar.f۷۶۹۴a) {
                try {
                    uVar.f۷۶۹۵b = true;
                    Iterator it = uVar.f۷۶۹۶c.iterator();
                    while (it.hasNext()) {
                        ((p۰۴۱l2.a) it.next()).invoke();
                    }
                    uVar.f۷۶۹۶c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    @Override // android.app.Activity
    public final void setContentView(int i3) {
        h();
        View decorView = getWindow().getDecorView();
        j.e(decorView, "window.decorView");
        this.f۷۶۷۵m.a(decorView);
        super.setContentView(i3);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i3) {
        j.f(intent, "intent");
        super.startActivityForResult(intent, i3);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i3, Intent intent, int i4, int i5, int i6) throws IntentSender.SendIntentException {
        j.f(intentSender, "intent");
        super.startIntentSenderForResult(intentSender, i3, intent, i4, i5, i6);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        h();
        View decorView = getWindow().getDecorView();
        j.e(decorView, "window.decorView");
        this.f۷۶۷۵m.a(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i3, Bundle bundle) {
        j.f(intent, "intent");
        super.startActivityForResult(intent, i3, bundle);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i3, Intent intent, int i4, int i5, int i6, Bundle bundle) throws IntentSender.SendIntentException {
        j.f(intentSender, "intent");
        super.startIntentSenderForResult(intentSender, i3, intent, i4, i5, i6, bundle);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z3, Configuration configuration) {
        j.f(configuration, "newConfig");
        this.f۷۶۸۵w = true;
        try {
            super.onMultiWindowModeChanged(z3, configuration);
            this.f۷۶۸۵w = false;
            Iterator it = this.f۷۶۸۲t.iterator();
            while (it.hasNext()) {
                ((Z0.c) it.next()).a(new n(19));
            }
        } catch (Throwable th) {
            this.f۷۶۸۵w = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z3, Configuration configuration) {
        j.f(configuration, "newConfig");
        this.f۷۶۸۶x = true;
        try {
            super.onPictureInPictureModeChanged(z3, configuration);
            this.f۷۶۸۶x = false;
            Iterator it = this.f۷۶۸۳u.iterator();
            while (it.hasNext()) {
                ((Z0.c) it.next()).a(new n(20));
            }
        } catch (Throwable th) {
            this.f۷۶۸۶x = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        h();
        View decorView = getWindow().getDecorView();
        j.e(decorView, "window.decorView");
        this.f۷۶۷۵m.a(decorView);
        super.setContentView(view, layoutParams);
    }
}
