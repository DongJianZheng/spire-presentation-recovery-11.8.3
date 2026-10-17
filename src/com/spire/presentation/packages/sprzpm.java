package com.spire.presentation.packages;

public class sprzpm extends sprqqe {
   private sprmvm[] spr_u2031_;

   public static com.spire.presentation.packages.sprzpm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprzpm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprzpm)(null);
         } else {
            com.spire.presentation.packages.sprzpm recoveredValue3 = new com.spire.presentation.packages.sprzpm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprzpm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprzpm recoveredValue4 = (com.spire.presentation.packages.sprzpm)(arg0);
         return (com.spire.presentation.packages.sprzpm)(recoveredValue4);
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(this.spr_u2031_.length);

      int i;
      for (int j = i = 0; j != this.spr_u2031_.length; j = i) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_[i++]);
      }

      return new sprcen(sprrvm);
   }

   public static sprzpm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }

   

   public sprmvm[] spr_u2588__u222B_/* $VF was: spr█∫ */() {
      return this.spr_u2518__u2501_/* $VF was: spr┘━ */(this.spr_u2031_);
   }

   

   private sprmvm[] spr_u2518__u2501_(sprmvm[] arg0) {
      sprmvm[] var10000 = new sprmvm[arg0.length];
      boolean var10002 = true;
      sprmvm[] var2 = var10000;
      System.arraycopy(arg0, 0, var2, 0, var2.length);
      return var2;
   }


   public sprzpm(com.spire.presentation.packages.sprmvm[] arg0) {
      super();
      com.spire.presentation.packages.sprmvm[] recoveredValue0 = this.spr_u2518__u2501_((com.spire.presentation.packages.sprmvm[])(arg0));
      this.spr_u2031_ = recoveredValue0;
      return;
   }

   private sprzpm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      com.spire.presentation.packages.sprmvm[] recoveredValue1 = new com.spire.presentation.packages.sprmvm[recoveredValue0];
      this.spr_u2031_ = recoveredValue1;
      int recoveredValue2 = 0;
      java.util.Enumeration recoveredValue3 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue4 = recoveredValue3;
      int recoveredValue5 = (int)(recoveredValue2);
      java.util.Enumeration recoveredValue6 = (java.util.Enumeration)(recoveredValue3);
      looprecoveredValue7: while (true) {
         boolean recoveredValue8 = ((java.util.Enumeration)(recoveredValue6)).hasMoreElements();
         if ((recoveredValue8 ? 1 : 0) == 0) {
            return;
         } else {
            com.spire.presentation.packages.sprmvm[] recoveredValue9 = ((com.spire.presentation.packages.sprzpm)(this)).spr_u2031_;
            java.lang.Object recoveredValue10 = ((java.util.Enumeration)(recoveredValue4)).nextElement();
            int recoveredValue11 = recoveredValue5 + (1);
            com.spire.presentation.packages.sprmvm recoveredValue12 = com.spire.presentation.packages.sprmvm.spr_u2531__u201C_((java.lang.Object)(recoveredValue10));
            ((java.lang.Object[])(recoveredValue9))[recoveredValue5] = recoveredValue12;
            int recoveredValue13 = (int)(recoveredValue11);
            java.util.Enumeration recoveredValue14 = (java.util.Enumeration)(recoveredValue4);
            recoveredValue5 = recoveredValue13;
            recoveredValue6 = recoveredValue14;
            continue looprecoveredValue7;
         }
      }
   }

   public sprzpm(com.spire.presentation.packages.sprmvm arg0) {
      super();
      com.spire.presentation.packages.sprmvm[] recoveredValue0 = new com.spire.presentation.packages.sprmvm[1];
      this.spr_u2031_ = recoveredValue0;
      com.spire.presentation.packages.sprmvm[] recoveredValue1 = ((com.spire.presentation.packages.sprzpm)(this)).spr_u2031_;
      ((java.lang.Object[])(recoveredValue1))[0] = arg0;
      return;
   }
}
