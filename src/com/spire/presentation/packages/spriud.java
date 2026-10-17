package com.spire.presentation.packages;

import java.io.IOException;

public abstract class spriud implements sprvn {
   private sprdce spr_u203C_;
   private sprtzd spr_u201D_;
   private sprtzd spr_u2031_;

      public spriud(com.spire.presentation.packages.sprtzd arg0, com.spire.presentation.packages.sprdce arg1, com.spire.presentation.packages.sprtzd arg2) {
      super();
      this.spr_u203C_ = arg1;
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg2;
      return;
   }


   @Override
   public sprnue spr_u2595__uFEFF__u2014_/* $VF was: spr▕﻿— */(spreya spreya) throws sprlqd {
      spruve spruve = new spruve(this.spr_u252F__u21A0_/* $VF was: spr┯↠ */(this.spr_u203C_));
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(sprume.spr_u201D_);
      sprije sprijex = new sprije(this.spr_u201D_, sprume.spr_u201D_);
      sprije sprijex__local23_14 = new sprije(this.spr_u2031_, sprijex);
      sprbne sprbne = this.spr_u3028__u21A1_/* $VF was: spr〨↡ */(sprijex__local23_14, sprijex__local23_14, spreya);
      spra spra;
      if ((spra = this.spr_u258A__u21A0_/* $VF was: spr▊↠ */(sprijex__local23_14)) != null) {
         try {
            return new sprnue(new sprype(spruve, new sprlqe(spra), sprijex__local23_14, sprbne));
         } catch (IOException ioexception) {
            throw new sprlqd(
               new StringBuilder()
                  .insert(0, sprstq.spr_u2156__u201C_/* $VF was: spr⅖“ */("-#9/4(x97m=#;\"<(x8+(*\u0006=41#?\u000099=?1,4wx"))
                  .append(ioexception.getMessage())
                  .toString(),
               ioexception
            );
         }
      } else {
         return new sprnue(new sprype(spruve, null, sprijex__local23_14, sprbne));
      }
   }

   public sprvqe spr_u252F__u21A0_/* $VF was: spr┯↠ */(sprdce sprdce) {
      return new sprvqe(
         new sprije(sprdce.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */(), sprume.spr_u201D_), sprdce.spr_u2153__u21A0_/* $VF was: spr⅓↠ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */()
      );
   }

   public abstract sprbne spr_u3028__u21A1_/* $VF was: spr〨↡ */(sprije sprije, sprije sprije2, spreya spreya) throws sprlqd;

   public abstract spra spr_u258A__u21A0_/* $VF was: spr▊↠ */(sprije sprije) throws sprlqd;
}
