package com.spire.presentation.packages;

public class sprkmz extends sprzmz {
   public static String spr_u203C_ = "urn:oasis:names:tc:opendocument:xmlns:style:1.0";
   public static String spr_u201D_ = "list-style";
   private sprwvn spr_u2031_ = new sprwvn();

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u258B__u253B_/* $VF was: spr▋┻ */("name", spr_u203C_);
   }

   public sprkmz(String s, String s1, String s2, sprywq sprywq) {
      super(s, s1, s2, sprywq);
   }

   @Override
   public void spr_u2515__u253B_/* $VF was: spr┕┻ */() {
      super.spr_u2515__u253B_/* $VF was: spr┕┻ */();
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "list-level-style-bullet";
      astring[1] = "list-level-style-number";
      sprzmz[] a;
      int i = (a = this.spr_u2504__u253B_/* $VF was: spr┄┻ */(astring, this.spr_u25A0__u250E_/* $VF was: spr■┎ */())).length;

      int ax;
      for (int k = ax = 0; k < i; k = ax) {
         sprzmz sprzmz = a[ax];
         ax++;
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, sprzmz);
      }
   }

   public void spr_u2544__u2592_/* $VF was: spr╄▒ */(String s) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */("display-name", spr_u203C_, s);
   }

   public boolean spr_u2507__u2594_/* $VF was: spr┇▔ */() {
      return this.spr_u00AE__u253C_/* $VF was: spr®┼ */("consecutive-numbering", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), false);
   }

   public void spr_u2503__u00AC_/* $VF was: spr┃¬ */(String s) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */("name", spr_u203C_, s);
   }

   public sprwvn spr_u253C__u2594_/* $VF was: spr┼▔ */() {
      return this.spr_u2031_;
   }

   public String spr_u2022__u2506_/* $VF was: spr•┆ */() {
      return this.spr_u258B__u253B_/* $VF was: spr▋┻ */("display-name", spr_u203C_);
   }

   public void spr_u2544__u2594_/* $VF was: spr╄▔ */(boolean i) {
      this.spr_u215B__u253B_/* $VF was: spr⅛┻ */("consecutive-numbering", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), (boolean)i);
   }
}
