package com.spire.presentation.packages;

public class spryiga extends sprzsga {
   public static String[] spr_u2026_;
   public static String[] spr_u203C_;
   public static int[] spr_u201D_;
   private boolean spr_u2031_;

   static {
      String[] astring = new String[13];
      boolean flag = true;
      astring[0] = "M";
      astring[1] = sprspo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Za");
      astring[2] = sprqog.spr_u2156__u201C_/* $VF was: spr⅖“ */("T");
      astring[3] = sprspo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Zh");
      astring[4] = sprqog.spr_u2156__u201C_/* $VF was: spr⅖“ */("S");
      astring[5] = sprspo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ao");
      astring[6] = sprqog.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\");
      astring[7] = sprspo.spr_u2156__u201C_/* $VF was: spr⅖“ */("A`");
      astring[8] = "X";
      astring[9] = sprqog.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004H");
      astring[10] = sprspo.spr_u2156__u201C_/* $VF was: spr⅖“ */("z");
      astring[11] = sprqog.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004F");
      astring[12] = sprspo.spr_u2156__u201C_/* $VF was: spr⅖“ */("e");
      spr_u203C_ = astring;
      astring = new String[13];
      flag = true;
      astring[0] = "m";
      astring[1] = "cm";
      astring[2] = "d";
      astring[3] = sprqog.spr_u2156__u201C_/* $VF was: spr⅖“ */(".t");
      astring[4] = "c";
      astring[5] = sprspo.spr_u2156__u201C_/* $VF was: spr⅖“ */("aO");
      astring[6] = "l";
      astring[7] = sprqog.spr_u2156__u201C_/* $VF was: spr⅖“ */("5|");
      astring[8] = "x";
      astring[9] = sprspo.spr_u2156__u201C_/* $VF was: spr⅖“ */("pT");
      astring[10] = "v";
      astring[11] = sprqog.spr_u2156__u201C_/* $VF was: spr⅖“ */("$f");
      astring[12] = "i";
      spr_u2026_ = astring;
      int[] aint = new int[13];
      flag = true;
      aint[0] = 1000;
      aint[1] = 900;
      aint[2] = 500;
      aint[3] = 400;
      aint[4] = 100;
      aint[5] = 90;
      aint[6] = 50;
      aint[7] = 40;
      aint[8] = 10;
      aint[9] = 9;
      aint[10] = 5;
      aint[11] = 4;
      aint[12] = 1;
      spr_u201D_ = aint;
   }

   @Override
   public void spr_u253A__u203B__uFEFF__u2014_/* $VF was: spr┺※﻿— */(sprghha sprghha, double d0) {
      if (!(d0 < 1.0) && !(d0 > 4999.0)) {
         d0 = sprekga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(d0);

         int i;
         for (int j = i = 0; j < spr_u201D_.length; j = ++i) {
            while (spr_u201D_[i] <= d0) {
               double d1;
               if (this.spr_u2031_) {
                  d1 = d0;
                  sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(spr_u203C_[i]);
               } else {
                  sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(spr_u2026_[i]);
                  d1 = d0;
               }

               d0 = d1 - spr_u201D_[i];
            }

            if (d0 == 0.0) {
               return;
            }
         }
      } else {
         sprghha.spr_u2018__u21C7__uFEFF__u2014_/* $VF was: spr‘⇇﻿— */(d0);
      }
   }

   public spryiga(String s, boolean i) {
      super(s);
      this.spr_u2031_ = (boolean)i;
   }
}
