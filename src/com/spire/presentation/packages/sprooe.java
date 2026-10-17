package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;

public class sprooe extends sprvva {
   public byte[] spr_u2031_;

   public BigInteger spr_u2540_/* $VF was: spr╀ */() {
      return new BigInteger(this.spr_u2031_);
   }

   @Override
   public void spr_u2588__u201D_/* $VF was: spr█” */(sprope sprope) throws IOException {
      sprope.spr_u2506__u222B_/* $VF was: spr┆∫ */(2, this.spr_u2031_);
   }

   @Override
   public boolean spr_u2502__u2021_/* $VF was: spr│‡ */(sprvva sprvva) {
      if (!(sprvva instanceof sprooe)) {
         return false;
      }

      sprooe sprooe = (sprooe)sprvva;
      return sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_, sprooe.spr_u2031_);
   }

   public sprooe(byte[] abyte, boolean i) {
      this.spr_u2031_ = i ? sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(abyte) : abyte;
   }

   @Override
   public int hashCode() {
      int i = 0;

      int j;
      for (int k = j = 0; k != this.spr_u2031_.length; k = j) {
         int l = this.spr_u2031_[j] & 255;
         int i1 = j % 4;
         j++;
         i ^= l << i1;
      }

      return i;
   }

   public static sprooe spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprooe) {
         return (sprooe)object;
      }

      if (object instanceof byte[]) {
         try {
            return (sprooe)spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object);
         } catch (Exception exception) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(
                     0,
                     sprilaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u0017\u0015\u0011\u0014\u0016\u0012\u001c\u001cR\u001e\u0000\t\u001d\tR\u0012\u001c[\u0015\u001e\u00062\u001c\b\u0006\u001a\u001c\u0018\u0017AR"
                     )
                  )
                  .append(exception.toString())
                  .toString()
            );
         }
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprcno.spr_u2156__u201C_/* $VF was: spr⅖“ */("W9R0Y4RuQ7T0]!\u001e<PuY0J\u001cP&J4P6[o\u001e"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   @Override
   public boolean spr_u252F__u201D_/* $VF was: spr┯” */() {
      return false;
   }

   public BigInteger spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */() {
      return new BigInteger(1, this.spr_u2031_);
   }

   @Override
   public String toString() {
      return this.spr_u2540_/* $VF was: spr╀ */().toString();
   }

   public sprooe(long i) {
      this.spr_u2031_ = BigInteger.valueOf(i).toByteArray();
   }

   public sprooe(BigInteger biginteger) {
      this.spr_u2031_ = biginteger.toByteArray();
   }

   @Override
   public int spr_u201D__u2021_/* $VF was: spr”‡ */() {
      return 1 + sprcme.spr_u252C__u222B_/* $VF was: spr┬∫ */(this.spr_u2031_.length) + this.spr_u2031_.length;
   }

   public static sprooe spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      sprvva sprvva = spryte.spr_u2514__u2022_/* $VF was: spr└• */();
      return !i && !(sprvva instanceof sprooe)
         ? new sprooe(sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(spryte.spr_u2514__u2022_/* $VF was: spr└• */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */())
         : spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva);
   }

   public sprooe(byte[] abyte) {
      this(abyte, true);
   }
}
