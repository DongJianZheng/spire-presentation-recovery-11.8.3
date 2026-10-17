package com.spire.presentation.packages;

public abstract class sprzsga {
   public String spr_u2031_;

   public static sprzsga spr_u2513__u203C__uFEFF__u2014_/* $VF was: spr┓‼﻿— */(String s, String s1, char i, int j) {
      switch (s1.charAt(0)) {
         case '0':
         case '1':
            int l = 1;


            int k = 1;

            while (l < s1.length() && sprmbka.spr_u2154__u2447__uFEFF__u2014_/* $VF was: spr⅔⑇﻿— */(s1, k)) {
               l = ++k;
            }

            return new sprhsga(s, k, (char)i, j);
         case 'A':
            return new sprhmga(s, true);
         case 'I':
            return new spryiga(s, true);
         case 'a':
            return new sprhmga(s, false);
         case 'i':
            return new spryiga(s, false);
         default:
            return new sprhsga(s, 1, (char)i, j);
      }
   }

   public abstract void spr_u253A__u203B__uFEFF__u2014_/* $VF was: spr┺※﻿— */(sprghha sprghha, double d0);

   public sprzsga(String s) {
      this.spr_u2031_ = s;
   }
}
