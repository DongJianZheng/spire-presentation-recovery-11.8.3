package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public final class sprzvz extends sprhcaa implements Iterable {
   public static sprzvz[] spr_u201D_;
   private sprvrx<sprmtz> spr_u2031_;

   static {
      sprzvz[] asprzvz = new sprzvz[0];
      boolean flag = true;
      spr_u201D_ = asprzvz;
   }

   public static sprzvz spr_u2153__u25D0_/* $VF was: spr⅓◐ */(int i, sprmtz sprmtz) {
      sprvrx a;
      (a = new sprvrx()).add(sprmtz);
      return new sprzvz(sprmtz.spr_u25D0__u25D0_/* $VF was: spr◐◐ */(), i, a);
   }

   public static sprzvz spr_u253F__u25D0_/* $VF was: spr┿◐ */(sprhcaa sprhcaa, int i, sprvrx<sprmtz> sprvrx) {
      return spr_u2551__u25D0_/* $VF was: spr║◐ */(sprhcaa, i, sprvrx, 0, sprvrx.size());
   }

   public sprvrx<sprmtz> spr_u322D__u20DF__u21C6_/* $VF was: spr㈭⃟⇆ */() {
      return this.spr_u2031_;
   }

   @Override
   public Iterator iterator() {
      return this.spr_u2031_.iterator();
   }

   public sprzvz(sprjdaa sprjdaa, int i, sprvrx<sprmtz> sprvrx) {
      super(sprjdaa, 0, i, new sprska[0]);
      this.spr_u2031_ = sprvrx;
   }

   public static sprzvz spr_u2527__u25D0_/* $VF was: spr┧◐ */(sprhcaa sprhcaa, int i) {
      sprvrx sprvrx = new sprvrx();
      return new sprzvz(sprhcaa.spr_u25D0__u25D0_/* $VF was: spr◐◐ */(), i, sprvrx);
   }

   public static sprzvz spr_u2551__u25D0_/* $VF was: spr║◐ */(sprhcaa sprhcaa, int i, sprvrx<sprmtz> sprvrx, int j, int k) {
      if (j > k) {
         throw new IllegalArgumentException(spryny.spr_u2156__u201C_/* $VF was: spr⅖“ */("I][[N`TM_Q\u001aDOZN\tXL\u001a\u0015\u0007\t_G^`TM_Q"));
      } else if (sprvrx.size() > 0) {
         sprjdaa sprjdaa = ((sprmtz)sprvrx.spr_u232C__u00A9_/* $VF was: spr⌬© */(j)).spr_u25D0__u25D0_/* $VF was: spr◐◐ */();
         sprjdaa sprjdaax = ((sprmtz)sprvrx.spr_u232C__u00A9_/* $VF was: spr⌬© */(k - 1)).spr_u25D0__u25D0_/* $VF was: spr◐◐ */();
         sprjdaa sprjdaaxx = sprjdaa.spr_u2538__u25CF_/* $VF was: spr┸● */(sprjdaax);
         sprmtz[] asprmtz1 = new sprmtz[k - j];
         boolean flag = true;
         sprmtz[] asprmtz = asprmtz1;
         sprvrx sprvrxx = new sprvrx();
         System.arraycopy(sprvrx.toArray(), j, asprmtz, 0, asprmtz.length);
         sprvrxx.spr_u2512__u2510_/* $VF was: spr┒┐ */(asprmtz);
         return new sprzvz(sprjdaaxx, i, sprvrxx);
      } else {
         return spr_u2527__u25D0_/* $VF was: spr┧◐ */(sprhcaa, i);
      }
   }
}
