package com.spire.presentation.packages;

import java.util.Date;

public class sprcod {
   public final sprpvd spr_u2018_;

   public sprrpe spr_u2020_;
   public sprfzd spr_u2026_;
   public sproge spr_u203C_;
   public sprszd spr_u201D_;
   public sprrpe spr_u2031_;

   public sprcod(sprpvd sprpvd, sprfzd sprfzd, sprdi sprdi, Date date, Date date1, sprszd sprszd) {
      this.spr_u2018_ = sprpvd;
      this.spr_u2026_ = sprfzd;
      sprcod sprcod;
      if (sprdi == null) {
         sprcod = this;
         this.spr_u203C_ = new sproge();
      } else if (sprdi instanceof sprdvd) {
         sprcod = this;
         this.spr_u203C_ = new sproge(2, sprume.spr_u201D_);
      } else {
         sprdxd sprdxd;
         if ((sprdxd = (sprdxd)sprdi).spr_u2557__u21A0_/* $VF was: spr╗↠ */()) {
            this.spr_u203C_ = new sproge(
               new sprwae(new sprrpe(sprdxd.spr_u2540__u21A0_/* $VF was: spr╀↠ */()), sprwke.spr_u2501__u2013_/* $VF was: spr━– */(sprdxd.spr_u203B__u21A0_/* $VF was: spr※↠ */()))
            );
            sprcod = this;
         } else {
            this.spr_u203C_ = new sproge(new sprwae(new sprrpe(sprdxd.spr_u2540__u21A0_/* $VF was: spr╀↠ */()), null));
            sprcod = this;
         }
      }

      sprcod.spr_u2020_ = new spruqe(date);
      if (date1 != null) {
         this.spr_u2031_ = new spruqe(date1);
         sprcod = this;
      } else {
         this.spr_u2031_ = null;
         sprcod = this;
      }

      sprcod.spr_u201D_ = sprszd;
   }

   public sprpje spr_u2583__u21AE_/* $VF was: spr▃↮ */() throws Exception {
      return new sprpje(this.spr_u2026_.spr_u222E__u201C_/* $VF was: spr∮“ */(), this.spr_u203C_, this.spr_u2020_, this.spr_u2031_, this.spr_u201D_);
   }
}
