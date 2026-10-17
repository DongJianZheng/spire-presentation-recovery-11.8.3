package com.spire.presentation.packages;

import java.io.IOException;

public abstract class sprupm extends sprxgf implements sprml {
   public static final sprqbn spr_u201D_ = new sprben(sprupm.class, 22);
   public final byte[] spr_u2031_;

   public final byte[] spr_u222D__u21C6_/* $VF was: spr∭⇆ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   @Override
   public final void spr_u25A2__u222D_/* $VF was: spr▢∭ */(sproen sproen, boolean i) throws IOException {
      sproen.spr_u2510__u2502_/* $VF was: spr┐│ */((boolean)i, 22, this.spr_u2031_);
   }

   @Override
   public final int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_);
   }

   public static boolean spr_u254B__u21C7_/* $VF was: spr╋⇇ */(String s) {
      int i;
      for (int j = i = s.length() - 1; j >= 0; j = --i) {
         if (s.charAt(i) > 127) {
            return false;
         }
      }

      return true;
   }

   public static sprupm spr_u2557__u222D_/* $VF was: spr╗∭ */(byte[] abyte) {
      return new sprnrm(abyte, false);
   }

   @Override
   public final boolean spr_u2528__u222D_/* $VF was: spr┨∭ */(sprxgf sprxgf) {
      if (!(sprxgf instanceof sprupm)) {
         return false;
      }

      sprupm sprupm = (sprupm)sprxgf;
      return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_, sprupm.spr_u2031_);
   }

   @Override
   public String toString() {
      return this.spr_u2327_/* $VF was: spr⌧ */();
   }

   public sprupm(byte[] abyte, boolean i) {
      this.spr_u2031_ = i ? sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte) : abyte;
   }

   @Override
   public final boolean spr_u25CD__u222D_/* $VF was: spr◍∭ */() {
      return false;
   }

   public static sprupm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object != null && !(object instanceof sprupm)) {
         sprxgf sprxgf;
         if (object instanceof sprco && (sprxgf = ((sprco)object).spr_u201C_/* $VF was: spr“ */()) instanceof sprupm) {
            return (sprupm)sprxgf;
         }

         if (object instanceof byte[]) {
            try {
               return (sprupm)spr_u201D_.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object);
            } catch (Exception exception) {
               throw new IllegalArgumentException(
                  new StringBuilder()
                     .insert(0, sprugk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f*\t+\u000e-\u0004#J!\u00186\u00056J-\u0004d\r!\u001e\r\u00047\u001e%\u0004'\u000f~J"))
                     .append(exception.toString())
                     .toString()
               );
            }
         } else {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprtcea.spr_u2156__u201C_/* $VF was: spr⅖“ */(">x;q0u;48v=q4`w}940q#]9g#u9w2.w"))
                  .append(object.getClass().getName())
                  .toString()
            );
         }
      } else {
         return (sprupm)object;
      }
   }

   @Override
   public final int spr_u2578__u222E_/* $VF was: spr╸∮ */(boolean i) {
      return sproen.spr_u25A4__u2502_/* $VF was: spr▤│ */((boolean)i, this.spr_u2031_.length);
   }

   @Override
   public final String spr_u2327_/* $VF was: spr⌧ */() {
      return sprkoe.spr_u25D1__u2019_/* $VF was: spr◑’ */(this.spr_u2031_);
   }

   public static sprupm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return (sprupm)spr_u201D_.spr_u253E__u2502_/* $VF was: spr┾│ */(sprnvm, (boolean)i);
   }

   public sprupm(String s, boolean i) {
      if (s == null) {
         throw new NullPointerException(sprugk.spr_u2156__u201C_/* $VF was: spr⅖“ */("M7\u001e6\u0003*\rcJ'\u000b*\u0004+\u001ed\b!J*\u001f(\u0006"));
      }

      if (i && !spr_u254B__u21C7_/* $VF was: spr╋⇇ */(s)) {
         throw new IllegalArgumentException(sprtcea.spr_u2156__u201C_/* $VF was: spr⅖“ */("3$`%}9sp44{9`6}9gw};x2s6xww?u%u4`2f$"));
      }

      this.spr_u2031_ = sprkoe.spr_u215D__u201D_/* $VF was: spr⅝” */(s);
   }
}
