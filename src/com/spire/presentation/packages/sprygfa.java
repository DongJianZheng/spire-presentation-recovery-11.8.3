package com.spire.presentation.packages;

public class sprygfa implements sprwfa {
   private final sprhba spr_u2031_;

   @Override
   public void spr_u2026__u2019_/* $VF was: spr…’ */(sprcrfa sprcrfa, byte[] abyte, sprkrfa sprkrfa, sprkrfa sprkrfa2, sprofea sprofea) {
      throw new sprrdia();
   }

      public void spr_u2527__u2018_(com.spire.presentation.packages.sprcrfa arg0, byte[] arg1, com.spire.presentation.packages.sprkrfa arg2, com.spire.presentation.packages.sprkrfa arg3) {
      int recoveredValue0 = arg1.length;
      int recoveredValue1 = (recoveredValue0 % 3);
      if (!(recoveredValue1 == 0)) {
         com.spire.presentation.packages.sprquha recoveredValue5 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprboy.spr_u2156__u201C_((java.lang.String)(("\n0:0n<;\":q-> %/8 q}q,(:4=q(><q+0-9n!')+=`"))))));
         throw recoveredValue5;
      }
      int recoveredValue6 = arg1.length;
      int recoveredValue7 = (recoveredValue6 / 3);
      int[] recoveredValue8 = new int[recoveredValue7];
      int[] recoveredValue9 = recoveredValue8;
      int recoveredValue10 = 0;
      int recoveredValue11 = 0;
      int recoveredValue12 = (int)(recoveredValue10);
      int recoveredValue13 = (int)(recoveredValue11);
      int recoveredValue14 = (int)(0);
      looprecoveredValue15: while (true) {
         int recoveredValue16 = arg1.length;
         if (recoveredValue14 >= recoveredValue16) {
            com.spire.presentation.packages.sprhba recoveredValue17 = ((com.spire.presentation.packages.sprygfa)(this)).spr_u2031_;
            com.spire.presentation.packages.sprcrfa recoveredValue18 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u215C__u2530_();
            com.spire.presentation.packages.sprkrfa recoveredValue19 = ((com.spire.presentation.packages.sprkrfa)(arg2)).spr_u215C__u2530_();
            com.spire.presentation.packages.sprkrfa recoveredValue20 = ((com.spire.presentation.packages.sprkrfa)(arg3)).spr_u215C__u2530_();
            ((com.spire.presentation.packages.sprhba)(recoveredValue17)).spr_u25A0__u2018_((com.spire.presentation.packages.sprcrfa)(recoveredValue18), (int[])(recoveredValue9), (com.spire.presentation.packages.sprkrfa)(recoveredValue19), (com.spire.presentation.packages.sprkrfa)(recoveredValue20));
            return;
         } else {
            int recoveredValue21 = recoveredValue12 + (1);
            int recoveredValue22 = (recoveredValue13 + 2);
            byte recoveredValue23 = arg1[recoveredValue22];
            int recoveredValue24 = (recoveredValue23 & 255);
            int recoveredValue25 = (recoveredValue24 << 16);
            int recoveredValue26 = (-16777216 | recoveredValue25);
            int recoveredValue27 = (recoveredValue13 + 1);
            byte recoveredValue28 = arg1[recoveredValue27];
            int recoveredValue29 = (recoveredValue28 & 255);
            int recoveredValue30 = (recoveredValue29 << 8);
            int recoveredValue31 = (recoveredValue26 | recoveredValue30);
            byte recoveredValue32 = arg1[recoveredValue13];
            int recoveredValue33 = (recoveredValue32 & 255);
            int recoveredValue34 = (recoveredValue31 | recoveredValue33);
            int recoveredValue35 = recoveredValue13 + (3);
            recoveredValue9[recoveredValue12] = recoveredValue34;
            int recoveredValue36 = (int)(recoveredValue21);
            int recoveredValue37 = (int)(recoveredValue35);
            int recoveredValue38 = (int)(recoveredValue35);
            recoveredValue12 = recoveredValue36;
            recoveredValue13 = recoveredValue37;
            recoveredValue14 = recoveredValue38;
            continue looprecoveredValue15;
         }
      }
   }


   public sprygfa(sprhba sprhba) {
      this.spr_u2031_ = sprhba;
   }
}
