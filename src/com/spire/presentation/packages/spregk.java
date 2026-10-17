package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class spregk {
   private final List<sprsjk> spr_u2031_ = new ArrayList<>();

   public void spr_u2500__u2440_/* $VF was: spr─⑀ */(sprsjk sprsjk) {
      this.spr_u2031_.add(sprsjk);
   }

   public sprzhk spr_u2517__u2440_/* $VF was: spr┗⑀ */(sproz sproz, byte[] abyte) {
      byte[] abyte1 = sproz.spr_u2520_/* $VF was: spr┠ */(abyte);
      byte[] abyte2 = sproz.spr_u2447_/* $VF was: spr⑇ */();
      byte[] abyte3 = sproz.spr_u2587__u2013_/* $VF was: spr▇– */();
      sprsjh sprsjh = sproeh.spr_u244A__u232C_/* $VF was: spr⑊⌬ */();

      Iterator iterator;
      for (Iterator iterator1 = iterator = this.spr_u2031_.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         sprsjk sprsjk = (sprsjk)iterator.next();
         sprlfh[] asprlfh = new sprlfh[1];
         boolean flag = true;
         asprlfh[0] = sprsjk.spr_u2542__u2013_/* $VF was: spr╂– */(abyte2);
         sprsjh.spr_u2595__u232D_/* $VF was: spr▕⌭ */(asprlfh);
      }

      return new sprzhk(
         sprfih.spr_u244A__u232C_/* $VF was: spr⑊⌬ */()
            .spr_u2525__u232E_/* $VF was: spr┥⌮ */(sprsjh.spr_u2509__u232D_/* $VF was: spr┉⌭ */())
            .spr_u25A1__u232E_/* $VF was: spr□⌮ */(
               sprbkh.spr_u21A0__u232D_/* $VF was: spr↠⌭ */(
                  sprkgh.spr_u244A__u232C_/* $VF was: spr⑊⌬ */().spr_u2522__u232E_/* $VF was: spr┢⌮ */(abyte1).spr_u251F__u2031_/* $VF was: spr┟‱ */(abyte3).spr_u21C7__u2339_/* $VF was: spr⇇⌹ */()
               )
            )
            .spr_u2031__u2339_/* $VF was: spr‱⌹ */()
      );
   }
}
