package com.spire.presentation.packages;

import java.io.IOException;

public abstract class sprfan extends sprxgf {
   public static final sprqbn spr_u2031_ = new sprhwm(sprfan.class, 5);

   public static sprfan spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprfan) {
         return (sprfan)object;
      }

      if (object != null) {
         try {
            return (sprfan)spr_u2031_.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object);
         } catch (IOException ioexception) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */("ss|~pv5fz2v}{aa``qa2[GY^5tg}x2wkawNO/2"))
                  .append(ioexception.getMessage())
                  .toString()
            );
         }
      } else {
         return null;
      }
   }

   @Override
   public boolean spr_u2528__u222D_/* $VF was: spr┨∭ */(sprxgf sprxgf) {
      return sprxgf instanceof sprfan;
   }

   @Override
   public String toString() {
      return sprhna.spr_u2156__u201C_/* $VF was: spr⅖“ */("]-_4");
   }

   public static sprfan spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return (sprfan)spr_u2031_.spr_u253E__u2502_/* $VF was: spr┾│ */(sprnvm, (boolean)i);
   }

   @Override
   public int hashCode() {
      return -1;
   }

   public static sprfan spr_u2557__u222D_/* $VF was: spr╗∭ */(byte[] abyte) {
      if (0 != abyte.length) {
         throw new IllegalStateException(sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007ft~s}g\u007fpv5\\@^Y2p|v}q{{u5w{qzg{fp`pv"));
      } else {
         return sprpen.spr_u2031_;
      }
   }
}
