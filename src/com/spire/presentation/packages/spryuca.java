package com.spire.presentation.packages;

public abstract class spryuca implements sprpia {
   @Deprecated
   @Override
   public sprxue spr_u2157__u2018_/* $VF was: spr⅗‘ */(String s) {
      return this.spr_u2530__u2018_/* $VF was: spr┰‘ */(new sprtzd(s));
   }

   @Override
   public spraka spr_u257B__u2018_/* $VF was: spr╻‘ */() {
      return this.spr_u25A8__u2158_/* $VF was: spr▨⅘ */(true);
   }

   public spraka spr_u25A8__u2158_/* $VF was: spr▨⅘ */(boolean i) {
      sprude sprude;
      if ((sprude = this.spr_u2513__u2159_/* $VF was: spr┓⅙ */()) != null) {
         spruvca spruvca = new spruvca();
         sprtzd[] asprtzd;
         int j = (asprtzd = sprude.spr_u322E__u20DE__u201D_/* $VF was: spr㈮⃞” */()).length;

         int k;
         for (int l = k = 0; l < j; l = ++k) {
            sprtzd sprtzd = asprtzd[k];
            if (sprude.spr_u2530__u201D_/* $VF was: spr┰” */(sprtzd).spr_u2013__u21C7_/* $VF was: spr–⇇ */() == i) {
               spruvca.spr_u2122__u00AC_/* $VF was: spr™¬ */(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */());
            }
         }

         return spruvca;
      } else {
         return null;
      }
   }

   public abstract sprude spr_u2513__u2159_/* $VF was: spr┓⅙ */();

   @Override
   public sprxue spr_u2530__u2018_/* $VF was: spr┰‘ */(sprtzd sprtzd) {
      sprude sprude;
      sprfje sprfje;
      return (sprude = this.spr_u2513__u2159_/* $VF was: spr┓⅙ */()) != null && (sprfje = sprude.spr_u2530__u201D_/* $VF was: spr┰” */(sprtzd)) != null
         ? sprfje.spr_u2540_/* $VF was: spr╀ */()
         : null;
   }

   @Override
   public spraka spr_u2030__u2019_/* $VF was: spr‰’ */() {
      return this.spr_u25A8__u2158_/* $VF was: spr▨⅘ */(false);
   }
}
