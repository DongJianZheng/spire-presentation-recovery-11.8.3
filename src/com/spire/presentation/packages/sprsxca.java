package com.spire.presentation.packages;

public class sprsxca {
   public static final sprgtja spr_u2031_ = new sprgtja(1970, 1, 1);

   public static sprgtja spr_u250A__u2159_/* $VF was: spr┊⅙ */(long i) {
      return new sprgtja(i * 10000L + spr_u2031_.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */());
   }

   public static long spr_u2447__u2159_/* $VF was: spr⑇⅙ */(sprgtja sprgtja) {
      if (sprgtja.spr_u203C__u2444__uFEFF__u2014_/* $VF was: spr‼⑄﻿— */(spr_u2031_.spr_u215C__u2530_/* $VF was: spr⅜┰ */()) < 0) {
         throw new sprquha(sprqkh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\SlWL[uW8Dy^mW8_yK8\\wF8P}\u0012zW~]jW8FpW8Wh]{Z"), "dateTime");
      } else {
         return (sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() - spr_u2031_.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */()) / 10000L;
      }
   }

   public static long spr_u3180__u2158_/* $VF was: sprㆀ⅘ */() {
      return spr_u2447__u2159_/* $VF was: spr⑇⅙ */(sprgtja.spr_u258A__u2440__uFEFF__u2014_/* $VF was: spr▊⑀﻿— */().spr_u215C__u2530_/* $VF was: spr⅜┰ */());
   }
}
