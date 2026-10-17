package com.spire.presentation.packages;

public class spreml implements sprgf {
   private sprhll spr_u2031_ = new sprhll(null);

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return this.spr_u2031_.size();
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      int j = this.spr_u2031_.size();
      this.spr_u2031_.spr_u2154__u2449_/* $VF was: spr⅔⑉ */(abyte, i);
      this.spr_u2504_/* $VF was: spr┄ */();
      return j;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_.reset();
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprknp.spr_u2156__u201C_/* $VF was: spr⅖“ */("jAhX");
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u2031_.write(abyte, i, j);
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u2031_.write(i);
   }
}
