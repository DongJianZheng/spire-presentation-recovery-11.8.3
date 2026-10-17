package com.spire.presentation.packages;

import java.io.IOException;

public abstract class sprhan extends sprxgf implements sprml {
   public final byte[] spr_u201D_;
   public static final sprqbn spr_u2031_ = new sprtfn(sprhan.class, 18);

   public static boolean spr_u258F__u2502_/* $VF was: spr▏│ */(byte[] abyte) {
      int i;
      for (int j = i = 0; j < abyte.length; j = ++i) {
         switch (abyte[i]) {
            case 32:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            default:
               return false;
         }
      }

      return true;
   }

   @Override
   public final int spr_u2578__u222E_/* $VF was: spr╸∮ */(boolean i) {
      return sproen.spr_u25A4__u2502_/* $VF was: spr▤│ */((boolean)i, this.spr_u201D_.length);
   }

   public sprhan(String s, boolean i) {
      if (i && !spr_u322B__u20E1__u21C6_/* $VF was: spr㈫⃡⇆ */(s)) {
         throw new IllegalArgumentException(
            sprkgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0018d\u0005x\u000b6\u000fy\u0002b\r\u007f\u0002eL\u007f\u0000z\tq\rzLu\u0004w\u001ew\u000fb\td\u001f")
         );
      }

      this.spr_u201D_ = sprkoe.spr_u215D__u201D_/* $VF was: spr⅝” */(s);
   }

   public static sprhan spr_u2557__u222D_/* $VF was: spr╗∭ */(byte[] abyte) {
      return new sprqwm(abyte, false);
   }

   public static sprhan spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object != null && !(object instanceof sprhan)) {
         sprxgf sprxgf;
         if (object instanceof sprco && (sprxgf = ((sprco)object).spr_u201C_/* $VF was: spr“ */()) instanceof sprhan) {
            return (sprhan)sprxgf;
         }

         if (object instanceof byte[]) {
            try {
               return (sprhan)spr_u2031_.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object);
            } catch (Exception exception) {
               throw new IllegalArgumentException(
                  new StringBuilder()
                     .insert(0, sprdtq.spr_u2156__u201C_/* $VF was: spr⅖“ */("T!R U&_(\u0011*C=^=\u0011&_oV*E\u0006_<E._,Tu\u0011"))
                     .append(exception.toString())
                     .toString()
               );
            }
         } else {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(
                     0,
                     sprkgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005z\u0000s\u000bw\u00006\u0003t\u0006s\u000fbL\u007f\u00026\u000bs\u0018_\u0002e\u0018w\u0002u\t,L")
                  )
                  .append(object.getClass().getName())
                  .toString()
            );
         }
      } else {
         return (sprhan)object;
      }
   }

   @Override
   public final boolean spr_u2528__u222D_/* $VF was: spr┨∭ */(sprxgf sprxgf) {
      if (!(sprxgf instanceof sprhan)) {
         return false;
      }

      sprhan sprhan = (sprhan)sprxgf;
      return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u201D_, sprhan.spr_u201D_);
   }

   public static boolean spr_u322B__u20E1__u21C6_/* $VF was: spr㈫⃡⇆ */(String s) {
      int i;
      for (int j = i = s.length() - 1; j >= 0; j = --i) {
         char c0;
         if ((c0 = s.charAt(i)) > 127) {
            return false;
         }

         if (('0' > c0 || c0 > '9') && c0 != ' ') {
            return false;
         }
      }

      return true;
   }

   @Override
   public String toString() {
      return this.spr_u2327_/* $VF was: spr⌧ */();
   }

   public static sprhan spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return (sprhan)spr_u2031_.spr_u253E__u2502_/* $VF was: spr┾│ */(sprnvm, (boolean)i);
   }

   @Override
   public final void spr_u25A2__u222D_/* $VF was: spr▢∭ */(sproen sproen, boolean i) throws IOException {
      sproen.spr_u2510__u2502_/* $VF was: spr┐│ */((boolean)i, 18, this.spr_u201D_);
   }

   public sprhan(byte[] abyte, boolean i) {
      this.spr_u201D_ = i ? sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte) : abyte;
   }

   public final byte[] spr_u222D__u21C6_/* $VF was: spr∭⇆ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   @Override
   public final int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u201D_);
   }

   @Override
   public final String spr_u2327_/* $VF was: spr⌧ */() {
      return sprkoe.spr_u25D1__u2019_/* $VF was: spr◑’ */(this.spr_u201D_);
   }

   @Override
   public final boolean spr_u25CD__u222D_/* $VF was: spr◍∭ */() {
      return false;
   }
}
