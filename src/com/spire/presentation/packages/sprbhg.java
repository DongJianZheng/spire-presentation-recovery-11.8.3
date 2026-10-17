package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class sprbhg {
   private static Set spr_u203C_ = new HashSet();
   private static Map spr_u201D_ = new HashMap();
   private static Set spr_u2031_ = new HashSet();

   public static int spr_u2586__u2013_/* $VF was: spr▆– */(sprlem sprlem) {
      return (Integer)spr_u201D_.get(sprlem);
   }

   public static boolean spr_u2021__u2326_/* $VF was: spr‡⌦ */(sprlem sprlem) {
      return spr_u2031_.contains(sprlem);
   }

   public static sprgrk spr_u3020__u2328_/* $VF was: spr〠⌨ */(sprlem sprlem) {
      sprmr sprmr;
      if (!sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprdl.spr_u21C7_) && !sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprdl.spr_u21AE_)) {
         if (!sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprdl.spr_u232E_) && !sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprdl.spr_u203C_)) {
            throw new IllegalStateException(sprvro.spr_u2156__u201C_/* $VF was: spr⅖“ */("8,&,\"5#b,.*-?+9* "));
         }

         sprmr = new sprpzk();
      } else {
         sprmr = new sprxhl();
      }

      return new sprgrk(new sprhqk(sprmr), new sprxyk());
   }

   public static sprbj spr_u25A9__u2328_/* $VF was: spr▩⌨ */(sprlem sprlem, sprpl sprpl, int i, sprqrm sprqrm, char[] achar) {
      sprbvk sprbvk = new sprbvk(sprpl);
      sprbvk.spr_u2508__u2031_/* $VF was: spr┈‱ */(sprbvk.spr_u2042__u2030_/* $VF was: spr⁂‰ */(achar), sprqrm.spr_u252A_/* $VF was: spr┪ */(), sprqrm.spr_u2243__u21C6_/* $VF was: spr≃⇆ */().intValue());
      if (spr_u2021__u2326_/* $VF was: spr‡⌦ */(sprlem)) {
         return sprbvk.spr_u2122__u2031_/* $VF was: spr™‱ */(spr_u2586__u2013_/* $VF was: spr▆– */(sprlem));
      }

      sprbj sprbj = sprbvk.spr_u222F__u2030_/* $VF was: spr∯‰ */(spr_u2586__u2013_/* $VF was: spr▆– */(sprlem), i * 8);
      if (spr_u253A__u2327_/* $VF was: spr┺⌧ */(sprlem)) {
         sprwwk.spr_u2509__u2030_/* $VF was: spr┉‰ */(((sprtpk)((sprkpk)sprbj).spr_u25D1_/* $VF was: spr◑ */()).spr_u2447_/* $VF was: spr⑇ */());
      }

      return sprbj;
   }

   static {
      spr_u201D_.put(sprdl.spr_u2013_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(128));
      spr_u201D_.put(sprdl.spr_u222F__uFEFF__u2014_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(40));
      spr_u201D_.put(sprdl.spr_u21C7_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(192));
      spr_u201D_.put(sprdl.spr_u21AE_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(128));
      spr_u201D_.put(sprdl.spr_u232E_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(128));
      spr_u201D_.put(sprdl.spr_u203C_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(40));
      spr_u2031_.add(sprdl.spr_u2013_);
      spr_u2031_.add(sprdl.spr_u222F__uFEFF__u2014_);
      spr_u203C_.add(sprdl.spr_u21AE_);
      spr_u203C_.add(sprdl.spr_u21C7_);
   }

   public static boolean spr_u253A__u2327_/* $VF was: spr┺⌧ */(sprlem sprlem) {
      return spr_u203C_.contains(sprlem);
   }

   public static sprsf spr_u2022__u2326_/* $VF was: spr•⌦ */(sprlem sprlem, sprpl sprpl, sprqrm sprqrm, char[] achar) {
      sprbvk sprbvk = new sprbvk(sprpl);
      sprbvk.spr_u2508__u2031_/* $VF was: spr┈‱ */(sprbvk.spr_u2042__u2030_/* $VF was: spr⁂‰ */(achar), sprqrm.spr_u252A_/* $VF was: spr┪ */(), sprqrm.spr_u2243__u21C6_/* $VF was: spr≃⇆ */().intValue());
      sprtpk sprtpk = (sprtpk)sprbvk.spr_u257D__u2030_/* $VF was: spr╽‰ */(sprpl.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() * 8);
      sprfwk sprfwk;
      (sprfwk = new sprfwk(sprpl)).spr_u2547__u2013_/* $VF was: spr╇– */(sprtpk);
      return new sprgng(sprlem, sprqrm, sprfwk, achar);
   }
}
