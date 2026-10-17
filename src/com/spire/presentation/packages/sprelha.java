package com.spire.presentation.packages;

public class sprelha {
   public static String spr_u250C__u21AE__uFEFF__u2014_/* $VF was: spr┌↮﻿— */(String s) {
      String s1 = spr_u21A0__u21AE__uFEFF__u2014_/* $VF was: spr↠↮﻿— */(s);
      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = sprmbka.spr_u25A8__u2446__uFEFF__u2014_/* $VF was: spr▨⑆﻿— */(s1.charAt(0), sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
      aobject[1] = sprraia.spr_u2545__u222B__uFEFF__u2014_/* $VF was: spr╅∫﻿— */(s1, 1);
      return sprraia.spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(aobject);
   }

   public static String spr_u21A0__u21AE__uFEFF__u2014_/* $VF was: spr↠↮﻿— */(String s) {
      if (s == null) {
         throw new sprdmia();
      }

      if (s.length() == 0) {
         return sprhym.spr_u2156__u201C_/* $VF was: spr⅖“ */("!-\r4");
      }

      String s1 = "";
      if (!Character.isLetter(s.charAt(0)) && s.charAt(0) != '_') {
         s1 = sprycga.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\u0001Y\u0018");
      }

      int i;
      for (int j = i = 0; j < s.length(); j = ++i) {
         char c0;
         if (Character.isLetterOrDigit(c0 = s.charAt(i)) || c0 == '_') {
            s1 = sprraia.spr_u2501__u222B__uFEFF__u2014_/* $VF was: spr━∫﻿— */(s1, c0);
         }
      }

      if (s1.length() > 400) {
         s1 = sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s1, 0, 400);
      }

      return s1;
   }

   public static String spr_u25A0__u21AE__uFEFF__u2014_/* $VF was: spr■↮﻿— */(String s) {
      String s1 = spr_u21A0__u21AE__uFEFF__u2014_/* $VF was: spr↠↮﻿— */(s);
      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = sprmbka.spr_u2242__u2447__uFEFF__u2014_/* $VF was: spr≂⑇﻿— */(s1.charAt(0), sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
      aobject[1] = sprraia.spr_u2545__u222B__uFEFF__u2014_/* $VF was: spr╅∫﻿— */(s1, 1);
      return sprraia.spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(aobject);
   }
}
