package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Vector;

public final class sprywa {
   public static String spr_u2578__u201D_/* $VF was: spr╸” */(String s) {
      boolean flag = false;
      char[] achar = s.toCharArray();

      int i;
      for (int j = i = 0; j != achar.length; j = ++i) {
         char c0 = achar[i];
         if ('A' <= c0 && 'Z' >= c0) {
            flag = true;
            achar[i] = (char)(c0 - 'A' + 97);
         }
      }

      return flag ? new String(achar) : s;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 2 << 2 ^ 3;
      int k1 = 2 << 3 ^ 2 ^ 5;
      int l1 = 5 << 4 ^ 2 << 2 ^ 3;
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

   public static void spr_u222B__u201D_/* $VF was: spr∫” */(char[] achar, OutputStream outputstream) throws IOException {
      char[] achar1 = achar;

      int i;
      for (int k = i = 0; k < achar1.length; k = ++i) {
         char c0;
         if ((c0 = achar1[i]) < 128) {
            outputstream.write(c0);
         } else if (c0 < 2048) {
            outputstream.write(192 | c0 >> 6);
            outputstream.write(128 | c0 & 63);
         } else if (c0 >= '\ud800' && c0 <= '\udfff') {
            if (i + 1 >= achar1.length) {
               throw new IllegalStateException(sprlsa.spr_u2156__u201C_/* $VF was: spr⅖“ */("*,5#/+'b\u0016\u0016\u0005ortc!,&&2,+-6"));
            }

            i++;
            char c1 = c0;
            char c2 = c0 = achar1[i];
            if (c1 > '\udbff') {
               throw new IllegalStateException(sprywj.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\u0004j\u000bp\u0003xJI>ZG-\\<\ts\u000ey\u001as\u0003r\u001e"));
            }

            int j = ((c1 & 1023) << 10 | c2 & 1023) + 65536;
            outputstream.write(240 | j >> 18);
            outputstream.write(128 | j >> 12 & 63);
            outputstream.write(128 | j >> 6 & 63);
            outputstream.write(128 | j & 63);
         } else {
            outputstream.write(224 | c0 >> '\f');
            outputstream.write(128 | c0 >> 6 & 63);
            outputstream.write(128 | c0 & 63);
         }
      }
   }

   public static String spr_u2102__u201D_/* $VF was: sprℂ” */(byte[] abyte) {
      int i = 0;
      int j = 0;
      int k1 = i;

      while (k1 < abyte.length) {
         j++;
         if ((abyte[i] & 240) == 240) {
            i += 4;
            k1 = i;
            j++;
         } else if ((abyte[i] & 224) == 224) {
            i += 3;
            k1 = i;
         } else if ((abyte[i] & 192) == 192) {
            i += 2;
            k1 = i;
         } else {
            k1 = ++i;
         }
      }

      char[] achar1 = new char[j];
      int i2 = 1;
      char[] achar = achar1;
      i = 0;
      j = 0;

      for (int l = i; l < abyte.length; l = i) {
         char c0;
         char[] achar2;
         if ((abyte[i] & 240) == 240) {
            achar2 = achar;
            int k = ((abyte[i] & 3) << 18 | (abyte[i + 1] & 63) << 12 | (abyte[i + 2] & 63) << 6 | abyte[i + 3] & 63) - 65536;
            char c1 = (char)(55296 | k >> 10);
            char c2 = (char)(56320 | k & 1023);
            i2 = j++;
            i += 4;
            achar[i2] = c1;
            c0 = c2;
         } else if ((abyte[i] & 224) == 224) {
            achar2 = achar;
            int l1 = (abyte[i] & 15) << 12 | (abyte[i + 1] & 63) << 6;
            i2 = abyte[i + 2] & 63;
            i += 3;
            c0 = (char)(l1 | i2);
         } else if ((abyte[i] & 208) == 208) {
            achar2 = achar;
            int i1 = (abyte[i] & 31) << 6;
            i2 = abyte[i + 1] & 63;
            i += 2;
            c0 = (char)(i1 | i2);
         } else if ((abyte[i] & 192) == 192) {
            achar2 = achar;
            int j1 = (abyte[i] & 31) << 6;
            i2 = abyte[i + 1] & 63;
            i += 2;
            c0 = (char)(j1 | i2);
         } else {
            byte b0 = abyte[i];
            i++;
            c0 = (char)(b0 & 0xFF);
            achar2 = achar;
         }

         achar2[j++] = c0;
      }

      return new String(achar);
   }

   public static String spr_u2543__u201D_/* $VF was: spr╃” */(String s) {
      boolean flag = false;
      char[] achar = s.toCharArray();

      int i;
      for (int j = i = 0; j != achar.length; j = ++i) {
         char c0 = achar[i];
         if ('a' <= c0 && 'z' >= c0) {
            flag = true;
            achar[i] = (char)(c0 - 'a' + 65);
         }
      }

      return flag ? new String(achar) : s;
   }

   public static int spr_u2500__u201D_/* $VF was: spr─” */(String s, byte[] abyte, int i) {
      int j = s.length();

      int k;
      for (int l = k = 0; l < j; l = k) {
         char c0 = s.charAt(k);
         int i1 = i + k;
         byte b0 = (byte)c0;
         k++;
         abyte[i1] = b0;
      }

      return j;
   }

   public static byte[] spr_u2521__u201D_/* $VF was: spr┡” */(char[] achar) {
      byte[] abyte1 = new byte[achar.length];
      byte b0 = 1;
      byte[] abyte = abyte1;

      int i;
      for (int j = i = 0; j != abyte.length; j = i) {
         int k = i;
         b0 = (byte)achar[i];
         i++;
         abyte[k] = b0;
      }

      return abyte;
   }

   public static String spr_u25D1__u2019_/* $VF was: spr◑’ */(byte[] abyte) {
      return new String(spr_u224B__u2021_/* $VF was: spr≋‡ */(abyte));
   }

   public static char[] spr_u224B__u2021_/* $VF was: spr≋‡ */(byte[] abyte) {
      char[] achar1 = new char[abyte.length];
      char c0 = '\u0001';
      char[] achar = achar1;

      int i;
      for (int j = i = 0; j != achar.length; j = i) {
         int k = i;
         c0 = (char)(abyte[i] & 0xFF);
         i++;
         achar[k] = c0;
      }

      return achar;
   }

   public static byte[] spr_u2026__u2021_/* $VF was: spr…‡ */(String s) {
      return spr_u25A8__u201D_/* $VF was: spr▨” */(s.toCharArray());
   }

   public static byte[] spr_u215D__u201D_/* $VF was: spr⅝” */(String s) {
      byte[] abyte1 = new byte[s.length()];
      byte b0 = 1;
      byte[] abyte = abyte1;

      int i;
      for (int j = i = 0; j != abyte.length; j = i) {
         char c0 = s.charAt(i);
         int k = i;
         b0 = (byte)c0;
         i++;
         abyte[k] = b0;
      }

      return abyte;
   }

   public static String[] spr_u224C__u201D_/* $VF was: spr≌” */(String s, char i) {
      Vector vector = new Vector();
      boolean flag = true;

      while (flag) {
         int j;
         if ((j = s.indexOf(i)) > 0) {
            String s1 = s.substring(0, j);
            vector.addElement(s1);
            s = s.substring(j + 1);
         } else {
            flag = false;
            vector.addElement(s);
         }
      }

      String[] astring1 = new String[vector.size()];
      boolean flag1 = true;
      String[] astring = astring1;

      int k;
      for (int l = k = 0; l != astring.length; l = k) {
         int i1 = k;
         String s2 = (String)vector.elementAt(k);
         k++;
         astring[i1] = s2;
      }

      return astring;
   }

   public static byte[] spr_u25A8__u201D_/* $VF was: spr▨” */(char[] achar) {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();

      try {
         spr_u222B__u201D_/* $VF was: spr∫” */(achar, bytearrayoutputstream);
      } catch (IOException ioexception) {
         throw new IllegalStateException(sprlsa.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\",--7b&, -''c170*,$b7-c :6&b\"01#:c"));
      }

      return bytearrayoutputstream.toByteArray();
   }
}
