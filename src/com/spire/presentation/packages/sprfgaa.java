package com.spire.presentation.packages;

import java.util.Iterator;

public abstract class sprfgaa extends spremaa implements sprmea {
   @sprtea
   @Deprecated
   @Override
   public sprfaa spr_u257C__u2122_/* $VF was: spr╼™ */(sprqja sprqja) {
      sprhbaa a;
      if ((a = this.spr_u250F__u25A4_/* $VF was: spr┏▤ */(sprqja)) != null) {
         this.spr_u2546__u2506_/* $VF was: spr╆┆ */().add(a);
         a.spr_u25A0__u25A1_/* $VF was: spr■□ */(this.spr_uFE3B__u25D1_/* $VF was: spr︻◑ */());
      }

      return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, sprfaa.class);
   }

   public abstract sprhbaa spr_u250F__u25A4_/* $VF was: spr┏▤ */(sprqja sprqja);

   @Override
   public abstract String spr_u21C7__u2122_/* $VF was: spr⇇™ */();

   @sprtea
   public void spr_u2247__u25A4_/* $VF was: spr≇▤ */(spremaa spremaa) {
      Iterator a;
      Iterator iterator1 = a = this.spr_u2546__u2506_/* $VF was: spr╆┆ */().iterator();

      while (iterator1.hasNext()) {
         sprbcaa ax = (sprbcaa)a.next();
         iterator1 = a;
         spremaa.spr_u2546__u2506_/* $VF was: spr╆┆ */().add(ax.spr_u201C__u25D1_/* $VF was: spr“◑ */());
      }
   }

   public sprfgaa(sprbmaa sprbmaa, sprhbaa sprhbaa) {
      super(sprbmaa, sprhbaa);
   }

   @sprtea
   @Deprecated
   public String spr_u25D1__u25A5_/* $VF was: spr◑▥ */() {
      return this.spr_u21C7__u2122_/* $VF was: spr⇇™ */();
   }
}
