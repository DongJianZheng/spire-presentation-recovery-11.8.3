package com.spire.presentation.packages;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class sprgeh extends FilterInputStream {
   @Override
   public int read(byte[] abyte, int i, int j) throws IOException {
      int k;
      int i1 = k = 0;

      while (true) {
         if (i1 == j) {
            i1 = k;
            break;
         }

         int l;
         if ((l = this.read()) < 0) {
            i1 = k;
            break;
         }

         int j1 = k + i;
         byte b0 = (byte)l;
         k++;
         abyte[j1] = b0;
         i1 = k;
      }

      return i1 == 0 ? -1 : k;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 3 ^ 3;
      int l1 = (3 ^ 5) << 4 ^ 2 << 1;
      int i2 = 3 << 3 ^ 2 ^ 5;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public sprgeh(InputStream inputstream) {
      super(inputstream);
   }

   @Override
   public int read() throws IOException {
      int i;
      if ((i = this.in.read()) == -1) {
         return -1;
      }

      int j1 = i;

      while (j1 == 61) {
         int j;
         if ((j = this.in.read()) == -1) {
            throw new IllegalStateException(sprcmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("B/|.v>3}.}3;gzv4wz|<3)g(v;~"));
         }

         if (j == 13) {
            if ((j = this.in.read()) == 10) {
               j = this.in.read();
            }

            j1 = i = j;
         } else {
            if (j != 10) {
               int k = 0;
               if (j >= 48 && j <= 57) {
                  j1 = k = j - 48;
               } else {
                  if (j < 65 || j > 70) {
                     throw new IllegalStateException(
                        sprwcs.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                           "6V\u0003K\u0010Z\u001a@\u0014\u000eT\u001eB\u001c@\u001aF\u0018D\u0016Jo1m7k5\u000e\u0012H\u0007K\u0001\u000e\u0002[\u001cZ\u0016\u000e\u0007F\u0012ZSY\u0012]S@\u001cZSG\u001eC\u0016J\u001aO\u0007K\u001fWSH\u001cB\u001fA\u0004K\u0017\u000e\u0011WSb5\u000e\u001c\\Sm!b5"
                        )
                     );
                  }

                  j1 = k = 10 + (j - 65);
               }

               k = j1 << 4;
               if ((j = this.in.read()) >= 48 && j <= 57) {
                  int i1;
                  return i1 = k | j - 48;
               }

               if (j >= 65 && j <= 70) {
                  int l;
                  return l = k | 10 + (j - 65);
               }

               throw new IllegalStateException(
                  sprcmn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u001fk*v9g3}=3)v9|4wz4j\"h n&l$b*\u001bQ\u0019W\u001fUzr<g?azb/|.vzg2r.3-r)34|.33~7v>z;g?\u007f#3<|6\u007f5d?wzq#3\u0016Uz|(3\u0019A\u0016U"
                  )
               );
            }

            j1 = i = this.in.read();
         }
      }

      return i;
   }
}
