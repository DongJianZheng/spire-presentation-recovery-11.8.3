package com.spire.presentation.packages;

public class sprzbja implements sprhja {
   @Override
   public sprafja spr_u2525__u2019_/* $VF was: spr┥’ */(sprrqia sprrqia, sprxla sprxla) {
      return spr_u21A0__u232B__uFEFF__u2014_/* $VF was: spr↠⌫﻿— */(sprrqia, sprxla);
   }

   @Override
   public sprafja spr_u222E__u2019_/* $VF was: spr∮’ */(String s, sprrqia sprrqia, sprxla sprxla) {
      if (sprxla != null && s != null) {
         return sprraia.spr_u257A__u21C6__uFEFF__u2014_/* $VF was: spr╺⇆﻿— */(
                  sprraia.spr_u2155__u21C6__uFEFF__u2014_/* $VF was: spr⅕⇆﻿— */(sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s)), sprucda.spr_u2156__u201C_/* $VF was: spr⅖“ */("yzhrx"), (short)4
               )
               == -1
            ? null
            : spr_u21A0__u232B__uFEFF__u2014_/* $VF was: spr↠⌫﻿— */(sprrqia, sprxla);
      } else {
         return null;
      }
   }

   public static byte[] spr_u2557__u2513_/* $VF was: spr╗┓ */(String s) {
      int i;
      byte[] abyte1 = new byte[i = s.length()];
      i--;
      byte b0 = 1;
      byte[] abyte = abyte1;

      for (int j = i; j >= 0; j = i) {
         int k = i;
         b0 = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(s.charAt(i), 4);
         i--;
         abyte[k] = b0;
      }

      return abyte;
   }

   @Override
   public boolean spr_u2506__u2018_/* $VF was: spr┆‘ */() {
      return true;
   }

   @Override
   public String spr_u233E__u2019_/* $VF was: spr⌾’ */() {
      return sprqwl.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u0001`\tp");
   }

   public static sprafja spr_u21A0__u232B__uFEFF__u2014_/* $VF was: spr↠⌫﻿— */(sprrqia sprrqia, sprxla sprxla) {
      sprsria sprsria;
      if ((sprsria = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprrqia, sprsria.class)) != null && sprxla != null) {
         sprasia sprasia;
         if ((sprasia = sprxla.spr_u2590__u201C_/* $VF was: spr▐“ */(sprsria.spr_u258B__u2328__uFEFF__u2014_/* $VF was: spr▋⌨﻿— */(), sprucda.spr_u2156__u201C_/* $VF was: spr⅖“ */("yzhrx"))) == null) {
            return null;
         }

         String s;
         if ((s = sprasia.spr_u257D__u250C_/* $VF was: spr╽┌ */()) != null && !"".equals(s)) {
            String s1 = sprasia.spr_u2522_/* $VF was: spr┢ */();
            String s2;
            byte[] abyte;
            if ((s2 = sprasia.spr_u2580__u250A_/* $VF was: spr▀┊ */()) != null && !"".equals(s2) && !"".equals(sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s2))) {
               String[] astring = new String[5];
               boolean flag = true;
               astring[0] = s2;
               astring[1] = "\\";
               astring[2] = s;
               astring[3] = ":";
               astring[4] = s1;
               abyte = spr_u2557__u2513_/* $VF was: spr╗┓ */(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
            } else {
               String[] astring2 = new String[3];
               boolean flag2 = true;
               astring2[0] = s;
               astring2[1] = ":";
               astring2[2] = s1;
               abyte = spr_u2557__u2513_/* $VF was: spr╗┓ */(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring2));
            }

            String[] astring1 = new String[2];
            boolean flag1 = true;
            astring1[0] = sprqwl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"r\u0013z\u00033");
            astring1[1] = sprpkja.spr_u251D__u2021_/* $VF was: spr┝‡ */(abyte);
            String s3 = sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring1);
            return new sprafja(s3);
         } else {
            return null;
         }
      } else {
         return null;
      }
   }
}
