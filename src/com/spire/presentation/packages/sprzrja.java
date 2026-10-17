package com.spire.presentation.packages;

import java.awt.Composite;
import java.awt.CompositeContext;
import java.awt.RenderingHints;
import java.awt.image.ColorModel;
import java.util.Hashtable;

public class sprzrja implements Composite {
   private Hashtable<Integer, Integer> spr_u2031_;

   public sprzrja(sprzuja[] asprzuja) {
      super();
      int j = 0;
      this.spr_u2031_ = new Hashtable<>();

      for (int i = 0; j < asprzuja.length; j = i) {
         Hashtable hashtable = this.spr_u2031_;
         Integer integer = (int)asprzuja[i].spr_u21C7__u2520_/* $VF was: spr⇇┠ */().spr_u2540_/* $VF was: spr╀ */();
         long k = asprzuja[i].spr_u2538__u2520_/* $VF was: spr┸┠ */().spr_u2540_/* $VF was: spr╀ */();
         i++;
         hashtable.put(integer, (int)k);
      }
   }

   @Override
   public CompositeContext createContext(ColorModel colormodel, ColorModel colormodel1, RenderingHints renderinghints) {
      return new sprfnja(this, colormodel, colormodel1, null);
   }

   public static java.util.Hashtable spr_u2530__u233E__uFEFF__u2014_(com.spire.presentation.packages.sprzrja arg0) {
      java.util.Hashtable recoveredValue0 = arg0.spr_u2031_;
      return (java.util.Hashtable)(recoveredValue0);
   }
}
