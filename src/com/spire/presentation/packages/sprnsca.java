package com.spire.presentation.packages;


import com.spire.presentation.packages.sprhpca;
import com.spire.presentation.packages.sprnica;
import com.spire.presentation.packages.sprrdia;
public class sprnsca {
   private static int spr_u201D_;
   private static sprnica[] spr_u2031_;

   static {
      spr_u2531__u2159_/* $VF was: spr┱⅙ */(0);
   }

   public static sprnica[] spr_u25D1__u2159_/* $VF was: spr◑⅙ */(int i) {
      if (spr_u201D_ != i) {
         spr_u2531__u2159_/* $VF was: spr┱⅙ */(i);
         spr_u201D_ = i;
      }

      return spr_u2031_;
   }

   private static /* synthetic */ void spr_u2531__u2159_(int arg0) {
        switch (arg0) {
            case 0: {
                sprnsca.spr_u2031_ = new sprnica[0];
                return;
            }
            case 1: {
                sprnsca.spr_u2031_ = new sprhpca().spr_u00A7_();
                return;
            }
            case 2: {
                sprnsca.spr_u253C__u2159_();
                return;
            }
        }
        throw new sprrdia();
    }

   private static void spr_u253C__u2159_() {
      com.spire.presentation.packages.sprrdia recoveredValue1 = new com.spire.presentation.packages.sprrdia();
      throw recoveredValue1;
   }
}
