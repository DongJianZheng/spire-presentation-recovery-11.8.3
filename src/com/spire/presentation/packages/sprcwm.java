package com.spire.presentation.packages;

@sprtea
public class sprcwm implements sprro {
   private spralq spr_u201D_;
   private int spr_u2031_;

   @Override
   public void spr_u257A__u2013_/* $VF was: spr╺– */(sprwo sprwo) {
      this.spr_u201D_.put(sprwo.getClass(), sprwo);
   }

   @Override
   public int spr_u215A__uFEFF__u2014_/* $VF was: spr⅚﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean spr_u246B__u2013_/* $VF was: spr⑫– */(Class oclass) {
      return this.spr_u201D_.containsKey(oclass);
   }

   @Override
   public sprwo spr_u2328__u2013_/* $VF was: spr⌨– */(Class oclass) {
      return (sprwo)this.spr_u201D_.get(oclass);
   }

   public sprcwm(int i) {
      this.spr_u2031_ = i;
      this.spr_u201D_ = new spralq();
   }
}
