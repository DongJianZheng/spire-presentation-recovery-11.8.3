package com.spire.presentation.packages;

import java.util.Iterator;

public class sprokr extends sprwnr {
   @Override
   public boolean spr_u2556__u253C_/* $VF was: spr╖┼ */() {
      return true;
   }

   @Override
   public boolean spr_u252F__u253C_/* $VF was: spr┯┼ */() {
      return true;
   }

   @Override
   public boolean spr_u2554__u253C_/* $VF was: spr╔┼ */(sprhor sprhor) {
      sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_uFE3C__u2540_/* $VF was: spr︼╀ */(sprhor.spr_u2551__u253D_/* $VF was: spr║┽ */(sprrjr.spr_u2031_));
      if (sprhor.spr_u2476__u253E_/* $VF was: spr⑶┾ */(sprrjr.spr_u2031_) && sprhor.spr_u2476__u253E_/* $VF was: spr⑶┾ */(sprrjr.spr_u2326_)) {
         sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */()
            .spr_uFE3C__u2540_/* $VF was: spr︼╀ */(sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2545__u253D_/* $VF was: spr╅┽ */() + sprhor.spr_u2551__u253D_/* $VF was: spr║┽ */(sprrjr.spr_u2326_));
      }

      sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2580__u253F_/* $VF was: spr▀┿ */(sprhor.spr_u2551__u253D_/* $VF was: spr║┽ */(sprrjr.spr_u222F_));
      if (sprhor.spr_u2476__u253E_/* $VF was: spr⑶┾ */(sprrjr.spr_u222F_) && sprhor.spr_u2476__u253E_/* $VF was: spr⑶┾ */(sprrjr.spr_u2020_)) {
         sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */()
            .spr_u2580__u253F_/* $VF was: spr▀┿ */(sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u06E9__u253E_/* $VF was: spr۩┾ */() + sprhor.spr_u2551__u253D_/* $VF was: spr║┽ */(sprrjr.spr_u2020_));
      }

      Iterator iterator = sprhor.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().iterator();

      while (iterator.hasNext()) {
         sprhor sprhorx;
         sprhor sprhorxx = sprhorx = (sprhor)iterator.next();
         sprglr ax = sprhorxx.spr_u2593__u253E_/* $VF was: spr▓┾ */();
         ax.spr_uFE3C__u2540_/* $VF was: spr︼╀ */(sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u2545__u253D_/* $VF was: spr╅┽ */());
         ax.spr_u2580__u253F_/* $VF was: spr▀┿ */(sprhor.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_u06E9__u253E_/* $VF was: spr۩┾ */());
         if (sprhorxx.spr_u2592__u253D_/* $VF was: spr▒┽ */().spr_u2595__u253E_/* $VF was: spr▕┾ */() > sprhor.spr_u2592__u253D_/* $VF was: spr▒┽ */().spr_u2595__u253E_/* $VF was: spr▕┾ */()) {
            sprhor.spr_u2503__u253E_/* $VF was: spr┃┾ */(
               new sprgpr(sprhorx.spr_u2592__u253D_/* $VF was: spr▒┽ */().spr_u2595__u253E_/* $VF was: spr▕┾ */(), sprhor.spr_u2592__u253D_/* $VF was: spr▒┽ */().spr_u3180__u253D_/* $VF was: sprㆀ┽ */())
            );
         }

         if (sprhorx.spr_u2592__u253D_/* $VF was: spr▒┽ */().spr_u3180__u253D_/* $VF was: sprㆀ┽ */() > sprhor.spr_u2592__u253D_/* $VF was: spr▒┽ */().spr_u3180__u253D_/* $VF was: sprㆀ┽ */()) {
            sprhor.spr_u2503__u253E_/* $VF was: spr┃┾ */(
               new sprgpr(sprhor.spr_u2592__u253D_/* $VF was: spr▒┽ */().spr_u2595__u253E_/* $VF was: spr▕┾ */(), sprhorx.spr_u2592__u253D_/* $VF was: spr▒┽ */().spr_u3180__u253D_/* $VF was: sprㆀ┽ */())
            );
         }
      }

      return true;
   }
}
