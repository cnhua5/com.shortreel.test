package com.kwai.network.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class xk {

    @NonNull
    public final nl a;

    @Nullable
    public final in b;
    public GestureDetector c;

    @Nullable
    public b d;

    @Nullable
    public c e;

    @NonNull
    public final List<d> f = new ArrayList();

    public class a extends GestureDetector {
        public final /* synthetic */ vk a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(xk xkVar, Context context, GestureDetector.OnGestureListener onGestureListener, vk vkVar) {
            super(context, onGestureListener);
            this.a = vkVar;
        }

        @Override // android.view.GestureDetector
        public boolean onTouchEvent(MotionEvent motionEvent) {
            this.a.a(motionEvent);
            return super.onTouchEvent(motionEvent);
        }
    }

    public interface b {
    }

    public interface c {
        default void a(boolean z) {
        }

        default void b(boolean z) {
        }
    }

    public interface d {
        void a();

        void b();

        void c();

        void d();
    }

    public interface e {
    }

    public xk(@NonNull nl nlVar, @Nullable in inVar) {
        this.a = nlVar;
        this.b = inVar;
    }

    public void a(@Nullable d dVar) {
        if (dVar != null) {
            this.f.add(dVar);
        }
    }

    public /* synthetic */ boolean a(View view, MotionEvent motionEvent) {
        this.c.onTouchEvent(motionEvent);
        return true;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void a(@NonNull View view, vk vkVar) {
        vkVar.e = this.a;
        vkVar.a = null;
        vkVar.c = this.e;
        vkVar.b = this.d;
        vkVar.d.addAll(this.f);
        this.c = new a(this, this.a.b, vkVar, vkVar);
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.kwai.network.a.o0O0OƱo0O0OĦƱ
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f13208oOOoooOOoo.a(view2, motionEvent);
            }
        });
    }

    public void a(@NonNull View view) {
        vk vkVar = new vk();
        vkVar.g = this.b;
        a(view, vkVar);
    }
}
