package com.spire.presentation.packages;

public class sprqiha extends sprspga {
   public static String spr_u2444__u21A1__uFEFF__u2014_/* $VF was: spr⑄↡﻿— */(String s) {
      sprghha sprghha = new sprghha();
      int i = 0;

      int j;
      for (int k = j = 0; k < s.length(); k = ++j) {
         char c0;
         if ((c0 = s.charAt(j)) >= ' ' && c0 <= 127) {
            boolean flag = false;
            boolean flag1;
            switch (c0) {
               case '"':
               case '&':
               case '\'':
               case '<':
               case '>':
                  flag1 = true;


                  flag = true;
                  break;
               default:
                  flag1 = spr_u2109__u2023__uFEFF__u2014_/* $VF was: spr℉‣﻿— */(c0);
            }

            if (flag1) {
               sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(spr_u215C__u2504_/* $VF was: spr⅜┄ */(sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, i, j - i)));
               sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */(c0);
               i = j + 1;
            }
         }
      }

      if (i < s.length()) {
         sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(spr_u215C__u2504_/* $VF was: spr⅜┄ */(sprraia.spr_u2545__u222B__uFEFF__u2014_/* $VF was: spr╅∫﻿— */(s, i)));
      }

      return sprghha.toString();
   }


   private sprqiha() {
      java.lang.String recoveredValue0 = "<)'a/4&";
      java.lang.String recoveredValue1 = com.spire.presentation.packages.sprfuy.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
      super((java.lang.String)(recoveredValue1));
      return;
   }
}
