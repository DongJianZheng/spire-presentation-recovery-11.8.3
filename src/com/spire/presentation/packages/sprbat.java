package com.spire.presentation.packages;

public class sprbat extends sprzws {
   private static int[] spr_u2031_;

   static {
      int[] aint = new int[2];
      boolean flag = true;
      aint[0] = 61762;
      aint[1] = Integer.MAX_VALUE;
      spr_u2031_ = aint;
   }

   public sprhds[] spr_u2503__u2556_/* $VF was: spr┃╖ */() {
      sprwvn sprwvn = new sprwvn();

      int a;
      for (int j = a = 0; j < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size(); j = ++a) {
         sprhds ax;
         if ((ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u251F__u2556_/* $VF was: spr┟╖ */().get(a), sprhds.class)) != null) {
            sprwvn.add(ax);
         }
      }

      return (sprhds[])sprwvn.toArray();
   }

   @Override
   public int[] spr_u233E__u2556_/* $VF was: spr⌾╖ */() {
      return spr_u2031_;
   }
}
