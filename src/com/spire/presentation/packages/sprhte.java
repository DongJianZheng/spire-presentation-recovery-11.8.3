package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Enumeration;

public class sprhte extends sprbne {
   private byte[] spr_u2031_;

   @Override
   public synchronized int spr_u2339_/* $VF was: spr⌹ */() {
      if (this.spr_u2031_ != null) {
         this.spr_u25A5__u21C6_/* $VF was: spr▥⇆ */();
      }

      return super.spr_u2339_/* $VF was: spr⌹ */();
   }

   @Override
   public sprvva spr_u06E9__u201D_/* $VF was: spr۩” */() {
      if (this.spr_u2031_ != null) {
         this.spr_u25A5__u21C6_/* $VF was: spr▥⇆ */();
      }

      return super.spr_u06E9__u201D_/* $VF was: spr۩” */();
   }

   @Override
   public synchronized spra spr_u2026__u222B_/* $VF was: spr…∫ */(int i) {
      if (this.spr_u2031_ != null) {
         this.spr_u25A5__u21C6_/* $VF was: spr▥⇆ */();
      }

      return super.spr_u2026__u222B_/* $VF was: spr…∫ */(i);
   }

   @Override
   public synchronized Enumeration spr_u2532__u222B_/* $VF was: spr┲∫ */() {
      return this.spr_u2031_ == null ? super.spr_u2532__u222B_/* $VF was: spr┲∫ */() : new sprlse(this.spr_u2031_);
   }

   public sprhte(byte[] abyte) throws IOException {
      this.spr_u2031_ = abyte;
   }

   @Override
   public void spr_u2588__u201D_/* $VF was: spr█” */(sprope sprope) throws IOException {
      if (this.spr_u2031_ != null) {
         sprope.spr_u2506__u222B_/* $VF was: spr┆∫ */(48, this.spr_u2031_);
      } else {
         super.spr_u06E9__u201D_/* $VF was: spr۩” */().spr_u2588__u201D_/* $VF was: spr█” */(sprope);
      }
   }

   @Override
   public sprvva spr_u253C__u201D_/* $VF was: spr┼” */() {
      if (this.spr_u2031_ != null) {
         this.spr_u25A5__u21C6_/* $VF was: spr▥⇆ */();
      }

      return super.spr_u253C__u201D_/* $VF was: spr┼” */();
   }

   @Override
   public int spr_u201D__u2021_/* $VF was: spr”‡ */() throws IOException {
      return this.spr_u2031_ != null
         ? 1 + sprcme.spr_u252C__u222B_/* $VF was: spr┬∫ */(this.spr_u2031_.length) + this.spr_u2031_.length
         : super.spr_u06E9__u201D_/* $VF was: spr۩” */().spr_u201D__u2021_/* $VF was: spr”‡ */();
   }

   private void spr_u25A5__u21C6_() {
      com.spire.presentation.packages.sprlse recoveredValue2 = new com.spire.presentation.packages.sprlse((byte[])((((com.spire.presentation.packages.sprhte)(this)).spr_u2031_)));
      com.spire.presentation.packages.sprlse recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprlse recoveredValue4 = (com.spire.presentation.packages.sprlse)(recoveredValue2);
      looprecoveredValue5: while (true) {
         boolean recoveredValue6 = ((java.util.Enumeration)(recoveredValue4)).hasMoreElements();
         if ((recoveredValue6 ? 1 : 0) == 0) {
            ((com.spire.presentation.packages.sprhte)(this)).spr_u2031_ = null;
            return;
         } else {
            java.util.Vector recoveredValue7 = ((com.spire.presentation.packages.sprbne)(this)).spr_u2031_;
            java.lang.Object recoveredValue8 = ((java.util.Enumeration)(recoveredValue3)).nextElement();
            ((java.util.Vector)(recoveredValue7)).addElement((java.lang.Object)(recoveredValue8));
            com.spire.presentation.packages.sprlse recoveredValue9 = (com.spire.presentation.packages.sprlse)(recoveredValue3);
            recoveredValue4 = recoveredValue9;
            continue looprecoveredValue5;
         }
      }
   }
}
