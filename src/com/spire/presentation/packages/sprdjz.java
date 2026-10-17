package com.spire.presentation.packages;

public class sprdjz extends sprzmz {
   public static String spr_u2026_ = "urn:oasis:names:tc:opendocument:xmlns:xsl-fo-compatible:1.0";
   public static String spr_u203C_ = "urn:oasis:names:tc:opendocument:xmlns:table:1.0";
   public static String spr_u201D_ = "table-template";
   public static sprgnz spr_u2031_;

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u258A__u253B_/* $VF was: spr▊┻ */("name", spr_u203C_, "");
   }

   public void spr_u2023__u2592_/* $VF was: spr‣▒ */(byte i) {
      this.spr_u2505__u2591_/* $VF was: spr┅░ */(spr_u2031_, "last-row-start-column", spr_u203C_, i);
   }

   public void spr_u2540__u2591_/* $VF was: spr╀░ */(byte i) {
      this.spr_u2505__u2591_/* $VF was: spr┅░ */(spr_u2031_, "first-row-end-column", spr_u203C_, i);
   }

   public byte spr_u2109__u2590_/* $VF was: spr℉▐ */() {
      return (byte)this.spr_u252C__u2591_/* $VF was: spr┬░ */(spr_u2031_, "last-row-end-column", spr_u203C_, sprloz.spr_u2026_.spr_u2540_/* $VF was: spr╀ */());
   }

   public void spr_u232E__u2591_/* $VF was: spr⌮░ */(byte i) {
      this.spr_u2505__u2591_/* $VF was: spr┅░ */(spr_u2031_, "last-row-end-column", spr_u203C_, i);
   }

   public byte spr_u21A0__u2592_/* $VF was: spr↠▒ */() {
      return (byte)this.spr_u252C__u2591_/* $VF was: spr┬░ */(spr_u2031_, "first-row-end-column", spr_u203C_, sprloz.spr_u2026_.spr_u2540_/* $VF was: spr╀ */());
   }

   public byte spr_u215C__u2591_/* $VF was: spr⅜░ */() {
      return (byte)this.spr_u252C__u2591_/* $VF was: spr┬░ */(spr_u2031_, "last-row-start-column", spr_u203C_, sprloz.spr_u2026_.spr_u2540_/* $VF was: spr╀ */());
   }

   public void spr_u2503__u00AC_/* $VF was: spr┃¬ */(String s) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */("name", spr_u203C_, s);
   }

   public sprdjz(String s, String s1, String s2, sprywq sprywq) {
      super(s, s1, s2, sprywq);
   }

   public void spr_u21C6__u2591_/* $VF was: spr⇆░ */(byte i) {
      this.spr_u2505__u2591_/* $VF was: spr┅░ */(spr_u2031_, "first-row-start-column", spr_u203C_, i);
   }

   public byte spr_u2500__u2591_/* $VF was: spr─░ */() {
      return (byte)this.spr_u252C__u2591_/* $VF was: spr┬░ */(spr_u2031_, "first-row-start-column", spr_u203C_, sprloz.spr_u2026_.spr_u2540_/* $VF was: spr╀ */());
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "columns";
      astring[1] = "row";
      spr_u2031_ = new sprgnz(astring);
   }
}
