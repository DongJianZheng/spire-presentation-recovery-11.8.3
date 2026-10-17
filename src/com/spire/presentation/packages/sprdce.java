package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Enumeration;

public class sprdce extends sprkra {
   private sprmra spr_u201D_;
   private sprije spr_u2031_;

   /** @deprecated */
   public sprije spr_u203B__u21AE_/* $VF was: spr※↮ */() {
      return this.spr_u2031_;
   }

   public sprmra spr_u2153__u21A0_/* $VF was: spr⅓↠ */() {
      return this.spr_u201D_;
   }

   public static sprdce spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   

   

   public sprije spr_u250F_/* $VF was: spr┏ */() {
      return this.spr_u2031_;
   }

   

   public static sprdce spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprdce) {
         return (sprdce)object;
      } else {
         return object != null ? new sprdce(sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   /** @deprecated */
   public sprvva spr_u2157_/* $VF was: spr⅗ */() throws IOException {
      return new sprgle(this.spr_u201D_.spr_u00A7__u00AC_/* $VF was: spr§¬ */()).spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      return new sprpse(sprlre);
   }

   public sprvva spr_u2156__u21A0_/* $VF was: spr⅖↠ */() throws IOException {
      return new sprgle(this.spr_u201D_.spr_u00A7__u00AC_/* $VF was: spr§¬ */()).spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
   }


   public sprdce(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprcjaa.spr_u2156__u201C_((java.lang.String)(("a\u0003GBP\u0007R\u0017F\f@\u0007\u0003\u0011J\u0018FX\u0003"))))))))).append((int)((((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      }
      java.util.Enumeration recoveredValue11 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue12 = recoveredValue11;
      java.lang.Object recoveredValue13 = ((java.util.Enumeration)(recoveredValue12)).nextElement();
      com.spire.presentation.packages.sprije recoveredValue14 = com.spire.presentation.packages.sprije.spr_u2531__u201C_((java.lang.Object)(recoveredValue13));
      this.spr_u2031_ = recoveredValue14;
      java.lang.Object recoveredValue15 = ((java.util.Enumeration)(recoveredValue11)).nextElement();
      com.spire.presentation.packages.sprmra recoveredValue16 = com.spire.presentation.packages.sprmra.spr_u2531__u201C_((java.lang.Object)(recoveredValue15));
      this.spr_u201D_ = recoveredValue16;
      return;
   }

   public sprdce(com.spire.presentation.packages.sprije arg0, byte[] arg1) {
      super();
      com.spire.presentation.packages.sprmra recoveredValue1 = new com.spire.presentation.packages.sprmra((byte[])(arg1));
      this.spr_u201D_ = recoveredValue1;
      this.spr_u2031_ = arg0;
      return;
   }

   public sprdce(com.spire.presentation.packages.sprije arg0, com.spire.presentation.packages.spra arg1) throws java.io.IOException {
      super();
      com.spire.presentation.packages.sprmra recoveredValue1 = new com.spire.presentation.packages.sprmra((com.spire.presentation.packages.spra)(arg1));
      this.spr_u201D_ = recoveredValue1;
      this.spr_u2031_ = arg0;
      return;
   }
}
