package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;

public final class sprgoca {
   public sprtxba spr_u00B6_;
   public sprmy spr_u201C_;
   public sprnjy spr_u2018_;
   public sprzmy spr_u2020_;
   public ActiveSlide spr_u2026_;
   public sprusy spr_u203C_;
   public sprmy spr_u201D_;
   public long spr_u2031_;

   private static void spr_u2503__u322D__u20DF_/* $VF was: spr┃㈭⃟ */(sprwvn target, sprpoaa source) {
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(target, source);
   }

   public static sprwvn spr_u2579__u322D__u20DF_/* $VF was: spr╹㈭⃟ */(sprupaa sprupaa) {
      sprwvn sprwvn = new sprwvn();
      sprupaa sprupaax = null;
      int a;
      int k = a = 0;

      while (true) {
         if (k >= sprupaa.size()) {
            sprupaax = sprupaax;
            break;
         }

         if (sprupaa.get(a) instanceof sprpoaa) {
            sprupaax = sprupaax = ((sprpoaa)sprupaa.get(a)).spr_u21C7__u2018_/* $VF was: spr⇇‘ */();
            break;
         }

         k = ++a;
      }

      if (sprupaax != null) {
         for (int j = a = 0; j < sprupaax.size(); j = ++a) {
            if (sprupaax.get(a) instanceof sprksaa || sprupaax.get(a) instanceof sprpoaa) {
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, sprupaax.get(a));
            }
         }
      }

      return sprwvn;
   }

   public static sprwvn spr_u250B__u3181_/* $VF was: spr┋ㆁ */(sprupaa sprupaa) {
      sprwvn sprwvn = new sprwvn();
      sprupaa sprupaax = null;
      int a;
      int k = a = 0;

      while (true) {
         if (k >= sprupaa.size()) {
            sprupaax = sprupaax;
            break;
         }

         if (sprupaa.get(a) instanceof sprpoaa) {
            sprupaax = sprupaax = ((sprpoaa)sprupaa.get(a)).spr_u21C7__u2018_/* $VF was: spr⇇‘ */();
            break;
         }

         k = ++a;
      }

      if (sprupaax != null) {
         for (int j = a = 0; j < sprupaax.size(); j = ++a) {
            if (sprupaax.get(a) instanceof sprksaa) {
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, sprupaax.get(a));
            } else if (sprupaax.get(a) instanceof sprpoaa) {
               spr_u2503__u322D__u20DF_/* $VF was: spr┃㈭⃟ */(sprwvn, spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprupaax.get(a), sprpoaa.class));
            }
         }
      }

      return sprwvn;
   }

   public sprgoca(ActiveSlide activeslide, sprtxba sprtxba, sprzmy sprzmy, sprnjy sprnjy, long i, sprusy sprusy) {
      this.spr_u2026_ = activeslide;
      this.spr_u00B6_ = sprtxba;
      this.spr_u2020_ = sprzmy;
      this.spr_u2018_ = sprnjy;
      this.spr_u2031_ = i;
      this.spr_u203C_ = sprusy;
   }
}
