package com.spire.presentation.packages;

public class sprztm extends sprqqe {
   private final int spr_u2026_;
   private static final byte[] spr_u203C_;
   private final byte[] spr_u201D_;
   private static final int spr_u2031_ = 256;

   static {
      byte[] abyte = new byte[0];
      boolean flag = true;
      spr_u203C_ = abyte;
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm();
      if (this.spr_u2026_ != 256) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprktm(this.spr_u2026_));
      }

      if (this.spr_u201D_.length != 0) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprfvg(this.spr_u2580__u2501_/* $VF was: spr▀━ */()));
      }

      return new sprcen(sprrvm);
   }

   public int spr_u2026__u2501_/* $VF was: spr…━ */() {
      return this.spr_u2026_;
   }

   

   public byte[] spr_u2580__u2501_/* $VF was: spr▀━ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   public static com.spire.presentation.packages.sprztm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprztm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprztm)(null);
         } else {
            com.spire.presentation.packages.sprztm recoveredValue3 = new com.spire.presentation.packages.sprztm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprztm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprztm recoveredValue4 = (com.spire.presentation.packages.sprztm)(arg0);
         return (com.spire.presentation.packages.sprztm)(recoveredValue4);
      }
   }


   private sprztm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 <= 2)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprafja.spr_u2156__u201C_((java.lang.String)(("\u0013\u0019\u0011\t\u0005\u0012\u0003\u0019@\u000f\t\u0006\u0005\\\u0007\u000e\u0005\u001d\u0014\u0019\u0012\\\u0014\u0014\u0001\u0012@N"))))));
         throw recoveredValue4;
      }
      int recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue5 != 2)) {
         com.spire.presentation.packages.sprco recoveredValue6 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
         com.spire.presentation.packages.sprktm recoveredValue7 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue6));
         int recoveredValue8 = ((com.spire.presentation.packages.sprktm)(recoveredValue7)).spr_u2122__u232E_();
         this.spr_u2026_ = recoveredValue8;
         com.spire.presentation.packages.sprco recoveredValue9 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.sproug recoveredValue10 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue9));
         byte[] recoveredValue11 = ((com.spire.presentation.packages.sproug)(recoveredValue10)).spr_u222D__u21C6_();
         byte[] recoveredValue12 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(recoveredValue11));
         this.spr_u201D_ = recoveredValue12;
         return;
      }
      int recoveredValue13 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue13 != 1)) {
         com.spire.presentation.packages.sprco recoveredValue14 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
         boolean recoveredValue15 = ((java.lang.Object)(recoveredValue14) instanceof com.spire.presentation.packages.sprktm);
         if (!((recoveredValue15 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprco recoveredValue16 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
            com.spire.presentation.packages.sprktm recoveredValue17 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue16));
            int recoveredValue18 = ((com.spire.presentation.packages.sprktm)(recoveredValue17)).spr_u2122__u232E_();
            this.spr_u2026_ = recoveredValue18;
            byte[] recoveredValue19 = com.spire.presentation.packages.sprztm.spr_u203C_;
            this.spr_u201D_ = recoveredValue19;
            return;
         }
         this.spr_u2026_ = 256;
         com.spire.presentation.packages.sprco recoveredValue20 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
         com.spire.presentation.packages.sproug recoveredValue21 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue20));
         byte[] recoveredValue22 = ((com.spire.presentation.packages.sproug)(recoveredValue21)).spr_u222D__u21C6_();
         byte[] recoveredValue23 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(recoveredValue22));
         this.spr_u201D_ = recoveredValue23;
         return;
      }
      this.spr_u2026_ = 256;
      byte[] recoveredValue24 = com.spire.presentation.packages.sprztm.spr_u203C_;
      this.spr_u201D_ = recoveredValue24;
      return;
   }

   public sprztm(int arg0) {
      super();
      this.spr_u2026_ = arg0;
      byte[] recoveredValue0 = com.spire.presentation.packages.sprztm.spr_u203C_;
      this.spr_u201D_ = recoveredValue0;
      return;
   }

   public sprztm(int arg0, byte[] arg1) {
      super();
      this.spr_u2026_ = arg0;
      byte[] recoveredValue0 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(arg1));
      this.spr_u201D_ = recoveredValue0;
      return;
   }
}
