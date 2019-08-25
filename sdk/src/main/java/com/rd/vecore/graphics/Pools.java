package com.rd.vecore.graphics;

final class Pools {
    public static class SynchronizedPool<T> extends Pools.SimplePool<T> {
        private final Object This = new Object();

        public SynchronizedPool(int var1) {
            super(var1);
        }

        public T acquire() {
            synchronized(this.This) {
                return super.acquire();
            }
        }

        public boolean release(T var1) {
            synchronized(this.This) {
                return super.release(var1);
            }
        }
    }

    public static class SimplePool<T> implements Pools.Pool<T> {
        private final Object[] This;
        private int thing;

        public SimplePool(int var1) {
            if (var1 <= 0) {
                throw new IllegalArgumentException("The max pool size must be > 0");
            } else {
                this.This = new Object[var1];
            }
        }

        public T acquire() {
            if (this.thing > 0) {
                int var1 = this.thing - 1;
                Object var2 = this.This[var1];
                this.This[var1] = null;
                --this.thing;
                return (T) var2;
            } else {
                return null;
            }
        }

        public boolean release(T var1) {
            if (this.This(var1)) {
                throw new IllegalStateException("Already in the pool!");
            } else if (this.thing < this.This.length) {
                this.This[this.thing] = var1;
                ++this.thing;
                return true;
            } else {
                return false;
            }
        }

        private boolean This(T var1) {
            for(int var2 = 0; var2 < this.thing; ++var2) {
                if (this.This[var2] == var1) {
                    return true;
                }
            }

            return false;
        }
    }

    public interface Pool<T> {
        T acquire();

        boolean release(T var1);
    }
}
