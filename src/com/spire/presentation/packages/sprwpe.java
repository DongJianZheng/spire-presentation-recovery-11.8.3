package com.spire.presentation.packages;

import java.io.IOException;

public class sprwpe extends sprvva implements sprx {
   private byte[] spr_u2031_;

   public byte[] spr_u222D__u21C6_/* $VF was: spr∭⇆ */() {
      return sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   @Override
   public String spr_u2327_/* $VF was: spr⌧ */() {
      return sprywa.spr_u25D1__u2019_/* $VF was: spr◑’ */(this.spr_u2031_);
   }

   @Override
   public boolean spr_u252F__u201D_/* $VF was: spr┯” */() {
      return false;
   }

   @Override
   public String toString() {
      return this.spr_u2327_/* $VF was: spr⌧ */();
   }

   @Override
   public boolean spr_u2502__u2021_/* $VF was: spr│‡ */(sprvva sprvva) {
      if (!(sprvva instanceof sprwpe)) {
         return false;
      }

      sprwpe sprwpe = (sprwpe)sprvva;
      return sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_, sprwpe.spr_u2031_);
   }

   @Override
   public void spr_u2588__u201D_/* $VF was: spr█” */(sprope sprope) throws IOException {
      sprope.spr_u2506__u222B_/* $VF was: spr┆∫ */(27, this.spr_u2031_);
   }

   @Override
   public int hashCode() {
      return sprzra.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_);
   }

   public static sprwpe spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      sprvva sprvva = spryte.spr_u2514__u2022_/* $VF was: spr└• */();
      return !i && !(sprvva instanceof sprwpe) ? new sprwpe(((sprxue)sprvva).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()) : spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva);
   }

   public sprwpe(String s) {
      this.spr_u2031_ = sprywa.spr_u215D__u201D_/* $VF was: spr⅝” */(s);
   }

   public static sprwpe spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprwpe) {
         return (sprwpe)object;
      }

      if (object instanceof byte[]) {
         try {
            return (sprwpe)spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object);
         } catch (Exception exception) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprwor.spr_u2156__u201C_/* $VF was: spr⅖“ */("3U5T2R8\\v^$I9IvR8\u001b1^\"r8H\"Z8X3\u0001v"))
                  .append(exception.toString())
                  .toString()
            );
         }
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprypk.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0000`\tk\r`Lc\u000ef\to\u0018,\u0005bLk\tx%b\u001fx\rb\u000fiV,"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   @Override
   public int spr_u201D__u2021_/* $VF was: spr”‡ */() {
      return 1 + sprcme.spr_u252C__u222B_/* $VF was: spr┬∫ */(this.spr_u2031_.length) + this.spr_u2031_.length;
   }

   public sprwpe(byte[] abyte) {
      this.spr_u2031_ = abyte;
   }
}
