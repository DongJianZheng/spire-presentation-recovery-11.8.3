package com.spire.presentation.packages;

public final class spryrz {
   public final char[] spr_u2020_;
   public final char[] spr_u2026_;
   private final char[] spr_u203C_;
   private static final int spr_u201D_ = 8;
   private final byte[] spr_u2031_;

   public void spr_u25A1__u25A0_/* $VF was: spr□■ */(int i, int j, char[] achar) {
      if (j >= 3) {
         int k = this.spr_u2046__u25A1_/* $VF was: spr⁆□ */(i);
         int l = 0;
         int a;
         int j1 = (a = 8 * i) + 8;

         for (int k2 = a; k2 < j1; k2 = a) {
            int ax = (this.spr_u2031_[a] & 255) + 3;
            int l1 = this.spr_u203C_[a];

            int axx;
            for (int j2 = axx = l; j2 <= ax; j2 = axx) {
               achar[axx++] = (char)l1;
            }

            if (ax == k) {
               return;
            }

            a++;
            l = ax + 1;
         }
      }
   }

   public int spr_u2046__u25A1_/* $VF was: spr⁆□ */(int i) {
      i *= 8;
      return this.spr_u203C_[i] == 0 ? 0 : (this.spr_u2031_[i + 8 - 1] & 0xFF) + 3;
   }

   public void spr_u25CF__u25A0_/* $VF was: spr●■ */(char[] achar, int i, int j) {
      if (j >= 3) {
         int k = 0;
         int a;
         int i1 = (a = i * 8) + 8 - 1;
         int ax;
         int k1 = ax = 3;

         while (true) {
            if (k1 > j) {
               k1 = a;
               break;
            }

            if (ax == j || achar[ax] != achar[ax + 1]) {
               this.spr_u203C_[a] = achar[ax];
               int l1 = a;
               byte b0 = (byte)(ax - 3);
               a++;
               this.spr_u2031_[l1] = b0;
               k = ax;
               if (a > i1) {
                  k1 = a;
                  break;
               }
            }

            k1 = ++ax;
         }

         if (k1 <= i1) {
            this.spr_u2031_[i1] = (byte)(k - 3);
         }
      }
   }

   public spryrz(int i) {
      char[] achar2 = new char[i];
      boolean flag3 = true;
      this.spr_u2026_ = achar2;
      char[] achar1 = new char[i];
      boolean flag2 = true;
      this.spr_u2020_ = achar1;
      char[] achar = new char[8 * i];
      boolean flag1 = true;
      this.spr_u203C_ = achar;
      byte[] abyte = new byte[8 * i];
      boolean flag = true;
      this.spr_u2031_ = abyte;
   }

   public void spr_u2122__u06E9_/* $VF was: spr™۩ */(int i) {
      sprlsz.spr_u2511__u25A0_/* $VF was: spr┑■ */(this.spr_u2020_, i);
      int a = i << 3;
      char[] ax = this.spr_u203C_;
      byte[] axx = this.spr_u2031_;
      char[] achar1 = this.spr_u2026_;
      char[] achar2 = sprlsz.spr_u2013_;
      byte[] abyte1 = sprlsz.spr_u203B_;
      char[] achar3 = sprlsz.spr_uFEFF__u2014_;
      int axxx;
      int l1 = axxx = 0;

      while (l1 < a) {
         int axxxx;
         if ((axxxx = axxx + 65536) > a) {
            axxxx = a;
         }

         int axxxxx = axxxx - axxx;
         l1 = axxxx;
         System.arraycopy(abyte1, 0, axx, axxx, axxxxx);
         System.arraycopy(achar2, 0, ax, axxx, axxxxx);
         axxx = axxxx;
      }

      l1 = axxx = 0;

      while (l1 < i) {
         int j1;
         if ((j1 = axxx + 65536) > i) {
            j1 = i;
         }

         int k1 = j1 - axxx;
         l1 = j1;
         System.arraycopy(achar3, 0, achar1, axxx, k1);
         System.arraycopy(achar2, 0, ax, axxx, k1);
         axxx = j1;
      }
   }
}
