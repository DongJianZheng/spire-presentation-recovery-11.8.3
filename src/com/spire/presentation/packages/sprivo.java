package com.spire.presentation.packages;

@sprtea
public class sprivo {
   private int spr_u00B6_;
   private int spr_u201C_;
   private int spr_u2018_;
   private sprfap spr_u2020_;
   private int spr_u2026_;
   private sprtvp spr_u203C_;
   private sprtvp spr_u201D_;
   private int spr_u2031_;

   public sprtvp spr_u2158__u2507_/* $VF was: spr⅘┇ */() {
      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = new sprtvp();
      }

      return this.spr_u201D_;
   }

   public int spr_u2154__u251C_/* $VF was: spr⅔├ */() {
      return this.spr_u00B6_;
   }

   public sprfap spr_u215B__u2508_/* $VF was: spr⅛┈ */() {
      if (this.spr_u2020_ == null) {
         this.spr_u2020_ = new sprfap();
      }

      return this.spr_u2020_;
   }

   public int spr_u2520__u2507_/* $VF was: spr┠┇ */() {
      return this.spr_u2018_;
   }

   public sprtvp spr_u2586__u251C_/* $VF was: spr▆├ */() {
      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = new sprtvp();
      }

      return this.spr_u203C_;
   }

   public sprivo(int i, int j, int k, int l, int i1) {
      this.spr_u2018_ = i;
      this.spr_u201C_ = j;
      this.spr_u2026_ = k;
      this.spr_u2031_ = l;
      this.spr_u00B6_ = i1;
   }

   public void spr_u2013__u2524_/* $VF was: spr–┤ */(sprfap sprfap) {
      this.spr_u2020_ = sprfap;
   }

   public int spr_u2594__u251C_/* $VF was: spr▔├ */() {
      return this.spr_u2031_;
   }

   public int spr_u2514__u251C_/* $VF was: spr└├ */() {
      return this.spr_u2026_;
   }

   public int spr_u257C__u2524_/* $VF was: spr╼┤ */() {
      return this.spr_u201C_;
   }

   public int spr_u2534__u2524_/* $VF was: spr┴┤ */() {
      return this.spr_u203C_ != null && this.spr_u203C_.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0 ? this.spr_u203C_.spr_u2534_/* $VF was: spr┴ */(0) : 0;
   }

   public int spr_u2030__u00A9_/* $VF was: spr‰© */() {
      return this.spr_u2158__u2507_/* $VF was: spr⅘┇ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0 ? this.spr_u201D_.spr_u2534_/* $VF was: spr┴ */(0) : 0;
   }
}
