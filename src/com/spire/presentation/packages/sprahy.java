package com.spire.presentation.packages;

public class sprahy extends sprwmx {
   public static final int spr_u2031_ = 4014;

   public void spr_u2242__u2588_/* $VF was: spr≂█ */(long i, short j) {
      int k = 0;
      j = (short)(j & 65520);

      for (int l = k; l < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size(); l = ++k) {
         spruby a;
         if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(k), spruby.class)) != null) {
            if (a.spr_u203C__u2588_/* $VF was: spr‼█ */() == i && a.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u232C__u2527_/* $VF was: spr⌬┧ */() == j) {
               if (k < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size() - 1) {
                  this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u233B__u00A9_/* $VF was: spr⌻© */(k + 1);
               }

               this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u233B__u00A9_/* $VF was: spr⌻© */(k);
               return;
            }

            k++;
         }
      }
   }

   public sprahy() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(4014);
   }

   public void spr_u322B__u20E1__u2587_/* $VF was: spr㈫⃡▇ */(long i, short j, int k, sprfcy sprfcy) {
      if (this.spr_u2518__u2587_/* $VF was: spr┘▇ */(i, (short)j) != null) {
         this.spr_u2242__u2588_/* $VF was: spr≂█ */(i, (short)j);
      }

      spruby a = new spruby();
      a.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u244A__u2544_/* $VF was: spr⑊╄ */((short)((j & 65520) >> 4));
      a.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2042__u258F_/* $VF was: spr⁂▏ */((byte)(j & 15));
      a.spr_u3028__u2587_/* $VF was: spr〨▇ */(i);
      a.spr_u2013__u2588_/* $VF was: spr–█ */(k);
      this.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(a);
      this.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(sprfcy);
   }

   public sprfcy spr_u258F__u2587_/* $VF was: spr▏▇ */(long i, short j, int k) {
      j = (short)(j & 65520);
      sprfcy a;
      if ((a = this.spr_u2518__u2587_/* $VF was: spr┘▇ */(i, (short)j)) != null) {
         return a;
      }

      sprfcy sprfcyx = a = new sprfcy();
      this.spr_u322B__u20E1__u2587_/* $VF was: spr㈫⃡▇ */(i, (short)j, k, a);
      return sprfcyx;
   }

   public sprfcy spr_u2518__u2587_/* $VF was: spr┘▇ */(long i, short j) {
      int k = 0;
      j = (short)(j & 65520);

      for (int l = k; l < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size(); l = ++k) {
         spruby a;
         if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(k), spruby.class)) != null) {
            if (a.spr_u203C__u2588_/* $VF was: spr‼█ */() == i
               && a.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u232C__u2527_/* $VF was: spr⌬┧ */() == j
               && k < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size() - 1) {
               return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(k + 1), sprfcy.class);
            }

            k++;
         }
      }

      return null;
   }
}
