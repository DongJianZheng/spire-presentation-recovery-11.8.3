package com.spire.presentation.packages;

public class sprllfa implements sprhba {
   private final int spr_u203C_;
   private final int spr_u201D_;
   private final sprhba spr_u2031_;

   public sprllfa(int i, int j, sprhba sprhba) {
      this.spr_u203C_ = i;
      this.spr_u201D_ = j;
      this.spr_u2031_ = sprhba;
   }

      public void spr_u25A0__u2018_(com.spire.presentation.packages.sprcrfa arg0, int[] arg1, com.spire.presentation.packages.sprkrfa arg2, com.spire.presentation.packages.sprkrfa arg3) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = arg1.length;
         if (recoveredValue2 >= recoveredValue4) {
            com.spire.presentation.packages.sprhba recoveredValue5 = ((com.spire.presentation.packages.sprllfa)(this)).spr_u2031_;
            com.spire.presentation.packages.sprcrfa recoveredValue6 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u215C__u2530_();
            com.spire.presentation.packages.sprkrfa recoveredValue7 = ((com.spire.presentation.packages.sprkrfa)(arg2)).spr_u215C__u2530_();
            com.spire.presentation.packages.sprkrfa recoveredValue8 = ((com.spire.presentation.packages.sprkrfa)(arg3)).spr_u215C__u2530_();
            ((com.spire.presentation.packages.sprhba)(recoveredValue5)).spr_u25A0__u2018_((com.spire.presentation.packages.sprcrfa)(recoveredValue6), (int[])(arg1), (com.spire.presentation.packages.sprkrfa)(recoveredValue7), (com.spire.presentation.packages.sprkrfa)(recoveredValue8));
            return;
         } else {
            int recoveredValue9 = arg1[recoveredValue1];
            int recoveredValue10 = ((com.spire.presentation.packages.sprllfa)(this)).spr_u203C_;
            joinrecoveredValue11: {
      if (recoveredValue9 == recoveredValue10) {
               int recoveredValue12 = ((com.spire.presentation.packages.sprllfa)(this)).spr_u201D_;
               arg1[recoveredValue1] = recoveredValue12;
               
               break joinrecoveredValue11;
            } else {
               int recoveredValue14 = arg1[recoveredValue1];
               if (recoveredValue14 != 0) {
                  
                  break joinrecoveredValue11;
               } else {
                  int recoveredValue16 = ((com.spire.presentation.packages.sprllfa)(this)).spr_u201D_;
                  arg1[recoveredValue1] = recoveredValue16;
                  
                  break joinrecoveredValue11;
               }
            }
            }
            int recoveredValue18 = recoveredValue1 + (1);
            int recoveredValue19 = (int)(recoveredValue18);
            int recoveredValue20 = (int)(recoveredValue18);
            recoveredValue1 = recoveredValue19;
            recoveredValue2 = recoveredValue20;
            continue looprecoveredValue3;
         }
      }
   }

}
