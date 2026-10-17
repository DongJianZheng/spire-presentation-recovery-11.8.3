package com.spire.presentation.packages;

@sprtea
public class sprbmn extends sprbsn {
   private spryln spr_u2031_;

   @Override
   public void spr_u3028__u00AC_/* $VF was: spr〨¬ */(Object object) {
   }

   @Override
   public void spr_u2328__u00A9_/* $VF was: spr⌨© */(int i, Object object) {
   }

   @Override
   public int spr_u2557__u00A9_/* $VF was: spr╗© */(Object object) {
      return 0;
   }

   @Override
   public boolean spr_u2527__u00AC_/* $VF was: spr┧¬ */(Object object) {
      return false;
   }

   @Override
   public Object spr_u232C__u00A9_/* $VF was: spr⌬© */(int i) {
      return null;
   }

   @Override
   public boolean spr_u251A__u00AC_/* $VF was: spr┚¬ */(Object object) {
      return false;
   }

   @Override
   public void spr_u2521__u00AC_/* $VF was: spr┡¬ */(Object[] aobject, int i) {
   }

   @sprtea
   public sprbmn spr_u2328__u2507_/* $VF was: spr⌨┇ */(spryln spryln) {
      sprbmn sprbmn = (sprbmn)super.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      int j = 0;
      sprbmn.spr_u2031_ = spryln;

      for (int i = 0; j < this.spr_u2546__u2506_/* $VF was: spr╆┆ */().size(); j = i) {
         sprgln sprgln = (sprgln)this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
         i++;
         sprbmn.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprgln.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */());
      }

      return sprbmn;
   }

   @sprtea
   public sprgln spr_u00AC__u2507_/* $VF was: spr¬┇ */(String s, String s1, boolean i) {
      sprgln sprgln = new sprgln();
      sprgln.spr_u2503__u00AC_/* $VF was: spr┃¬ */(s);
      sprgln.spr_u25CD__u2506_/* $VF was: spr◍┆ */(s1);
      sprgln.spr_u2155__u2504_/* $VF was: spr⅕┄ */((boolean)i);
      this.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprgln);
      return sprgln;
   }

   @Override
   public void spr_u2500__u00AC_/* $VF was: spr─¬ */(int i, Object object) {
   }

   @sprtea
   public sprbmn(spryln spryln) {
      this.spr_u2031_ = spryln;
   }

   @sprtea
   public sprgln spr_u251A_/* $VF was: spr┚ */(String s) {
      for (Object __recoveredObject75 : this) { sprgln sprgln = (sprgln)__recoveredObject75;
         if (sprraia.spr_uFE34__u222B__uFEFF__u2014_/* $VF was: spr︴∫﻿— */(s, sprgln.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), (short)5)) {
            return sprgln;
         }
      }

      return null;
   }

   @Override
   public int size() {
      return 0;
   }
}
