package com.spire.presentation.packages;

import java.util.Enumeration;

public class sprqgf extends sprqqe {
   private final sprszm spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_;
   }

   

   public boolean spr_u233A__u222C_/* $VF was: spr⌺∬ */(byte[] abyte) {
      Enumeration enumeration = this.spr_u2031_.spr_u2532__u222B_/* $VF was: spr┲∫ */();

      while (enumeration.hasMoreElements()) {
         byte[] abyte1 = sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(enumeration.nextElement()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
         if (sproze.spr_u233C__u2021_/* $VF was: spr⌼‡ */(abyte, abyte1)) {
            return true;
         }
      }

      return false;
   }

   public static com.spire.presentation.packages.sprqgf spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprqgf);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprqgf)(null);
         } else {
            com.spire.presentation.packages.sprqgf recoveredValue3 = new com.spire.presentation.packages.sprqgf((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprqgf)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprqgf recoveredValue4 = (com.spire.presentation.packages.sprqgf)(arg0);
         return (com.spire.presentation.packages.sprqgf)(recoveredValue4);
      }
   }

   public int spr_u201D__u222C_/* $VF was: spr”∬ */() {
      return this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */();
   }

   public byte[][] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      byte[][] abyte2 = new byte[this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()][];
      boolean flag = true;
      byte[][] abyte = abyte2;

      int i;
      for (int j = i = 0; j != abyte.length; j = i) {
         int k = i;
         byte[] abyte1 = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(i)).spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
         i++;
         abyte[k] = abyte1;
      }

      return abyte;
   }

   


   private sprqgf(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
         if (recoveredValue2 == recoveredValue4) {
            this.spr_u2031_ = arg0;
            return;
         } else {
            com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue1));
            boolean recoveredValue6 = ((java.lang.Object)(recoveredValue5) instanceof com.spire.presentation.packages.sprfvg);
            if (!((recoveredValue6 ? 1 : 0) != 0)) {
               java.lang.IllegalArgumentException recoveredValue18 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprafja.spr_u2156__u201C_((java.lang.String)(("\t\u000e\u0017\u000e\u0013\u0017\u0012@\u0013\u0002\u0016\u0005\u001f\u0014\\\t\u0012@\u001f\u000f\u0012\u0013\b\u0012\t\u0003\b\u000f\u000eZ\\"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue1))))).getClass()))).getName())))))).toString())));
               throw recoveredValue18;
            }
            int recoveredValue19 = recoveredValue1 + (1);
            int recoveredValue20 = (int)(recoveredValue19);
            int recoveredValue21 = (int)(recoveredValue19);
            recoveredValue1 = recoveredValue20;
            recoveredValue2 = recoveredValue21;
            continue looprecoveredValue3;
         }
      }
   }

   public sprqgf(byte[][] arg0) {
      super();
      com.spire.presentation.packages.sprrvm recoveredValue2 = new com.spire.presentation.packages.sprrvm((int)((arg0.length)));
      com.spire.presentation.packages.sprrvm recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         int recoveredValue8 = arg0.length;
         if (recoveredValue6 == recoveredValue8) {
            com.spire.presentation.packages.sprcen recoveredValue10 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue3));
            this.spr_u2031_ = recoveredValue10;
            return;
         } else {
            byte[] recoveredValue12;
            int recoveredValue13;
            byte[] recoveredValue14;
            com.spire.presentation.packages.sprfvg recoveredValue15 = new com.spire.presentation.packages.sprfvg((switch (0) { default -> {
               recoveredValue12 = arg0[recoveredValue5];
               recoveredValue13 = recoveredValue5 + (1);
               recoveredValue14 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(recoveredValue12));
               yield (byte[])(recoveredValue14);
            } }));
            ((com.spire.presentation.packages.sprrvm)(recoveredValue3)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue15));
            int recoveredValue16 = (int)(recoveredValue13);
            int recoveredValue17 = (int)(recoveredValue13);
            recoveredValue5 = recoveredValue16;
            recoveredValue6 = recoveredValue17;
            continue looprecoveredValue7;
         }
      }
   }

   public sprqgf(byte[] arg0) {
      byte[][] recoveredValue0 = new byte[1][];
      ((java.lang.Object[])(recoveredValue0))[0] = arg0;
      this((byte[][])(recoveredValue0));
      return;
   }
}
