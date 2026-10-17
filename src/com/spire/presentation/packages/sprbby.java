package com.spire.presentation.packages;

import java.util.Iterator;

public class sprbby extends sprwmx {
   public static final int spr_u2031_ = 1040;

   public void spr_u232E__u2588_/* $VF was: spr⌮█ */(sprvrx sprvrx) {
      int a;
      int j = a = 0;

      while (j < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size()) {
         if ((((sprppx)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u2583_/* $VF was: spr▃ */() & 65535) == 1041) {
            sprvrx sprvrxx = this.spr_u251F__u2556_/* $VF was: spr┟╖ */();
            j = a;
            sprvrxx.spr_u233B__u00A9_/* $VF was: spr⌻© */(a);
         } else {
            j = ++a;
         }
      }

      this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u2512__u2510_/* $VF was: spr┒┐ */(sprvrx.toArray());
   }

   public sprvrx spr_u21C7__u2587_/* $VF was: spr⇇▇ */() {
      sprvrx sprvrx = new sprvrx();
      Iterator iterator = this.spr_u251F__u2556_/* $VF was: spr┟╖ */().iterator();

      while (iterator.hasNext()) {
         sprkby a;
         if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprppx)iterator.next(), sprkby.class)) != null) {
            sprvrx.add(a);
         }
      }

      return sprvrx;
   }

   public sprbby() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(1040);
   }
}
