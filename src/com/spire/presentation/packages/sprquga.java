package com.spire.presentation.packages;

public class sprquga extends sprxfga {
   private static char[] spr_u201D_;
   private sprfcga spr_u2031_;

   public sprquga(sprteha sprteha) {
      super(sprteha);
      if (sprteha != null && sprteha.spr_u2514__u21A0__uFEFF__u2014_/* $VF was: spr└↠﻿— */() == null) {
         this.spr_u2031_ = sprteha.spr_u2507__u21A0__uFEFF__u2014_/* $VF was: spr┇↠﻿— */();
      } else {
         throw new sprmxga(sproxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("_q\u0016aW~Sf\u0016$\u0016tDr"));
      }
   }

   static {
      char[] achar = new char[4];
      boolean flag = true;
      achar[0] = ' ';
      achar[1] = '\t';
      achar[2] = '\r';
      achar[3] = '\n';
      spr_u201D_ = achar;
   }

   public sprfcga spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return this.spr_u2031_;
   }

   @Override
   public String toString() {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = sprdlg.spr_u2156__u201C_/* $VF was: spr⅖“ */("ov.");
      astring[1] = this.spr_u2031_.toString();
      astring[2] = ")";
      return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
   }

   @Override
   public Object spr_u251D__u203B__uFEFF__u2014_/* $VF was: spr┝※﻿— */(sprnaha sprnaha) {
      Object object;
      sprxxga sprxxgax = (object = this.spr_u2031_.spr_u251D__u203B__uFEFF__u2014_/* $VF was: spr┝※﻿— */(sprnaha)) instanceof sprxxga ? (sprxxga)object : null;
      String s;
      if (sprxxgax != null) {
         s = "";

         for (sprxxga sprxxgax__local48_23 = sprxxgax; sprxxgax__local48_23.spr_u258A__u00AC_/* $VF was: spr▊¬ */(); sprxxgax__local48_23 = sprxxgax__local48_23) {
            String[] astring1 = new String[2];
            boolean flag = true;
            astring1[0] = sprxxgax__local48_23.spr_u2102__u2511_/* $VF was: sprℂ┑ */().spr_u2540_/* $VF was: spr╀ */();
            astring1[1] = " ";
            s = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s, sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring1));
         }
      } else {
         s = sprpyga.spr_u2444__u2019_/* $VF was: spr⑄’ */(object);
      }

      sprzzga sprzzga = sprnaha.spr_u2102__u2511_/* $VF was: sprℂ┑ */().spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      sprwvn sprwvn = new sprwvn();
      String[] astring = sprraia.spr_u257C__u222B__uFEFF__u2014_/* $VF was: spr╼∫﻿— */(s, spr_u201D_);

      int i;
      for (int j = i = 0; j < astring.length; j = ++i) {
         if (sprzzga.spr_u2579__u06E9__uFEFF__u2014_/* $VF was: spr╹۩﻿— */(astring[i])) {
            sprwvn.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprzzga.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */());
         }
      }

      sprwvn.sort(sproaha.spr_u2031_);
      return new sprmjha(sprnaha, sprwvn);
   }

   @Override
   public int spr_u246B__u2018_/* $VF was: spr⑫‘ */() {
      return 3;
   }

   @Override
   public boolean spr_u21A1__u2023_/* $VF was: spr↡‣ */() {
      return this.spr_u2031_.spr_u21A1__u2023_/* $VF was: spr↡‣ */();
   }
}
