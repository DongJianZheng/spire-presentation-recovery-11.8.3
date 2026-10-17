package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;

public class sprutf {
   private final ByteArrayOutputStream spr_u2031_ = new ByteArrayOutputStream();

   public sprutf spr_u2157__u2243_/* $VF was: spr⅗≃ */(sprjn[] asprjn) {
      try {
         sprjn[] asprjn1 = asprjn;
         int i = asprjn.length;
         int j = 0;

         while (j < i) {
            sprjn sprjn = asprjn1[j];
            j++;
            this.spr_u2031_.write(sprjn.spr_u2018_/* $VF was: spr‘ */());
         }

         return this;
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage(), exception);
      }
   }

   public sprutf spr_u2444__u224B_/* $VF was: spr⑄≋ */(int i, int j) {
      sprutf sprutf = this;

      while (sprutf.spr_u2031_.size() < j) {
         sprutf = this;
         this.spr_u2031_.write(i);
      }

      return this;
   }

   public sprutf spr_u251A__u224B_/* $VF was: spr┚≋ */(sprjn sprjn) {
      try {
         this.spr_u2031_.write(sprjn.spr_u2018_/* $VF was: spr‘ */());
         return this;
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage(), exception);
      }
   }

   public sprutf spr_u215C__u224B_/* $VF was: spr⅜≋ */(byte[] abyte) {
      try {
         this.spr_u2031_.write(abyte);
         return this;
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage(), exception);
      }
   }

   public sprutf spr_u25A9__u2243_/* $VF was: spr▩≃ */(byte[][] abyte) {
      try {
         byte[][] abyte1 = abyte;
         int i = abyte.length;
         int j = 0;

         while (j < i) {
            byte[] abyte2 = abyte1[j];
            j++;
            this.spr_u2031_.write(abyte2);
         }

         return this;
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage(), exception);
      }
   }

   public sprutf spr_u258D__u224B_/* $VF was: spr▍≋ */(int i) {
      i &= 65535;
      this.spr_u2031_.write((byte)(i >>> 8));
      this.spr_u2031_.write((byte)i);
      return this;
   }

   public sprutf spr_u2503__u224B_/* $VF was: spr┃≋ */(byte[] abyte, int i, int j) {
      try {
         this.spr_u2031_.write(abyte, i, j);
         return this;
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage(), exception);
      }
   }

   public sprutf spr_u250E__u224B_/* $VF was: spr┎≋ */(boolean i) {
      this.spr_u2031_.write(i ? 1 : 0);
      return this;
   }

   public byte[] spr_u2535__u2013_/* $VF was: spr┵– */() {
      return this.spr_u2031_.toByteArray();
   }

   public sprutf spr_u2530__u224B_/* $VF was: spr┰≋ */(byte[][] abyte, int i, int j) {
      try {
         int k = i;

         while (k != j) {
            this.spr_u2031_.write(abyte[k++]);
         }

         return this;
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage(), exception);
      }
   }

   public static sprutf spr_u215D__u224B_/* $VF was: spr⅝≋ */() {
      return new sprutf();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 1 << 1;
      int k1 = 5 << 4 ^ 2 << 2 ^ 3;
      int l1 = (3 ^ 5) << 4;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public sprutf spr_u2583__u224B_/* $VF was: spr▃≋ */(int i, int j) {
      for (int k = j; k >= 0; k = --j) {
         try {
            this.spr_u2031_.write(i);
         } catch (Exception exception) {
            throw new RuntimeException(exception.getMessage(), exception);
         }
      }

      return this;
   }

   public sprutf spr_u224B__u224B_/* $VF was: spr≋≋ */(long i) {
      this.spr_u2520__u224B_/* $VF was: spr┠≋ */((int)(i >>> 32));
      this.spr_u2520__u224B_/* $VF was: spr┠≋ */((int)i);
      return this;
   }

   public sprutf spr_u2520__u224B_/* $VF was: spr┠≋ */(int i) {
      this.spr_u2031_.write((byte)(i >>> 24));
      this.spr_u2031_.write((byte)(i >>> 16));
      this.spr_u2031_.write((byte)(i >>> 8));
      this.spr_u2031_.write((byte)i);
      return this;
   }
}
