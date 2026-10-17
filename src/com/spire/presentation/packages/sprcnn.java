package com.spire.presentation.packages;

@sprtea
public class sprcnn {
   public static final String spr_u2013_ = "/Lbl";
   public static final String spr_uFEFF__u2014_ = "/Table";
   public static final String spr_u00AC_ = "/L";
   public static final String spr_uFE3B_ = "/TR";
   public static final String spr_u203B_ = "/Figure";
   public static final String spr_u00A7_ = "/TD";
   public static final String spr_u2046_ = "/H";
   public static final String spr_u2122_ = "/Note";
   public static final String spr_u2021_ = "/LI";
   public static final String spr_u2022_ = "/LBody";
   public static final String spr_u00AE_ = "/Footnote";
   public static final String spr_u00A9_ = "/Part";
   public static final String spr_u2019_ = "/H";
   public static final String spr_u00B6_ = "/P";
   public static final String spr_u201C_ = "/Annotation";
   public static final String spr_u2018_ = "/TH";
   public static final String spr_u2020_ = "/Artifact";
   public static final String spr_u2026_ = "/Endnote";
   public static final String spr_u203C_ = "/Formula";
   public static final String spr_u201D_ = "/Sect";
   public static final String spr_u2031_ = "/Link";

   public static void spr_u2583__u250B_/* $VF was: spr▃┋ */(spryjn spryjn) {
      spryjn.spr_u2544__u250A_/* $VF was: spr╄┊ */("/Footnote", "/Note");
      spryjn.spr_u2544__u250A_/* $VF was: spr╄┊ */("/Endnote", "/Note");
      spryjn.spr_u2544__u250A_/* $VF was: spr╄┊ */("/Annotation", "/Sect");
   }

   public static String spr_u2327__u250C_/* $VF was: spr⌧┌ */(int i) {
      String s = sprzgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\bVC\u001aE");
      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = "/H";
      aobject[1] = i;
      return sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject);
   }

   public static String spr_u2521__u250C_/* $VF was: spr┡┌ */(sprznn sprznn) {
      switch (sprznn.spr_u2583_/* $VF was: spr▃ */()) {
         case 0:
         case 2:

            return "/Figure";
         case 1:
            return "/Formula";
         default:
            return "/Figure";
      }
   }

   public static String spr_u222F__u250C_/* $VF was: spr∯┌ */(sprwmn sprwmn) {
      return sprwmn.spr_u2022__u2509_/* $VF was: spr•┉ */() ? "/TH" : "/TD";
   }
}
