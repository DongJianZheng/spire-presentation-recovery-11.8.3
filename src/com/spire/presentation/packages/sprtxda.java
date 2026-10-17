package com.spire.presentation.packages;

import java.util.Iterator;
import java.util.LinkedList;

public class sprtxda implements sprhha {
   private LinkedList<spraaea> spr_u2031_ = new LinkedList<>();

   @Override
   public Iterator<spraaea> spr_u2531__u2018_/* $VF was: spr┱‘ */() {
      return this.spr_u2031_.descendingIterator();
   }

   @Override
   public sprhha spr_u2531__u2019_/* $VF was: spr┱’ */() {
      sprtxda sprtxda = new sprtxda();
      Iterator iterator;
      Iterator iterator1 = iterator = this.spr_u2031_.iterator();

      while (iterator1.hasNext()) {
         spraaea spraaea = (spraaea)iterator.next();
         iterator1 = iterator;
         sprtxda.spr_u2031_.add(new spraaea(spraaea));
      }

      return sprtxda;
   }

   @Override
   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u2031_.size();
   }

   @Override
   public void spr_u2020__u2019_/* $VF was: spr†’ */(spraaea spraaea) {
      this.spr_u2031_.addFirst(spraaea);
   }

   @Override
   public Iterator<spraaea> spr_u2042__u2019_/* $VF was: spr⁂’ */() {
      return this.spr_u2031_.listIterator();
   }

   @Override
   public void spr_u21C7__u2019_/* $VF was: spr⇇’ */(spraaea spraaea) {
      this.spr_u2031_.addLast(spraaea);
   }

   @Override
   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }
}
