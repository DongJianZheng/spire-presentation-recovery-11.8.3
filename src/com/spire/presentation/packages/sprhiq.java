package com.spire.presentation.packages;

public class sprhiq implements Runnable {
   public final sprsbq spr_u2031_;

   public sprhiq(sprsbq sprsbq) {
      this.spr_u2031_ = sprsbq;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void run() {
      looprecoveredValue0: while (true) {
         com.spire.presentation.packages.sprsbq recoveredValue1 = ((com.spire.presentation.packages.sprhiq)(this)).spr_u2031_;
         long recoveredValue2 = java.lang.System.nanoTime();
         long recoveredValue3 = ((com.spire.presentation.packages.sprsbq)(recoveredValue1)).spr_uFE3B__u2533_((long)(recoveredValue2));
         long recoveredValue4 = recoveredValue3;
         int recoveredValue5 = (recoveredValue3 > -1L ? 1 : recoveredValue3 == -1L ? 0 : -1);
         if (!(recoveredValue5 != 0)) {
            return;
         }
         int recoveredValue6 = (recoveredValue4 > 0L ? 1 : recoveredValue4 == 0L ? 0 : -1);
         if (recoveredValue6 <= 0) {
            continue looprecoveredValue0;
         } else {
            long recoveredValue7 = (recoveredValue4 / 1000000L);
            long recoveredValue8 = recoveredValue7;
            long recoveredValue9 = (recoveredValue8 * 1000000L);
            long recoveredValue10 = (recoveredValue4 - recoveredValue9);
            long recoveredValue11 = recoveredValue10;
            com.spire.presentation.packages.sprsbq recoveredValue12 = ((com.spire.presentation.packages.sprhiq)(this)).spr_u2031_;
            com.spire.presentation.packages.sprsbq recoveredValue13 = recoveredValue12;
            monitorExitrecoveredValue14: {
      synchronized ((java.lang.Object)(recoveredValue12)) {
            tryExitrecoveredValue15: {
      try {
               com.spire.presentation.packages.sprsbq recoveredValue16 = ((com.spire.presentation.packages.sprhiq)(this)).spr_u2031_;
               int recoveredValue17 = (int)(recoveredValue11);
               ((java.lang.Object)(recoveredValue16)).wait((long)(recoveredValue8), (int)(recoveredValue17));
               
               break tryExitrecoveredValue15;
            } catch (java.lang.InterruptedException recoveredValue19) {
               
               break tryExitrecoveredValue15;
            }
            }
            
            break monitorExitrecoveredValue14;
      
            }
            }
            continue looprecoveredValue0;
         }
      }
   }
}
