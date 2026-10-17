package com.spire.presentation.packages;

@sprtea
public final class sprsdaa {
   private static final int spr_u2026_ = 128;
   private char[] spr_u203C_;
   private static final int spr_u201D_ = 32;
   private char[] spr_u2031_;

   

   public char spr_u251B__u25CD_/* $VF was: spr┛◍ */(char i) {
      int a;
      return (a = this.spr_u322B__u20E1__u25CD_/* $VF was: spr㈫⃡◍ */((char)i)) != -1 ? this.spr_u203C_[a] : '\u0000';
   }

   public char spr_u2584__u25CF_/* $VF was: spr▄● */(char i) {
      int a;
      return (a = this.spr_u322B__u20E1__u25CD_/* $VF was: spr㈫⃡◍ */((char)i)) != -1 ? this.spr_u2031_[a] : '\u0000';
   }

   private int spr_u322B__u20E1__u25CD_(char c) {
      int a;
      return (a = c - 32) >= 0 && a < 128 ? a : -1;
   }


   public sprsdaa(char[] arg0, java.lang.String arg1) {
      super();
      char[] recoveredValue0 = new char[96];
      this.spr_u2031_ = recoveredValue0;
      char[] recoveredValue1 = new char[96];
      this.spr_u203C_ = recoveredValue1;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      looprecoveredValue4: while (true) {
         int recoveredValue5 = (int)(recoveredValue3);
         int recoveredValue6 = (int)(recoveredValue3);
         looprecoveredValue7: while (true) {
            int recoveredValue8 = arg0.length;
            if (recoveredValue6 >= recoveredValue8) {
               return;
            } else {
               char recoveredValue9 = arg0[recoveredValue5];
               char recoveredValue10 = recoveredValue9;
               int recoveredValue11 = recoveredValue5 + (1);
               char recoveredValue12 = arg0[recoveredValue11];
               char recoveredValue13 = recoveredValue12;
               int recoveredValue14 = recoveredValue11 + (1);
               int recoveredValue15 = this.spr_u322B__u20E1__u25CD_((char)(recoveredValue10));
               int recoveredValue16 = recoveredValue15;
               if (recoveredValue15 == -1) {
                  int recoveredValue17 = (int)(recoveredValue14);
                  recoveredValue3 = recoveredValue17;
                  continue looprecoveredValue4;
               } else {
                  char[] recoveredValue18 = ((com.spire.presentation.packages.sprsdaa)(this)).spr_u2031_;
                  recoveredValue18[recoveredValue16] = recoveredValue13;
                  int recoveredValue19 = ((java.lang.String)(arg1)).indexOf((int)(recoveredValue10));
                  if (recoveredValue19 != -1) {
                     int recoveredValue20 = (int)(recoveredValue14);
                     recoveredValue3 = recoveredValue20;
                     continue looprecoveredValue4;
                  } else {
                     char[] recoveredValue21 = ((com.spire.presentation.packages.sprsdaa)(this)).spr_u203C_;
                     recoveredValue21[recoveredValue16] = recoveredValue13;
                     int recoveredValue22 = (int)(recoveredValue14);
                     int recoveredValue23 = (int)(recoveredValue14);
                     recoveredValue5 = recoveredValue22;
                     recoveredValue6 = recoveredValue23;
                     continue looprecoveredValue7;
                  }
               }
            }
         }
      }
   }
}
