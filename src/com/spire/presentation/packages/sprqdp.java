package com.spire.presentation.packages;

@sprtea
public class sprqdp {
   @sprtea
   public sprdep[] spr_u201D_;
   @sprtea
   public sprclp[] spr_u2031_;

   public int spr_u2539__u2525_/* $VF was: spr┹┥ */(int i) {
      return this.spr_u2031_[i].spr_u2031_;
   }

   public sprdep spr_u2508__u2525_/* $VF was: spr┈┥ */(int i) {
      return this.spr_u201D_[i];
   }

   public static com.spire.presentation.packages.sprqdp spr_u2554__u2525_(com.spire.presentation.packages.sprujo arg0, long arg1) {
      com.spire.presentation.packages.spreen recoveredValue0 = ((com.spire.presentation.packages.sprujo)(arg0)).spr_u251A__u250B_();
      long recoveredValue1 = ((com.spire.presentation.packages.spreen)(recoveredValue0)).spr_u2509__u2502_((long)(arg1), (int)(0));
      com.spire.presentation.packages.sprqdp recoveredValue3 = new com.spire.presentation.packages.sprqdp();
      com.spire.presentation.packages.sprqdp recoveredValue4 = recoveredValue3;
      recoveredValue3.spr_u222F__u2525_((com.spire.presentation.packages.sprujo)(arg0));
      return (com.spire.presentation.packages.sprqdp)(recoveredValue4);
   }

   private void spr_u222F__u2525_(com.spire.presentation.packages.sprujo arg0) {
      com.spire.presentation.packages.spreen recoveredValue0 = ((com.spire.presentation.packages.sprujo)(arg0)).spr_u251A__u250B_();
      long recoveredValue1 = ((com.spire.presentation.packages.spreen)(recoveredValue0)).spr_u25A6_();
      long recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.sprujo)(arg0)).spr_u201C__u2514_();
      int recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprclp[] recoveredValue5 = new com.spire.presentation.packages.sprclp[recoveredValue3];
      ((com.spire.presentation.packages.sprqdp)(this)).spr_u2031_ = recoveredValue5;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue6);
      int recoveredValue8 = (int)(0);
      looprecoveredValue9: while (true) {
         int recoveredValue10 = (recoveredValue4 & 65535);
         if (recoveredValue8 >= recoveredValue10) {
            com.spire.presentation.packages.sprdep[] recoveredValue11 = new com.spire.presentation.packages.sprdep[recoveredValue4];
            ((com.spire.presentation.packages.sprqdp)(this)).spr_u201D_ = recoveredValue11;
            int recoveredValue12 = 0;
            int recoveredValue13 = (int)(recoveredValue12);
            int recoveredValue14 = (int)(0);
            looprecoveredValue15: while (true) {
               int recoveredValue16 = (recoveredValue4 & 65535);
               if (recoveredValue14 >= recoveredValue16) {
                  return;
               } else {
                  com.spire.presentation.packages.sprclp[] recoveredValue17 = ((com.spire.presentation.packages.sprqdp)(this)).spr_u2031_;
                  com.spire.presentation.packages.sprclp recoveredValue18 = recoveredValue17[recoveredValue13];
                  com.spire.presentation.packages.sprclp recoveredValue19 = recoveredValue18;
                  int recoveredValue20 = ((com.spire.presentation.packages.sprclp)(recoveredValue18)).spr_u201D_;
                  int recoveredValue21 = (recoveredValue20 & 65535);
                  if (recoveredValue21 >= 0) {
                     com.spire.presentation.packages.sprdep[] recoveredValue22 = ((com.spire.presentation.packages.sprqdp)(this)).spr_u201D_;
                     int recoveredValue23 = ((com.spire.presentation.packages.sprclp)(recoveredValue19)).spr_u201D_;
                     int recoveredValue24 = (recoveredValue23 & 65535);
                     long recoveredValue25 = (long)(recoveredValue24);
                     long recoveredValue26 = (recoveredValue2 + recoveredValue25);
                     com.spire.presentation.packages.sprdep recoveredValue27 = com.spire.presentation.packages.sprdep.spr_u2554__u2525_((com.spire.presentation.packages.sprujo)(arg0), (long)(recoveredValue26));
                     ((java.lang.Object[])(recoveredValue22))[recoveredValue13] = recoveredValue27;
                     int recoveredValue28 = recoveredValue13 + (1);
                     int recoveredValue29 = (int)(recoveredValue28);
                     int recoveredValue30 = (int)(recoveredValue28);
                     recoveredValue13 = recoveredValue29;
                     recoveredValue14 = recoveredValue30;
                     continue looprecoveredValue15;
                  } else {
                     int recoveredValue31 = recoveredValue13 + (1);
                     int recoveredValue32 = (int)(recoveredValue31);
                     int recoveredValue33 = (int)(recoveredValue31);
                     recoveredValue13 = recoveredValue32;
                     recoveredValue14 = recoveredValue33;
                     continue looprecoveredValue15;
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprclp[] recoveredValue34 = ((com.spire.presentation.packages.sprqdp)(this)).spr_u2031_;
            com.spire.presentation.packages.sprclp recoveredValue38 = new com.spire.presentation.packages.sprclp((int)((((com.spire.presentation.packages.sprujo)(arg0)).spr_u201C__u2514_())), (int)((((com.spire.presentation.packages.sprujo)(arg0)).spr_u201C__u2514_())));
            int recoveredValue39 = recoveredValue7 + (1);
            ((java.lang.Object[])(recoveredValue34))[recoveredValue7] = recoveredValue38;
            int recoveredValue40 = (int)(recoveredValue39);
            int recoveredValue41 = (int)(recoveredValue39);
            recoveredValue7 = recoveredValue40;
            recoveredValue8 = recoveredValue41;
            continue looprecoveredValue9;
         }
      }
   }
}
