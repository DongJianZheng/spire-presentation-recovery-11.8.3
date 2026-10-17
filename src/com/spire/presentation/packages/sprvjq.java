package com.spire.presentation.packages;

public class sprvjq {
   private static final int spr_u203C_ = 52845;
   private int spr_u201D_;
   private static final int spr_u2031_ = 22719;

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprvjq(sprorq sprorq) {
      switch (sprbmq.spr_u2031_[sprorq.ordinal()]) {
         case 1:

            this.spr_u201D_ = 55665;
            return;
         case 2:
            this.spr_u201D_ = 4330;
      }
   }

   public byte spr_u2540__u252F_/* $VF was: spr╀┯ */(byte i) {
      int j = (byte)(this.spr_u201D_ >> 8);
      byte a;
      this.spr_u201D_ = (((a = (byte)(i & 0xFF ^ j & 0xFF)) & 255) + this.spr_u201D_) * 52845 + 22719 & 65535;
      return a;
   }

   public byte spr_u25A0__u252F_(byte arg0) {
      int recoveredValue0 = this.spr_u201D_;
      int recoveredValue1 = (recoveredValue0 >> 8);
      byte recoveredValue2 = (byte)(recoveredValue1);
      byte recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (arg0 & 255);
      int recoveredValue5 = (recoveredValue3 & 255);
      int recoveredValue6 = (recoveredValue4 ^ recoveredValue5);
      byte recoveredValue7 = (byte)(recoveredValue6);
      byte recoveredValue8 = recoveredValue7;
      int recoveredValue9 = (arg0 & 255);
      int recoveredValue10 = this.spr_u201D_;
      int recoveredValue11 = (recoveredValue9 + recoveredValue10);
      int recoveredValue12 = (recoveredValue11 * 52845);
      int recoveredValue13 = (recoveredValue12 + 22719);
      int recoveredValue14 = (recoveredValue13 & 65535);
      this.spr_u201D_ = recoveredValue14;
      return (byte)(recoveredValue8);
   }
}
