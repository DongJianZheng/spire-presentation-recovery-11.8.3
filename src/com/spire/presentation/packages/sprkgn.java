package com.spire.presentation.packages;

import java.io.IOException;

public abstract class sprkgn extends sprxgf implements sprml {
   public final byte[] spr_u201D_;
   public static final sprqbn spr_u2031_ = new sprzym(sprkgn.class, 12);

   @Override
   public final int spr_u2578__u222E_/* $VF was: spr╸∮ */(boolean i) {
      return sproen.spr_u25A4__u2502_/* $VF was: spr▤│ */((boolean)i, this.spr_u201D_.length);
   }

   public sprkgn(String s) {
      this(sprkoe.spr_u2026__u2021_/* $VF was: spr…‡ */(s), false);
   }

   public static sprkgn spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return (sprkgn)spr_u2031_.spr_u253E__u2502_/* $VF was: spr┾│ */(sprnvm, (boolean)i);
   }

   @Override
   public final boolean spr_u25CD__u222D_/* $VF was: spr◍∭ */() {
      return false;
   }

   @Override
   public final void spr_u25A2__u222D_/* $VF was: spr▢∭ */(sproen sproen, boolean i) throws IOException {
      sproen.spr_u2510__u2502_/* $VF was: spr┐│ */((boolean)i, 12, this.spr_u201D_);
   }

   @Override
   public final String spr_u2327_/* $VF was: spr⌧ */() {
      return sprkoe.spr_u2102__u201D_/* $VF was: sprℂ” */(this.spr_u201D_);
   }

   public static sprkgn spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object != null && !(object instanceof sprkgn)) {
         sprxgf sprxgf;
         if (object instanceof sprco && (sprxgf = ((sprco)object).spr_u201C_/* $VF was: spr“ */()) instanceof sprkgn) {
            return (sprkgn)sprxgf;
         }

         if (object instanceof byte[]) {
            try {
               return (sprkgn)spr_u2031_.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object);
            } catch (Exception exception) {
               throw new IllegalArgumentException(
                  new StringBuilder()
                     .insert(0, sprpnia.spr_u2156__u201C_/* $VF was: spr⅖“ */("o'i&n d.*,x;e;* dim,~\u0000d:~(d*os*"))
                     .append(exception.toString())
                     .toString()
               );
            }
         } else {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprcep.spr_u2156__u201C_/* $VF was: spr⅖“ */("}cxjsnx/{m~jw{4fz/sj`Fz|`nzlq54"))
                  .append(object.getClass().getName())
                  .toString()
            );
         }
      } else {
         return (sprkgn)object;
      }
   }

   @Override
   public final int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u201D_);
   }

   @Override
   public final boolean spr_u2528__u222D_/* $VF was: spr┨∭ */(sprxgf sprxgf) {
      if (!(sprxgf instanceof sprkgn)) {
         return false;
      }

      sprkgn sprkgn = (sprkgn)sprxgf;
      return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u201D_, sprkgn.spr_u201D_);
   }

   public static sprkgn spr_u2557__u222D_/* $VF was: spr╗∭ */(byte[] abyte) {
      return new spraen(abyte, false);
   }

   @Override
   public String toString() {
      return this.spr_u2327_/* $VF was: spr⌧ */();
   }

   public sprkgn(byte[] abyte, boolean i) {
      this.spr_u201D_ = i ? sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte) : abyte;
   }
}
