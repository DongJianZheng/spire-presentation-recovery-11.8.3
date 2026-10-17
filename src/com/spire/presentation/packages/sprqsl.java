package com.spire.presentation.packages;

import java.util.Date;
import java.util.List;
import java.util.Set;

public class sprqsl {
   private sprvqm spr_u201D_;
   private sprhgm spr_u2031_;

   public sprqsl(sprvqm sprvqm) {
      this.spr_u201D_ = sprvqm;
      this.spr_u2031_ = sprvqm.spr_u2508__u21C7_/* $VF was: spr┈⇇ */();
   }

   public Set spr_u2515__u2021_/* $VF was: spr┕‡ */() {
      return sprntl.spr_u250A__u2476_/* $VF was: spr┊⑶ */(this.spr_u2031_);
   }

   public boolean spr_u2536__u201D_/* $VF was: spr┶” */() {
      return this.spr_u2031_ != null;
   }

   public Date spr_u21C6__u21A0_/* $VF was: spr⇆↠ */() {
      return sprntl.spr_u215C__u246B_/* $VF was: spr⅜⑫ */(this.spr_u201D_.spr_u21C6__u21A0_/* $VF was: spr⇆↠ */());
   }

   public sprvw spr_u250C__u2030_/* $VF was: spr┌‰ */() {
      sprhlm sprhlm;
      if ((sprhlm = this.spr_u201D_.spr_u250C__u2030_/* $VF was: spr┌‰ */()).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() == 0) {
         return null;
      } else {
         return sprhlm.spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() == 1 ? new sprgvl(sprrum.spr_u2531__u201C_/* $VF was: spr┱“ */(sprhlm.spr_u2591__u201D_/* $VF was: spr░” */())) : new spryrl();
      }
   }

   public sprrdm spr_u2550__u222D_/* $VF was: spr═∭ */(sprlem sprlem) {
      return this.spr_u2031_ != null ? this.spr_u2031_.spr_u2550__u222D_/* $VF was: spr═∭ */(sprlem) : null;
   }

   public spriol spr_u258E__u21A1_/* $VF was: spr▎↡ */() {
      return new spriol(this.spr_u201D_.spr_u258E__u21A1_/* $VF was: spr▎↡ */());
   }

   public List spr_u322E__u20DE__u201D_/* $VF was: spr㈮⃞” */() {
      return sprntl.spr_u258B__u222E_/* $VF was: spr▋∮ */(this.spr_u2031_);
   }

   public Date spr_u250B__u21A0_/* $VF was: spr┋↠ */() {
      return this.spr_u201D_.spr_u250B__u21A0_/* $VF was: spr┋↠ */() == null ? null : sprntl.spr_u215C__u246B_/* $VF was: spr⅜⑫ */(this.spr_u201D_.spr_u250B__u21A0_/* $VF was: spr┋↠ */());
   }

   public Set spr_uFEFF__u2014__u2021_/* $VF was: spr﻿—‡ */() {
      return sprntl.spr_u258E__u2476_/* $VF was: spr▎⑶ */(this.spr_u2031_);
   }
}
