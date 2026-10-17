package com.spire.presentation.packages;

public class sprdyda implements sprhja {
   public static spralq spr_u2031_ = new spralq();

   @Override
   public boolean spr_u2506__u2018_/* $VF was: spr┆‘ */() {
      return false;
   }

   @Override
   public String spr_u233E__u2019_/* $VF was: spr⌾’ */() {
      return "NTLM";
   }

   @Override
   public sprafja spr_u2525__u2019_/* $VF was: spr┥’ */(sprrqia sprrqia, sprxla sprxla) {
      return null;
   }

   @Override
   public sprafja spr_u222E__u2019_/* $VF was: spr∮’ */(String s, sprrqia sprrqia, sprxla sprxla) {
      if (sprxla != null && s != null) {
         String s1;
         if (sprraia.spr_u222E__u2022__uFEFF__u2014_/* $VF was: spr∮•﻿— */(
               sprraia.spr_u2155__u21C6__uFEFF__u2014_/* $VF was: spr⅕⇆﻿— */(s1 = sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s)), sprzyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("@;B\"")
            )
            == -1) {
            return null;
         }

         char[] achar = new char[2];
         boolean flag = true;
         achar[0] = ' ';
         achar[1] = '\t';
         int i;
         sprrqia sprrqiax;
         if ((i = sprraia.spr_u2521__u222B__uFEFF__u2014_/* $VF was: spr┡∫﻿— */(s1, achar)) != -1) {
            s1 = sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(sprraia.spr_u2545__u222B__uFEFF__u2014_/* $VF was: spr╅∫﻿— */(s1, i));
            sprrqiax = sprrqia;
         } else {
            s1 = null;
            sprrqiax = sprrqia;
         }

         sprsria sprsria;
         if ((sprsria = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprrqiax, sprsria.class)) == null) {
            return null;
         }

         synchronized (spr_u2031_) {
            spribea spribea;
            if ((spribea = (spribea)spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprsria)) == null) {
               spribea = new spribea();
               spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprsria, spribea);
            }

            return spribea.spr_u222E__u2019_/* $VF was: spr∮’ */(s1, sprrqia, sprxla);
         }
      } else {
         return null;
      }
   }
}
