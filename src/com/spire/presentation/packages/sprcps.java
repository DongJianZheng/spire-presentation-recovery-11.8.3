package com.spire.presentation.packages;

public class sprcps extends sprzws {
   private static int[] spr_u2031_;

   public sprhds[] spr_u2022__u2556_/* $VF was: spr•╖ */() {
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

   public sprhds spr_u2042__u2556_/* $VF was: spr⁂╖ */(sprkzs sprkzs) {
      return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u258C__u2557_/* $VF was: spr▌╗ */(61762, (short)sprkzs.spr_u2540_/* $VF was: spr╀ */()), sprhds.class);
   }

   public sprcps(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   @Override
   public int[] spr_u233E__u2556_/* $VF was: spr⌾╖ */() {
      return spr_u2031_;
   }

   static {
      int[] aint = new int[2];
      boolean flag = true;
      aint[0] = 61762;
      aint[1] = Integer.MAX_VALUE;
      spr_u2031_ = aint;
   }
}
