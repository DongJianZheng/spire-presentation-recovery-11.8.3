package com.spire.presentation.packages;

@sprtea
public class sprsko extends sprsmn {
   private boolean spr_u2026_;
   private sprwvn spr_u203C_;
   private sprwvn spr_u201D_;
   private sprwvn spr_u2031_ = new sprwvn();

   public void spr_u222B__u2513_/* $VF was: spr∫┓ */(sprxln sprxln) {
      sprxln.spr_u2591__u2509_/* $VF was: spr░┉ */(this);
   }

   public sprwvn spr_u25D0__u250F_/* $VF was: spr◐┏ */() {
      return this.spr_u203C_;
   }

   public sprwvn spr_u2593__u00A7_/* $VF was: spr▓§ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u253E__u2507_/* $VF was: spr┾┇ */(sprlsn sprlsn) {
      this.spr_u2026_ = true;
   }

   public sprsko() {
      this.spr_u201D_ = new sprwvn();
      this.spr_u203C_ = new sprwvn();
   }

   @Override
   public void spr_u232B__u2508_/* $VF was: spr⌫┈ */(sprlsn sprlsn) {
      boolean flag = this.spr_u2026_;
      if (sprlsn.spr_u21C6__u2509_/* $VF was: spr⇆┉ */() && !flag) {
         this.spr_u25D0__u250F_/* $VF was: spr◐┏ */().set(this.spr_u25D0__u250F_/* $VF was: spr◐┏ */().size() - 1, 8);
      }
   }

   @Override
   public void spr_u251C__u2508_/* $VF was: spr├┈ */(sprfqn sprfqn) {
      int i;
      for (int j = i = 0; j < sprfqn.spr_u2593__u00A7_/* $VF was: spr▓§ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = i) {
         this.spr_u215D__u250F_/* $VF was: spr⅝┏ */(sprfqn.spr_u2593__u00A7_/* $VF was: spr▓§ */().spr_u2534_/* $VF was: spr┴ */(i++), 1);
      }
   }

   @Override
   public void spr_u2510__u2508_/* $VF was: spr┐┈ */(sprxnn sprxnn) {
      this.spr_u215D__u250F_/* $VF was: spr⅝┏ */(sprxnn.spr_u3004__u2509_/* $VF was: spr〄┉ */(), 1);
      this.spr_u215D__u250F_/* $VF was: spr⅝┏ */(sprxnn.spr_u215C__u250A_/* $VF was: spr⅜┊ */(), 3);
      this.spr_u215D__u250F_/* $VF was: spr⅝┏ */(sprxnn.spr_u00B6__u250B_/* $VF was: spr¶┋ */(), 3);
      this.spr_u215D__u250F_/* $VF was: spr⅝┏ */(sprxnn.spr_u2525__u250A_/* $VF was: spr┥┊ */(), 3);
   }

   public sprwvn spr_u258B__u2513_/* $VF was: spr▋┓ */() {
      return this.spr_u201D_;
   }

   private void spr_u215D__u250F_(sprsuja arg0, int arg1) {
      if (this.spr_u2026_) {
         arg1 = 0;
         this.spr_u2026_ = false;
      }

      sprovja.spr_u2122__u2446__uFEFF__u2014_(this.spr_u2593__u00A7_(), arg0);
      sprovja.spr_u2122__u2446__uFEFF__u2014_(this.spr_u258B__u2513_(), arg1);
      sprovja.spr_u2122__u2446__uFEFF__u2014_(this.spr_u25D0__u250F_(), 0);
   }
}
