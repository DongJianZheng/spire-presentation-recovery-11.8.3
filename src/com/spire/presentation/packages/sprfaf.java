package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

public class sprfaf {
   private static final Comparator<byte[]> spr_u201D_ = new sprhef();
   private final LinkedList<sprpye> spr_u2031_ = new LinkedList<>();

   public List<sprpye> spr_u2031__u222D_/* $VF was: spr‱∭ */() {
      return new ArrayList<>(this.spr_u2031_);
   }

   public sprpye spr_u2530__u21C7_/* $VF was: spr┰⇇ */() {
      return this.spr_u2031_.getFirst();
   }

   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u2031_.size();
   }

   public void spr_u21A1__u222C_/* $VF was: spr↡∬ */(sprpye sprpye) {
      if (this.spr_u2031_.size() == 0) {
         this.spr_u2031_.addFirst(sprpye);
      } else if (spr_u201D_.compare(sprpye.spr_u2031_, this.spr_u2031_.get(0).spr_u2031_) < 0) {
         this.spr_u2031_.addFirst(sprpye);
      } else {
         int i;
         int j = i = 1;

         while (j < this.spr_u2031_.size() && spr_u201D_.compare(this.spr_u2031_.get(i).spr_u2031_, sprpye.spr_u2031_) <= 0) {
            j = ++i;
         }

         if (i == this.spr_u2031_.size()) {
            this.spr_u2031_.add(sprpye);
         } else {
            this.spr_u2031_.add(i, sprpye);
         }
      }
   }
}
