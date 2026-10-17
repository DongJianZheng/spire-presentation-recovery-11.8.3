package com.spire.presentation.packages;

public class sprhmga extends sprzsga {
   public static char[] spr_u203C_;
   private boolean spr_u201D_;
   public static char[] spr_u2031_;

   public static void spr_u222F__u203C__uFEFF__u2014_/* $VF was: spr∯‼﻿— */(sprghha sprghha, double d0, char[] achar) {
      if ((d0 = sprekga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(d0)) != 0.0) {
         if (d0 > achar.length) {
            spr_u222F__u203C__uFEFF__u2014_/* $VF was: spr∯‼﻿— */(sprghha, Math.floor((d0 - 1.0) / achar.length), achar);
         }

         sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */(achar[((int)d0 - 1) % achar.length]);
      }
   }

   public sprhmga(String s, boolean i) {
      super(s);
      this.spr_u201D_ = (boolean)i;
   }

   static {
      char[] achar = new char[26];
      boolean flag = true;
      achar[0] = 'A';
      achar[1] = 'B';
      achar[2] = 'C';
      achar[3] = 'D';
      achar[4] = 'E';
      achar[5] = 'F';
      achar[6] = 'G';
      achar[7] = 'H';
      achar[8] = 'I';
      achar[9] = 'J';
      achar[10] = 'K';
      achar[11] = 'L';
      achar[12] = 'M';
      achar[13] = 'N';
      achar[14] = 'O';
      achar[15] = 'P';
      achar[16] = 'Q';
      achar[17] = 'R';
      achar[18] = 'S';
      achar[19] = 'T';
      achar[20] = 'U';
      achar[21] = 'V';
      achar[22] = 'W';
      achar[23] = 'X';
      achar[24] = 'Y';
      achar[25] = 'Z';
      spr_u203C_ = achar;
      achar = new char[26];
      flag = true;
      achar[0] = 'a';
      achar[1] = 'b';
      achar[2] = 'c';
      achar[3] = 'd';
      achar[4] = 'e';
      achar[5] = 'f';
      achar[6] = 'g';
      achar[7] = 'h';
      achar[8] = 'i';
      achar[9] = 'j';
      achar[10] = 'k';
      achar[11] = 'l';
      achar[12] = 'm';
      achar[13] = 'n';
      achar[14] = 'o';
      achar[15] = 'p';
      achar[16] = 'q';
      achar[17] = 'r';
      achar[18] = 's';
      achar[19] = 't';
      achar[20] = 'u';
      achar[21] = 'v';
      achar[22] = 'w';
      achar[23] = 'x';
      achar[24] = 'y';
      achar[25] = 'z';
      spr_u2031_ = achar;
   }

   @Override
   public void spr_u253A__u203B__uFEFF__u2014_/* $VF was: spr┺※﻿— */(sprghha sprghha, double d0) {
      spr_u222F__u203C__uFEFF__u2014_/* $VF was: spr∯‼﻿— */(sprghha, d0, this.spr_u201D_ ? spr_u203C_ : spr_u2031_);
   }
}
