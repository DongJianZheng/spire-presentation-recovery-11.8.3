package com.spire.presentation.packages;

import com.spire.presentation.PictureShape;

@sprtea
public class sprdny {
   @sprtea
   public static void spr_u2503__u258E_/* $VF was: spr┃▎ */(PictureShape pictureshape, spruny spruny, int i, int j, int k, sprjoy sprjoy) throws Exception {
      spruny.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u258B__u2514_/* $VF was: spr▋└ */(i);
      spruny.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u258B__u2514_/* $VF was: spr▋└ */(j);
      spruny.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u258B__u2514_/* $VF was: spr▋└ */(k);
      if (pictureshape != null) {
         PictureShape pictureshape1;
         if (pictureshape.getEmbedImage() != null) {
            sprnqy a = new sprnqy(i, true, 0L);
            spruny.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2514__u258B_/* $VF was: spr└▋ */(a);
            pictureshape1 = pictureshape;
            sprjoy.spr_u00A9__u258E_/* $VF was: spr©▎ */(a, pictureshape.getEmbedImage());
         } else if (pictureshape.getUrl() != null && !"".equals(pictureshape.getUrl())) {
            sprjqy sprjqy = new sprjqy(j, pictureshape.getUrl());
            spruny.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2514__u258B_/* $VF was: spr└▋ */(sprjqy);
            sprnqy a = new sprnqy(k, 2L | (pictureshape.getEmbedImage() == null ? 4L : 0L) | 8L);
            pictureshape1 = pictureshape;
            spruny.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2514__u258B_/* $VF was: spr└▋ */(a);
         } else {
            sprnqy sprnqy = new sprnqy(i, true, 0L);
            spruny.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2514__u258B_/* $VF was: spr└▋ */(sprnqy);
            pictureshape1 = pictureshape;
            sprjoy.spr_u00A9__u258E_/* $VF was: spr©▎ */(sprnqy, pictureshape.getPresentation().getImages().spr_u2157__u3004_/* $VF was: spr⅗〄 */());
         }

         sprbsy.spr_u215F__u258E_/* $VF was: spr⅟▎ */(pictureshape1.spr_u2031__u2156_/* $VF was: spr‱⅖ */(), spruny);
      }
   }
}
