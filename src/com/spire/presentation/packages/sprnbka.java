package com.spire.presentation.packages;

@sprrsa
public class sprnbka extends sprjeka {
   private sprjeka spr_u2031_;

   @Override
   public void spr_u222D_/* $VF was: spr∭ */() {
      synchronized (this.spr_u2031_) {
         this.spr_u2031_.spr_u222D_/* $VF was: spr∭ */();
      }
   }

   @Override
   public int size() {
      synchronized (this.spr_u2031_) {
         return this.spr_u2031_.size();
      }
   }

   @Override
   public void spr_u252A__u2522_/* $VF was: spr┪┢ */(Object object) {
      synchronized (this.spr_u2031_) {
         this.spr_u2031_.spr_u252A__u2522_/* $VF was: spr┪┢ */(object);
      }
   }

   @Override
   public Object getSyncRoot() {
      return this.spr_u2031_.getSyncRoot();
   }

   @Override
   public boolean spr_u2444__u00A9_/* $VF was: spr⑄© */(Object object) {
      synchronized (this.spr_u2031_) {
         return this.spr_u2031_.spr_u2444__u00A9_/* $VF was: spr⑄© */(object);
      }
   }

   @Override
   public Object spr_u2153__u2506_/* $VF was: spr⅓┆ */() {
      synchronized (this.spr_u2031_) {
         return this.spr_u2031_.spr_u2153__u2506_/* $VF was: spr⅓┆ */();
      }
   }

   @Override
   public sprtca iterator() {
      synchronized (this.spr_u2031_) {
         return new sprcgka(this.spr_u2031_);
      }
   }

   @Override
   public <T> T[] spr_u215B__u2109_/* $VF was: spr⅛℉ */(T[] aobject) {
      synchronized (this.spr_u2031_) {
         return (T[])this.spr_u2031_.spr_u215B__u2109_/* $VF was: spr⅛℉ */(aobject);
      }
   }

   @Override
   public boolean isSynchronized() {
      return true;
   }

   public sprnbka(sprjeka sprjeka) {
      this.spr_u2031_ = sprjeka;
   }

   @Override
   public Object spr_u2579__u2506_/* $VF was: spr╹┆ */() {
      synchronized (this.spr_u2031_) {
         return this.spr_u2031_.spr_u2579__u2506_/* $VF was: spr╹┆ */();
      }
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      synchronized (this.spr_u2031_) {
         this.spr_u2031_.copyTo(sprvvja, i);
      }
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      synchronized (this.spr_u2031_) {
         return sprjeka.spr_u2122__u2444__uFEFF__u2014_/* $VF was: spr™⑄﻿— */((sprjeka)this.spr_u2031_.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */());
      }
   }
}
