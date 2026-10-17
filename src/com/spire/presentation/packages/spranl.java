package com.spire.presentation.packages;

import java.io.IOException;

public class spranl {
   public static final int spr_u2018_ = 0;
   public static final int spr_u2020_ = 1;
   public static final int spr_u2026_ = 5;
   public static final int spr_u203C_ = 6;
   public static final int spr_u201D_ = 3;
   public static final int spr_u2031_ = 2;

   public sprkrl spr_u2538__u21AE_/* $VF was: spr┸↮ */(int i, Object object) throws sprzwl {
      if (object == null) {
         return new sprkrl(new sprmom(new sprivm(i), null));
      }

      if (object instanceof sprrtl) {
         sprrtl sprrtl = (sprrtl)object;

         sprfvg sprfvg;
         try {
            sprfvg = new sprfvg(sprrtl.spr_u2018_/* $VF was: spr‘ */());
         } catch (IOException ioexception) {
            throw new sprzwl(sprerz.spr_u2156__u201C_/* $VF was: spr⅖“ */("q\t|OfHw\u0006q\u0007v\r2\u0007p\u0002w\u000bfF"), ioexception);
         }

         sprlom sprlom = new sprlom(spriu.spr_u00B6_, sprfvg);
         return new sprkrl(new sprmom(new sprivm(i), sprlom));
      } else {
         throw new sprzwl(sprnhn.spr_u2156__u201C_/* $VF was: spr⅖“ */("hUvUrLs\u001bo^nKrUn^=T\u007fQxXi"));
      }
   }
}
