package com.spire.presentation.packages;

import java.io.IOException;
import java.util.ArrayList;

public final class sprzzp extends sprhfq<Object> {
   public static final sprvaa spr_u201D_ = new sprcdq();
   private final sprxdq spr_u2031_;

   @Override
   public void spr_u21C6__u2532_/* $VF was: spr⇆┲ */(sprwzp sprwzp, Object object) throws IOException {
      if (object == null) {
         sprwzp.spr_u2526__u232E_/* $VF was: spr┦⌮ */();
      } else {
         sprhfq sprhfq;
         if ((sprhfq = this.spr_u2031_.spr_u222B__u2530_/* $VF was: spr∫┰ */(object.getClass())) instanceof sprzzp) {
            sprwzp.spr_u252D__u2532_/* $VF was: spr┭┲ */();
            sprwzp.spr_u2102__u2532_/* $VF was: sprℂ┲ */();
         } else {
            sprhfq.spr_u21C6__u2532_/* $VF was: spr⇆┲ */(sprwzp, object);
         }
      }
   }

   public sprzzp(sprxdq sprxdq) {
      this.spr_u2031_ = sprxdq;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public Object spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq sprndq) throws IOException {
      sprijq sprijq = sprndq.spr_u2579__u2506_/* $VF was: spr╹┆ */();
      switch (sprvbq.spr_u2031_[sprijq.ordinal()]) {
         case 1:
            ArrayList arraylist = new ArrayList();
            sprndq sprndqx = sprndq;
            sprndq.spr_u2554__u2532_/* $VF was: spr╔┲ */();

            while (sprndqx.spr_u2505__u00AC_/* $VF was: spr┅¬ */()) {
               sprndqx = sprndq;
               arraylist.add(this.spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq));
            }

            sprndq.spr_u2444__u2531_/* $VF was: spr⑄┱ */();
            return arraylist;
         case 2:
            spracq spracq = new spracq();
            sprndq sprndqx__local49_20 = sprndq;
            sprndq.spr_u252D__u2532_/* $VF was: spr┭┲ */();

            while (sprndqx__local49_20.spr_u2505__u00AC_/* $VF was: spr┅¬ */()) {
               sprndqx__local49_20 = sprndq;
               spracq.put(sprndq.spr_u322F__u20E0__u2533_/* $VF was: spr㈯⃠┳ */(), this.spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq));
            }

            sprndq.spr_u2102__u2532_/* $VF was: sprℂ┲ */();
            return spracq;
         case 3:

            return sprndq.spr_u222E__u2532_/* $VF was: spr∮┲ */();
         case 4:
            return sprndq.spr_u2532__u2532_/* $VF was: spr┲┲ */();
         case 5:
            return sprndq.spr_u215B__u2532_/* $VF was: spr⅛┲ */();
         case 6:
            sprndq.spr_u258B__u2532_/* $VF was: spr▋┲ */();
            return null;
         default:
            throw new IllegalStateException();
      }
   }
}
