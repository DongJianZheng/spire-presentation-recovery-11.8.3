package com.spire.presentation.packages;

public class sprmlea implements sprwfa {
   private final sprhba spr_u2031_;

   @Override
   public void spr_u2026__u2019_/* $VF was: spr…’ */(sprcrfa sprcrfa, byte[] abyte, sprkrfa sprkrfa, sprkrfa sprkrfa2, sprofea sprofea) {
      throw new sprrdia();
   }

   public sprmlea(sprhba sprhba) {
      this.spr_u2031_ = sprhba;
   }

      public void spr_u2527__u2018_(com.spire.presentation.packages.sprcrfa arg0, byte[] arg1, com.spire.presentation.packages.sprkrfa arg2, com.spire.presentation.packages.sprkrfa arg3) {
      int recoveredValue0 = arg1.length;
      int recoveredValue1 = (recoveredValue0 % 4);
      if (!(recoveredValue1 == 0)) {
         com.spire.presentation.packages.sprquha recoveredValue5 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprjbz.spr_u2156__u201C_((java.lang.String)(("\u001dK-KyG,Y-\n:E7^8C7\nm\n;S-O*\n?E+\n<K:ByZ0R<Fw"))))));
         throw recoveredValue5;
      }
      int recoveredValue6 = arg1.length;
      int recoveredValue7 = (recoveredValue6 / 4);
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
            com.spire.presentation.packages.sprhba recoveredValue17 = ((com.spire.presentation.packages.sprmlea)(this)).spr_u2031_;
            com.spire.presentation.packages.sprcrfa recoveredValue18 = ((com.spire.presentation.packages.sprcrfa)(arg0)).spr_u215C__u2530_();
            com.spire.presentation.packages.sprkrfa recoveredValue19 = ((com.spire.presentation.packages.sprkrfa)(arg2)).spr_u215C__u2530_();
            com.spire.presentation.packages.sprkrfa recoveredValue20 = ((com.spire.presentation.packages.sprkrfa)(arg3)).spr_u215C__u2530_();
            ((com.spire.presentation.packages.sprhba)(recoveredValue17)).spr_u25A0__u2018_((com.spire.presentation.packages.sprcrfa)(recoveredValue18), (int[])(recoveredValue9), (com.spire.presentation.packages.sprkrfa)(recoveredValue19), (com.spire.presentation.packages.sprkrfa)(recoveredValue20));
            return;
         } else {
            int recoveredValue21 = recoveredValue12 + (1);
            byte recoveredValue22 = arg1[recoveredValue13];
            int recoveredValue23 = (recoveredValue22 & 255);
            int recoveredValue24 = (recoveredValue23 << 24);
            int recoveredValue25 = (recoveredValue13 + 1);
            byte recoveredValue26 = arg1[recoveredValue25];
            int recoveredValue27 = (recoveredValue26 & 255);
            int recoveredValue28 = (recoveredValue27 << 16);
            int recoveredValue29 = (recoveredValue24 | recoveredValue28);
            int recoveredValue30 = (recoveredValue13 + 2);
            byte recoveredValue31 = arg1[recoveredValue30];
            int recoveredValue32 = (recoveredValue31 & 255);
            int recoveredValue33 = (recoveredValue32 << 8);
            int recoveredValue34 = (recoveredValue29 | recoveredValue33);
            int recoveredValue35 = (recoveredValue13 + 3);
            byte recoveredValue36 = arg1[recoveredValue35];
            int recoveredValue37 = (recoveredValue36 & 255);
            int recoveredValue38 = (recoveredValue34 | recoveredValue37);
            int recoveredValue39 = recoveredValue13 + (4);
            recoveredValue9[recoveredValue12] = recoveredValue38;
            int recoveredValue40 = (int)(recoveredValue21);
            int recoveredValue41 = (int)(recoveredValue39);
            int recoveredValue42 = (int)(recoveredValue39);
            recoveredValue12 = recoveredValue40;
            recoveredValue13 = recoveredValue41;
            recoveredValue14 = recoveredValue42;
            continue looprecoveredValue15;
         }
      }
   }

}
