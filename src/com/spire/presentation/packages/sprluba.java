package com.spire.presentation.packages;

import com.spire.presentation.IShape;
import com.spire.presentation.drawing.animation.GraphicAnimation;
import java.util.Iterator;

public class sprluba implements sprww {
   private final sprwvn spr_u2031_ = new sprwvn();

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.iterator();
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
   }

   @Override
   public Object getSyncRoot() {
      return null;
   }

   public sprwvn spr_u21A1__u2593_/* $VF was: spr↡▓ */() {
      return this.spr_u2031_;
   }

   public GraphicAnimation spr_u252A__u2538_/* $VF was: spr┪┸ */() {
      GraphicAnimation graphicanimation = new GraphicAnimation();
      this.spr_u2022__u3020_/* $VF was: spr•〠 */(graphicanimation);
      return graphicanimation;
   }

   public int spr_u2022__u3020_/* $VF was: spr•〠 */(GraphicAnimation graphicanimation) {
      return this.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(graphicanimation);
   }

   public GraphicAnimation spr_u2534_/* $VF was: spr┴ */(int i) {
      return (GraphicAnimation)this.spr_u2031_.get(i);
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   public GraphicAnimation[] spr_u2586__u3020_/* $VF was: spr▆〠 */(IShape ishape) {
      sprwvn sprwvn = new sprwvn();
      Iterator iterator = this.spr_u2031_.iterator();

      while (iterator.hasNext()) {
         GraphicAnimation a;
         if ((a = (GraphicAnimation)iterator.next()).spr_u2026_ == ishape) {
            sprwvn.add(a);
         }
      }

      return (GraphicAnimation[])sprwvn.toArray();
   }

   @Override
   public int size() {
      return this.spr_u2031_.size();
   }
}
