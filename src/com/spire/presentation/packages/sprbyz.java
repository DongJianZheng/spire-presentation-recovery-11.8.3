package com.spire.presentation.packages;

public final class sprbyz {
   private static final char[] spr_u2122_;
   private final int[] spr_u2021_;
   private static final int spr_u2022_ = 32767;
   private static final int spr_u00AE_ = 5;
   public final char[] spr_u00A9_;
   public final int[] spr_u2019_;
   public int spr_u00B6_;
   private static final int spr_u201C_ = 32767;
   public final char[] spr_u2018_;
   private static final int spr_u2020_ = 32768;
   private static final int spr_u2026_ = 32768;
   public final int[] spr_u203C_;
   private final int[] spr_u201D_;
   public final int[] spr_u2031_;

   static {
      char[] achar1 = new char[32768];
      char c0 = '\u0001';
      spr_u2122_ = achar1;
      char[] achar = spr_u2122_;

      int a;
      for (int j = a = 0; j < 32768; j = a) {
         int k = a;
         c0 = (char)a;
         a++;
         achar[k] = c0;
      }
   }

   public sprbyz() {
      int[] aint4 = new int[32768];
      boolean flag6 = true;
      this.spr_u2019_ = aint4;
      char[] achar1 = new char[32768];
      boolean flag5 = true;
      this.spr_u00A9_ = achar1;
      int[] aint3 = new int[32768];
      boolean flag4 = true;
      this.spr_u201D_ = aint3;
      int[] aint2 = new int[32768];
      boolean flag3 = true;
      this.spr_u2031_ = aint2;
      int[] aint1 = new int[32768];
      boolean flag2 = true;
      this.spr_u2021_ = aint1;
      char[] achar = new char[32768];
      boolean flag1 = true;
      this.spr_u2018_ = achar;
      int[] aint = new int[32768];
      boolean flag = true;
      this.spr_u203C_ = aint;
   }

   public void spr_u2122__u2447_/* $VF was: spr™⑇ */(byte[] abyte, int i, int j) {
      int k = i & 32767;
      int a = this.spr_u00B6_;
      a = (this.spr_u00B6_ << 5 ^ (i + 2 < j ? abyte[i + 2] & 0xFF : 0)) & 32767;
      this.spr_u201D_[k] = a;
      int ax = this.spr_u2019_[a];
      this.spr_u00A9_[k] = (char)(ax != -1 && this.spr_u201D_[ax] == a ? ax : k);
      this.spr_u2019_[a] = k;
      if ((ax = this.spr_u2031_[i - 1 & 32767]) < 1) {
         ax = 1;
      }

      ax += i;
      int j1 = abyte[i];
      int l1 = ax;

      while (l1 < j && j1 == abyte[ax]) {
         l1 = ++ax;
      }

      ax -= i;
      this.spr_u2031_[k] = --ax;
      ax = ax - 3 & 0xFF ^ a;
      this.spr_u203C_[k] = ax;
      int axx = this.spr_u2021_[ax];
      this.spr_u2018_[k] = (char)(axx != -1 && this.spr_u203C_[axx] == ax ? axx : k);
      this.spr_u2021_[ax] = k;
      this.spr_u00B6_ = a;
   }

   public void spr_u2534__u25A1_/* $VF was: spr┴□ */(byte[] abyte, int i, int j, int k) {
      int[] a = this.spr_u201D_;
      int[] ax = this.spr_u2019_;
      int[] axx = this.spr_u2031_;
      char[] axxx = this.spr_u00A9_;
      int[] axxxx = this.spr_u203C_;
      int[] axxxxx = this.spr_u2021_;
      char[] achar1 = this.spr_u2018_;
      System.arraycopy(sprlsz.spr_u06E9_, 0, ax, 0, 32768);
      System.arraycopy(sprlsz.spr_u06E9_, 0, a, 0, 32768);
      System.arraycopy(sprlsz.spr_u00A7_, 0, axx, 0, 32768);
      System.arraycopy(spr_u2122_, 0, axxx, 0, 32768);
      System.arraycopy(sprlsz.spr_u06E9_, 0, axxxxx, 0, 32768);
      System.arraycopy(sprlsz.spr_u06E9_, 0, axxxx, 0, 32768);
      System.arraycopy(spr_u2122_, 0, achar1, 0, 32768);
      if (i + 1 < abyte.length && j + 1 < abyte.length) {
         int l = ((abyte[i] & 255) << 5 ^ abyte[i + 1] & 255) & 32767;

         int axxxxxx;
         for (int j2 = axxxxxx = i; j2 < j; j2 = axxxxxx) {
            int j1 = axxxxxx & 32767;
            l = (l << 5 ^ (axxxxxx + 2 < k ? abyte[axxxxxx + 2] & 0xFF : 0)) & 32767;
            int axxxxxxx = ax[a[j1] = l];
            axxx[j1] = (char)(axxxxxxx != -1 && a[axxxxxxx] == l ? axxxxxxx : j1);
            ax[l] = j1;
            if ((axxxxxxx = axx[axxxxxx - 1 & 32767]) < 1) {
               axxxxxxx = 1;
            }

            axxxxxxx += axxxxxx;
            int l1 = abyte[axxxxxx];
            j2 = axxxxxxx;

            while (j2 < k && l1 == abyte[axxxxxxx]) {
               j2 = ++axxxxxxx;
            }

            axxxxxxx -= axxxxxx;
            axxxxxxx--;
            axxxxxxx = (axx[j1] = axxxxxxx) - 3 & 0xFF ^ l;
            axxxx[j1] = axxxxxxx;
            int axxxxxxxx = axxxxx[axxxxxxx];
            achar1[j1] = (char)(axxxxxxxx != -1 && axxxx[axxxxxxxx] == axxxxxxx ? axxxxxxxx : j1);
            axxxxxx++;
            axxxxx[axxxxxxx] = j1;
         }

         this.spr_u00B6_ = l;
      }
   }
}
