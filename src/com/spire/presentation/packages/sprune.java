package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;

public class sprune extends sprvva {
   private static sprune[] spr_u201D_;
   public byte[] spr_u2031_;

   @Override
   public int spr_u201D__u2021_/* $VF was: spr”‡ */() {
      return 1 + sprcme.spr_u252C__u222B_/* $VF was: spr┬∫ */(this.spr_u2031_.length) + this.spr_u2031_.length;
   }

   public static sprune spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprune) {
         return (sprune)object;
      }

      if (object instanceof byte[]) {
         try {
            return (sprune)spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object);
         } catch (Exception exception) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprvwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007#\u0001\"\u0006$\f*B(\u0010?\r?B$\fm\u0005(\u0016\u0004\f>\u0016,\f.\u0007wB"))
                  .append(exception.toString())
                  .toString()
            );
         }
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */("{y~put~5}wxpqa2||5upf\\|fft|vw/2")).append(object.getClass().getName()).toString()
         );
      }
   }

   @Override
   public boolean spr_u2502__u2021_/* $VF was: spr│‡ */(sprvva sprvva) {
      if (!(sprvva instanceof sprune)) {
         return false;
      }

      sprune sprune = (sprune)sprvva;
      return sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_, sprune.spr_u2031_);
   }

   public static sprune spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      sprvva sprvva = spryte.spr_u2514__u2022_/* $VF was: spr└• */();
      return !i && !(sprvva instanceof sprune) ? spr_u224B__u201D_/* $VF was: spr≋” */(((sprxue)sprvva).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()) : spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva);
   }

   public BigInteger spr_u2540_/* $VF was: spr╀ */() {
      return new BigInteger(this.spr_u2031_);
   }

   @Override
   public boolean spr_u252F__u201D_/* $VF was: spr┯” */() {
      return false;
   }

   public sprune(int i) {
      this.spr_u2031_ = BigInteger.valueOf(i).toByteArray();
   }

   public sprune(BigInteger biginteger) {
      this.spr_u2031_ = biginteger.toByteArray();
   }

   public static sprune spr_u224B__u201D_/* $VF was: spr≋” */(byte[] abyte) {
      if (abyte.length > 1) {
         return new sprune(sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(abyte));
      }

      if (abyte.length == 0) {
         throw new IllegalArgumentException(sprvwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b,\u0018/\b0\f6\b&m\n,\u0011m\u0018(\u0010\"B!\u0007#\u00059\n"));
      }

      int i;
      if ((i = abyte[0] & 255) >= spr_u201D_.length) {
         return new sprune(sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(abyte));
      }

      sprune sprune;
      if ((sprune = spr_u201D_[i]) == null) {
         sprune = spr_u201D_[i] = new sprune(sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(abyte));
      }

      return sprune;
   }

   @Override
   public void spr_u2588__u201D_/* $VF was: spr█” */(sprope sprope) throws IOException {
      sprope.spr_u2506__u222B_/* $VF was: spr┆∫ */(10, this.spr_u2031_);
   }

   static {
      sprune[] asprune = new sprune[12];
      boolean flag = true;
      spr_u201D_ = asprune;
   }

   public sprune(byte[] abyte) {
      this.spr_u2031_ = abyte;
   }

   @Override
   public int hashCode() {
      return sprzra.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_);
   }
}
