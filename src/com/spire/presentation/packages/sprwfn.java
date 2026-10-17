package com.spire.presentation.packages;

import java.io.IOException;

public abstract class sprwfn extends sprxgf implements sprml {
   public final byte[] spr_u201D_;
   public static final sprqbn spr_u2031_ = new spregn(sprwfn.class, 20);

   public sprwfn(byte[] abyte, boolean i) {
      this.spr_u201D_ = i ? sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte) : abyte;
   }

   public static sprwfn spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object != null && !(object instanceof sprwfn)) {
         sprxgf sprxgf;
         if (object instanceof sprco && (sprxgf = ((sprco)object).spr_u201C_/* $VF was: spr“ */()) instanceof sprwfn) {
            return (sprwfn)sprxgf;
         }

         if (object instanceof byte[]) {
            try {
               return (sprwfn)spr_u2031_.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object);
            } catch (Exception exception) {
               throw new IllegalArgumentException(
                  new StringBuilder()
                     .insert(0, sprmfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("t~r\u007fuy\u007fw1ucb~b1y\u007f0vueY\u007fceq\u007fst*1"))
                     .append(exception.toString())
                     .toString()
               );
            }
         } else {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(
                     0,
                     sprfiz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u0007\t\u0002\u0000\t\u0004\u0002E\u0001\u0007\u0004\u0000\r\u0011N\f\u0000E\t\u0000\u001a,\u0000\u0016\u001a\u0004\u0000\u0006\u000b_N"
                     )
                  )
                  .append(object.getClass().getName())
                  .toString()
            );
         }
      } else {
         return (sprwfn)object;
      }
   }

   @Override
   public final String spr_u2327_/* $VF was: spr⌧ */() {
      return sprkoe.spr_u25D1__u2019_/* $VF was: spr◑’ */(this.spr_u201D_);
   }

   @Override
   public final int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u201D_);
   }

   @Override
   public final void spr_u25A2__u222D_/* $VF was: spr▢∭ */(sproen sproen, boolean i) throws IOException {
      sproen.spr_u2510__u2502_/* $VF was: spr┐│ */((boolean)i, 20, this.spr_u201D_);
   }

   @Override
   public final boolean spr_u25CD__u222D_/* $VF was: spr◍∭ */() {
      return false;
   }

   public static sprwfn spr_u2557__u222D_/* $VF was: spr╗∭ */(byte[] abyte) {
      return new sprscn(abyte, false);
   }

   public final byte[] spr_u222D__u21C6_/* $VF was: spr∭⇆ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   public static sprwfn spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return (sprwfn)spr_u2031_.spr_u253E__u2502_/* $VF was: spr┾│ */(sprnvm, (boolean)i);
   }

   @Override
   public final boolean spr_u2528__u222D_/* $VF was: spr┨∭ */(sprxgf sprxgf) {
      if (!(sprxgf instanceof sprwfn)) {
         return false;
      }

      sprwfn sprwfn = (sprwfn)sprxgf;
      return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u201D_, sprwfn.spr_u201D_);
   }

   @Override
   public final int spr_u2578__u222E_/* $VF was: spr╸∮ */(boolean i) {
      return sproen.spr_u25A4__u2502_/* $VF was: spr▤│ */((boolean)i, this.spr_u201D_.length);
   }

   @Override
   public String toString() {
      return this.spr_u2327_/* $VF was: spr⌧ */();
   }

   public sprwfn(String s) {
      this.spr_u201D_ = sprkoe.spr_u215D__u201D_/* $VF was: spr⅝” */(s);
   }
}
