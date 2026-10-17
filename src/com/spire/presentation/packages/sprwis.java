package com.spire.presentation.packages;

public final class sprwis extends sprgjs {
   private sprwvn spr_u203C_;
   private spryls spr_u201D_;
   private String spr_u2031_ ;

   public void spr_u2503__u00AC_/* $VF was: spr┃¬ */(String s) {
      this.spr_u2031_ = s;
   }

   

   public spryls spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u201D_;
   }

   public void spr_u2444__u2547_/* $VF was: spr⑄╇ */(sprlfs sprlfs) {
      if (null == sprlfs) {
         throw new NullPointerException("effect");
      }

      this.spr_u203C_.add(sprlfs.spr_u233E__u2544_/* $VF was: spr⌾╄ */());
   }

   public void spr_u25CF__u2547_/* $VF was: spr●╇ */(spryls spryls) {
      this.spr_u201D_ = spryls;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public com.spire.presentation.packages.sprgjs spr_u233E__u2544_() {
      com.spire.presentation.packages.sprwis recoveredValue1 = new com.spire.presentation.packages.sprwis((com.spire.presentation.packages.sprwis)(this));
      return (com.spire.presentation.packages.sprgjs)(recoveredValue1);
   }

   public sprlfs[] spr_u2550__u2509_/* $VF was: spr═┉ */() {
      return (sprlfs[])this.spr_u203C_.toArray();
   }


   public sprwis() {
      java.lang.String recoveredValue0 = "";
      super();
      this.spr_u2031_ = recoveredValue0;
      com.spire.presentation.packages.spryls recoveredValue1 = com.spire.presentation.packages.spryls.spr_u203C_;
      this.spr_u201D_ = recoveredValue1;
      com.spire.presentation.packages.sprwvn recoveredValue3 = new com.spire.presentation.packages.sprwvn();
      this.spr_u203C_ = recoveredValue3;
      return;
   }

   private sprwis(com.spire.presentation.packages.sprwis arg0) {
      java.lang.String recoveredValue0 = "";
      super();
      this.spr_u2031_ = recoveredValue0;
      com.spire.presentation.packages.spryls recoveredValue1 = com.spire.presentation.packages.spryls.spr_u203C_;
      this.spr_u201D_ = recoveredValue1;
      com.spire.presentation.packages.sprwvn recoveredValue3 = new com.spire.presentation.packages.sprwvn();
      this.spr_u203C_ = recoveredValue3;
      java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprwis)(arg0)).spr_u2031_;
      this.spr_u2031_ = recoveredValue4;
      com.spire.presentation.packages.spryls recoveredValue5 = ((com.spire.presentation.packages.sprwis)(arg0)).spr_u201D_;
      this.spr_u201D_ = recoveredValue5;
      com.spire.presentation.packages.sprwvn recoveredValue6 = ((com.spire.presentation.packages.sprwis)(arg0)).spr_u203C_;
      java.util.Iterator recoveredValue7 = ((java.lang.Iterable)(recoveredValue6)).iterator();
      java.util.Iterator recoveredValue8 = recoveredValue7;
      java.util.Iterator recoveredValue9 = (java.util.Iterator)(recoveredValue7);
      looprecoveredValue10: while (true) {
         boolean recoveredValue11 = ((java.util.Iterator)(recoveredValue9)).hasNext();
         if ((recoveredValue11 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue12 = ((java.util.Iterator)(recoveredValue8)).next();
            com.spire.presentation.packages.sprlfs recoveredValue13 = (com.spire.presentation.packages.sprlfs)((java.lang.Object)(recoveredValue12));
            com.spire.presentation.packages.sprlfs recoveredValue14 = recoveredValue13;
            com.spire.presentation.packages.sprwvn recoveredValue15 = ((com.spire.presentation.packages.sprwis)(this)).spr_u203C_;
            com.spire.presentation.packages.sprlfs recoveredValue16 = ((com.spire.presentation.packages.sprlfs)(recoveredValue14)).spr_u233E__u2544_();
            boolean recoveredValue17 = ((com.spire.presentation.packages.sprwvn)(recoveredValue15)).add((java.lang.Object)(recoveredValue16));
            java.util.Iterator recoveredValue18 = (java.util.Iterator)(recoveredValue8);
            recoveredValue9 = recoveredValue18;
            continue looprecoveredValue10;
         }
      }
   }
}
