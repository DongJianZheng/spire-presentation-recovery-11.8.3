package com.spire.presentation.packages;

import java.io.IOException;

public class sprhrc {
   public static sprdce spr_u2556__u2031_/* $VF was: spr╖‱ */(sprhgb sprhgb) throws IOException {
      if (sprhgb instanceof sprmtc) {
         sprmtc sprmtc = (sprmtc)sprhgb;
         return new sprdce(new sprije(sprm.spr_u2523_, sprume.spr_u201D_), new sprfae(sprmtc.spr_u2542__uFE3B_/* $VF was: spr╂︻ */(), sprmtc.spr_u2555__uFE3B_/* $VF was: spr╕︻ */()));
      }

      if (sprhgb instanceof spruld) {
         spruld spruld = (spruld)sprhgb;
         return new sprdce(new sprije(sprtk.spr_u2327_), new sprooe(spruld.spr_u3181_()));
      }

      if (sprhgb instanceof sprwmd) {
         sprwmd sprwmd;
         sprqid sprqid;
         spruxd spruxd;
         if ((sprqid = (sprwmd = (sprwmd)sprhgb).spr_u25D1_/* $VF was: spr◑ */()) == null) {
            spruxd = new spruxd(sprume.spr_u201D_);
         } else if (sprqid instanceof sprmjd) {
            spruxd = new spruxd(((sprmjd)sprqid).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
         } else {
            sprfpd sprfpd = new sprfpd(
               sprqid.spr_u00AC__u203C_/* $VF was: spr¬‼ */(),
               sprqid.spr_u2584__u2020_/* $VF was: spr▄† */(),
               sprqid.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
               sprqid.spr_u2507__u2046_/* $VF was: spr┇⁆ */(),
               sprqid.spr_u222E__u2031_/* $VF was: spr∮‱ */()
            );
            spruxd = new spruxd(sprfpd);
         }

         sprxue sprxue = (sprxue)new sprhud(sprwmd.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */()).spr_u201C_/* $VF was: spr“ */();
         return new sprdce(new sprije(sprtk.spr_u00A7_, spruxd), sprxue.spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
      } else {
         throw new IOException(sprwtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("S:A\u007fH>J>U:L:J,\u00181W+\u0018-]<W8V6K:\\q"));
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 5 << 1;
      int k1 = 5 << 4 ^ 5;
      int l1 = 1 << 3 ^ 4;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }
}
