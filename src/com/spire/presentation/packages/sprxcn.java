package com.spire.presentation.packages;

import java.io.IOException;

public abstract class sprxcn extends sprxgf implements sprml {
   public static final sprqbn spr_u201D_ = new sprzdn(sprxcn.class, 21);
   public final byte[] spr_u2031_;

   public sprxcn(byte[] abyte, boolean i) {
      this.spr_u2031_ = i ? sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte) : abyte;
   }

   @Override
   public final void spr_u25A2__u222D_/* $VF was: spr▢∭ */(sproen sproen, boolean i) throws IOException {
      sproen.spr_u2510__u2502_/* $VF was: spr┐│ */((boolean)i, 21, this.spr_u2031_);
   }

   @Override
   public final String spr_u2327_/* $VF was: spr⌧ */() {
      return sprkoe.spr_u25D1__u2019_/* $VF was: spr◑’ */(this.spr_u2031_);
   }

   public static sprxcn spr_u2557__u222D_/* $VF was: spr╗∭ */(byte[] abyte) {
      return new sprogn(abyte, false);
   }

   @Override
   public final boolean spr_u25CD__u222D_/* $VF was: spr◍∭ */() {
      return false;
   }

   @Override
   public final int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_);
   }

   public static sprxcn spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object != null && !(object instanceof sprxcn)) {
         sprxgf sprxgf;
         if (object instanceof sprco && (sprxgf = ((sprco)object).spr_u201C_/* $VF was: spr“ */()) instanceof sprxcn) {
            return (sprxcn)sprxgf;
         }

         if (object instanceof byte[]) {
            try {
               return (sprxcn)spr_u201D_.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object);
            } catch (Exception exception) {
               throw new IllegalArgumentException(
                  new StringBuilder()
                     .insert(0, sprsey.spr_u2156__u201C_/* $VF was: spr⅖“ */("-@+A,G&IhK:\\'\\hG&\u000e/K<g&]<O&M-\u0014h"))
                     .append(exception.toString())
                     .toString()
               );
            }
         } else {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(
                     0, sprfar.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eB\u000bK\u0000O\u000b\u000e\bL\rK\u0004ZGG\t\u000e\u0000K\u0013g\t]\u0013O\tM\u0002\u0014G")
                  )
                  .append(object.getClass().getName())
                  .toString()
            );
         }
      } else {
         return (sprxcn)object;
      }
   }

   public final byte[] spr_u222D__u21C6_/* $VF was: spr∭⇆ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   @Override
   public final boolean spr_u2528__u222D_/* $VF was: spr┨∭ */(sprxgf sprxgf) {
      if (!(sprxgf instanceof sprxcn)) {
         return false;
      }

      sprxcn sprxcn = (sprxcn)sprxgf;
      return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_, sprxcn.spr_u2031_);
   }

   public static sprxcn spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return (sprxcn)spr_u201D_.spr_u253E__u2502_/* $VF was: spr┾│ */(sprnvm, (boolean)i);
   }

   @Override
   public final int spr_u2578__u222E_/* $VF was: spr╸∮ */(boolean i) {
      return sproen.spr_u25A4__u2502_/* $VF was: spr▤│ */((boolean)i, this.spr_u2031_.length);
   }
}
