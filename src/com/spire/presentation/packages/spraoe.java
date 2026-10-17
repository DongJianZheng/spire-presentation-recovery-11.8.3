package com.spire.presentation.packages;

import java.io.IOException;

public class spraoe extends sprvva implements sprx {
   private byte[] spr_u2031_;

   @Override
   public boolean spr_u2502__u2021_/* $VF was: spr│‡ */(sprvva sprvva) {
      if (!(sprvva instanceof spraoe)) {
         return false;
      }

      spraoe spraoe = (spraoe)sprvva;
      return sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_, spraoe.spr_u2031_);
   }

   public spraoe(byte[] abyte) {
      this.spr_u2031_ = abyte;
   }

   public static spraoe spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      sprvva sprvva = spryte.spr_u2514__u2022_/* $VF was: spr└• */();
      return !i && !(sprvva instanceof spraoe)
         ? new spraoe(sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva).spr_u222D__u21C6_/* $VF was: spr∭⇆ */())
         : spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva);
   }

   public byte[] spr_u222D__u21C6_/* $VF was: spr∭⇆ */() {
      return sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   public static spraoe spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof spraoe) {
         return (spraoe)object;
      }

      if (object instanceof byte[]) {
         try {
            return (spraoe)spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object);
         } catch (Exception exception) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprxvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bS\u000eR\tT\u0003ZMX\u001fO\u0002OMT\u0003\u001d\nX\u0019t\u0003N\u0019\\\u0003^\b\u0007M"))
                  .append(exception.toString())
                  .toString()
            );
         }
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprdgb.spr_u2156__u201C_/* $VF was: spr⅖“ */("eP`Yk]`\u001cc^fYoH,Ub\u001ckYxubOx]b_i\u0006,"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   @Override
   public int hashCode() {
      return sprzra.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_);
   }

   @Override
   public String spr_u2327_/* $VF was: spr⌧ */() {
      return sprywa.spr_u25D1__u2019_/* $VF was: spr◑’ */(this.spr_u2031_);
   }

   @Override
   public boolean spr_u252F__u201D_/* $VF was: spr┯” */() {
      return false;
   }

   public spraoe(String s) {
      this(s, false);
   }

   @Override
   public int spr_u201D__u2021_/* $VF was: spr”‡ */() {
      return 1 + sprcme.spr_u252C__u222B_/* $VF was: spr┬∫ */(this.spr_u2031_.length) + this.spr_u2031_.length;
   }

   public static boolean spr_u2518__u222B_/* $VF was: spr┘∫ */(String s) {
      int i;
      for (int j = i = s.length() - 1; j >= 0; j = --i) {
         char c0;
         if ((c0 = s.charAt(i)) > 127) {
            return false;
         }

         if (('a' > c0 || c0 > 'z') && ('A' > c0 || c0 > 'Z') && ('0' > c0 || c0 > '9')) {
            switch (c0) {
               case ' ':
               case '\'':
               case '(':
               case ')':
               case '+':
               case ',':
               case '-':
               case '.':
               case '/':
               case ':':
               case '=':
               case '?':
                  break;
               case '!':
               case '"':
               case '#':
               case '$':
               case '%':
               case '&':
               case '*':
               case '0':
               case '1':
               case '2':
               case '3':
               case '4':
               case '5':
               case '6':
               case '7':
               case '8':
               case '9':
               case ';':
               case '<':
               case '>':
               default:
                  return false;
            }
         }
      }

      return true;
   }

   public spraoe(String s, boolean i) {
      if (i && !spr_u2518__u222B_/* $VF was: spr┘∫ */(s)) {
         throw new IllegalArgumentException(
            sprxvr.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\u0019O\u0004S\n\u001d\u000eR\u0003I\fT\u0003NMT\u0001Q\bZ\fQM^\u0005\\\u001f\\\u000eI\bO\u001e")
         );
      }

      this.spr_u2031_ = sprywa.spr_u215D__u201D_/* $VF was: spr⅝” */(s);
   }

   @Override
   public String toString() {
      return this.spr_u2327_/* $VF was: spr⌧ */();
   }

   @Override
   public void spr_u2588__u201D_/* $VF was: spr█” */(sprope sprope) throws IOException {
      sprope.spr_u2506__u222B_/* $VF was: spr┆∫ */(19, this.spr_u2031_);
   }
}
