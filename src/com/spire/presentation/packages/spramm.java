package com.spire.presentation.packages;

public class spramm extends sprqqe implements sprlm {
   private sproim spr_u203C_;
   private sprzpm spr_u201D_;
   private sprszm spr_u2031_;

   public sprzpm spr_u215D__u21C6_/* $VF was: spr⅝⇆ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      if (this.spr_u201D_ != null) {
         return new sprycn(false, 0, this.spr_u201D_);
      } else {
         return this.spr_u203C_ != null ? new sprycn(false, 1, this.spr_u203C_) : new sprycn(false, 2, this.spr_u2031_);
      }
   }

   public static spramm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      if (!i) {
         throw new IllegalArgumentException(sprydf.spr_u2156__u201C_/* $VF was: spr⅖“ */("k(g)k%()|%e`e5{4(\"m`m8x,a#a4d9(4i'o%l"));
      } else {
         return spr_u2531__u201C_/* $VF was: spr┱“ */(sprnvm.spr_u2525__u2502_/* $VF was: spr┥│ */());
      }
   }

   

   

   public static com.spire.presentation.packages.spramm spr_u2531__u201C_(java.lang.Object arg0) {
      if (arg0 == null) {
         com.spire.presentation.packages.spramm recoveredValue0 = (com.spire.presentation.packages.spramm)((java.lang.Object)(arg0));
         return (com.spire.presentation.packages.spramm)(recoveredValue0);
      } else {
         boolean recoveredValue1 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.spramm);
         if (!((recoveredValue1 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.spramm recoveredValue2 = (com.spire.presentation.packages.spramm)((java.lang.Object)(arg0));
            return (com.spire.presentation.packages.spramm)(recoveredValue2);
         }
         boolean recoveredValue3 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprnvm);
         if (!((recoveredValue3 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.spramm recoveredValue6 = new com.spire.presentation.packages.spramm((com.spire.presentation.packages.sprnvm)((com.spire.presentation.packages.sprnvm.spr_u233E__u224B_((java.lang.Object)(arg0), (int)(128)))));
            return (com.spire.presentation.packages.spramm)(recoveredValue6);
         }
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprbhea.spr_u2156__u201C_((java.lang.String)(("8m&m\"t##\"a'f.wmj##*f9J#p9b#`("))))));
         throw recoveredValue10;
      }
   }

   public sproim spr_u252E__u2501_/* $VF was: spr┮━ */() {
      return this.spr_u203C_;
   }


   private spramm(com.spire.presentation.packages.sprnvm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_();
      if (!(recoveredValue0 != 0)) {
         com.spire.presentation.packages.sprzpm recoveredValue1 = com.spire.presentation.packages.sprzpm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(arg0), (boolean)(((0 & 1) != 0)));
         this.spr_u201D_ = recoveredValue1;
         return;
      }
      int recoveredValue2 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_();
      if (!(recoveredValue2 != 1)) {
         com.spire.presentation.packages.sproim recoveredValue3 = com.spire.presentation.packages.sproim.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(arg0), (boolean)(((0 & 1) != 0)));
         this.spr_u203C_ = recoveredValue3;
         return;
      }
      int recoveredValue4 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_();
      if (!(recoveredValue4 != 2)) {
         com.spire.presentation.packages.sprszm recoveredValue5 = com.spire.presentation.packages.sprszm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(arg0), (boolean)(((0 & 1) != 0)));
         this.spr_u2031_ = recoveredValue5;
         return;
      }
      java.lang.IllegalArgumentException recoveredValue9 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprbhea.spr_u2156__u201C_((java.lang.String)(("8m&m\"t##9b*#$mmF;j)f#`("))))));
      throw recoveredValue9;
   }

   public spramm(com.spire.presentation.packages.sprzpm arg0) {
      super();
      this.spr_u201D_ = arg0;
      return;
   }

   public spramm(com.spire.presentation.packages.sproim arg0) {
      super();
      this.spr_u203C_ = arg0;
      return;
   }
}
