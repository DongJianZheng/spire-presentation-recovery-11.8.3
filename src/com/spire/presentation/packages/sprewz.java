package com.spire.presentation.packages;

public class sprewz {
   private spralq spr_u201D_ = new spralq();
   private sprwvn spr_u2031_ = new sprwvn();

   public int spr_u215F__u25A0_/* $VF was: spr⅟■ */(sprkaa sprkaa, Object object, byte[] abyte, String s, String s1, String s2, sprdaaa[] asprdaaa) {
      Object a;
      if ((a = this.spr_u201D_.get(object)) != null) {
         int i = (Integer)a;
         asprdaaa[0] = (sprdaaa)this.spr_u2031_.get(i - 1);
         return i;
      } else {
         asprdaaa[0] = sprkaa.spr_u257A__u2122_/* $VF was: spr╺™ */(this.spr_u2031_.size() + 1, abyte, s, s1, s2);
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, asprdaaa[0]);
         this.spr_u201D_.put(object, this.spr_u2031_.size());
         return this.spr_u2031_.size();
      }
   }

   public int spr_u2026__u25A1_/* $VF was: spr…□ */(Object object) {
      Object a;
      return (a = this.spr_u201D_.get(object)) != null ? (Integer)a : -1;
   }
}
