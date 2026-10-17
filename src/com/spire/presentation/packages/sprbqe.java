package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class sprbqe extends sprvva implements sprx {
   private byte[] spr_u201D_;
   private static final char[] spr_u2031_;

   @Override
   public void spr_u2588__u201D_/* $VF was: spr█” */(sprope sprope) throws IOException {
      sprope.spr_u2506__u222B_/* $VF was: spr┆∫ */(28, this.spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
   }

   @Override
   public boolean spr_u2502__u2021_/* $VF was: spr│‡ */(sprvva sprvva) {
      return !(sprvva instanceof sprbqe) ? false : sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u201D_, ((sprbqe)sprvva).spr_u201D_);
   }

   @Override
   public boolean spr_u252F__u201D_/* $VF was: spr┯” */() {
      return false;
   }

   @Override
   public int spr_u201D__u2021_/* $VF was: spr”‡ */() {
      return 1 + sprcme.spr_u252C__u222B_/* $VF was: spr┬∫ */(this.spr_u201D_.length) + this.spr_u201D_.length;
   }

   @Override
   public String spr_u2327_/* $VF was: spr⌧ */() {
      StringBuffer stringbuffer = new StringBuffer("#");
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      sprope sprope = new sprope(bytearrayoutputstream);

      try {
         sprope.spr_u2158__u21C6_/* $VF was: spr⅘⇆ */(this);
      } catch (IOException ioexception) {
         throw new RuntimeException(sprahe.spr_u2156__u201C_/* $VF was: spr⅖“ */("31.:(1;3z:(-5-z:4<5;31=\u007f\u00186.\f.-31="));
      }

      byte[] abyte = bytearrayoutputstream.toByteArray();

      int i;
      for (int j = i = 0; j != abyte.length; j = i) {
         stringbuffer.append(spr_u2031_[abyte[i] >>> 4 & 15]);
         int k = abyte[i] & 15;
         i++;
         stringbuffer.append(spr_u2031_[k]);
      }

      return stringbuffer.toString();
   }

   public sprbqe(byte[] abyte) {
      this.spr_u201D_ = abyte;
   }

   public static sprbqe spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprbqe) {
         return (sprbqe)object;
      }

      if (object instanceof byte[]) {
         try {
            return (sprbqe)spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object);
         } catch (Exception exception) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprmwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002I\u0004H\u0003N\t@GB\u0015U\bUG@\u0002S.I\u0014S\u0006I\u0004B]\u0007"))
                  .append(exception.toString())
                  .toString()
            );
         }
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprahe.spr_u2156__u201C_/* $VF was: spr⅖“ */("336:=>6\u007f5=0:9+z64\u007f=:.\u00164,.>4<?ez"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   @Override
   public int hashCode() {
      return sprzra.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u201D_);
   }

   @Override
   public String toString() {
      return this.spr_u2327_/* $VF was: spr⌧ */();
   }

   static {
      char[] achar = new char[16];
      boolean flag = true;
      achar[0] = '0';
      achar[1] = '1';
      achar[2] = '2';
      achar[3] = '3';
      achar[4] = '4';
      achar[5] = '5';
      achar[6] = '6';
      achar[7] = '7';
      achar[8] = '8';
      achar[9] = '9';
      achar[10] = 'A';
      achar[11] = 'B';
      achar[12] = 'C';
      achar[13] = 'D';
      achar[14] = 'E';
      achar[15] = 'F';
      spr_u2031_ = achar;
   }

   public byte[] spr_u222D__u21C6_/* $VF was: spr∭⇆ */() {
      return this.spr_u201D_;
   }

   public static sprbqe spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      sprvva sprvva = spryte.spr_u2514__u2022_/* $VF was: spr└• */();
      return !i && !(sprvva instanceof sprbqe) ? new sprbqe(((sprxue)sprvva).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()) : spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva);
   }
}
