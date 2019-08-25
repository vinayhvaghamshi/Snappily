package com.rd.dooo.newww;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.animation.Animator.AnimatorListener;
import android.animation.ValueAnimator.AnimatorUpdateListener;

import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

public abstract class doo extends ValueAnimator {
    private final Set<AnimatorUpdateListener> This = new CopyOnWriteArraySet();
    private final Set<AnimatorListener> thing = new CopyOnWriteArraySet();

    public doo() {
    }

    public long getStartDelay() {
        throw new UnsupportedOperationException("LottieAnimator does not support getStartDelay.");
    }

    public void setStartDelay(long var1) {
        throw new UnsupportedOperationException("LottieAnimator does not support setStartDelay.");
    }

    public ValueAnimator setDuration(long var1) {
        throw new UnsupportedOperationException("LottieAnimator does not support setDuration.");
    }

    public void setInterpolator(TimeInterpolator var1) {
        throw new UnsupportedOperationException("LottieAnimator does not support setInterpolator.");
    }

    public void addUpdateListener(AnimatorUpdateListener var1) {
        this.This.add(var1);
    }

    public void removeUpdateListener(AnimatorUpdateListener var1) {
        this.This.remove(var1);
    }

    public void removeAllUpdateListeners() {
        this.This.clear();
    }

    public void addListener(AnimatorListener var1) {
        this.thing.add(var1);
    }

    public void removeListener(AnimatorListener var1) {
        this.thing.remove(var1);
    }

    public void removeAllListeners() {
        this.thing.clear();
    }

    void This() {
        Iterator var1 = this.thing.iterator();

        while (var1.hasNext()) {
            AnimatorListener var2 = (AnimatorListener) var1.next();
            var2.onAnimationRepeat(this);
        }

    }

    void This(boolean var1) {
        Iterator var2 = this.thing.iterator();

        while (var2.hasNext()) {
            AnimatorListener var3 = (AnimatorListener) var2.next();
            var3.onAnimationEnd(this);
        }

    }

    void thing() {
        Iterator var1 = this.thing.iterator();

        while (var1.hasNext()) {
            AnimatorListener var2 = (AnimatorListener) var1.next();
            var2.onAnimationCancel(this);
        }

    }

    void of() {
        Iterator var1 = this.This.iterator();

        while (var1.hasNext()) {
            AnimatorUpdateListener var2 = (AnimatorUpdateListener) var1.next();
            var2.onAnimationUpdate(this);
        }

    }
}
