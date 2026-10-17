package com.spire.presentation.packages;

import java.io.IOException;

public abstract class sprpfn extends sprxgf implements sprml {
   public static final sprqbn spr_u201D_ = new sprpxm(sprpfn.class, 19);
   public final byte[] spr_u2031_;

   @Override
   public final boolean spr_u2528__u222D_/* $VF was: spr┨∭ */(sprxgf sprxgf) {
      if (!(sprxgf instanceof sprpfn)) {
         return false;
      }

      sprpfn sprpfn = (sprpfn)sprxgf;
      return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_, sprpfn.spr_u2031_);
   }

   public sprpfn(String s, boolean i) {
      if (i && !spr_u2518__u222B_/* $VF was: spr┘∫ */(s)) {
         throw new IllegalArgumentException(sprdnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("<i=t!zo~ s;|&s<=&q#x(|#=,u.o.~;x=n"));
      }

      this.spr_u2031_ = sprkoe.spr_u215D__u201D_/* $VF was: spr⅝” */(s);
   }

   @Override
   public final String spr_u2327_/* $VF was: spr⌧ */() {
      return sprkoe.spr_u25D1__u2019_/* $VF was: spr◑’ */(this.spr_u2031_);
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

   @Override
   public final void spr_u25A2__u222D_/* $VF was: spr▢∭ */(sproen sproen, boolean i) throws IOException {
      sproen.spr_u2510__u2502_/* $VF was: spr┐│ */((boolean)i, 19, this.spr_u2031_);
   }

   @Override
   public String toString() {
      return this.spr_u2327_/* $VF was: spr⌧ */();
   }

   public sprpfn(byte[] abyte, boolean i) {
      this.spr_u2031_ = i ? sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte) : abyte;
   }

   @Override
   public final int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_);
   }

   public static sprpfn spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return (sprpfn)spr_u201D_.spr_u253E__u2502_/* $VF was: spr┾│ */(sprnvm, (boolean)i);
   }

   public static sprpfn spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object != null && !(object instanceof sprpfn)) {
         sprxgf sprxgf;
         if (object instanceof sprco && (sprxgf = ((sprco)object).spr_u201C_/* $VF was: spr“ */()) instanceof sprpfn) {
            return (sprpfn)sprxgf;
         }

         if (object instanceof byte[]) {
            try {
               return (sprpfn)spr_u201D_.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object);
            } catch (Exception exception) {
               throw new IllegalArgumentException(
                  new StringBuilder()
                     .insert(0, sprhur.spr_u2156__u201C_/* $VF was: spr⅖“ */("i>o?h9b7,5~\"c\",9bpk5x\u0019b#x1b3ij,"))
                     .append(exception.toString())
                     .toString()
               );
            }
         } else {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprdnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("t#q*z.qor-w*~;=&soz*i\u0006s<i.s,xu="))
                  .append(object.getClass().getName())
                  .toString()
            );
         }
      } else {
         return (sprpfn)object;
      }
   }

   public static sprpfn spr_u2557__u222D_/* $VF was: spr╗∭ */(byte[] abyte) {
      return new sprldn(abyte, false);
   }

   @Override
   public final int spr_u2578__u222E_/* $VF was: spr╸∮ */(boolean i) {
      return sproen.spr_u25A4__u2502_/* $VF was: spr▤│ */((boolean)i, this.spr_u2031_.length);
   }

   public final byte[] spr_u222D__u21C6_/* $VF was: spr∭⇆ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   @Override
   public final boolean spr_u25CD__u222D_/* $VF was: spr◍∭ */() {
      return false;
   }
}
