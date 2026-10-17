package com.spire.presentation.packages;

import java.util.Iterator;

public class sprkuia implements sprhja {
   public static final spralq spr_u2031_ = spralq.spr_u233C__u252F_/* $VF was: spr⌼┯ */(new spralq());

   @Override
   public sprafja spr_u2525__u2019_/* $VF was: spr┥’ */(sprrqia sprrqia, sprxla sprxla) {
      sprsria sprsria;
      if ((sprsria = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprrqia, sprsria.class)) == null) {
         return null;
      }

      if (sprxla == null) {
         return null;
      }

      int i = sprsria.spr_u233E__u2534_/* $VF was: spr⌾┴ */().hashCode() ^ sprxla.hashCode();
      sprgtia sprgtia;
      return (sprgtia = (sprgtia)spr_u224C__u2533_/* $VF was: spr≌┳ */().spr_u2447__u00A9_/* $VF was: spr⑇© */(spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(i))) == null
         ? null
         : sprgtia.spr_u2543__u2328__uFEFF__u2014_/* $VF was: spr╃⌨﻿— */(sprrqia, sprxla);
   }

   @Override
   public boolean spr_u2506__u2018_/* $VF was: spr┆‘ */() {
      return true;
   }

   @Override
   public sprafja spr_u222E__u2019_/* $VF was: spr∮’ */(String s, sprrqia sprrqia, sprxla sprxla) {
      if (sprxla != null && s != null) {
         if (sprraia.spr_u222E__u2022__uFEFF__u2014_/* $VF was: spr∮•﻿— */(sprraia.spr_u2155__u21C6__uFEFF__u2014_/* $VF was: spr⅕⇆﻿— */(sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s)), "digest") == -1) {
            return null;
         }

         sprsria sprsria;
         if ((sprsria = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprrqia, sprsria.class)) == null) {
            return null;
         }

         sprgtia sprgtiax;
         if (!(sprgtiax = new sprgtia()).spr_u251E__u2512_/* $VF was: spr┞┒ */(s)) {
            return null;
         }

         int i = sprsria.spr_u233E__u2534_/* $VF was: spr⌾┴ */().hashCode() ^ sprxla.hashCode() ^ sprgtiax.spr_u2587__u2013_/* $VF was: spr▇– */().hashCode();
         sprgtia sprgtiax__local49_18;
         boolean flag = (sprgtiax__local49_18 = (sprgtia)spr_u224C__u2533_/* $VF was: spr≌┳ */().spr_u2447__u00A9_/* $VF was: spr⑇© */(spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(i))) == null;
         boolean flag1;
         if (flag) {
            sprgtiax__local49_18 = sprgtiax__local49_18;
            flag1 = flag;
         } else {
            if (!sprgtiax__local49_18.spr_u251E__u2512_/* $VF was: spr┞┒ */(s)) {
               return null;
            }

            flag1 = flag;
         }

         if (flag1) {
            spr_u224C__u2533_/* $VF was: spr≌┳ */().spr_u2545__u00AC_/* $VF was: spr╅¬ */(spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(i), sprgtiax__local49_18);
         }

         return sprgtiax__local49_18.spr_u2543__u2328__uFEFF__u2014_/* $VF was: spr╃⌨﻿— */(sprrqia, sprxla);
      } else {
         return null;
      }
   }

   public static spralq spr_u224C__u2533_/* $VF was: spr≌┳ */() {
      synchronized (spr_u2031_.getSyncRoot()) {
         spr_u2593__u2328__uFEFF__u2014_/* $VF was: spr▓⌨﻿— */(spr_u2031_.size());
      }

      return spr_u2031_;
   }

   @Override
   public String spr_u233E__u2019_/* $VF was: spr⌾’ */() {
      return sprtlo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002\u0018!\u00145\u0005");
   }

   public static void spr_u2593__u2328__uFEFF__u2014_/* $VF was: spr▓⌨﻿— */(int i) {
      if (i >= 10) {
         sprgtja sprgtjax = sprgtja.spr_u250C_.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
         sprgtja sprgtjax__local89_18 = sprgtja.spr_u250E__u2523_/* $VF was: spr┎┣ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */();
         sprwvn sprwvn = null;

         for (Object __boxedElement92 : spr_u2031_.spr_u257C__u00AC_/* $VF was: spr╼¬ */()) { int j = (Integer)__boxedElement92;
            sprgtia sprgtia;
            if (sprgtja.spr_u2533__u2440__uFEFF__u2014_/* $VF was: spr┳⑀﻿— */(
                  (sprgtia = (sprgtia)spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(j))).spr_u222C__u2327__uFEFF__u2014_/* $VF was: spr∬⌧﻿— */(), sprgtjax__local89_18
               )
               && sprgtja.spr_u222B__u2440__uFEFF__u2014_/* $VF was: spr∫⑀﻿— */(sprgtia.spr_u222C__u2327__uFEFF__u2014_/* $VF was: spr∬⌧﻿— */(), sprgtjax__local89_18).spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() > 6000000000L) {
               sprgtia.spr_u222C__u2327__uFEFF__u2014_/* $VF was: spr∬⌧﻿— */().spr_u2328__u2440__uFEFF__u2014_/* $VF was: spr⌨⑀﻿— */(sprgtjax__local89_18);
               if (sprwvn == null) {
                  sprwvn = new sprwvn();
               }

               sprwvn.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(j));
            }
         }

         Iterator iterator;
         if (sprwvn != null) {
            for (Iterator iterator1 = iterator = sprwvn.iterator(); iterator1.hasNext(); iterator1 = iterator) {
               int k = (Integer)iterator.next();
               spr_u2031_.spr_u2527__u00AC_/* $VF was: spr┧¬ */(spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(k));
            }
         }
      }
   }
}
