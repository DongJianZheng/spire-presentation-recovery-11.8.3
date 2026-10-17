package com.spire.presentation.packages;

public final class sprxufa extends sprnkfa {
   public sprxufa(sprvjja sprvjja) {
      if (sprvjja != null) {
         label39: {
            switch (sprvjja.spr_u2526__u00AC_/* $VF was: spr┦¬ */()) {
               case 0:

                  this.spr_u232C_ = (short)(this.spr_u232C_ | 0);
               case 1:
                  this.spr_u232C_ = (short)(this.spr_u232C_ | 6);
               case 2:
                  break;
               default:
                  break label39;
            }

            this.spr_u232C_ = (short)(this.spr_u232C_ | 2);
         }

         switch (sprvjja.spr_u21AE__u232E__uFEFF__u2014_/* $VF was: spr↮⌮﻿— */()) {
            case 0:

               this.spr_u232C_ = (short)(this.spr_u232C_ | 0);
            case 1:
               this.spr_u232C_ = (short)(this.spr_u232C_ | 6);
            case 2:
               break;
            default:
               return;
         }

         this.spr_u232C_ = (short)(this.spr_u232C_ | 8);
      }
   }

   public sprxufa(short i) {
      this.spr_u232C_ = (short)i;
   }

   public sprxufa() {
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      sprocga.spr_u2581__u2515_/* $VF was: spr▁┕ */(this.spr_u232C_);
      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 302;
   }

   public void spr_u2586__u00AC_(byte[] arg0, int arg1, int arg2) throws com.spire.presentation.packages.sprrofa, java.io.IOException {
      super.spr_u2586__u00AC_((byte[])(arg0), (int)(arg1), (int)(arg2));
      return;
   }

   public int spr_u2528__u2018_() {
      int recoveredValue0 = super.spr_u2528__u2018_();
      return (int)(recoveredValue0);
   }

   public int spr_u2545__u2018_(byte[] arg0, int arg1) {
      int recoveredValue0 = super.spr_u2545__u2018_((byte[])(arg0), (int)(arg1));
      return (int)(recoveredValue0);
   }

}
