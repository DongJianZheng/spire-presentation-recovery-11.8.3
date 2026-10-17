package com.spire.presentation.packages;

import java.io.IOException;

public abstract class sprpan extends sprxgf implements sprml {
   public final byte[] spr_u201D_;
   public static final sprqbn spr_u2031_ = new sprlbn(sprpan.class, 26);

   @Override
   public final int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u201D_);
   }

   @Override
   public final void spr_u25A2__u222D_/* $VF was: spr▢∭ */(sproen sproen, boolean i) throws IOException {
      sproen.spr_u2510__u2502_/* $VF was: spr┐│ */((boolean)i, 26, this.spr_u201D_);
   }

   public sprpan(byte[] abyte, boolean i) {
      this.spr_u201D_ = i ? sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte) : abyte;
   }

   @Override
   public final boolean spr_u25CD__u222D_/* $VF was: spr◍∭ */() {
      return false;
   }

   @Override
   public final boolean spr_u2528__u222D_/* $VF was: spr┨∭ */(sprxgf sprxgf) {
      if (!(sprxgf instanceof sprpan)) {
         return false;
      }

      sprpan sprpan = (sprpan)sprxgf;
      return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u201D_, sprpan.spr_u201D_);
   }

   public sprpan(String s) {
      this.spr_u201D_ = sprkoe.spr_u215D__u201D_/* $VF was: spr⅝” */(s);
   }

   public static sprpan spr_u2557__u222D_/* $VF was: spr╗∭ */(byte[] abyte) {
      return new sprlzm(abyte, false);
   }

   @Override
   public String toString() {
      return this.spr_u2327_/* $VF was: spr⌧ */();
   }

   public static sprpan spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object != null && !(object instanceof sprpan)) {
         sprxgf sprxgf;
         if (object instanceof sprco && (sprxgf = ((sprco)object).spr_u201C_/* $VF was: spr“ */()) instanceof sprpan) {
            return (sprpan)sprxgf;
         }

         if (object instanceof byte[]) {
            try {
               return (sprpan)spr_u2031_.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object);
            } catch (Exception exception) {
               throw new IllegalArgumentException(
                  new StringBuilder()
                     .insert(0, sprmah.spr_u2156__u201C_/* $VF was: spr⅖“ */("4+2*5,?\"q #7>7q,?e6 %\f?6%$?&4\u007fq"))
                     .append(exception.toString())
                     .toString()
               );
            }
         } else {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprzpf.spr_u2156__u201C_/* $VF was: spr⅖“ */("0w5~>z5;6y3~:oyr7;>~-R7h-z7x<!y"))
                  .append(object.getClass().getName())
                  .toString()
            );
         }
      } else {
         return (sprpan)object;
      }
   }

   @Override
   public final String spr_u2327_/* $VF was: spr⌧ */() {
      return sprkoe.spr_u25D1__u2019_/* $VF was: spr◑’ */(this.spr_u201D_);
   }

   public static sprpan spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return (sprpan)spr_u2031_.spr_u253E__u2502_/* $VF was: spr┾│ */(sprnvm, (boolean)i);
   }

   public final byte[] spr_u222D__u21C6_/* $VF was: spr∭⇆ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   @Override
   public final int spr_u2578__u222E_/* $VF was: spr╸∮ */(boolean i) {
      return sproen.spr_u25A4__u2502_/* $VF was: spr▤│ */((boolean)i, this.spr_u201D_.length);
   }
}
