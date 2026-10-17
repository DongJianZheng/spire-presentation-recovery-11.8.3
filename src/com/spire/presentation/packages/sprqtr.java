package com.spire.presentation.packages;

public final class sprqtr implements sprkq {
   private sprour spr_u201D_;
   private sprour[] spr_u2031_;

   public sprour[] spr_u2595__u2545_/* $VF was: spr▕╅ */() {
      return this.spr_u2031_;
   }

   public void spr_u254B__u2545_/* $VF was: spr╋╅ */(sprour sprour) throws Exception {
      if (sprour != this.spr_u201D_) {
         this.spr_u201D_ = null != sprour ? sprour.spr_u233E__u2544_/* $VF was: spr⌾╄ */() : null;
      }
   }

   

   public com.spire.presentation.packages.sprqtr spr_u233E__u2544_() throws java.lang.Exception {
      com.spire.presentation.packages.sprqtr recoveredValue1 = new com.spire.presentation.packages.sprqtr((com.spire.presentation.packages.sprqtr)(this));
      return (com.spire.presentation.packages.sprqtr)(recoveredValue1);
   }

   public sprour spr_u2589__u2545_/* $VF was: spr▉╅ */() {
      return this.spr_u201D_;
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      try {
         return this.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
      } catch (Exception exception) {
         exception.printStackTrace();
         return null;
      }
   }


   public sprqtr() {
      super();
      com.spire.presentation.packages.sprour[] recoveredValue0 = new com.spire.presentation.packages.sprour[9];
      this.spr_u2031_ = recoveredValue0;
      return;
   }

   private sprqtr(com.spire.presentation.packages.sprqtr arg0) throws java.lang.Exception {
      super();
      com.spire.presentation.packages.sprour[] recoveredValue0 = new com.spire.presentation.packages.sprour[9];
      this.spr_u2031_ = recoveredValue0;
      com.spire.presentation.packages.sprour recoveredValue1 = ((com.spire.presentation.packages.sprqtr)(arg0)).spr_u201D_;
      com.spire.presentation.packages.sprour recoveredValue2 = ((com.spire.presentation.packages.sprour)(recoveredValue1)).spr_u233E__u2544_();
      this.spr_u201D_ = recoveredValue2;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         com.spire.presentation.packages.sprour[] recoveredValue7 = ((com.spire.presentation.packages.sprqtr)(this)).spr_u2031_;
         int recoveredValue8 = recoveredValue7.length;
         if (recoveredValue5 >= recoveredValue8) {
            return;
         } else {
            com.spire.presentation.packages.sprour[] recoveredValue9 = ((com.spire.presentation.packages.sprqtr)(arg0)).spr_u2031_;
            com.spire.presentation.packages.sprour recoveredValue10 = recoveredValue9[recoveredValue4];
            com.spire.presentation.packages.sprour recoveredValue11 = recoveredValue10;
            if (((java.lang.Object)(null)) == ((java.lang.Object)(recoveredValue11))) {
               int recoveredValue12 = recoveredValue4 + (1);
               int recoveredValue13 = (int)(recoveredValue12);
               int recoveredValue14 = (int)(recoveredValue12);
               recoveredValue4 = recoveredValue13;
               recoveredValue5 = recoveredValue14;
               continue looprecoveredValue6;
            } else {
               com.spire.presentation.packages.sprour[] recoveredValue15 = ((com.spire.presentation.packages.sprqtr)(this)).spr_u2031_;
               com.spire.presentation.packages.sprour recoveredValue16 = ((com.spire.presentation.packages.sprour)(recoveredValue11)).spr_u233E__u2544_();
               ((java.lang.Object[])(recoveredValue15))[recoveredValue4] = recoveredValue16;
               int recoveredValue17 = recoveredValue4 + (1);
               int recoveredValue18 = (int)(recoveredValue17);
               int recoveredValue19 = (int)(recoveredValue17);
               recoveredValue4 = recoveredValue18;
               recoveredValue5 = recoveredValue19;
               continue looprecoveredValue6;
            }
         }
      }
   }
}
