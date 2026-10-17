package com.spire.presentation.packages;

public abstract class sprvyq implements sproq {
   public sprwvn spr_u2031_ = new sprwvn();

   public void spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr sprhfr) {
   }

   public void spr_u2120__u253B_/* $VF was: spr℠┻ */(int i, spradr spradr) {
      this.spr_u2031_.set(i, spradr);
   }

   public void spr_u257D__u253B_/* $VF was: spr╽┻ */(sprodr sprodr) {
      int a;
      for (int j = a = 0; j < this.spr_u2031_.size(); j = a) {
         Object object = this.spr_u2031_.get(a);
         a++;
         ((spradr)object).spr_u2544__u253B_/* $VF was: spr╄┻ */(sprodr);
      }
   }

   public int spr_u2122__u253A_/* $VF was: spr™┺ */(sprydr sprydr) {
      return this.spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr, 0.0F);
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2031_.remove(i);
   }

   public void spr_u21C7__u253A_/* $VF was: spr⇇┺ */(int i, sprydr sprydr) {
      this.spr_u2504__u253A_/* $VF was: spr┄┺ */(i, sprydr, 0.0F);
   }

   public spradr spr_u2534_/* $VF was: spr┴ */(int i) {
      return (spradr)this.spr_u2031_.get(i);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }

   public void spr_u2504__u253A_/* $VF was: spr┄┺ */(int i, sprydr sprydr, float f) {
      this.spr_u2031_.add(i, new spradr(sprydr, f));
   }

   public int spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr sprydr, float f) {
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, new spradr(sprydr, f));
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }
}
