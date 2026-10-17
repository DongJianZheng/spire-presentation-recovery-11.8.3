package com.spire.presentation.packages;

public abstract class sprojfa extends sprshfa {
   public final int spr_u203B_;
   public final int spr_u00A7_;
   public final int spr_u2046_;
   public final int spr_u2019_;
   public final int spr_u00B6_;
   public final sprvna spr_u203C_;
   public final int spr_u201D_;

      public sprojfa(int arg0, int arg1, int arg2, com.spire.presentation.packages.sprkmfa arg3, com.spire.presentation.packages.sprcrfa arg4, com.spire.presentation.packages.sprkmfa arg5, int arg6, com.spire.presentation.packages.sprvna arg7, int arg8) {
      com.spire.presentation.packages.sprcrfa recoveredValue0 = ((com.spire.presentation.packages.sprcrfa)(arg4)).spr_u215C__u2530_();
      super((int)(arg0), (int)(arg1), (int)(arg2), (com.spire.presentation.packages.sprkmfa)(arg3), (com.spire.presentation.packages.sprcrfa)(recoveredValue0), (com.spire.presentation.packages.sprkmfa)(arg5), (int)(arg6));
      int recoveredValue1 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2020_;
      if (recoveredValue1 > 8) {
         this.spr_u203C_ = arg7;
         int recoveredValue2 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2020_;
         double recoveredValue3 = (double)(recoveredValue2);
         double recoveredValue4 = com.spire.presentation.packages.sprrgga.spr_u258C__u2042__uFEFF__u2014_((double)(2.0D), (double)(recoveredValue3));
         int recoveredValue5 = (int)(recoveredValue4);
         int recoveredValue6 = (recoveredValue5 - 1);
         this.spr_u00B6_ = recoveredValue6;
         this.spr_u2046_ = arg8;
         int recoveredValue7 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2020_;
         int recoveredValue8 = (8 / recoveredValue7);
         this.spr_u201D_ = recoveredValue8;
         int recoveredValue9 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2018_;
         int recoveredValue10 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2020_;
         int recoveredValue11 = (recoveredValue9 / recoveredValue10);
         this.spr_u00A7_ = recoveredValue11;
         int recoveredValue12 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2018_;
         int recoveredValue13 = (recoveredValue12 / 8);
         this.spr_u2019_ = recoveredValue13;
         int recoveredValue14 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2020_;
         int recoveredValue15 = (8 - recoveredValue14);
         this.spr_u203B_ = recoveredValue15;
         return;
      } else {
         if (!(arg7 != null)) {
            com.spire.presentation.packages.sprkyja recoveredValue19 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprqap.spr_u2156__u201C_((java.lang.String)(("TkCzY`QzYa^^QbUzDk"))))));
            throw recoveredValue19;
         }
         this.spr_u203C_ = arg7;
         int recoveredValue20 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2020_;
         double recoveredValue21 = (double)(recoveredValue20);
         double recoveredValue22 = com.spire.presentation.packages.sprrgga.spr_u258C__u2042__uFEFF__u2014_((double)(2.0D), (double)(recoveredValue21));
         int recoveredValue23 = (int)(recoveredValue22);
         int recoveredValue24 = (recoveredValue23 - 1);
         this.spr_u00B6_ = recoveredValue24;
         this.spr_u2046_ = arg8;
         int recoveredValue25 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2020_;
         int recoveredValue26 = (8 / recoveredValue25);
         this.spr_u201D_ = recoveredValue26;
         int recoveredValue27 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2018_;
         int recoveredValue28 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2020_;
         int recoveredValue29 = (recoveredValue27 / recoveredValue28);
         this.spr_u00A7_ = recoveredValue29;
         int recoveredValue30 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2018_;
         int recoveredValue31 = (recoveredValue30 / 8);
         this.spr_u2019_ = recoveredValue31;
         int recoveredValue32 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2020_;
         int recoveredValue33 = (8 - recoveredValue32);
         this.spr_u203B_ = recoveredValue33;
         return;
      }
   }


   @Override
   public void spr_u250B__u201C__uFEFF__u2014_/* $VF was: spr┋“﻿— */(byte[] abyte, int i, int j, int k, int l, byte[] abyte1, int i1, int j1) {
      int k1 = (this.spr_u201D_ - j / this.spr_u2018_ % this.spr_u201D_ - 1) * this.spr_u2020_;
      this.spr_u2535__u201C__uFEFF__u2014_/* $VF was: spr┵“﻿— */(abyte, i, j, k, l, abyte1, i1, j1, k1);
   }

   public abstract void spr_u2535__u201C__uFEFF__u2014_/* $VF was: spr┵“﻿— */(byte[] abyte, int i, int j, int k, int l, byte[] abyte1, int i1, int j1, int k1);
}
