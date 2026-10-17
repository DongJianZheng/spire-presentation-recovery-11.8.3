package com.spire.presentation.packages;

import java.io.IOException;

public class sprrue extends sprvva implements sprx {
   private byte[] spr_u2031_;

   @Override
   public int hashCode() {
      return sprzra.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_);
   }

   public static sprrue spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      sprvva sprvva = spryte.spr_u2514__u2022_/* $VF was: spr└• */();
      return !i && !(sprvva instanceof sprrue)
         ? new sprrue(sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva).spr_u222D__u21C6_/* $VF was: spr∭⇆ */())
         : spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva);
   }

   @Override
   public String toString() {
      return this.spr_u2327_/* $VF was: spr⌧ */();
   }

   @Override
   public void spr_u2588__u201D_/* $VF was: spr█” */(sprope sprope) throws IOException {
      sprope.spr_u2506__u222B_/* $VF was: spr┆∫ */(26, this.spr_u2031_);
   }

   @Override
   public boolean spr_u2502__u2021_/* $VF was: spr│‡ */(sprvva sprvva) {
      return !(sprvva instanceof sprrue) ? false : sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_, ((sprrue)sprvva).spr_u2031_);
   }

   public sprrue(String s) {
      this.spr_u2031_ = sprywa.spr_u215D__u201D_/* $VF was: spr⅝” */(s);
   }

   public byte[] spr_u222D__u21C6_/* $VF was: spr∭⇆ */() {
      return sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   public static sprrue spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprrue) {
         return (sprrue)object;
      }

      if (object instanceof byte[]) {
         try {
            return (sprrue)spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object);
         } catch (Exception exception) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprcnx.spr_u2156__u201C_/* $VF was: spr⅖“ */(" \"&#!%++e)7>*>e%+l\")1\u0005+?1-+/ ve"))
                  .append(exception.toString())
                  .toString()
            );
         }
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  sprhxa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0013[\u0016R\u001dV\u0016\u0017\u0015U\u0010R\u0019CZ^\u0014\u0017\u001dR\u000e~\u0014D\u000eV\u0014T\u001f\rZ"
                  )
               )
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   @Override
   public boolean spr_u252F__u201D_/* $VF was: spr┯” */() {
      return false;
   }

   @Override
   public String spr_u2327_/* $VF was: spr⌧ */() {
      return sprywa.spr_u25D1__u2019_/* $VF was: spr◑’ */(this.spr_u2031_);
   }

   public sprrue(byte[] abyte) {
      this.spr_u2031_ = abyte;
   }

   @Override
   public int spr_u201D__u2021_/* $VF was: spr”‡ */() {
      return 1 + sprcme.spr_u252C__u222B_/* $VF was: spr┬∫ */(this.spr_u2031_.length) + this.spr_u2031_.length;
   }
}
