package com.rd.recorder;

class classs {
    private static int This = 30000;
    private static long thing = 0L;

    static void This() {
        thing = System.currentTimeMillis();
    }

    static int thing() {
        return This;
    }

    static int of() {
        if (System.currentTimeMillis() - thing < (long) This) {
            iff.would().madness();
            return 1;
        } else {
            iff.would().there();
            return 0;
        }
    }
}
