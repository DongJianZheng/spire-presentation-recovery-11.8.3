package com.spire.presentation.packages;

public class sprevm extends sprqqe implements sprlm {
   public static final int spr_u2021_ = 2;
   private int spr_u2022_;
   public static final int spr_u00AE_ = 1;
   private sprco spr_u00A9_;
   public static final int spr_u2019_ = 0;
   public static final int spr_u00B6_ = 8;
   public static final int spr_u201C_ = 5;
   public static final int spr_u2018_ = 3;
   public static final int spr_u2020_ = 4;
   public static final int spr_u2026_ = 7;
   public static final int spr_u203C_ = 6;
   private static final boolean[] spr_u201D_;
   private sprrdm spr_u2031_;

   @Override
   public String toString() {
      return new StringBuilder()
         .insert(0, sprtza.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015u$d\u0013d5D9{3~vk\\"))
         .append(this.spr_u00A9_)
         .append(sprbff.spr_u2156__u201C_/* $VF was: spr⅖“ */("a\""))
         .toString();
   }

   public static sprevm[] spr_u252C__u2501_/* $VF was: spr┬━ */(sprszm sprszm) {
      sprevm[] asprevm1 = new sprevm[sprszm.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprevm[] asprevm = asprevm1;

      int i;
      for (int j = i = 0; j != asprevm.length; j = i) {
         int k = i;
         sprevm sprevm = spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprevm[k] = sprevm;
      }

      return asprevm;
   }

   

   public static com.spire.presentation.packages.sprevm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprevm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         boolean recoveredValue1 = (arg0 instanceof com.spire.presentation.packages.sprnvm);
         if ((recoveredValue1 ? 1 : 0) == 0) {
            if (arg0 == null) {
               return (com.spire.presentation.packages.sprevm)(null);
            } else {
               com.spire.presentation.packages.sprevm recoveredValue4 = new com.spire.presentation.packages.sprevm((com.spire.presentation.packages.sprrdm)((com.spire.presentation.packages.sprrdm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
               return (com.spire.presentation.packages.sprevm)(recoveredValue4);
            }
         } else {
            com.spire.presentation.packages.sprevm recoveredValue7 = new com.spire.presentation.packages.sprevm((com.spire.presentation.packages.sprnvm)((com.spire.presentation.packages.sprnvm.spr_u233E__u224B_((java.lang.Object)(arg0), (int)(128)))));
            return (com.spire.presentation.packages.sprevm)(recoveredValue7);
         }
      } else {
         com.spire.presentation.packages.sprevm recoveredValue8 = (com.spire.presentation.packages.sprevm)(arg0);
         return (com.spire.presentation.packages.sprevm)(recoveredValue8);
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_ == null ? new sprycn(spr_u201D_[this.spr_u2022_], this.spr_u2022_, this.spr_u00A9_) : this.spr_u2031_.spr_u201C_/* $VF was: spr“ */();
   }

   public int spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() {
      return this.spr_u2022_;
   }

   static {
      boolean[] aboolean = new boolean[9];
      boolean flag = true;
      aboolean[0] = false;
      aboolean[1] = true;
      aboolean[2] = false;
      aboolean[3] = true;
      aboolean[4] = false;
      aboolean[5] = true;
      aboolean[6] = false;
      aboolean[7] = false;
      aboolean[8] = true;
      spr_u201D_ = aboolean;
   }

   public sprrdm spr_u222D__u222B_/* $VF was: spr∭∫ */() {
      return this.spr_u2031_;
   }

   

   public sprco spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u00A9_;
   }


   public sprevm(com.spire.presentation.packages.sprrdm arg0) {
      super();
      this.spr_u2022_ = -1;
      this.spr_u2031_ = arg0;
      return;
   }

   private sprevm(com.spire.presentation.packages.sprnvm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_();
      this.spr_u2022_ = recoveredValue0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprevm)(this)).spr_u2022_;
      switch (recoveredValue1) {
         case 0: {
         com.spire.presentation.packages.sprevm recoveredValue2 = (com.spire.presentation.packages.sprevm)(this);
         looprecoveredValue3: while (true) {
            if (!(0 != 0)) {
               com.spire.presentation.packages.sprndm recoveredValue4 = com.spire.presentation.packages.sprndm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(arg0), (boolean)(((0 & 1) != 0)));
               ((com.spire.presentation.packages.sprevm)(recoveredValue2)).spr_u00A9_ = recoveredValue4;
               return;
            }
            com.spire.presentation.packages.sprevm recoveredValue5 = (com.spire.presentation.packages.sprevm)(recoveredValue2);
            recoveredValue2 = recoveredValue5;
            continue looprecoveredValue3;
         }
         }
         case 1: {
         com.spire.presentation.packages.sprqqe recoveredValue6 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
         com.spire.presentation.packages.sprhum recoveredValue7 = com.spire.presentation.packages.sprhum.spr_u2531__u201C_((java.lang.Object)(recoveredValue6));
         this.spr_u00A9_ = recoveredValue7;
         return;
         }
         case 2: {
         com.spire.presentation.packages.sprhmm recoveredValue8 = com.spire.presentation.packages.sprhmm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(arg0), (boolean)(((0 & 1) != 0)));
         this.spr_u00A9_ = recoveredValue8;
         return;
         }
         case 3: {
         com.spire.presentation.packages.sprqqe recoveredValue9 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
         com.spire.presentation.packages.sprlvm recoveredValue10 = com.spire.presentation.packages.sprlvm.spr_u2531__u201C_((java.lang.Object)(recoveredValue9));
         this.spr_u00A9_ = recoveredValue10;
         return;
         }
         case 4: {
         com.spire.presentation.packages.sprffm recoveredValue11 = com.spire.presentation.packages.sprffm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(arg0), (boolean)(((0 & 1) != 0)));
         this.spr_u00A9_ = recoveredValue11;
         return;
         }
         case 5: {
         com.spire.presentation.packages.sprqqe recoveredValue12 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
         com.spire.presentation.packages.sprhlm recoveredValue13 = com.spire.presentation.packages.sprhlm.spr_u2531__u201C_((java.lang.Object)(recoveredValue12));
         this.spr_u00A9_ = recoveredValue13;
         return;
         }
         case 6: {
         com.spire.presentation.packages.sprssm recoveredValue14 = com.spire.presentation.packages.sprssm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(arg0), (boolean)(((0 & 1) != 0)));
         this.spr_u00A9_ = recoveredValue14;
         return;
         }
         case 7: {
         com.spire.presentation.packages.sprmom recoveredValue15 = com.spire.presentation.packages.sprmom.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(arg0), (boolean)(((0 & 1) != 0)));
         this.spr_u00A9_ = recoveredValue15;
         return;
         }
         case 8: {
         com.spire.presentation.packages.sprqqe recoveredValue16 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
         com.spire.presentation.packages.sprhzl recoveredValue17 = com.spire.presentation.packages.sprhzl.spr_u2531__u201C_((java.lang.Object)(recoveredValue16));
         this.spr_u00A9_ = recoveredValue17;
         return;
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue27 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprtza.spr_u2156__u201C_((java.lang.String)(("\u0003~=~9g80\"q1*v"))))))))).append((int)((((com.spire.presentation.packages.sprevm)(this)).spr_u2022_)))))).toString())));
         throw recoveredValue27;
         }
      }
   }

   public sprevm(int arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      this.spr_u2022_ = arg0;
      this.spr_u00A9_ = arg1;
      return;
   }
}
