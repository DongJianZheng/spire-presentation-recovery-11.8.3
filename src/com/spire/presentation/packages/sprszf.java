/*
 * Decompiled with CFR 0.152.
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprpxe;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class sprszf {
    public static final int spr_u203C_ = 255;
    public static final byte[] spr_u201D_;
    public static final byte[][] spr_u2031_;

    private static /* synthetic */ short spr_u2594__u2242_(short arg0) {
        int n = arg0 << 1;
        return (short)((n ^= (arg0 >>> 1) * 7) & 0xFF);
    }

    static {
        long l;
        int n;
        spr_u2031_ = new byte[256][256];
        spr_u201D_ = new byte[256];
        long l2 = 0x101010101010101L;
        int n2 = n = 1;
        while (n2 <= 255) {
            int n3;
            l = 506097522914230528L;
            int n4 = n3 = 0;
            while (n4 < 256) {
                sprpxe.spr_u233E__u2021_((long)sprszf.spr_u250A__u2242_(l2, l), (byte[])spr_u2031_[n], (int)n3);
                l += 0x808080808080808L;
                n4 = n3 += 8;
            }
            l2 += 0x101010101010101L;
            n2 = ++n;
        }
        l2 = 506097522914230528L;
        int n5 = n = 0;
        while (n5 < 256) {
            l = sprszf.spr_u254B__u2242_(l2);
            sprpxe.spr_u233E__u2021_((long)l, (byte[])spr_u201D_, (int)n);
            l2 += 0x808080808080808L;
            n5 = n += 8;
        }
    }

    private static /* synthetic */ long spr_u2524__u2242_(long arg0) {
        long l = sprszf.spr_u2103__u2242_(arg0);
        long l2 = sprszf.spr_u252B__u2242_(l & 0xCCCCCCCCCCCCCCCCL);
        return l ^ l2 >>> 2;
    }

    private static /* synthetic */ long spr_u250A__u2242_(long arg0, long arg1) {
        long l = sprszf.spr_u2582__u2242_(arg0, arg1);
        long l2 = l & 0xF0F0F0F0F0F0F0FL;
        long l3 = l & 0xF0F0F0F0F0F0F0F0L;
        long l4 = (arg0 << 4 ^ arg0) & 0xF0F0F0F0F0F0F0F0L ^ l3 >>> 4;
        long l5 = (arg1 << 4 ^ arg1) & 0xF0F0F0F0F0F0F0F0L ^ 0x808080808080808L;
        return sprszf.spr_u2582__u2242_(l4, l5) ^ l2 << 4 ^ l2;
    }

    private static /* synthetic */ long spr_u254B__u2242_(long arg0) {
        long l = sprszf.spr_u2504__u2242_(arg0);
        long l2 = sprszf.spr_u2504__u2242_(l);
        long l3 = sprszf.spr_u2504__u2242_(l2);
        long l4 = sprszf.spr_u250A__u2242_(sprszf.spr_u250A__u2242_(l2, l), l3);
        long l5 = sprszf.spr_u2504__u2242_(l4);
        l5 = sprszf.spr_u2504__u2242_(l5);
        l5 = sprszf.spr_u2504__u2242_(l5);
        long l6 = sprszf.spr_u2504__u2242_(sprszf.spr_u250A__u2242_(l5, l4));
        return sprszf.spr_u250A__u2242_(l, l6);
    }

    private static /* synthetic */ short spr_u2515__u2242_(short arg0, short arg1) {
        int n = arg0 * (arg1 & 1);
        return (short)((n ^= sprszf.spr_u2594__u2242_(arg0) * (arg1 >>> 1)) & 0xFF);
    }

    private static /* synthetic */ short spr_u251C__u2243_(short arg0) {
        short s = (short)(arg0 & 0xF & 0xFF);
        short s2 = (short)(arg0 >>> 4 & 0xFF);
        s2 = sprszf.spr_u257E__u2242_(s2);
        short s3 = sprszf.spr_u25A0__u2242_(s2);
        return (short)((s2 << 4 ^ s3 ^ sprszf.spr_u257E__u2242_(s)) & 0xFF);
    }

    public static long spr_u2543__u2243_(long arg0) {
        return sprszf.spr_u254B__u2242_(arg0);
    }

    private static /* synthetic */ short spr_u25A0__u2242_(short arg0) {
        short s = (short)(arg0 & 3 & 0xFF);
        short s2 = (short)(arg0 >>> 2 & 0xFF);
        int n = sprszf.spr_u2594__u2242_((short)(s ^ s2)) << 2;
        return (short)((n |= sprszf.spr_u2026__u2243_(s2)) & 0xFF);
    }

    private static /* synthetic */ long spr_u252B__u2242_(long arg0) {
        long l = arg0 & 0x5555555555555555L;
        long l2 = arg0 & 0xAAAAAAAAAAAAAAAAL;
        return l2 ^ l << 1 ^ l2 >>> 1;
    }

    public static long spr_u2512__u2243_(long arg0, long arg1) {
        return sprszf.spr_u250A__u2242_(arg0, arg1);
    }

    private static /* synthetic */ long spr_u2509__u2242_(long arg0, long arg1) {
        long l = (arg0 << 1 & arg1 ^ arg1 << 1 & arg0) & 0xAAAAAAAAAAAAAAAAL;
        long l2 = arg0 & arg1;
        return l2 ^ l ^ (l2 & 0xAAAAAAAAAAAAAAAAL) >>> 1;
    }

    private static /* synthetic */ long spr_u2504__u2242_(long arg0) {
        long l = sprszf.spr_u2524__u2242_(arg0);
        long l2 = sprszf.spr_u2508__u2243_(l & 0xF0F0F0F0F0F0F0F0L);
        return l ^ l2 >>> 4;
    }

    private static /* synthetic */ short spr_u2247__u2243_(short arg0, short arg1) {
        short s = (short)(arg0 & 0xF & 0xFF);
        short s2 = (short)(arg0 >>> 4 & 0xFF);
        short s3 = (short)(arg1 & 0xF & 0xFF);
        short s4 = (short)(arg1 >>> 4 & 0xFF);
        short s5 = sprszf.spr_u250C__u2243_(s, s3);
        short s6 = sprszf.spr_u250C__u2243_(s2, s4);
        short s7 = (short)(sprszf.spr_u250C__u2243_((short)(s ^ s2), (short)(s3 ^ s4)) ^ s5);
        short s8 = sprszf.spr_u25A0__u2242_(s6);
        return (short)((s7 << 4 ^ s5 ^ s8) & 0xFF);
    }

    private static /* synthetic */ short spr_u250C__u2243_(short arg0, short arg1) {
        short s = (short)(arg0 & 3 & 0xFF);
        short s2 = (short)(arg0 >>> 2 & 0xFF);
        short s3 = (short)(arg1 & 3 & 0xFF);
        short s4 = (short)(arg1 >>> 2 & 0xFF);
        short s5 = sprszf.spr_u2515__u2242_(s, s3);
        short s6 = sprszf.spr_u2515__u2242_(s2, s4);
        short s7 = (short)(sprszf.spr_u2515__u2242_((short)(s ^ s2), (short)(s3 ^ s4)) ^ s5);
        short s8 = sprszf.spr_u2594__u2242_(s6);
        return (short)((s7 << 2 ^ s5 ^ s8) & 0xFF);
    }

    public static short spr_u2585__u2046_(short arg0, short arg1) {
        return (short)(arg0 ^ arg1);
    }

    private static /* synthetic */ short spr_u257E__u2242_(short arg0) {
        short s = (short)(arg0 & 3 & 0xFF);
        short s2 = (short)(arg0 >>> 2 & 0xFF);
        s2 = sprszf.spr_u253C__u2243_(s2);
        short s3 = sprszf.spr_u2594__u2242_(s2);
        return (short)((s2 << 2 ^ s3 ^ sprszf.spr_u253C__u2243_(s)) & 0xFF);
    }

    public static short spr_u233B__u2042_(short arg0) {
        return (short)(spr_u201D_[arg0] & 0xFF);
    }

    private static /* synthetic */ short spr_u253C__u2243_(short arg0) {
        short s = arg0;
        return (short)((s ^ s >>> 1) & 0xFF);
    }

    private static /* synthetic */ long spr_u2508__u2243_(long arg0) {
        long l = arg0 & 0x3333333333333333L;
        long l2 = arg0 & 0xCCCCCCCCCCCCCCCCL;
        return sprszf.spr_u252B__u2242_(l << 2 ^ l2 ^ l2 >>> 2) ^ l2 >>> 2;
    }

    private static /* synthetic */ long spr_u2582__u2242_(long arg0, long arg1) {
        long l = sprszf.spr_u2509__u2242_(arg0, arg1);
        long l2 = l & 0x3333333333333333L;
        long l3 = l & 0xCCCCCCCCCCCCCCCCL;
        long l4 = (arg0 << 2 ^ arg0) & 0xCCCCCCCCCCCCCCCCL ^ l3 >>> 2;
        long l5 = (arg1 << 2 ^ arg1) & 0xCCCCCCCCCCCCCCCCL ^ 0x2222222222222222L;
        return sprszf.spr_u2509__u2242_(l4, l5) ^ l2 << 2 ^ l2;
    }

    private static /* synthetic */ short spr_u253F__u2242_(short arg0) {
        short s = sprszf.spr_u251C__u2243_(arg0);
        short s2 = sprszf.spr_u251C__u2243_(s);
        short s3 = sprszf.spr_u251C__u2243_(s2);
        short s4 = sprszf.spr_u2247__u2243_(sprszf.spr_u2247__u2243_(s2, s), s3);
        short s5 = sprszf.spr_u251C__u2243_(s4);
        s5 = sprszf.spr_u251C__u2243_(s5);
        s5 = sprszf.spr_u251C__u2243_(s5);
        short s6 = sprszf.spr_u251C__u2243_(sprszf.spr_u2247__u2243_(s5, s4));
        return sprszf.spr_u2247__u2243_(s, s6);
    }

    public static long spr_u251F__u2243_(long arg0, long arg1) {
        return arg0 ^ arg1;
    }

    public static short spr_u2545__u2046_(short arg0, short arg1) {
        return (short)(spr_u2031_[arg0][arg1] & 0xFF);
    }

    private static /* synthetic */ long spr_u2103__u2242_(long arg0) {
        long l = arg0 & 0xAAAAAAAAAAAAAAAAL;
        return arg0 ^ l >>> 1;
    }

    private static /* synthetic */ short spr_u2026__u2243_(short arg0) {
        int n = arg0 - 2 >>> 1;
        return (short)((n & arg0 * 3 | ~n & arg0 - 1) & 0xFF);
    }
}

