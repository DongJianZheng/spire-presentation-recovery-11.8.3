package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

public class sprlhf {
   private static final Comparator<byte[]> spr_u201D_ = new sprhef();
   private final LinkedList<byte[]> spr_u2031_ = new LinkedList<>();

   public void spr_uFEFF__u2014__u222D_/* $VF was: spr﻿—∭ */(byte[] abyte) {
      if (this.spr_u2031_.size() == 0) {
         this.spr_u2031_.addFirst(abyte);
      } else if (spr_u201D_.compare(abyte, this.spr_u2031_.get(0)) < 0) {
         this.spr_u2031_.addFirst(abyte);
      } else {
         int i;
         int j = i = 1;

         while (j < this.spr_u2031_.size() && spr_u201D_.compare(this.spr_u2031_.get(i), abyte) <= 0) {
            j = ++i;
         }

         if (i == this.spr_u2031_.size()) {
            this.spr_u2031_.add(abyte);
         } else {
            this.spr_u2031_.add(i, abyte);
         }
      }
   }

   public List<byte[]> spr_u2031__u222D_/* $VF was: spr‱∭ */() {
      return new ArrayList<>(this.spr_u2031_);
   }

   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u2031_.size();
   }

   public byte[] spr_u2530__u21C7_/* $VF was: spr┰⇇ */() {
      return this.spr_u2031_.getFirst();
   }
}
