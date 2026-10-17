package com.spire.presentation.packages;

import com.spire.presentation.converter.equation.word.dls.collections.entityCollection.ObjectMethod;

public class sprnqea extends sprhsea {
   private byte spr_u201D_;
   private final sprvna spr_u2031_;

   public sprnqea(int i, int j, sprvna sprvna) {
      super(i, j, 1, 8);
      if (sprvna == null) {
         throw new sprkyja(ObjectMethod.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005\"\u0019&\u00017\u0010"));
      }

      this.spr_u2031_ = sprvna;
   }

   @Override
   public void spr_u253D__u2122__uFEFF__u2014_(int[] arg0, int arg1, int arg2) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(arg1);
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(0);
      looprecoveredValue4: while (true) {
         if (recoveredValue3 >= arg2) {
            int recoveredValue5 = ((com.spire.presentation.packages.sprhsea)(this)).spr_u2031_;
            int recoveredValue6 = (recoveredValue5 - arg2);
            if (recoveredValue6 != 0) {
               return;
            } else {
               ((com.spire.presentation.packages.sprnqea)(this)).spr_u201D_ = (byte)(0);
               return;
            }
         } else {
            com.spire.presentation.packages.sprvna recoveredValue7 = ((com.spire.presentation.packages.sprnqea)(this)).spr_u2031_;
            int recoveredValue8 = arg0[recoveredValue1];
            int recoveredValue9 = ((com.spire.presentation.packages.sprvna)(recoveredValue7)).spr_u00A9__u2019_((int)(recoveredValue8));
            byte recoveredValue10 = (byte)(recoveredValue9);
            int recoveredValue11 = recoveredValue1 + (1);
            byte recoveredValue12 = recoveredValue10;
            byte[] recoveredValue13 = ((com.spire.presentation.packages.sprhsea)(this)).spr_u203C_;
            int recoveredValue14 = ((com.spire.presentation.packages.sprhsea)(this)).spr_u201D_;
            int recoveredValue15 = (recoveredValue14 + 1);
            ((com.spire.presentation.packages.sprhsea)(this)).spr_u201D_ = recoveredValue15;
            int recoveredValue16 = (recoveredValue12 & 255);
            byte recoveredValue17 = ((com.spire.presentation.packages.sprnqea)(this)).spr_u201D_;
            int recoveredValue18 = (recoveredValue17 & 255);
            int recoveredValue19 = (recoveredValue16 - recoveredValue18);
            byte recoveredValue20 = (byte)(recoveredValue19);
            recoveredValue13[recoveredValue14] = recoveredValue20;
            int recoveredValue21 = recoveredValue2 + (1);
            ((com.spire.presentation.packages.sprnqea)(this)).spr_u201D_ = recoveredValue12;
            int recoveredValue22 = (int)(recoveredValue11);
            int recoveredValue23 = (int)(recoveredValue21);
            int recoveredValue24 = (int)(recoveredValue21);
            recoveredValue1 = recoveredValue22;
            recoveredValue2 = recoveredValue23;
            recoveredValue3 = recoveredValue24;
            continue looprecoveredValue4;
         }
      }
   }
}
