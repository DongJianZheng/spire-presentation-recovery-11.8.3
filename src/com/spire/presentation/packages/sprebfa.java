package com.spire.presentation.packages;

public class sprebfa extends sprjhea {
   private final sprjsea spr_u2031_;

   @Override
   public void spr_u224B__u00A9__uFEFF__u2014_/* $VF was: spr≋©﻿— */(int[] aint, byte[] abyte) {
      byte b0 = 0;

      int i;
      for (int j1 = i = 0; j1 < aint.length; j1 = ++i) {
         int j;
         byte b1 = (byte)((j = aint[i]) >> 16 & 0xFF);
         byte b2 = (byte)(j >> 8 & 0xFF);
         byte b3 = (byte)(j & 0xFF);
         double[] adouble2 = new double[3];
         byte b4 = 1;
         adouble2[0] = (b1 & 0xFF) / 255.0;
         adouble2[1] = (b2 & 0xFF) / 255.0;
         adouble2[2] = (b3 & 0xFF) / 255.0;
         double[] adouble = adouble2;
         double[] adouble3 = new double[4];
         b4 = 1;
         double[] adouble1 = adouble3;
         this.spr_u2031_.spr_u201D__u00A7__uFEFF__u2014_/* $VF was: spr”§﻿— */(adouble, adouble1);
         double d0 = adouble3[3] * 255.0;
         int k = 255 - (int)sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0, sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, adouble1[0] * 255.0));
         int l = 255 - (int)sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0, sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, adouble1[1] * 255.0));
         int i1 = 255 - (int)sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0, sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, adouble1[2] * 255.0));
         abyte[b0] = (byte)(
            255.0 - sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0, k * 0.299 + l * 0.587 + i1 * 0.114))
         );
         abyte[b0 + 1] = (byte)(
            255.0 - sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0, 128.0 - 0.16874 * k - 0.33126 * l + 0.5 * i1))
         );
         abyte[b0 + 2] = (byte)(
            255.0 - sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(0.0, sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0, 128.0 + 0.5 * k - 0.41869 * l - 0.08131 * i1))
         );
         int k1 = b0 + 3;
         b4 = (byte)sprrgga.spr_u251A__u203B__uFEFF__u2014_/* $VF was: spr┚※﻿— */(sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(255.0 - d0, 255.0), 0.0);
         b0 += 4;
         abyte[k1] = b4;
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   


   public sprebfa(com.spire.presentation.packages.sprwfa arg0, com.spire.presentation.packages.spreen arg1, com.spire.presentation.packages.spreen arg2) {
      super();
      ((com.spire.presentation.packages.sprjhea)(this)).spr_u2031_ = arg0;
      com.spire.presentation.packages.sprkmfa recoveredValue0 = com.spire.presentation.packages.sprkmfa.spr_u2512__u201C__uFEFF__u2014_();
      ((com.spire.presentation.packages.sprjhea)(this)).spr_u201D_ = recoveredValue0;
      com.spire.presentation.packages.sprjsea recoveredValue2 = new com.spire.presentation.packages.sprjsea();
      this.spr_u2031_ = recoveredValue2;
      tryExitrecoveredValue3: {
try {
         com.spire.presentation.packages.sprjsea recoveredValue4 = ((com.spire.presentation.packages.sprebfa)(this)).spr_u2031_;
         ((com.spire.presentation.packages.sprjsea)(recoveredValue4)).spr_u2155__u2122__uFEFF__u2014_((com.spire.presentation.packages.spreen)(arg1));
         
         break tryExitrecoveredValue3;
      } catch (com.spire.presentation.packages.sprjwea recoveredValue6) {
         com.spire.presentation.packages.sprjsea recoveredValue7 = ((com.spire.presentation.packages.sprebfa)(this)).spr_u2031_;
         com.spire.presentation.packages.sprbfea recoveredValue8 = com.spire.presentation.packages.sprpmfa.spr_u2013__u201C__uFEFF__u2014_();
         com.spire.presentation.packages.spreen recoveredValue9 = ((com.spire.presentation.packages.sprbfea)(recoveredValue8)).spr_u25D1__u250D_();
         ((com.spire.presentation.packages.sprjsea)(recoveredValue7)).spr_u2155__u2122__uFEFF__u2014_((com.spire.presentation.packages.spreen)(recoveredValue9));
         try {
            com.spire.presentation.packages.sprjsea recoveredValue10 = ((com.spire.presentation.packages.sprebfa)(this)).spr_u2031_;
            ((com.spire.presentation.packages.sprjsea)(recoveredValue10)).spr_u2155__u2122__uFEFF__u2014_((com.spire.presentation.packages.spreen)(arg2));
            return;
         } catch (com.spire.presentation.packages.sprjwea recoveredValue11) {
            com.spire.presentation.packages.sprjsea recoveredValue12 = ((com.spire.presentation.packages.sprebfa)(this)).spr_u2031_;
            com.spire.presentation.packages.sprbfea recoveredValue13 = com.spire.presentation.packages.sprpmfa.spr_u2522__u201C__uFEFF__u2014_();
            com.spire.presentation.packages.spreen recoveredValue14 = ((com.spire.presentation.packages.sprbfea)(recoveredValue13)).spr_u25D1__u250D_();
            ((com.spire.presentation.packages.sprjsea)(recoveredValue12)).spr_u2155__u2122__uFEFF__u2014_((com.spire.presentation.packages.spreen)(recoveredValue14));
            return;
         }
      }
      }
      try {
         com.spire.presentation.packages.sprjsea recoveredValue15 = ((com.spire.presentation.packages.sprebfa)(this)).spr_u2031_;
         ((com.spire.presentation.packages.sprjsea)(recoveredValue15)).spr_u2155__u2122__uFEFF__u2014_((com.spire.presentation.packages.spreen)(arg2));
         return;
      } catch (com.spire.presentation.packages.sprjwea recoveredValue16) {
         com.spire.presentation.packages.sprjsea recoveredValue17 = ((com.spire.presentation.packages.sprebfa)(this)).spr_u2031_;
         com.spire.presentation.packages.sprbfea recoveredValue18 = com.spire.presentation.packages.sprpmfa.spr_u2522__u201C__uFEFF__u2014_();
         com.spire.presentation.packages.spreen recoveredValue19 = ((com.spire.presentation.packages.sprbfea)(recoveredValue18)).spr_u25D1__u250D_();
         ((com.spire.presentation.packages.sprjsea)(recoveredValue17)).spr_u2155__u2122__uFEFF__u2014_((com.spire.presentation.packages.spreen)(recoveredValue19));
         return;
      }
   }
}
