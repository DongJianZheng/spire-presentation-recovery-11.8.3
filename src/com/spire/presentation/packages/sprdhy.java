package com.spire.presentation.packages;

public class sprdhy extends sprwmx {
   private static int[] spr_u201D_;
   public static final int spr_u2031_ = 2020;

   @Override
   public int[] spr_u233E__u2556_/* $VF was: spr⌾╖ */() {
      return spr_u201D_;
   }

   public sprdhy(int i) {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(2020);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u244A__u2544_/* $VF was: spr⑊╄ */((short)5);
   }

   public sprihy[] spr_u2535__u2586_/* $VF was: spr┵▆ */() {
      sprvrx sprvrx = new sprvrx();

      int a;
      for (int j = a = 0; j < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size(); j = ++a) {
         sprihy ax;
         if ((ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a), sprihy.class)) != null) {
            sprvrx.add(ax);
         }
      }

      return (sprihy[])sprvrx.toArray();
   }

   static {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = 2021;
      aint[1] = Integer.MAX_VALUE;
      aint[2] = 2022;
      aint[3] = Integer.MAX_VALUE;
      spr_u201D_ = aint;
   }

   public sprihy spr_u2539__u2586_/* $VF was: spr┹▆ */(int i) {
      int a;
      for (int k = a = 0; k < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size(); k = ++a) {
         if (this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a) instanceof sprihy
            && ((sprihy)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u2539__u2018_/* $VF was: spr┹‘ */() == i) {
            return (sprihy)((sprppx)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u2510__u2585_/* $VF was: spr┐▅ */();
         }
      }

      return null;
   }

   public spryhy spr_u253E__u2585_/* $VF was: spr┾▅ */() {
      return (spryhy)this.spr_u2122__u2556_/* $VF was: spr™╖ */(2021);
   }

   public sprdhy() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(2020);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u244A__u2544_/* $VF was: spr⑊╄ */((short)5);
      this.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(new spryhy());
   }

   public sprihy[] spr_u2515__u2586_/* $VF was: spr┕▆ */() {
      sprvrx sprvrx = new sprvrx();

      int a;
      for (int j = a = 0; j < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size(); j = ++a) {
         sprihy ax;
         if ((ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a), sprihy.class)) != null
            && !ax.spr_u25A5__u2584_/* $VF was: spr▥▄ */()) {
            sprvrx.add(ax);
         }
      }

      return sprvrx.size() == 0 ? null : (sprihy[])sprvrx.toArray();
   }
}
