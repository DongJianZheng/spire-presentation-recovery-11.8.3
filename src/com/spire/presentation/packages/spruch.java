package com.spire.presentation.packages;

public abstract class spruch {
   private static final long spr_u2031_ = 4294967295L;

   public static void spr_u215D__u233A_/* $VF was: spr⅝⌺ */(int i, int j, int[] aint, int[] aint1, int[] aint2, int[] aint3) {
      int k = j >>> 5;
      int l = j & 31;
      long i1 = 0L;
      long j1 = 0L;
      int k1;
      if (l == 0) {
         for (int k3 = k1 = k; k3 <= i; k3 = k1) {
            i1 += aint[k1] & 4294967295L;
            j1 += aint1[k1] & 4294967295L;
            i1 += aint2[k1 - k] & 4294967295L;
            j1 += aint3[k1 - k] & 4294967295L;
            aint[k1] = (int)i1;
            i1 >>>= 32;
            aint1[k1] = (int)j1;
            k1++;
            j1 >>>= 32;
         }
      } else {
         k1 = 0;
         int l1 = 0;

         int i2;
         for (int j3 = i2 = k; j3 <= i; j3 = i2) {
            int j2 = aint2[i2 - k];
            int k2 = aint3[i2 - k];
            int l2 = j2 << l | k1 >>> -l;
            int i3 = k2 << l | l1 >>> -l;
            k1 = j2;
            l1 = k2;
            i1 += aint[i2] & 4294967295L;
            j1 += aint1[i2] & 4294967295L;
            i1 += l2 & 4294967295L;
            j1 += i3 & 4294967295L;
            aint[i2] = (int)i1;
            i1 >>>= 32;
            aint1[i2] = (int)j1;
            i2++;
            j1 >>>= 32;
         }
      }
   }

   public static int spr_u2519__u233A_/* $VF was: spr┙⌺ */(int i, int[] aint) {
      int j;
      int k = j = i;

      while (k > 0 && aint[j] == 0) {
         k = --j;
      }

      return j * 32 + 32 - spruaf.spr_u2444__u222C_/* $VF was: spr⑄∬ */(aint[j]);
   }

   public static boolean spr_u2103__u2339_/* $VF was: spr℃⌹ */(int i, int[] aint, int[] aint1) {
      int j = i;

      do {
         int k = aint[j] + Integer.MIN_VALUE;
         int l = aint1[j] + Integer.MIN_VALUE;
         if (k < l) {
            return true;
         }

         if (k > l) {
            return false;
         }
      } while (--j >= 0);

      return false;
   }

   public static void spr_u246B__u233A_/* $VF was: spr⑫⌺ */(int i, int j, int[] aint, int[] aint1, int[] aint2) {
      int k = j >>> 5;
      int l = j & 31;
      long i1 = 0L;
      long j1 = 0L;
      int k1;
      if (l == 0) {
         for (int j5 = k1 = k; j5 <= i; j5 = k1) {
            long k4;
            j1 = (k4 = j1 + (aint[k1] & 4294967295L)) + (aint2[k1 - k] & 4294967295L);
            long i4;
            i1 = (i4 = i1 + (aint2[k1] & 4294967295L)) + (aint1[k1 - k] & 4294967295L);
            aint2[k1] = (int)i1;
            i1 >>>= 32;
            j1 += aint2[k1 - k] & 4294967295L;
            aint[k1] = (int)j1;
            k1++;
            j1 >>>= 32;
         }
      } else {
         k1 = 0;
         int l1 = 0;
         int i2 = 0;

         int j2;
         for (int i5 = j2 = k; i5 <= i; i5 = j2) {
            int k2;
            int l2 = (k2 = aint2[j2 - k]) << l | k1 >>> -l;
            k1 = k2;
            long l4;
            j1 = (l4 = j1 + (aint[j2] & 4294967295L)) + (l2 & 4294967295L);
            int i3;
            int j3 = (i3 = aint1[j2 - k]) << l | i2 >>> -l;
            i2 = i3;
            long j4;
            i1 = (j4 = i1 + (aint2[j2] & 4294967295L)) + (j3 & 4294967295L);
            aint2[j2] = (int)i1;
            i1 >>>= 32;
            int k3;
            int l3 = (k3 = aint2[j2 - k]) << l | l1 >>> -l;
            l1 = k3;
            j1 += l3 & 4294967295L;
            aint[j2] = (int)j1;
            j2++;
            j1 >>>= 32;
         }
      }
   }

   public static void spr_u2554__u233A_/* $VF was: spr╔⌺ */(int i, int j, int[] aint, int[] aint1, int[] aint2, int[] aint3) {
      int k = j >>> 5;
      int l = j & 31;
      long i1 = 0L;
      long j1 = 0L;
      int k1;
      if (l == 0) {
         for (int k3 = k1 = k; k3 <= i; k3 = k1) {
            i1 += aint[k1] & 4294967295L;
            j1 += aint1[k1] & 4294967295L;
            i1 -= aint2[k1 - k] & 4294967295L;
            j1 -= aint3[k1 - k] & 4294967295L;
            aint[k1] = (int)i1;
            i1 >>= 32;
            aint1[k1] = (int)j1;
            k1++;
            j1 >>= 32;
         }
      } else {
         k1 = 0;
         int l1 = 0;

         int i2;
         for (int j3 = i2 = k; j3 <= i; j3 = i2) {
            int j2 = aint2[i2 - k];
            int k2 = aint3[i2 - k];
            int l2 = j2 << l | k1 >>> -l;
            int i3 = k2 << l | l1 >>> -l;
            k1 = j2;
            l1 = k2;
            i1 += aint[i2] & 4294967295L;
            j1 += aint1[i2] & 4294967295L;
            i1 -= l2 & 4294967295L;
            j1 -= i3 & 4294967295L;
            aint[i2] = (int)i1;
            i1 >>= 32;
            aint1[i2] = (int)j1;
            i2++;
            j1 >>= 32;
         }
      }
   }

   public static int spr_u2505__u233A_/* $VF was: spr┅⌺ */(int i, int[] aint) {
      int j = i;
      int k = aint[j] >> 31;
      int l = j;

      while (l > 0 && aint[j] == k) {
         l = --j;
      }

      return j * 32 + 32 - spruaf.spr_u2444__u222C_/* $VF was: spr⑄∬ */(aint[j] ^ k);
   }

   public static void spr_u252A__u233A_/* $VF was: spr┪⌺ */(int i, int j, int[] aint, int[] aint1, int[] aint2) {
      int k = j >>> 5;
      int l = j & 31;
      long i1 = 0L;
      long j1 = 0L;
      int k1;
      if (l == 0) {
         for (int j5 = k1 = k; j5 <= i; j5 = k1) {
            long k4;
            j1 = (k4 = j1 + (aint[k1] & 4294967295L)) - (aint2[k1 - k] & 4294967295L);
            long i4;
            i1 = (i4 = i1 + (aint2[k1] & 4294967295L)) - (aint1[k1 - k] & 4294967295L);
            aint2[k1] = (int)i1;
            i1 >>= 32;
            j1 -= aint2[k1 - k] & 4294967295L;
            aint[k1] = (int)j1;
            k1++;
            j1 >>= 32;
         }
      } else {
         k1 = 0;
         int l1 = 0;
         int i2 = 0;

         int j2;
         for (int i5 = j2 = k; i5 <= i; i5 = j2) {
            int k2;
            int l2 = (k2 = aint2[j2 - k]) << l | k1 >>> -l;
            k1 = k2;
            long l4;
            j1 = (l4 = j1 + (aint[j2] & 4294967295L)) - (l2 & 4294967295L);
            int i3;
            int j3 = (i3 = aint1[j2 - k]) << l | i2 >>> -l;
            i2 = i3;
            long j4;
            i1 = (j4 = i1 + (aint2[j2] & 4294967295L)) - (j3 & 4294967295L);
            aint2[j2] = (int)i1;
            i1 >>= 32;
            int k3;
            int l3 = (k3 = aint2[j2 - k]) << l | l1 >>> -l;
            l1 = k3;
            j1 -= l3 & 4294967295L;
            aint[j2] = (int)j1;
            j2++;
            j1 >>= 32;
         }
      }
   }
}
