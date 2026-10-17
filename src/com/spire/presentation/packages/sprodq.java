package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map.Entry;

public final class sprodq extends sprhfq {
   public void spr_u3004__u2533_/* $VF was: spr〄┳ */(sprwzp sprwzp, sprrbq sprrbq) throws IOException {
      if (sprrbq == null || sprrbq.spr_u2586__u2531_/* $VF was: spr▆┱ */()) {
         sprwzp.spr_u2526__u232E_/* $VF was: spr┦⌮ */();
      } else if (sprrbq.spr_u2535__u2530_/* $VF was: spr┵┰ */()) {
         sprpcq sprpcq;
         if ((sprpcq = sprrbq.spr_u2590__u2531_/* $VF was: spr▐┱ */()).spr_u246B__u252A_/* $VF was: spr⑫┪ */()) {
            sprwzp.spr_u2019__u2532_/* $VF was: spr’┲ */(sprpcq.spr_u2504__u2530_/* $VF was: spr┄┰ */());
         } else if (sprpcq.spr_u2551__u2531_/* $VF was: spr║┱ */()) {
            sprwzp.spr_u2533__u2532_/* $VF was: spr┳┲ */(sprpcq.spr_u25A2__u2531_/* $VF was: spr▢┱ */());
         } else {
            sprwzp.spr_u2019__u2531_/* $VF was: spr’┱ */(sprpcq.spr_u246B__u2531_/* $VF was: spr⑫┱ */());
         }
      } else if (sprrbq.spr_u2023__u2530_/* $VF was: spr‣┰ */()) {
         sprwzp.spr_u2554__u2532_/* $VF was: spr╔┲ */();
         Iterator iterator1 = sprrbq.spr_u25D1__u2531_/* $VF was: spr◑┱ */().iterator();
         Iterator iterator2 = iterator1;

         while (iterator2.hasNext()) {
            sprrbq sprrbqx = (sprrbq)iterator1.next();
            iterator2 = iterator1;
            this.spr_u3004__u2533_/* $VF was: spr〄┳ */(sprwzp, sprrbqx);
         }

         sprwzp.spr_u2444__u2531_/* $VF was: spr⑄┱ */();
      } else {
         if (!sprrbq.spr_u322D__u20DF__u2531_/* $VF was: spr㈭⃟┱ */()) {
            throw new IllegalArgumentException(
               new StringBuilder().insert(0, sprzxk.spr_u2156__u201C_/* $VF was: spr⅖“ */("hZ^YO[\fA\u000bBY\\_P\u000b")).append(sprrbq.getClass()).toString()
            );
         }

         sprwzp.spr_u252D__u2532_/* $VF was: spr┭┲ */();
         Iterator iterator = sprrbq.spr_u257B__u2531_/* $VF was: spr╻┱ */().spr_u254B__u2530_/* $VF was: spr╋┰ */().iterator();

         for (Iterator iterator3 = iterator; iterator3.hasNext(); iterator3 = iterator) {
            Entry entry = (Entry)iterator.next();
            sprwzp.spr_u2109__u2532_/* $VF was: spr℉┲ */((String)entry.getKey());
            this.spr_u3004__u2533_/* $VF was: spr〄┳ */(sprwzp, (sprrbq)entry.getValue());
         }

         sprwzp.spr_u2102__u2532_/* $VF was: sprℂ┲ */();
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprrbq spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq sprndq) throws IOException {
      switch (sprsiq.spr_u2031_[sprndq.spr_u2579__u2506_/* $VF was: spr╹┆ */().ordinal()]) {
         case 1:

            String s = sprndq.spr_u222E__u2532_/* $VF was: spr∮┲ */();
            return new sprpcq(new sprucq(s));
         case 2:
            return new sprpcq(sprndq.spr_u215B__u2532_/* $VF was: spr⅛┲ */());
         case 3:
            return new sprpcq(sprndq.spr_u222E__u2532_/* $VF was: spr∮┲ */());
         case 4:
            sprndq.spr_u258B__u2532_/* $VF was: spr▋┲ */();
            return sprqiq.spr_u2031_;
         case 5:
            sprcjq sprcjq = new sprcjq();
            sprndq sprndqx = sprndq;
            sprndq.spr_u2554__u2532_/* $VF was: spr╔┲ */();

            while (sprndqx.spr_u2505__u00AC_/* $VF was: spr┅¬ */()) {
               sprndqx = sprndq;
               sprcjq.spr_u251B__u2531_/* $VF was: spr┛┱ */(this.spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq));
            }

            sprndq.spr_u2444__u2531_/* $VF was: spr⑄┱ */();
            return sprcjq;
         case 6:
            spruzp spruzp = new spruzp();
            sprndq sprndqx__local81_20 = sprndq;
            sprndq.spr_u252D__u2532_/* $VF was: spr┭┲ */();

            while (sprndqx__local81_20.spr_u2505__u00AC_/* $VF was: spr┅¬ */()) {
               sprndqx__local81_20 = sprndq;
               spruzp.spr_u215D__u2531_/* $VF was: spr⅝┱ */(sprndq.spr_u322F__u20E0__u2533_/* $VF was: spr㈯⃠┳ */(), this.spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq));
            }

            sprndq.spr_u2102__u2532_/* $VF was: sprℂ┲ */();
            return spruzp;
         case 7:
         case 8:
         case 9:
         case 10:
         default:
            throw new IllegalArgumentException();
      }
   }

   public void spr_u21C6__u2532_(com.spire.presentation.packages.sprwzp arg0, java.lang.Object arg1) throws java.io.IOException {
      com.spire.presentation.packages.sprrbq recoveredValue0 = (com.spire.presentation.packages.sprrbq)((java.lang.Object)(arg1));
      ((com.spire.presentation.packages.sprodq)(this)).spr_u3004__u2533_((com.spire.presentation.packages.sprwzp)(arg0), (com.spire.presentation.packages.sprrbq)(recoveredValue0));
      return;
   }

}
