package com.spire.presentation.packages;

public final class sprdur {
   private sprnyr spr_u2018_;
   private sprvxr spr_u2020_;
   private sprzvr spr_u2026_;
   private sprqcs spr_u203C_;
   private sprzvr spr_u201D_;
   private sprbyr spr_u2031_;

   public sprqcs spr_u2581__u2545_/* $VF was: spr▁╅ */() {
      int a;
      for (int j1 = a = 0; j1 < this.spr_u00AE__u2545_/* $VF was: spr®╅ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j1 = a) {
         sprjcs.spr_u2242__u2547_/* $VF was: spr≂╇ */(this.spr_u2031_, this.spr_u00AE__u2545_/* $VF was: spr®╅ */().spr_u2534_/* $VF was: spr┴ */(a++), true);
      }

      for (int k = a = 0; k < this.spr_u2531__u2545_/* $VF was: spr┱╅ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); k = a) {
         this.spr_u2031_.spr_u252D__u2544_/* $VF was: spr┭╄ */().spr_u254B__u2546_/* $VF was: spr╋╆ */(this.spr_u2531__u2545_/* $VF was: spr┱╅ */().spr_u2534_/* $VF was: spr┴ */(a++));
      }

      for (int l = a = 0; l < this.spr_u25A1__u2544_/* $VF was: spr□╄ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); l = a) {
         this.spr_u2031_.spr_u3180__u2544_/* $VF was: sprㆀ╄ */().spr_u00AC__u2546_/* $VF was: spr¬╆ */(this.spr_u25A1__u2544_/* $VF was: spr□╄ */().spr_u2534_/* $VF was: spr┴ */(a++));
      }

      sprqcs sprqcs = new sprqcs();

      int ax;
      for (int i1 = ax = 0; i1 < this.spr_u2522__u2544_/* $VF was: spr┢╄ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); i1 = ax) {
         sprkbs sprkbs;
         this.spr_u2031_
            .spr_u2526__u2544_/* $VF was: spr┦╄ */()
            .spr_u2531__u2546_/* $VF was: spr┱╆ */(
               sprkbs = new sprkbs(
                  this.spr_u2522__u2544_/* $VF was: spr┢╄ */().spr_u2534_/* $VF was: spr┴ */(ax).spr_u2020_,
                  this.spr_u2522__u2544_/* $VF was: spr┢╄ */().spr_u2534_/* $VF was: spr┴ */(ax).spr_u201D_,
                  this.spr_u2522__u2544_/* $VF was: spr┢╄ */().spr_u2534_/* $VF was: spr┴ */(ax).spr_u2018_,
                  this.spr_u2522__u2544_/* $VF was: spr┢╄ */().spr_u2534_/* $VF was: spr┴ */(ax).spr_u203C_,
                  this.spr_u2522__u2544_/* $VF was: spr┢╄ */().spr_u2534_/* $VF was: spr┴ */(ax).spr_u2026_,
                  this.spr_u2522__u2544_/* $VF was: spr┢╄ */().spr_u2534_/* $VF was: spr┴ */(ax).spr_u2031_
               )
            );
         ax++;
         sprqcs.spr_u2531__u2546_/* $VF was: spr┱╆ */(sprkbs);
      }

      return sprqcs;
   }

   public sprzvr spr_u25A1__u2544_/* $VF was: spr□╄ */() {
      return this.spr_u201D_;
   }

   public sprnyr spr_u2531__u2545_/* $VF was: spr┱╅ */() {
      return this.spr_u2018_;
   }

   public sprzvr spr_u00AE__u2545_/* $VF was: spr®╅ */() {
      return this.spr_u2026_;
   }

   public sprdur(sprbyr sprbyr) {
      this.spr_u2031_ = sprbyr;
      this.spr_u2018_ = new sprnyr();
      this.spr_u201D_ = new sprzvr();
      this.spr_u2020_ = new sprvxr();
      this.spr_u2026_ = new sprzvr();
      this.spr_u203C_ = new sprqcs();
   }

   public sprvxr spr_u2522__u2544_/* $VF was: spr┢╄ */() {
      return this.spr_u2020_;
   }

   public sprqcs spr_u253F__u2545_/* $VF was: spr┿╅ */() {
      return this.spr_u203C_;
   }
}
