package com.spire.presentation.packages;

public abstract class sprmhy extends sprwmx {
   public static final int spr_u2031_ = 5000;

   public sprmhy() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(5000);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u244A__u2544_/* $VF was: spr⑊╄ */((short)0);
   }

   public sprhzx[] spr_u2589__u2587_/* $VF was: spr▉▇ */() {
      sprvrx sprvrx = new sprvrx();

      int a;
      for (int j = a = 0; j < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size(); j = ++a) {
         sprhzx ax;
         if ((ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a), sprhzx.class)) != null) {
            sprvrx.add(ax);
         }
      }

      return (sprhzx[])sprvrx.toArray();
   }

   public void spr_u252D__u2587_/* $VF was: spr┭▇ */(String s) {
      sprcyx a = this.spr_u258D__u2587_/* $VF was: spr▍▇ */(s);
      this.spr_u251F__u2556_/* $VF was: spr┟╖ */().remove(a);
   }

   public sprcyx[] spr_u2516__u2587_/* $VF was: spr┖▇ */() {
      sprvrx sprvrx = new sprvrx();

      int a;
      for (int j = a = 0; j < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size(); j = ++a) {
         sprcyx ax;
         if ((ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a), sprcyx.class)) != null
            && ax.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(1) instanceof sprrdy) {
            sprvrx.add(ax);
         }
      }

      return (sprcyx[])sprvrx.toArray();
   }

   public sprcyx spr_u258D__u2587_/* $VF was: spr▍▇ */(String s) {
      int a;
      for (int j = a = 0; j < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size(); j = ++a) {
         sprcyx ax;
         if ((((sprppx)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u2583_/* $VF was: spr▃ */() & 65535) == 5002
            && (ax = (sprcyx)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u251F__u2556_/* $VF was: spr┟╖ */().size() > 0
            && (((sprppx)ax.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(0)).spr_u2583_/* $VF was: spr▃ */() & 65535) == 4026
            && ((sprcby)ax.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(0)).spr_u2327_/* $VF was: spr⌧ */().equals(s)) {
            return (sprcyx)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a);
         }
      }

      return null;
   }

   public void spr_u25CD__u2584_/* $VF was: spr◍▄ */(int i) {
      sprcyx sprcyx = null;
      sprmhy sprmhy;
      switch (i) {
         case 0:
            sprcyx = new sprwby();
            sprmhy = this;
            sprcyx.spr_u25CD__u2584_/* $VF was: spr◍▄ */(i);
            break;
         case 1:
         case 2:
            (sprcyx = new sprxcy()).spr_u25CD__u2584_/* $VF was: spr◍▄ */(i);
         default:
            sprmhy = this;
      }

      sprmhy.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(sprcyx);
   }
}
