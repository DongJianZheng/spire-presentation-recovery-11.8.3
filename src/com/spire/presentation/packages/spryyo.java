package com.spire.presentation.packages;

@sprtea
public class spryyo extends sprzto {
   private sprujo spr_u2031_;

   public spryyo(spreen spreen, boolean i) {
      super((boolean)i);
      this.spr_u2031_ = new sprujo(spreen);
   }

   public long spr_u2500__u2517_(int arg0) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprzto)(this)).spr_u2031_;
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         java.lang.UnsupportedOperationException recoveredValue4 = new java.lang.UnsupportedOperationException((java.lang.String)((com.spire.presentation.packages.sprhxr.spr_u2156__u201C_((java.lang.String)(("#\u0005\u0010\u0004\u0018\u000e\u0016@=33@\u001e\u0012\u0015\u0005\u0003\u0005\u0015@\u0007\u0001\u001d\u0015\u0014\u0013Q\t\u0002@\u001f\u000f\u0005@\u0002\u0015\u0001\u0010\u001e\u0012\u0005\u0005\u0015N"))))));
         throw recoveredValue4;
      }
      if (arg0 < 0) {
         java.lang.IllegalArgumentException recoveredValue8 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprkzn.spr_u2156__u201C_((java.lang.String)(("]-\u007f-`)y)\u007flc-`)7la)c+y$"))))));
         throw recoveredValue8;
      } else {
         if (!(arg0 <= 63)) {
            java.lang.IllegalArgumentException recoveredValue12 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprkzn.spr_u2156__u201C_((java.lang.String)(("]-\u007f-`)y)\u007flc-`)7la)c+y$"))))));
            throw recoveredValue12;
         }
         if (!(arg0 != 0)) {
            return (long)(0L);
         }
         long recoveredValue13 = 0L;
         int recoveredValue14 = (arg0 - 1);
         int recoveredValue15 = (1 << recoveredValue14);
         long recoveredValue16 = (long)(recoveredValue15);
         long recoveredValue17 = recoveredValue16;
         int recoveredValue18 = 0;
         long recoveredValue19 = (long)(recoveredValue13);
         long recoveredValue20 = (long)(recoveredValue17);
         int recoveredValue21 = (int)(recoveredValue18);
         int recoveredValue22 = (int)(0);
         looprecoveredValue23: while (true) {
            if (recoveredValue22 >= arg0) {
               return (long)(recoveredValue19);
            } else {
               boolean recoveredValue24 = ((com.spire.presentation.packages.spryyo)(this)).spr_u2018__u2517_();
               if ((recoveredValue24 ? 1 : 0) == 0) {
                  long recoveredValue25 = (recoveredValue19 + 0L);
                  long recoveredValue26 = recoveredValue25;
                  int recoveredValue27 = recoveredValue21 + (1);
                  long recoveredValue28 = (recoveredValue20 >> 1);
                  long recoveredValue29 = recoveredValue28;
                  long recoveredValue30 = (long)(recoveredValue26);
                  long recoveredValue31 = (long)(recoveredValue29);
                  int recoveredValue32 = (int)(recoveredValue27);
                  int recoveredValue33 = (int)(recoveredValue27);
                  recoveredValue19 = recoveredValue30;
                  recoveredValue20 = recoveredValue31;
                  recoveredValue21 = recoveredValue32;
                  recoveredValue22 = recoveredValue33;
                  continue looprecoveredValue23;
               } else {
                  long recoveredValue34 = (recoveredValue19 + recoveredValue20);
                  long recoveredValue35 = recoveredValue34;
                  int recoveredValue36 = recoveredValue21 + (1);
                  long recoveredValue37 = (recoveredValue20 >> 1);
                  long recoveredValue38 = recoveredValue37;
                  long recoveredValue39 = (long)(recoveredValue35);
                  long recoveredValue40 = (long)(recoveredValue38);
                  int recoveredValue41 = (int)(recoveredValue36);
                  int recoveredValue42 = (int)(recoveredValue36);
                  recoveredValue19 = recoveredValue39;
                  recoveredValue20 = recoveredValue40;
                  recoveredValue21 = recoveredValue41;
                  recoveredValue22 = recoveredValue42;
                  continue looprecoveredValue23;
               }
            }
         }
      }
   }

   public boolean spr_u2018__u2517_/* $VF was: spr‘┗ */() {
      if (this.spr_u203C_ == 0) {
         this.spr_u201D_ = this.spr_u2031_.spr_u2501__u00A9_/* $VF was: spr━© */();
      }

      boolean flag = this.spr_u252E__u2517_/* $VF was: spr┮┗ */();
      this.spr_u203C_++;
      if (this.spr_u203C_ == 8) {
         this.spr_u203C_ = 0;
      }

      return flag;
   }

   private boolean spr_u252E__u2517_() {
      byte recoveredValue0 = ((com.spire.presentation.packages.sprzto)(this)).spr_u201D_;
      byte recoveredValue1 = ((com.spire.presentation.packages.spryyo)(this)).spr_u203C__u2517_();
      boolean recoveredValue2 = com.spire.presentation.packages.sproup.spr_u2557__u2523_((byte)(recoveredValue0), (byte)(recoveredValue1));
      return recoveredValue2;
   }
}
