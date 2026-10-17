package com.spire.presentation.packages;

public class sprurr {
   private double spr_u00A9_;
   private spronr spr_u2019_;
   private double spr_u00B6_;
   private double spr_u201C_;
   private double spr_u2018_;
   private sprrnr spr_u2020_;
   private boolean spr_u2026_;
   private double spr_u203C_;
   private boolean spr_u201D_;
   private spronr spr_u2031_;

   public void spr_u2156__u253D_/* $VF was: spr⅖┽ */(double d0) {
      this.spr_u00B6_ = d0;
   }

   public void spr_u2587__u253D_/* $VF was: spr▇┽ */(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }

   public boolean spr_u224C__u253C_/* $VF was: spr≌┼ */() {
      return this.spr_u2026_;
   }

   public sprurr(sprrnr sprrnr) {
      this.spr_u2031_ = new spronr(sprrnr.spr_u2247__u253E_/* $VF was: spr≇┾ */(), sprrnr.spr_u2521__u253D_/* $VF was: spr┡┽ */());
      this.spr_u2019_ = new spronr(sprrnr.spr_u233E__u253E_/* $VF was: spr⌾┾ */(), sprrnr.spr_u2578__u253E_/* $VF was: spr╸┾ */());
      this.spr_u2020_ = new sprrnr(this.spr_u2031_, this.spr_u2019_);
   }

   public double spr_u3004__u253D_/* $VF was: spr〄┽ */() {
      return this.spr_u2018_;
   }

   public void spr_u258A__u253D_/* $VF was: spr▊┽ */(boolean i) {
      this.spr_u201D_ = (boolean)i;
   }

   public spronr spr_u3004__u2509_/* $VF was: spr〄┉ */() {
      return this.spr_u2031_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 2 << 3 ^ 5;
      int k1 = (2 ^ 5) << 3 ^ 3;
      int l1 = 1 << 3 ^ 2 ^ 5;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public void spr_u253C__u253E_/* $VF was: spr┼┾ */(double d0) {
      this.spr_u203C_ = d0;
   }

   public boolean spr_u2500__u253C_/* $VF was: spr─┼ */() {
      return this.spr_u201D_;
   }

   public void spr_u2582__u253E_/* $VF was: spr▂┾ */(double d0) {
      this.spr_u00A9_ = d0;
   }

   public void spr_u2535__u253E_/* $VF was: spr┵┾ */(double d0) {
      this.spr_u201C_ = d0;
   }

   public double spr_u2540__u253D_/* $VF was: spr╀┽ */() {
      return this.spr_u201C_;
   }

   public sprrnr spr_u2327__u21AE_/* $VF was: spr⌧↮ */() {
      return this.spr_u2020_;
   }

   public double spr_u2586__u253D_/* $VF was: spr▆┽ */() {
      return this.spr_u203C_;
   }

   public double spr_u215E__u253D_/* $VF was: spr⅞┽ */() {
      return this.spr_u00A9_;
   }

   public spronr spr_u2525__u250A_/* $VF was: spr┥┊ */() {
      return this.spr_u2019_;
   }

   public void spr_u2516__u253E_/* $VF was: spr┖┾ */(double d0) {
      this.spr_u2018_ = d0;
   }

   public double spr_u258C__u253E_/* $VF was: spr▌┾ */() {
      return this.spr_u00B6_;
   }
}
