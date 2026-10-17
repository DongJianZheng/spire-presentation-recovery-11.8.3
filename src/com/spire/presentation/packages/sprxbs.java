package com.spire.presentation.packages;

public final class sprxbs {
   private static Object spr_u201D_ = new Object();
   private static sprxbs spr_u2031_;

   public static sprxbs spr_u232C__u2527_/* $VF was: spr⌬┧ */() {
      if (spr_u2031_ == null) {
         synchronized (spr_u201D_) {
            if (spr_u2031_ == null) {
               spr_u2031_ = new sprxbs();
            }
         }
      }

      return spr_u2031_;
   }

   public sprixr spr_u215D__u2544_/* $VF was: spr⅝╄ */(sprrvr sprrvr, sprtvr sprtvr, spretr spretr, sprabs sprabs, spriyr spriyr, sprdxr sprdxr) throws Exception {
      sprcds sprcds = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprrvr, sprcds.class);
      if (null != sprcds) {
         return new sprpur(sprcds, sprtvr, spretr, sprabs, spriyr, sprdxr);
      } else {
         sprvvr sprvvr = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprrvr, sprvvr.class);
         if (null != sprvvr) {
            return new sprbsr(sprvvr, sprtvr, spretr, sprabs, spriyr, sprdxr);
         } else {
            sprbzr sprbzr = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprrvr, sprbzr.class);
            if (null != sprbzr) {
               return new sprlsr(sprbzr, sprtvr, spretr, sprabs, spriyr, sprdxr);
            } else {
               sprdzr sprdzr = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprrvr, sprdzr.class);
               if (null != sprdzr) {
                  return new sprycs(sprdzr, sprtvr, spretr, sprabs, spriyr, sprdxr);
               } else {
                  throw new UnsupportedOperationException();
               }
            }
         }
      }
   }
}
