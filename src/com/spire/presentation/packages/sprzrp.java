package com.spire.presentation.packages;

@sprtea
public class sprzrp {
   private int spr_u203C_;
   private int spr_u201D_;
   private sprzup spr_u2031_;

   public boolean spr_u258A__u00AC_() {
      this.spr_u253B__u2521_();
      looprecoveredValue0: while (true) {
         int recoveredValue1 = ((com.spire.presentation.packages.sprzrp)(this)).spr_u203C_;
         int recoveredValue2 = (recoveredValue1 + 1);
         ((com.spire.presentation.packages.sprzrp)(this)).spr_u203C_ = recoveredValue2;
         com.spire.presentation.packages.sprzup recoveredValue3 = ((com.spire.presentation.packages.sprzrp)(this)).spr_u2031_;
         int recoveredValue4 = com.spire.presentation.packages.sprzup.spr_uFEFF__u2014__u2522_((com.spire.presentation.packages.sprzup)(recoveredValue3));
         if (recoveredValue2 >= recoveredValue4) {
            ((com.spire.presentation.packages.sprzrp)(this)).spr_u203C_ = -1;
            return ((0 & 1) != 0);
         } else {
            com.spire.presentation.packages.sprzup recoveredValue5 = ((com.spire.presentation.packages.sprzrp)(this)).spr_u2031_;
            int[] recoveredValue6 = com.spire.presentation.packages.sprzup.spr_u2520__u2522_((com.spire.presentation.packages.sprzup)(recoveredValue5));
            int recoveredValue7 = ((com.spire.presentation.packages.sprzrp)(this)).spr_u203C_;
            int recoveredValue8 = recoveredValue6[recoveredValue7];
            if (recoveredValue8 < 0) {
               continue looprecoveredValue0;
            } else {
               return ((1 & 1) != 0);
            }
         }
      }
   }

   @sprtea
   public sprzrp(sprzup arg0) {
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = sprzup.spr_u2557__u2522_/* $VF was: spr╗┢ */(arg0);
      this.spr_u203C_ = -1;
   }

   public char spr_u2327__u2521_/* $VF was: spr⌧┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return sprzup.spr_u2513__u2522_/* $VF was: spr┓┢ */(this.spr_u2031_)[this.spr_u203C_];
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();
      this.spr_u203C_ = -1;
   }

   public int spr_u2594__u2521_/* $VF was: spr▔┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return sprzup.spr_u251E__u2522_/* $VF was: spr┞┢ */(this.spr_u2031_)[this.spr_u203C_];
   }












   private /* synthetic */ void spr_u253B__u2521_() {
           sprzrp sprzrp2 = this;
           if (sprzrp2.spr_u201D_ != sprzup.spr_u2557__u2522_((sprzup)sprzrp2.spr_u2031_)) {
               throw new IllegalStateException(sprgmg.spr_u2156__u201C_((String)"p3A{@2G/M4J:V\"\u00043E(\u00049A>J{G3E5C>@w\u0004/L>\u0004>J.I>V:P2K5\u00048E5\u00045K/\u0004+V4G>A?\n"));
           }
       }


   private /* synthetic */ void spr_u2539__u2521_() {
           if (this.spr_u203C_ == -1) {
               throw new IllegalStateException(sprhfd.spr_u2156__u201C_((String)")BHI\u0006Y\u0005I\u001aM\u001cE\u0007BH_\u0000C\u001d@\f\f\nIH_\u001cM\u001aX\rHHN\rJ\u0007^\r\f\tO\u000bI\u001b_\u0001B\u000f\f\u000bY\u001a^\rB\u001c\f\u0003I\u0011\f\u0007^HZ\t@\u001dIF"));
           }
       }
}
