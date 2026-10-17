package com.spire.presentation.packages;

@sprtea
public class sprwap {
   private sprzqo[] spr_u2031_;

   public static com.spire.presentation.packages.sprwap spr_u2554__u2525_(com.spire.presentation.packages.sprujo arg0, long arg1) {
      com.spire.presentation.packages.spreen recoveredValue0 = ((com.spire.presentation.packages.sprujo)(arg0)).spr_u251A__u250B_();
      long recoveredValue1 = ((com.spire.presentation.packages.spreen)(recoveredValue0)).spr_u2509__u2502_((long)(arg1), (int)(0));
      com.spire.presentation.packages.sprwap recoveredValue3 = new com.spire.presentation.packages.sprwap();
      com.spire.presentation.packages.sprwap recoveredValue4 = recoveredValue3;
      recoveredValue3.spr_u222F__u2525_((com.spire.presentation.packages.sprujo)(arg0));
      return (com.spire.presentation.packages.sprwap)(recoveredValue4);
   }

   private void spr_u222F__u2525_(com.spire.presentation.packages.sprujo arg0) {
      com.spire.presentation.packages.spreen recoveredValue0 = ((com.spire.presentation.packages.sprujo)(arg0)).spr_u251A__u250B_();
      long recoveredValue1 = ((com.spire.presentation.packages.spreen)(recoveredValue0)).spr_u25A6_();
      long recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.sprujo)(arg0)).spr_u201C__u2514_();
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = (recoveredValue3 & 65535);
      int[] recoveredValue6 = com.spire.presentation.packages.sprrzo.spr_u00AC__u251D_((com.spire.presentation.packages.sprujo)(arg0), (int)(recoveredValue5));
      int[] recoveredValue7 = recoveredValue6;
      int recoveredValue8 = recoveredValue6.length;
      int recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprzqo[] recoveredValue10 = new com.spire.presentation.packages.sprzqo[recoveredValue4];
      ((com.spire.presentation.packages.sprwap)(this)).spr_u2031_ = recoveredValue10;
      int recoveredValue11 = 0;
      int recoveredValue12 = (int)(recoveredValue11);
      int recoveredValue13 = (int)(0);
      looprecoveredValue14: while (true) {
         if (recoveredValue13 >= recoveredValue9) {
            return;
         } else {
            com.spire.presentation.packages.spreen recoveredValue15 = ((com.spire.presentation.packages.sprujo)(arg0)).spr_u251A__u250B_();
            int recoveredValue16 = recoveredValue7[recoveredValue12];
            int recoveredValue17 = (recoveredValue16 & 65535);
            long recoveredValue18 = (long)(recoveredValue17);
            long recoveredValue19 = (recoveredValue2 + recoveredValue18);
            long recoveredValue20 = ((com.spire.presentation.packages.spreen)(recoveredValue15)).spr_u2509__u2502_((long)(recoveredValue19), (int)(0));
            com.spire.presentation.packages.sprzqo recoveredValue22 = new com.spire.presentation.packages.sprzqo();
            com.spire.presentation.packages.sprzqo recoveredValue23 = recoveredValue22;
            ((com.spire.presentation.packages.sprzqo)(recoveredValue23)).spr_u222F__u2525_((com.spire.presentation.packages.sprujo)(arg0));
            com.spire.presentation.packages.sprzqo[] recoveredValue24 = ((com.spire.presentation.packages.sprwap)(this)).spr_u2031_;
            int recoveredValue25 = recoveredValue12 + (1);
            ((java.lang.Object[])(recoveredValue24))[recoveredValue12] = recoveredValue23;
            int recoveredValue26 = (int)(recoveredValue25);
            int recoveredValue27 = (int)(recoveredValue25);
            recoveredValue12 = recoveredValue26;
            recoveredValue13 = recoveredValue27;
            continue looprecoveredValue14;
         }
      }
   }
}
