package com.spire.presentation.packages;

import java.io.IOException;

public class sprcae extends sprvva implements sprx {
   private byte[] spr_u2031_;

   public sprcae(String s, boolean i) {
      if (s == null) {
         throw new NullPointerException(sprfxd.spr_u2156__u201C_/* $VF was: spr⅖“ */("jCk^wP9TxYwXm\u0017{R9Yl[u"));
      }

      if (i && !spr_u254B__u21C7_/* $VF was: spr╋⇇ */(s)) {
         throw new IllegalArgumentException(sprefd.spr_u2156__u201C_/* $VF was: spr⅖“ */("U~TcHm\u0006iIdRkOdU*OfJoAkJ*EbGxGiRoTy"));
      }

      this.spr_u2031_ = sprywa.spr_u215D__u201D_/* $VF was: spr⅝” */(s);
   }

   @Override
   public boolean spr_u252F__u201D_/* $VF was: spr┯” */() {
      return false;
   }

   @Override
   public String toString() {
      return this.spr_u2327_/* $VF was: spr⌧ */();
   }

   public sprcae(byte[] abyte) {
      this.spr_u2031_ = abyte;
   }

   @Override
   public boolean spr_u2502__u2021_/* $VF was: spr│‡ */(sprvva sprvva) {
      if (!(sprvva instanceof sprcae)) {
         return false;
      }

      sprcae sprcae = (sprcae)sprvva;
      return sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_, sprcae.spr_u2031_);
   }

   public byte[] spr_u222D__u21C6_/* $VF was: spr∭⇆ */() {
      return sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   @Override
   public String spr_u2327_/* $VF was: spr⌧ */() {
      return sprywa.spr_u25D1__u2019_/* $VF was: spr◑’ */(this.spr_u2031_);
   }

   public static sprcae spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      sprvva sprvva = spryte.spr_u2514__u2022_/* $VF was: spr└• */();
      return !i && !(sprvva instanceof sprcae) ? new sprcae(((sprxue)sprvva).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()) : spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva);
   }

   @Override
   public void spr_u2588__u201D_/* $VF was: spr█” */(sprope sprope) throws IOException {
      sprope.spr_u2506__u222B_/* $VF was: spr┆∫ */(22, this.spr_u2031_);
   }

   @Override
   public int spr_u201D__u2021_/* $VF was: spr”‡ */() {
      return 1 + sprcme.spr_u252C__u222B_/* $VF was: spr┬∫ */(this.spr_u2031_.length) + this.spr_u2031_.length;
   }

   @Override
   public int hashCode() {
      return sprzra.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_);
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

   public static sprcae spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprcae) {
         return (sprcae)object;
      }

      if (object instanceof byte[]) {
         try {
            return (sprcae)spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object);
         } catch (Exception exception) {
            throw new IllegalArgumentException(
               new StringBuilder().insert(0, sprfxd.spr_u2156__u201C_/* $VF was: spr⅖“ */("|YzX}^wP9RkEvE9^w\u0017~Rm~wDmVwT|\r9")).append(exception.toString()).toString()
            );
         }
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprefd.spr_u2156__u201C_/* $VF was: spr⅖“ */("cJfCmGf\u0006eD`CiR*Od\u0006mC~odU~GdEo\u001c*"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   public sprcae(String s) {
      this(s, false);
   }
}
