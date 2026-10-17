package com.spire.presentation.packages;

public class spredfa implements sprhba {
   private final int spr_u201C_;
   private final sprvna spr_u2018_;
   private final byte spr_u2020_;
   private final int[] spr_u2026_;
   private final sproqfa spr_u203C_;
   private final sprwfa spr_u201D_;
   private boolean spr_u2031_ = true;

   public spredfa(sprwfa sprwfa, sprvna sprvna, int[] aint, byte i, int j) {
      this.spr_u201D_ = sprwfa;
      this.spr_u2018_ = sprvna;
      this.spr_u203C_ = new sproqfa(sprvna);
      this.spr_u2026_ = aint;
      this.spr_u2020_ = (byte)i;
      this.spr_u201C_ = j;
      if (this.spr_u2026_ == null) {
         this.spr_u2031_ = false;
      }
   }

      public void spr_u25A0__u2018_(com.spire.presentation.packages.sprcrfa arg0, int[] arg1, com.spire.presentation.packages.sprkrfa arg2, com.spire.presentation.packages.sprkrfa arg3) {
      int recoveredValue0 = arg1.length;
      byte[] recoveredValue1 = new byte[recoveredValue0];
      byte[] recoveredValue2 = recoveredValue1;
      boolean recoveredValue3 = ((com.spire.presentation.packages.spredfa)(this)).spr_u2031_;
      if ((recoveredValue3 ? 1 : 0) == 0) {
         int recoveredValue4 = 0;
         int recoveredValue5 = (int)(recoveredValue4);
         int recoveredValue6 = (int)(0);
         looprecoveredValue7: while (true) {
            int recoveredValue8 = arg1.length;
            if (recoveredValue6 >= recoveredValue8) {
               com.spire.presentation.packages.sprwfa recoveredValue9 = ((com.spire.presentation.packages.spredfa)(this)).spr_u201D_;
               com.spire.presentation.packages.sprcrfa recoveredValue10 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u215C__u2530_();
               com.spire.presentation.packages.sprkrfa recoveredValue11 = ((com.spire.presentation.packages.sprkrfa)(arg2)).spr_u215C__u2530_();
               com.spire.presentation.packages.sprkrfa recoveredValue12 = ((com.spire.presentation.packages.sprkrfa)(arg3)).spr_u215C__u2530_();
               ((com.spire.presentation.packages.sprwfa)(recoveredValue9)).spr_u2527__u2018_((com.spire.presentation.packages.sprcrfa)(recoveredValue10), (byte[])(recoveredValue2), (com.spire.presentation.packages.sprkrfa)(recoveredValue11), (com.spire.presentation.packages.sprkrfa)(recoveredValue12));
               return;
            } else {
               com.spire.presentation.packages.sproqfa recoveredValue13 = ((com.spire.presentation.packages.spredfa)(this)).spr_u203C_;
               int recoveredValue14 = arg1[recoveredValue5];
               int recoveredValue15 = ((com.spire.presentation.packages.sproqfa)(recoveredValue13)).spr_u00A9__u2019_((int)(recoveredValue14));
               java.lang.Integer recoveredValue16 = java.lang.Integer.valueOf((int)(recoveredValue15));
               byte recoveredValue17 = com.spire.presentation.packages.spresca.spr_u2507__u2158_((java.lang.Object)(recoveredValue16), (int)(9));
               int recoveredValue18 = recoveredValue5 + (1);
               recoveredValue2[recoveredValue5] = recoveredValue17;
               int recoveredValue19 = (int)(recoveredValue18);
               int recoveredValue20 = (int)(recoveredValue18);
               recoveredValue5 = recoveredValue19;
               recoveredValue6 = recoveredValue20;
               continue looprecoveredValue7;
            }
         }
      } else {
         int recoveredValue21 = 0;
         int recoveredValue22 = (int)(recoveredValue21);
         int recoveredValue23 = (int)(0);
         looprecoveredValue24: while (true) {
            int recoveredValue25 = arg1.length;
            if (recoveredValue23 >= recoveredValue25) {
               com.spire.presentation.packages.sprwfa recoveredValue26 = ((com.spire.presentation.packages.spredfa)(this)).spr_u201D_;
               com.spire.presentation.packages.sprcrfa recoveredValue27 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u215C__u2530_();
               com.spire.presentation.packages.sprkrfa recoveredValue28 = ((com.spire.presentation.packages.sprkrfa)(arg2)).spr_u215C__u2530_();
               com.spire.presentation.packages.sprkrfa recoveredValue29 = ((com.spire.presentation.packages.sprkrfa)(arg3)).spr_u215C__u2530_();
               ((com.spire.presentation.packages.sprwfa)(recoveredValue26)).spr_u2527__u2018_((com.spire.presentation.packages.sprcrfa)(recoveredValue27), (byte[])(recoveredValue2), (com.spire.presentation.packages.sprkrfa)(recoveredValue28), (com.spire.presentation.packages.sprkrfa)(recoveredValue29));
               return;
            } else {
               int recoveredValue30 = arg1[recoveredValue22];
               int recoveredValue31 = ((com.spire.presentation.packages.spredfa)(this)).spr_u201C_;
               joinrecoveredValue32: {
         if (recoveredValue30 != recoveredValue31) {
                  int[] recoveredValue33 = ((com.spire.presentation.packages.spredfa)(this)).spr_u2026_;
                  com.spire.presentation.packages.sproqfa recoveredValue34 = ((com.spire.presentation.packages.spredfa)(this)).spr_u203C_;
                  int recoveredValue35 = arg1[recoveredValue22];
                  int recoveredValue36 = ((com.spire.presentation.packages.sproqfa)(recoveredValue34)).spr_u00A9__u2019_((int)(recoveredValue35));
                  int recoveredValue37 = recoveredValue33[recoveredValue36];
                  java.lang.Integer recoveredValue38 = java.lang.Integer.valueOf((int)(recoveredValue37));
                  byte recoveredValue39 = com.spire.presentation.packages.spresca.spr_u2507__u2158_((java.lang.Object)(recoveredValue38), (int)(9));
                  recoveredValue2[recoveredValue22] = recoveredValue39;
                  
                  break joinrecoveredValue32;
               } else {
                  byte recoveredValue41 = ((com.spire.presentation.packages.spredfa)(this)).spr_u2020_;
                  recoveredValue2[recoveredValue22] = recoveredValue41;
                  
                  break joinrecoveredValue32;
               }
               }
               int recoveredValue43 = recoveredValue22 + (1);
               int recoveredValue44 = (int)(recoveredValue43);
               int recoveredValue45 = (int)(recoveredValue43);
               recoveredValue22 = recoveredValue44;
               recoveredValue23 = recoveredValue45;
               continue looprecoveredValue24;
            }
         }
      }
   }

}
