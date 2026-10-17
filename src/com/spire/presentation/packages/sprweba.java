package com.spire.presentation.packages;

public class sprweba {
   private spryaz spr_u203C_;
   public sprwvn spr_u201D_ = new sprwvn();
   private sprqjy spr_u2031_;

   public sprweba(spryaz spryaz, sprqjy sprqjy) throws sprftaa {
      this.spr_u203C_ = spryaz;
      this.spr_u2031_ = sprqjy;
      int i = 0;
      sprrcz a = null;
      if (this.spr_u2031_ == null) {
         throw new sprftaa(sprjvm.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u0014C\u000bGFK\u0015\u0002\bW\nNH"));
      }

      int ax;
      for (int k = ax = 0; k < this.spr_u2031_.spr_u201D_.size(); k = ++ax) {
         if (this.spr_u2031_.spr_u201D_.get(ax) instanceof sprfwy) {
            if ((a = ((sprfwy)this.spr_u2031_.spr_u201D_.get(ax)).spr_u2584__u2587_/* $VF was: spr▄▇ */()) != null && (a.spr_u2528__u258F_/* $VF was: spr┨▏ */() & 4294967295L) > 0L) {
               i = 1;
            }
         } else if (this.spr_u2031_.spr_u201D_.get(ax) instanceof sprvmy && i != 0) {
            sprvmy sprvmy = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2031_.spr_u201D_.get(ax), sprvmy.class);
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u201D_, new sprzcba(a, sprvmy, this.spr_u203C_));
            i = 0;
         }
      }
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2534_/* $VF was: spr┴ */(i).spr_u2580__u322C__u20DD_/* $VF was: spr▀㈬⃝ */();
      sprrcz sprrcz = this.spr_u2534_/* $VF was: spr┴ */(i).spr_u2584__u2587_/* $VF was: spr▄▇ */();
      int a;
      int k = a = 0;

      while (true) {
         if (k >= this.spr_u2031_.spr_u201D_.size()) {
            break;
         }

         if (this.spr_u2031_.spr_u201D_.get(a) instanceof sprfwy
            && spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2031_.spr_u201D_.get(a), sprfwy.class).spr_u2584__u2587_/* $VF was: spr▄▇ */() == sprrcz) {
            if (a + 1 < this.spr_u2031_.spr_u201D_.size() && this.spr_u2031_.spr_u201D_.get(a + 1) instanceof sprvmy) {
               this.spr_u2031_.spr_u201D_.remove(a + 1);
            }

            this.spr_u2031_.spr_u201D_.remove(a);
            break;
         }

         k = ++a;
      }

      this.spr_u201D_.remove(i);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u201D_.size();
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      int a;
      for (int k = a = this.spr_u2593__u00AC_/* $VF was: spr▓¬ */() - 1; k >= 0; k = a) {
         this.spr_u2534_/* $VF was: spr┴ */(a--).spr_u2580__u322C__u20DD_/* $VF was: spr▀㈬⃝ */();
      }

      for (int j = a = this.spr_u2031_.spr_u201D_.size() - 1; j >= 0; j = --a) {
         if (this.spr_u2031_.spr_u201D_.get(a) instanceof sprfwy || this.spr_u2031_.spr_u201D_.get(a) instanceof sprvmy) {
            this.spr_u2031_.spr_u201D_.remove(a);
         }
      }

      this.spr_u201D_.clear();
   }

   public sprzcba spr_u25A6__u322E__u20DE_/* $VF was: spr▦㈮⃞ */() {
      sprfwy a;
      sprrcz sprrcz = (a = new sprfwy()).spr_u2584__u2587_/* $VF was: spr▄▇ */();
      sprvmy sprvmy = new sprvmy(this.spr_u2031_);
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_.spr_u201D_, a);
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_.spr_u201D_, sprvmy);
      sprydz ax = this.spr_u203C_.spr_u25D1__u2588_/* $VF was: spr◑█ */();
      if (ax == null) {
         ax = new sprydz();
         this.spr_u203C_.spr_u2031_.add(1, ax);
      }

      sprzcba sprzcba = new sprzcba(sprrcz, sprvmy, this.spr_u203C_);
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u201D_, sprzcba);
      return sprzcba;
   }

   public sprzcba spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprzcba)this.spr_u201D_.get(i);
   }
}
