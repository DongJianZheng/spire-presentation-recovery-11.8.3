package com.spire.presentation.packages;

public class sprnvja implements sprww {
   private sprwvn spr_u201D_;
   private boolean spr_u2031_;

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      int j;
      for (int k = j = 0; k < this.spr_u201D_.size(); k = ++j) {
         sprnyja sprnyja = spresca.spr_u2517__u2158_/* $VF was: spr┗⅘ */(this.spr_u201D_.spr_u232C__u00A9_/* $VF was: spr⌬© */(j), sprnyja.class).spr_u215C__u2530_/* $VF was: spr⅜┰ */();
         if (this.spr_u2031_) {
            sprvvja.spr_u2521__u2449__uFEFF__u2014_/* $VF was: spr┡⑉﻿— */(sprnyja.getKey(), i + j);
         } else {
            sprvvja.spr_u2521__u2449__uFEFF__u2014_/* $VF was: spr┡⑉﻿— */(sprnyja.getValue(), i + j);
         }
      }
   }

   @Override
   public int size() {
      return this.spr_u201D_.size();
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   @Override
   public Object getSyncRoot() {
      return this.spr_u201D_.getSyncRoot();
   }

   @Override
   public sprtca iterator() {
      return new sprvbka(this.spr_u201D_.iterator(), this.spr_u2031_);
   }

   public sprnvja(sprwvn sprwvn, boolean i) {
      this.spr_u201D_ = sprwvn;
      this.spr_u2031_ = (boolean)i;
   }
}
