package com.spire.presentation.packages;

public class sprurq {
   private int spr_u201C_;
   private double spr_u2018_;
   private byte[][] spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private double spr_u2031_;

   public int spr_u2581__u252C_/* $VF was: spr▁┬ */() {
      return this.spr_u201C_;
   }

   public sprurq(int i, double d0) {
      this.spr_u2018_ = d0;
      this.spr_u203C_ = i;
      this.spr_u2031_ = d0 * i / 72.0;
      this.spr_u2020_ = new byte[(int)Math.ceil(this.spr_u2031_ / 8.0)][(int)Math.ceil(this.spr_u2031_)];
      this.spr_u201C_ = 0;
      this.spr_u201D_ = 0;
   }

   public void spr_u2042__u252C_/* $VF was: spr⁂┬ */(int i) {
      this.spr_u201C_ = i;
   }

   public double spr_u258A__u252D_/* $VF was: spr▊┭ */() {
      return this.spr_u2031_;
   }

   public void spr_u2504__u00A7_/* $VF was: spr┄§ */(int i) {
      this.spr_u2026_ = i;
   }

   public void spr_u2247__u252C_/* $VF was: spr≇┬ */(int i, int j) {
      int k = i - this.spr_u201C_;
      int l = j - this.spr_u201D_;
      if (k >= 0 && l >= 0) {
         int i1 = 0;

         for (int j1 = k; j1 >= 8; j1 = k) {
            i1++;
            k -= 8;
         }

         try {
            this.spr_u2524__u252C_/* $VF was: spr┤┬ */()[i1][l] |= (byte)(1 << k);
            return;
         } catch (IndexOutOfBoundsException indexoutofboundsexception) {
         }
      }
   }

   public int spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u2026_;
   }

   public double spr_u2018__u252C_/* $VF was: spr‘┬ */() {
      return this.spr_u2018_;
   }

   public byte[][] spr_u2524__u252C_/* $VF was: spr┤┬ */() {
      return this.spr_u2020_;
   }

   public int spr_u2538__u252C_/* $VF was: spr┸┬ */() {
      return this.spr_u201D_;
   }

   public int spr_u2026__u252C_/* $VF was: spr…┬ */() {
      return this.spr_u203C_;
   }

   public void spr_u2521__u252C_/* $VF was: spr┡┬ */(int i) {
      this.spr_u201D_ = i;
   }
}
