package com.spire.presentation.packages;

import java.io.IOException;

public abstract class spruwm extends sprxgf implements sprml {
   public static final sprqbn spr_u201D_ = new sprmen(spruwm.class, 25);
   public final byte[] spr_u2031_;

   @Override
   public final int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_);
   }

   @Override
   public final boolean spr_u2528__u222D_/* $VF was: spr┨∭ */(sprxgf sprxgf) {
      if (!(sprxgf instanceof spruwm)) {
         return false;
      }

      spruwm spruwm = (spruwm)sprxgf;
      return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_, spruwm.spr_u2031_);
   }

   public static spruwm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object != null && !(object instanceof spruwm)) {
         sprxgf sprxgf;
         if (object instanceof sprco && (sprxgf = ((sprco)object).spr_u201C_/* $VF was: spr“ */()) instanceof spruwm) {
            return (spruwm)sprxgf;
         }

         if (object instanceof byte[]) {
            try {
               return (spruwm)spr_u201D_.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object);
            } catch (Exception exception) {
               throw new IllegalArgumentException(
                  new StringBuilder()
                     .insert(
                        0,
                        sprjmb.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                           "\u0001\u0017\u0007\u0016\u0000\u0010\n\u001eD\u001c\u0016\u000b\u000b\u000bD\u0010\nY\u0003\u001c\u00100\n\n\u0010\u0018\n\u001a\u0001CD"
                        )
                     )
                     .append(exception.toString())
                     .toString()
               );
            }
         } else {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("},x%s!x`{\"~%w44)z`s%`\tz3`!z#qz4"))
                  .append(object.getClass().getName())
                  .toString()
            );
         }
      } else {
         return (spruwm)object;
      }
   }

   @Override
   public final boolean spr_u25CD__u222D_/* $VF was: spr◍∭ */() {
      return false;
   }

   @Override
   public final String spr_u2327_/* $VF was: spr⌧ */() {
      return sprkoe.spr_u25D1__u2019_/* $VF was: spr◑’ */(this.spr_u2031_);
   }

   @Override
   public final void spr_u25A2__u222D_/* $VF was: spr▢∭ */(sproen sproen, boolean i) throws IOException {
      sproen.spr_u2510__u2502_/* $VF was: spr┐│ */((boolean)i, 25, this.spr_u2031_);
   }

   @Override
   public final int spr_u2578__u222E_/* $VF was: spr╸∮ */(boolean i) {
      return sproen.spr_u25A4__u2502_/* $VF was: spr▤│ */((boolean)i, this.spr_u2031_.length);
   }

   public spruwm(byte[] abyte, boolean i) {
      if (null == abyte) {
         throw new NullPointerException(
            sprjmb.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\u001a\u000b\u0017\u0010\u001c\n\r\u0017^D\u001a\u0005\u0017\n\u0016\u0010Y\u0006\u001cD\u0017\u0011\u0015\b")
         );
      }

      this.spr_u2031_ = i ? sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte) : abyte;
   }

   public static spruwm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return (spruwm)spr_u201D_.spr_u253E__u2502_/* $VF was: spr┾│ */(sprnvm, (boolean)i);
   }

   public static spruwm spr_u2557__u222D_/* $VF was: spr╗∭ */(byte[] abyte) {
      return new sprvdn(abyte, false);
   }

   public final byte[] spr_u222D__u21C6_/* $VF was: spr∭⇆ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }
}
