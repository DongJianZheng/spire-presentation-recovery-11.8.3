package com.spire.presentation.packages;

public class sprnya {
   private sprbne spr_u2031_;

   public sprfdb[] spr_u2156__u2042_/* $VF was: spr⅖⁂ */() {
      sprfdb[] asprfdb1 = new sprfdb[this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprfdb[] asprfdb = asprfdb1;

      int i;
      for (int j = i = 0; j != this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
         int k = i;
         sprfdb sprfdb = new sprfdb(spraje.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(i)));
         i++;
         asprfdb[k] = sprfdb;
      }

      return asprfdb;
   }

   public sprnya(sproce sproce, sprua sprua) throws sprfxa {
      if (sproce.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */().equals(sprm.spr_u258A__uFEFF__u2014_)) {
         sprayd sprayd = new sprayd(sprnte.spr_u2531__u201C_/* $VF was: spr┱“ */(sproce));

         try {
            this.spr_u2031_ = sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(sprayd.spr_u2528__u21A1_/* $VF was: spr┨↡ */(sprua));
         } catch (sprlqd sprlqd) {
            throw new sprfxa(
               new StringBuilder()
                  .insert(0, sprjgka.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017-\u0003!\u000e&B7\rc\u0007;\u00161\u0003 \u0016c\u0006\"\u0016\"Xc"))
                  .append(sprlqd.getMessage())
                  .toString(),
               sprlqd
            );
         }
      } else {
         throw new IllegalArgumentException(
            sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "9\u0013?\u000f%\r(\u001889=\t=].\u0018-\b5\u000f9\u000e|\u001e3\u0013/\t.\b?\t3\u000f|\n5\t4]8\u0018?\u000f%\r(\u0012.S"
            )
         );
      }
   }

   public sprnya(sproce sproce) {
      if (sproce.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */().equals(sprm.spr_u258A__uFEFF__u2014_)) {
         throw new IllegalArgumentException(
            sprjgka.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0007-\u00011\u001b3\u0016&\u0006\u0007\u00037\u0003c\u0010&\u00136\u000b1\u00070B \r-\u00117\u00106\u00017\r1B4\u000b7\nc\u0006&\u00011\u001b3\u0016,\u0010m"
            )
         );
      }

      this.spr_u2031_ = sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(sproce.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
   }
}
