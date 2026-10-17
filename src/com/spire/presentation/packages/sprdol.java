package com.spire.presentation.packages;

import java.util.Date;

public class sprdol {
   public sprhlm spr_u2020_;
   public sprjfn spr_u2026_;
   public sprjfn spr_u203C_;
   public spriol spr_u201D_;
   public sprhgm spr_u2031_;

   public sprdol(spriol spriol, sprvw sprvw, Date date, Date date1, sprhgm sprhgm) {
      this.spr_u201D_ = spriol;
      sprdol sprdol;
      if (sprvw == null) {
         sprdol = this;
         this.spr_u2020_ = new sprhlm();
      } else if (sprvw instanceof spryrl) {
         sprdol = this;
         this.spr_u2020_ = new sprhlm(2, sprpen.spr_u2031_);
      } else {
         sprgvl sprgvl;
         if ((sprgvl = (sprgvl)sprvw).spr_u2557__u21A0_/* $VF was: spr╗↠ */()) {
            this.spr_u2020_ = new sprhlm(
               new sprrum(new sprjfn(sprgvl.spr_u2540__u21A0_/* $VF was: spr╀↠ */()), sprfzl.spr_u2501__u2013_/* $VF was: spr━– */(sprgvl.spr_u203B__u21A0_/* $VF was: spr※↠ */()))
            );
            sprdol = this;
         } else {
            this.spr_u2020_ = new sprhlm(new sprrum(new sprjfn(sprgvl.spr_u2540__u21A0_/* $VF was: spr╀↠ */()), null));
            sprdol = this;
         }
      }

      sprdol.spr_u203C_ = new sprkxm(date);
      if (date1 != null) {
         this.spr_u2026_ = new sprkxm(date1);
         sprdol = this;
      } else {
         this.spr_u2026_ = null;
         sprdol = this;
      }

      sprdol.spr_u2031_ = sprhgm;
   }

   public sprvqm spr_u2583__u21AE_/* $VF was: spr▃↮ */() throws Exception {
      return new sprvqm(this.spr_u201D_.spr_u201C_/* $VF was: spr“ */(), this.spr_u2020_, this.spr_u203C_, this.spr_u2026_, this.spr_u2031_);
   }
}
