package com.spire.presentation.packages;

import java.io.IOException;

public abstract class sprwzm extends sprxgf implements sprml {
   public final byte[] spr_u201D_;
   public static final sprqbn spr_u2031_ = new sprwvm(sprwzm.class, 27);

   public static sprwzm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object != null && !(object instanceof sprwzm)) {
         sprxgf sprxgf;
         if (object instanceof sprco && (sprxgf = ((sprco)object).spr_u201C_/* $VF was: spr“ */()) instanceof sprwzm) {
            return (sprwzm)sprxgf;
         }

         if (object instanceof byte[]) {
            try {
               return (sprwzm)spr_u2031_.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object);
            } catch (Exception exception) {
               throw new IllegalArgumentException(
                  new StringBuilder()
                     .insert(0, sprffea.spr_u2156__u201C_/* $VF was: spr⅖“ */("]B[C\\EVK\u0018IJ^W^\u0018EV\f_ILeV_LMVO]\u0016\u0018"))
                     .append(exception.toString())
                     .toString()
               );
            }
         } else {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprpmfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("0d5m>i5(6j3m:|ya7(>m-A7{-i7k<2y"))
                  .append(object.getClass().getName())
                  .toString()
            );
         }
      } else {
         return (sprwzm)object;
      }
   }

   public final byte[] spr_u222D__u21C6_/* $VF was: spr∭⇆ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   public static sprwzm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return (sprwzm)spr_u2031_.spr_u253E__u2502_/* $VF was: spr┾│ */(sprnvm, (boolean)i);
   }

   @Override
   public String toString() {
      return this.spr_u2327_/* $VF was: spr⌧ */();
   }

   @Override
   public final boolean spr_u25CD__u222D_/* $VF was: spr◍∭ */() {
      return false;
   }

   @Override
   public final String spr_u2327_/* $VF was: spr⌧ */() {
      return sprkoe.spr_u25D1__u2019_/* $VF was: spr◑’ */(this.spr_u201D_);
   }

   @Override
   public final int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u201D_);
   }

   public static sprwzm spr_u2557__u222D_/* $VF was: spr╗∭ */(byte[] abyte) {
      return new spryen(abyte, false);
   }

   @Override
   public final int spr_u2578__u222E_/* $VF was: spr╸∮ */(boolean i) {
      return sproen.spr_u25A4__u2502_/* $VF was: spr▤│ */((boolean)i, this.spr_u201D_.length);
   }

   @Override
   public final void spr_u25A2__u222D_/* $VF was: spr▢∭ */(sproen sproen, boolean i) throws IOException {
      sproen.spr_u2510__u2502_/* $VF was: spr┐│ */((boolean)i, 27, this.spr_u201D_);
   }

   public sprwzm(String s) {
      this.spr_u201D_ = sprkoe.spr_u215D__u201D_/* $VF was: spr⅝” */(s);
   }

   public sprwzm(byte[] abyte, boolean i) {
      this.spr_u201D_ = i ? sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte) : abyte;
   }

   @Override
   public final boolean spr_u2528__u222D_/* $VF was: spr┨∭ */(sprxgf sprxgf) {
      if (!(sprxgf instanceof sprwzm)) {
         return false;
      }

      sprwzm sprwzm = (sprwzm)sprxgf;
      return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u201D_, sprwzm.spr_u201D_);
   }
}
