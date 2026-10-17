package com.spire.presentation.packages;

import java.io.IOException;

public class sprmne extends sprvva implements sprx {
   private char[] spr_u2031_;

   public static sprmne spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      sprvva sprvva = spryte.spr_u2514__u2022_/* $VF was: spr└• */();
      return !i && !(sprvva instanceof sprmne)
         ? new sprmne(sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva).spr_u222D__u21C6_/* $VF was: spr∭⇆ */())
         : spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva);
   }

   public static sprmne spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprmne) {
         return (sprmne)object;
      }

      if (object instanceof byte[]) {
         try {
            return (sprmne)spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object);
         } catch (Exception exception) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(
                     0, sprcxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018]\u001e\\\u0019Z\u0013T]V\u000fA\u0012A]Z\u0013\u0013\u001aV\tz\u0013@\tR\u0013P\u0018\t]")
                  )
                  .append(exception.toString())
                  .toString()
            );
         }
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  sprjan.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012n\u0017g\u001cc\u0017\"\u0014`\u0011g\u0018v[k\u0015\"\u001cg\u000fK\u0015q\u000fc\u0015a\u001e8[")
               )
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   public sprmne(String s) {
      this.spr_u2031_ = s.toCharArray();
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
   public String spr_u2327_/* $VF was: spr⌧ */() {
      return new String(this.spr_u2031_);
   }

   @Override
   public boolean spr_u2502__u2021_/* $VF was: spr│‡ */(sprvva sprvva) {
      if (!(sprvva instanceof sprmne)) {
         return false;
      }

      sprmne sprmne = (sprmne)sprvva;
      return sprzra.spr_u2242__u2021_/* $VF was: spr≂‡ */(this.spr_u2031_, sprmne.spr_u2031_);
   }

   @Override
   public int spr_u201D__u2021_/* $VF was: spr”‡ */() {
      return 1 + sprcme.spr_u252C__u222B_/* $VF was: spr┬∫ */(this.spr_u2031_.length * 2) + this.spr_u2031_.length * 2;
   }

   public sprmne(char[] achar) {
      this.spr_u2031_ = achar;
   }

   @Override
   public void spr_u2588__u201D_/* $VF was: spr█” */(sprope sprope) throws IOException {
      sprope.spr_u2502__u222B_/* $VF was: spr│∫ */(30);
      sprope.spr_u224B__u222B_/* $VF was: spr≋∫ */(this.spr_u2031_.length * 2);

      int i;
      for (int j = i = 0; j != this.spr_u2031_.length; j = i) {
         char c0;
         char c1 = c0 = this.spr_u2031_[i];
         byte b0 = (byte)(c0 >> '\b');
         i++;
         sprope.spr_u2502__u222B_/* $VF was: spr│∫ */(b0);
         sprope.spr_u2502__u222B_/* $VF was: spr│∫ */((byte)c1);
      }
   }

   @Override
   public int hashCode() {
      return sprzra.spr_u2585__u201D_/* $VF was: spr▅” */(this.spr_u2031_);
   }

   public sprmne(byte[] abyte) {
      char[] achar1 = new char[abyte.length / 2];
      char c0 = '\u0001';
      char[] achar = achar1;

      int i;
      for (int j = i = 0; j != achar.length; j = i) {
         int k = i;
         c0 = (char)(abyte[2 * i] << 8 | abyte[2 * i + 1] & 0xFF);
         i++;
         achar[k] = c0;
      }

      this.spr_u2031_ = achar;
   }
}
