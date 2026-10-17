package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprpkn extends sprbsn implements sprct {
   private spreon spr_u2031_;

   @Override
   public int size() {
      return 0;
   }

   @Override
   public void spr_u252A__u00A9_/* $VF was: spr┪© */(String s) {
      if (this.spr_u251A_/* $VF was: spr┚ */(s) != null) {
         this.spr_u253F__u00A9_/* $VF was: spr┿© */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u251A_/* $VF was: spr┚ */(s), spryln.class));
      }
   }

   @sprtea
   public sprpkn() {
   }

   @Override
   public boolean spr_u2527__u00AC_/* $VF was: spr┧¬ */(Object object) {
      return false;
   }

   @sprtea
   public spreon spr_u233E__u2506_/* $VF was: spr⌾┆ */() {
      return this.spr_u2031_;
   }

   @sprtea
   public sprpkn(spreon spreon) {
      this.spr_u2031_ = spreon;
   }

   @Override
   public void spr_u2328__u00A9_/* $VF was: spr⌨© */(int i, Object object) {
   }

   @sprtea
   public sprpkn spr_u232C__u2507_/* $VF was: spr⌬┇ */(spreon spreon) throws Exception {
      sprpkn sprpkn = (sprpkn)super.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      int j = 0;
      sprpkn.spr_u2031_ = spreon;

      for (int i = 0; j < this.spr_u2546__u2506_/* $VF was: spr╆┆ */().size(); j = i) {
         spryln spryln = (spryln)this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
         i++;
         sprpkn.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spryln.spr_u2592__u2506_/* $VF was: spr▒┆ */(sprpkn));
      }

      return sprpkn;
   }

   @Override
   public sprdp spr_u2526__u00A9_/* $VF was: spr┦© */(String s, sprlhn sprlhn) {
      spryln sprylnx;
      spryln sprylnx__local62_14 = sprylnx = new spryln(this);
      sprylnx__local62_14.spr_u2503__u00AC_/* $VF was: spr┃¬ */(s);
      sprylnx__local62_14.spr_u215F__u2506_/* $VF was: spr⅟┆ */(sprlhn);
      sprylnx__local62_14.spr_u222D__u2506_/* $VF was: spr∭┆ */(s, this.spr_u233E__u2506_/* $VF was: spr⌾┆ */().spr_u2026__u2507_/* $VF was: spr…┇ */());
      this.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprylnx__local62_14);
      return sprylnx__local62_14;
   }

   @Override
   public void spr_u2500__u00AC_/* $VF was: spr─¬ */(int i, Object object) {
   }

   @Override
   public sprdp spr_u251A_/* $VF was: spr┚ */(String s) {
      for (Object __recoveredObject76 : this) { spryln spryln = (spryln)__recoveredObject76;
         if (sprraia.spr_uFE34__u222B__uFEFF__u2014_/* $VF was: spr︴∫﻿— */(s, spryln.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), (short)5)) {
            return spryln;
         }
      }

      return null;
   }

   @Override
   public Object spr_u232C__u00A9_/* $VF was: spr⌬© */(int i) {
      return null;
   }

   @sprtea
   public void spr_u215D__u2122_/* $VF was: spr⅝™ */() {
      Iterator iterator;
      for (Iterator iterator1 = iterator = this.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         ((spryln)iterator.next()).spr_u215D__u2122_/* $VF was: spr⅝™ */();
      }
   }

   @Override
   public boolean spr_u251A__u00AC_/* $VF was: spr┚¬ */(Object object) {
      return false;
   }

   @Override
   public void spr_u2521__u00AC_/* $VF was: spr┡¬ */(Object[] aobject, int i) {
   }

   @Override
   public sprdp spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprdp)this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
   }

   @Override
   public int spr_u2557__u00A9_/* $VF was: spr╗© */(Object object) {
      return 0;
   }
}
