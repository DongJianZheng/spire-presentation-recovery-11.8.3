package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.security.AccessController;
import java.util.Vector;

public final class sprkoe {
   private static String spr_u2031_;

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
               throw new IllegalStateException(sprnvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("( 7/-'%n\u0014\u001a\u0007cpxa-.*$>.'/:"));
            }

            i++;
            char c1 = c0;
            char c2 = c0 = achar1[i];
            if (c1 > '\udbff') {
               throw new IllegalStateException(sprrnm.spr_u2156__u201C_/* $VF was: spr⅖“ */("pvoyuq}8LL_5(.9{v||hvqwl"));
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

   public static sprwi spr_u2328__u222C_/* $VF was: spr⌨∬ */() {
      return new sprfme(null);
   }

   public static byte[] spr_u2026__u2021_/* $VF was: spr…‡ */(String s) {
      return spr_u25A8__u201D_/* $VF was: spr▨” */(s.toCharArray());
   }

   public static byte[] spr_u25A8__u201D_/* $VF was: spr▨” */(char[] achar) {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();

      try {
         spr_u222B__u201D_/* $VF was: spr∫” */(achar, bytearrayoutputstream);
      } catch (IOException ioexception) {
         throw new IllegalStateException(sprnvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("-  /!5n$ \"!%+a=5<( &n5!a,8:$n <3/8o"));
      }

      return bytearrayoutputstream.toByteArray();
   }

   public static boolean spr_u25D1__u222C_/* $VF was: spr◑∬ */(String s, String s1) {
      boolean flag = s.length() == s1.length();
      int i = s.length();
      int j;
      if (flag) {
         for (int l = j = 0; l != i; l = j) {
            boolean flag1 = flag & s.charAt(j) == s1.charAt(j);
            j++;
            flag = flag1;
         }
      } else {
         for (int k = j = 0; k != i; k = j) {
            boolean flag2 = flag & s.charAt(j) == ' ';
            j++;
            flag = flag2;
         }
      }

      return flag;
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

   static {
      try {
         spr_u2031_ = AccessController.doPrivileged(new sprjse());
      } catch (Exception exception1) {
         try {
            String s = sprrnm.spr_u2156__u201C_/* $VF was: spr⅖“ */("<v");
            Object[] aobject = new Object[0];
            boolean flag = true;
            spr_u2031_ = String.format(s, aobject);
         } catch (Exception exception) {
            spr_u2031_ = "\n";
         }
      }
   }

   public static String spr_u2102__u201D_/* $VF was: sprℂ” */(byte[] abyte) {
      char[] achar1 = new char[abyte.length];
      boolean flag = true;
      char[] achar = achar1;
      int i;
      if ((i = sprqne.spr_u2510__u222D_/* $VF was: spr┐∭ */(abyte, achar)) < 0) {
         throw new IllegalArgumentException(sprnvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007/8 \"(*a\u001b\u0015\blva'/>4:"));
      } else {
         return new String(achar, 0, i);
      }
   }

   public static String spr_u25D1__u2019_/* $VF was: spr◑’ */(byte[] abyte) {
      return new String(spr_u224B__u2021_/* $VF was: spr≋‡ */(abyte));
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

   public static String spr_u2508__u222D_/* $VF was: spr┈∭ */() {
      return spr_u2031_;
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

   public static String spr_u25CD__u222C_/* $VF was: spr◍∬ */(byte[] abyte, int i, int j) {
      char[] achar1 = new char[j];
      boolean flag = true;
      char[] achar = achar1;
      int k;
      if ((k = sprqne.spr_u2583__u222C_/* $VF was: spr▃∬ */(abyte, i, j, achar)) < 0) {
         throw new IllegalArgumentException(sprrnm.spr_u2156__u201C_/* $VF was: spr⅖“ */("Qwnxtp|9MM^4 9qwhll"));
      } else {
         return new String(achar, 0, k);
      }
   }
}
