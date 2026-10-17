package com.spire.presentation.packages;

import java.io.IOException;

public abstract class sprfcn extends sprxgf implements sprml {
   public static final sprqbn spr_u201D_ = new sprdxm(sprfcn.class, 30);
   public final char[] spr_u2031_;

   public sprfcn(char[] achar) {
      if (achar == null) {
         throw new NullPointerException(sprfvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n\u000fY\u000eD\u0012J[\r\u001fL\u0012C\u0013Y\\O\u0019\r\u0012X\u0010A"));
      }

      this.spr_u2031_ = achar;
   }

   public static sprfcn spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object != null && !(object instanceof sprfcn)) {
         sprxgf sprxgf;
         if (object instanceof sprco && (sprxgf = ((sprco)object).spr_u201C_/* $VF was: spr“ */()) instanceof sprfcn) {
            return (sprfcn)sprxgf;
         }

         if (object instanceof byte[]) {
            try {
               return (sprfcn)spr_u201D_.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object);
            } catch (Exception exception) {
               throw new IllegalArgumentException(
                  new StringBuilder()
                     .insert(0, sprtgka.spr_u2156__u201C_/* $VF was: spr⅖“ */("yj\u007fkxmrc<anvsv<mr${ahMrwhergy><"))
                     .append(exception.toString())
                     .toString()
               );
            }
         } else {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprfvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("D\u0010A\u0019J\u001dA\\B\u001eG\u0019N\b\r\u0015C\\J\u0019Y5C\u000fY\u001dC\u001fHF\r"))
                  .append(object.getClass().getName())
                  .toString()
            );
         }
      } else {
         return (sprfcn)object;
      }
   }

   public static sprfcn spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return (sprfcn)spr_u201D_.spr_u253E__u2502_/* $VF was: spr┾│ */(sprnvm, (boolean)i);
   }

   @Override
   public final boolean spr_u2528__u222D_/* $VF was: spr┨∭ */(sprxgf sprxgf) {
      if (!(sprxgf instanceof sprfcn)) {
         return false;
      }

      sprfcn sprfcn = (sprfcn)sprxgf;
      return sproze.spr_u2242__u2021_/* $VF was: spr≂‡ */(this.spr_u2031_, sprfcn.spr_u2031_);
   }

   public static sprfcn spr_u2580__u2502_/* $VF was: spr▀│ */(char[] achar) {
      return new sprzen(achar);
   }

   @Override
   public final int hashCode() {
      return sproze.spr_u2585__u201D_/* $VF was: spr▅” */(this.spr_u2031_);
   }

   @Override
   public final int spr_u2578__u222E_/* $VF was: spr╸∮ */(boolean i) {
      return sproen.spr_u25A4__u2502_/* $VF was: spr▤│ */((boolean)i, this.spr_u2031_.length * 2);
   }

   @Override
   public final void spr_u25A2__u222D_/* $VF was: spr▢∭ */(sproen sproen, boolean i) throws IOException {
      int j = this.spr_u2031_.length;
      sproen.spr_u2031__u2503_/* $VF was: spr‱┃ */((boolean)i, 30);
      sproen.spr_u2531__u2502_/* $VF was: spr┱│ */(j * 2);
      byte[] abyte1 = new byte[8];
      int l1 = 1;
      byte[] abyte = abyte1;
      int k = 0;
      int l = j & -4;

      for (int j1 = k; j1 < l; j1 = k) {
         char c0 = this.spr_u2031_[k];
         char c1 = this.spr_u2031_[k + 1];
         char c2 = this.spr_u2031_[k + 2];
         l1 = k + 3;
         k += 4;
         char c3 = this.spr_u2031_[l1];
         abyte[0] = (byte)(c0 >> '\b');
         abyte[1] = (byte)c0;
         abyte[2] = (byte)(c1 >> '\b');
         abyte[3] = (byte)c1;
         abyte[4] = (byte)(c2 >> '\b');
         abyte[5] = (byte)c2;
         abyte[6] = (byte)(c3 >> '\b');
         abyte[7] = (byte)c3;
         sproen.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, 8);
      }

      if (k < j) {
         int i1 = 0;

         do {
            char c4 = this.spr_u2031_[k++];
            l1 = i1;
            int i2 = c4 >> '\b';
            i1++;
            abyte[l1] = (byte)i2;
            int k1 = i1;
            byte b0 = (byte)c4;
            i1++;
            abyte[k1] = b0;
         } while (k < j);

         sproen.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, i1);
      }
   }

   @Override
   public String toString() {
      return this.spr_u2327_/* $VF was: spr⌧ */();
   }

   public sprfcn(byte[] abyte) {
      if (abyte == null) {
         throw new NullPointerException(sprtgka.spr_u2156__u201C_/* $VF was: spr⅖“ */(";whvuj{#<g}jrkh$~a<jihp"));
      }

      int i = abyte.length;
      if (0 != (i & 1)) {
         throw new IllegalArgumentException(
            sprfvo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0011L\u0010K\u0013_\u0011H\u0018\r>`,~\b_\u0015C\u001b\r\u0019C\u001fB\u0018D\u0012J\\H\u0012N\u0013X\u0012Y\u0019_\u0019I"
            )
         );
      }

      int j;
      char[] achar1 = new char[j = i / 2];
      char c0 = '\u0001';
      char[] achar = achar1;

      int k;
      for (int l = k = 0; l != j; l = k) {
         int i1 = k;
         c0 = (char)(abyte[2 * k] << 8 | abyte[2 * k + 1] & 0xFF);
         k++;
         achar[i1] = c0;
      }

      this.spr_u2031_ = achar;
   }

   @Override
   public final String spr_u2327_/* $VF was: spr⌧ */() {
      return new String(this.spr_u2031_);
   }

   public sprfcn(String s) {
      if (s == null) {
         throw new NullPointerException(sprtgka.spr_u2156__u201C_/* $VF was: spr⅖“ */(";whvuj{#<g}jrkh$~a<jihp"));
      }

      this.spr_u2031_ = s.toCharArray();
   }

   @Override
   public final boolean spr_u25CD__u222D_/* $VF was: spr◍∭ */() {
      return false;
   }

   public static sprfcn spr_u2557__u222D_/* $VF was: spr╗∭ */(byte[] abyte) {
      return new sprzen(abyte);
   }
}
