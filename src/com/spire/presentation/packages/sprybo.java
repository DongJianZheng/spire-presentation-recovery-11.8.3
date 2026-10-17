package com.spire.presentation.packages;

@sprtea
public abstract class sprybo {
   private boolean spr_u2031_;

   public static String spr_u252D__u250B_/* $VF was: spr┭┋ */(int i) {
      String s = sprxsp.spr_u253A__u252A_/* $VF was: spr┺┪ */(i);
      String s1 = sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("^\u000bX@\u0014F");
      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = sprebp.spr_u2506__u2528_/* $VF was: spr┆┨ */(s.charAt(0));
      aobject[1] = s.length() > 1 ? sprebp.spr_u2506__u2528_/* $VF was: spr┆┨ */(s.charAt(1)) : "";
      return sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject);
   }

   @sprtea
   public sprybo(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public static String spr_u21AE__u2510_/* $VF was: spr↮┐ */(int[] aint) {
      if (aint.length == 1) {
         return spr_u252D__u250B_/* $VF was: spr┭┋ */(aint[0]);
      }

      StringBuilder stringbuilder = new StringBuilder();
      int[] aint1 = aint;
      int i = aint.length;

      int j;
      for (int k = j = 0; k < i; k = j) {
         sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, spr_u252D__u250B_/* $VF was: spr┭┋ */(aint1[j++]));
      }

      return stringbuilder.toString();
   }

   public abstract void spr_u25A4__u2510_/* $VF was: spr▤┐ */(sprcrn sprcrn);

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 3 ^ 5;
      int l1 = (3 ^ 5) << 3 ^ 3;
      int i2 = 5 << 4 ^ 3 << 2 ^ 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   @sprtea
   public void spr_u25A1__u2510_/* $VF was: spr□┐ */(sprcrn sprcrn, String s) {
      spryjn spryjn = sprcrn.spr_u258E__u2507_/* $VF was: spr▎┇ */();
      spryjn.spr_u25CD__u250A_/* $VF was: spr◍┊ */(
         sprwys.spr_u2156__u201C_/* $VF was: spr⅖“ */("-2K5K\u001fk\u0005\"^R\u0003m\u0012Q\u0014vQd\u0018l\u0015p\u0014q\u001ew\u0003a\u0014\"\u0013g\u0016k\u001f")
      );
      spryjn.spr_u25CD__u250A_/* $VF was: spr◍┊ */(sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n\u0014\u001bARFO\u0005Y@\\LU"));
      spryjn.spr_u25CD__u250A_/* $VF was: spr◍┊ */(sprwys.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013g\u0016k\u001fa\u001cc\u0001"));
      spryjn.spr_u25CD__u250A_/* $VF was: spr◍┊ */(sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nxl\u007fvBVO@VlUCT"));
      spryjn.spr_u25CD__u250A_/* $VF was: spr◍┊ */(sprwys.spr_u2156__u201C_/* $VF was: spr⅖“ */(">M\"^P\u0014e\u0018q\u0005p\b\"YC\u0015m\u0013gX"));
      spryjn.spr_u25CD__u250A_/* $VF was: spr◍┊ */(sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014jIA^WRK\\\u0005\u0013pxv\u0012"));
      spryjn.spr_u25CD__u250A_/* $VF was: spr◍┊ */(sprwys.spr_u2156__u201C_/* $VF was: spr⅖“ */("^Q\u0004r\u0001n\u0014o\u0014l\u0005\"A"));
      spryjn.spr_u25CD__u250A_/* $VF was: spr◍┊ */(sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\u0005\u0005_@]"));
      spryjn.spr_u2538__u250A_/* $VF was: spr┸┊ */(sprwys.spr_u2156__u201C_/* $VF was: spr⅖“ */("-2O\u0010r?c\u001cgQ-\n2\f\"\u0015g\u0017"), s);
      spryjn.spr_u2538__u250A_/* $VF was: spr┸┊ */(
         sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014fvDKqBU^\u0005@\u0015F\u0005_@]"), this.spr_u2031_ ? sprwys.spr_u2156__u201C_/* $VF was: spr⅖“ */("C") : "1"
      );
      spryjn.spr_u25CD__u250A_/* $VF was: spr◍┊ */(sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n\u0005Y@\\LUFTA^VKDX@IDUB^"));
      spryjn.spr_u25CD__u250A_/* $VF was: spr◍┊ */(sprwys.spr_u2156__u201C_/* $VF was: spr⅖“ */(">A2A2O>7D7DO"));
      spryjn.spr_u25CD__u250A_/* $VF was: spr◍┊ */(sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("^K_FTA^VKDX@IDUB^"));
      this.spr_u25A4__u2510_/* $VF was: spr▤┐ */(sprcrn);
      spryjn.spr_u25CD__u250A_/* $VF was: spr◍┊ */(sprwys.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014l\u0015a\u001cc\u0001"));
      spryjn.spr_u25CD__u250A_/* $VF was: spr◍┊ */(sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("xhZUuDV@\u001bFNWI@UQ_LXQ\u001b\nxhZU\u001bA^CRK^W^VTPIF^\u0005KJK"));
      spryjn.spr_u25CD__u250A_/* $VF was: spr◍┊ */("end");
      spryjn.spr_u25CD__u250A_/* $VF was: spr◍┊ */("end");
   }
}
