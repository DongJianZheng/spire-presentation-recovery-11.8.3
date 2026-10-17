package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Enumeration;

public class sprvhm extends sprqqe {
   private sprddm spr_u201D_;
   private sprgbf spr_u2031_;

   public sprxgf spr_u2156__u21A0_/* $VF was: spr⅖↠ */() throws IOException {
      return sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(this.spr_u2031_.spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
   }

   /** @deprecated */
   

   public sprgbf spr_u2153__u21A0_/* $VF was: spr⅓↠ */() {
      return this.spr_u2031_;
   }

   /** @deprecated */
   public sprddm spr_u203B__u21AE_/* $VF was: spr※↮ */() {
      return this.spr_u201D_;
   }

   

   public sprddm spr_u250F_/* $VF was: spr┏ */() {
      return this.spr_u201D_;
   }

   

   public static sprvhm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprvhm) {
         return (sprvhm)object;
      } else {
         return object != null ? new sprvhm(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   /** @deprecated */
   public sprxgf spr_u2157_/* $VF was: spr⅗ */() throws IOException {
      return sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(this.spr_u2031_.spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      return new sprcen(sprrvm);
   }

   public static sprvhm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }


   public sprvhm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprvqfa.spr_u2156__u201C_((java.lang.String)(("'3\u0001r\u00167\u0014'\u0000<\u00067E!\f(\u0000hE"))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      }
      java.util.Enumeration recoveredValue11 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue12 = recoveredValue11;
      java.lang.Object recoveredValue13 = ((java.util.Enumeration)(recoveredValue12)).nextElement();
      com.spire.presentation.packages.sprddm recoveredValue14 = com.spire.presentation.packages.sprddm.spr_u2531__u201C_((java.lang.Object)(recoveredValue13));
      this.spr_u201D_ = recoveredValue14;
      java.lang.Object recoveredValue15 = ((java.util.Enumeration)(recoveredValue11)).nextElement();
      com.spire.presentation.packages.sprgbf recoveredValue16 = com.spire.presentation.packages.sprgbf.spr_u2531__u201C_((java.lang.Object)(recoveredValue15));
      this.spr_u2031_ = recoveredValue16;
      return;
   }

   public sprvhm(com.spire.presentation.packages.sprddm arg0, byte[] arg1) {
      super();
      com.spire.presentation.packages.sprdye recoveredValue1 = new com.spire.presentation.packages.sprdye((byte[])(arg1));
      this.spr_u2031_ = recoveredValue1;
      this.spr_u201D_ = arg0;
      return;
   }

   public sprvhm(com.spire.presentation.packages.sprddm arg0, com.spire.presentation.packages.sprco arg1) throws java.io.IOException {
      super();
      com.spire.presentation.packages.sprdye recoveredValue1 = new com.spire.presentation.packages.sprdye((com.spire.presentation.packages.sprco)(arg1));
      this.spr_u2031_ = recoveredValue1;
      this.spr_u201D_ = arg0;
      return;
   }
}
