package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcxe;
import com.spire.presentation.packages.sprdaga;
import com.spire.presentation.packages.spreym;
import com.spire.presentation.packages.sprihga;
import com.spire.presentation.packages.sprrdia;
import com.spire.presentation.packages.sprvyfa;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.List;

@Deprecated
public final class sprnxfa {
   private static final String[] spr_u2031_;

   public static int spr_u2557__u2042__uFEFF__u2014_/* $VF was: spr╗⁂﻿— */(int i, byte[] abyte, int j, boolean k) {
      return spr_u2521__u2042__uFEFF__u2014_/* $VF was: spr┡⁂﻿— */(i, abyte, j, 4, (boolean)k);
   }

   public static long spr_u00A7__u203B__uFEFF__u2014_/* $VF was: spr§※﻿— */(byte[] abyte, int i, boolean j) {
      return spr_u21C7__u203B__uFEFF__u2014_/* $VF was: spr⇇※﻿— */(abyte, i, 8, (boolean)j);
   }

   public static byte[] spr_u2530__u2042__uFEFF__u2014_/* $VF was: spr┰⁂﻿— */(byte i) {
      byte[] abyte1 = new byte[1];
      boolean flag = true;
      byte[] abyte = abyte1;
      spr_u2533__u2042__uFEFF__u2014_/* $VF was: spr┳⁂﻿— */((byte)i, abyte, 0);
      return abyte;
   }

   public static char[] spr_u2520__u2042__uFEFF__u2014_/* $VF was: spr┠⁂﻿— */(List<Character> list) {
      Character[] acharacter = new Character[list.size()];
      boolean flag = true;
      return spr_u322E__u20DE__u2042__uFEFF__u2014_/* $VF was: spr㈮⃞⁂﻿— */(list.toArray(acharacter));
   }

   public static void spr_u2525__u2042__uFEFF__u2014_/* $VF was: spr┥⁂﻿— */(byte[] abyte, int i, int j) {
      if (j > 0) {
         int k = i / 8;
         int l = (i + j) / 8;
         int i1 = i % 8;
         int j1 = (i + j) % 8;
         if (i1 == 0 && j1 == 0) {
            spr_u2532__u2042__uFEFF__u2014_/* $VF was: spr┲⁂﻿— */(abyte, k, l);
         } else {
            if (i1 != 0) {
               k++;
            }

            if (j1 != 0) {
               l--;
            }

            int k1;
            if ((k1 = l - k) >= 0) {
               spr_u2532__u2042__uFEFF__u2014_/* $VF was: spr┲⁂﻿— */(abyte, k, j1 == 0 ? l : l + 1);
            }

            if (k1 == -2) {
               byte b2;
               spr_u203C__u2042__uFEFF__u2014_/* $VF was: spr‼⁂﻿— */(b2 = abyte[k - 1], i, j);
               abyte[k - 1] = b2;
            } else {
               if (k1 == -1 || k1 == 0) {
                  if (i1 != 0) {
                     byte b0;
                     spr_u203C__u2042__uFEFF__u2014_/* $VF was: spr‼⁂﻿— */(b0 = abyte[k - 1], i, j);
                     abyte[k - 1] = b0;
                  }

                  if (j1 != 0) {
                     byte b1;
                     spr_u203C__u2042__uFEFF__u2014_/* $VF was: spr‼⁂﻿— */(b1 = abyte[l + 1], i, j);
                     abyte[l + 1] = b1;
                  }
               }
            }
         }
      }
   }

   /** @deprecated */
   public static void spr_u2339__u2042__uFEFF__u2014_/* $VF was: spr⌹⁂﻿— */(byte[] abyte, int i) {
      System.out.print(sprcxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\u001fJ\tVT"));

      int j;
      for (int k = j = 0; k < abyte.length; k = ++j) {
         System.out.print(spr_u258A__u2042__uFEFF__u2014_/* $VF was: spr▊⁂﻿— */(abyte[j]));
         if (j % i == i - 1 && j != abyte.length - 1) {
            System.out.print(spreym.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u0003kk:}& "));
         } else if (j != abyte.length - 1) {
            System.out.print(sprcxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f]\u001b\u001fJ\tVT"));
         }
      }

      System.out.println("");
   }

   public static byte[] spr_u224B__u203B__uFEFF__u2014_/* $VF was: spr≋※﻿— */(Byte[] abyte) {
      if (abyte == null) {
         return null;
      }

      if (abyte.length == 0) {
         byte[] abyte2 = new byte[0];
         boolean flag = true;
         return abyte2;
      }

      byte[] abyte3 = new byte[abyte.length];
      byte b0 = 1;
      byte[] abyte1 = abyte3;

      int i;
      for (int j = i = 0; j < abyte.length; j = i) {
         int k = i;
         b0 = abyte[i];
         i++;
         abyte1[k] = b0;
      }

      return abyte1;
   }

   /** @deprecated */
   public static String spr_u258A__u2042__uFEFF__u2014_/* $VF was: spr▊⁂﻿— */(byte i) {
      String s = spreym.spr_u2156__u201C_/* $VF was: spr⅖“ */("sq");
      int j = i;
      if (i >= 0) {
         int i1 = j / 16;
         int j1 = j - 16 * i1;
         s = new StringBuilder().insert(0, s).append(String.valueOf(i1)).toString();
         char[] achar3 = new char[16];
         boolean flag = true;
         achar3[0] = '0';
         achar3[1] = '1';
         achar3[2] = '2';
         achar3[3] = '3';
         achar3[4] = '4';
         achar3[5] = '5';
         achar3[6] = '6';
         achar3[7] = '7';
         achar3[8] = '8';
         achar3[9] = '9';
         achar3[10] = 'A';
         achar3[11] = 'B';
         achar3[12] = 'C';
         achar3[13] = 'D';
         achar3[14] = 'E';
         achar3[15] = 'F';
         char[] achar2 = achar3;
         return new StringBuilder().insert(0, s).append(String.valueOf(achar2[j1])).toString();
      } else {
         j += 128;
         int k = j / 16;
         int l = j - 16 * k;
         char[] achar4 = new char[8];
         boolean flag1 = true;
         achar4[0] = '8';
         achar4[1] = '9';
         achar4[2] = 'A';
         achar4[3] = 'B';
         achar4[4] = 'C';
         achar4[5] = 'D';
         achar4[6] = 'E';
         achar4[7] = 'F';
         char[] achar = achar4;
         s = new StringBuilder().insert(0, s).append(String.valueOf(achar[k])).toString();
         achar4 = new char[16];
         flag1 = true;
         achar4[0] = '0';
         achar4[1] = '1';
         achar4[2] = '2';
         achar4[3] = '3';
         achar4[4] = '4';
         achar4[5] = '5';
         achar4[6] = '6';
         achar4[7] = '7';
         achar4[8] = '8';
         achar4[9] = '9';
         achar4[10] = 'A';
         achar4[11] = 'B';
         achar4[12] = 'C';
         achar4[13] = 'D';
         achar4[14] = 'E';
         achar4[15] = 'F';
         char[] achar1 = achar4;
         return new StringBuilder().insert(0, s).append(String.valueOf(achar1[l])).toString();
      }
   }

   public static byte[] spr_u201C__u203B__uFEFF__u2014_/* $VF was: spr“※﻿— */(int i, boolean j) {
      byte[] abyte1 = new byte[4];
      boolean flag = true;
      byte[] abyte = abyte1;
      spr_u2557__u2042__uFEFF__u2014_/* $VF was: spr╗⁂﻿— */(i, abyte, 0, (boolean)j);
      return abyte;
   }

   public static boolean spr_u2154__u2020_/* $VF was: spr⅔† */(byte[] abyte, byte[] abyte1) {
      if (abyte != null && abyte1 != null) {
         int i = abyte.length;
         int j = abyte1.length;
         if (i != j) {
            return false;
         }

         int k;
         for (int l = k = 0; l < i; l = ++k) {
            if (abyte[k] != abyte1[k]) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static int spr_u201D__u203B__uFEFF__u2014_/* $VF was: spr”※﻿— */(short i, byte[] abyte, int j, boolean k) {
      return spr_u2521__u2042__uFEFF__u2014_/* $VF was: spr┡⁂﻿— */(i, abyte, j, 2, (boolean)k);
   }

   public static void spr_u2542__u2042__uFEFF__u2014_/* $VF was: spr╂⁂﻿— */(byte[] abyte) {
      SecureRandom securerandom = new SecureRandom();
      int i = 0;

      while (i < abyte.length) {
         int j = securerandom.nextInt();
         int k;
         int l = k = Math.min(abyte.length - i, 4);

         while (true) {
            k--;
            if (l <= 0) {
               break;
            }

            int i1 = i;
            byte b0 = (byte)j;
            i++;
            abyte[i1] = b0;
            j >>= 8;
            l = k;
         }
      }
   }

   public static float[] spr_uFEFF__u2014__u203B__uFEFF__u2014_/* $VF was: spr﻿—※﻿— */(Float[] afloat) {
      if (afloat == null) {
         return null;
      }

      if (afloat.length == 0) {
         float[] afloat2 = new float[0];
         boolean flag = true;
         return afloat2;
      }

      float[] afloat3 = new float[afloat.length];
      boolean flag1 = true;
      float[] afloat1 = afloat3;

      int i;
      for (int j = i = 0; j < afloat.length; j = i) {
         int k = i;
         float f = afloat[i];
         i++;
         afloat1[k] = f;
      }

      return afloat1;
   }

   public static int spr_u3004__u2042__uFEFF__u2014_/* $VF was: spr〄⁂﻿— */(long i, byte[] abyte, int j, boolean k) {
      return spr_u2521__u2042__uFEFF__u2014_/* $VF was: spr┡⁂﻿— */(i, abyte, j, 8, (boolean)k);
   }

   public static byte[] spr_u2326__u2042__uFEFF__u2014_/* $VF was: spr⌦⁂﻿— */(BigDecimal bigdecimal, boolean i) {
      int j = bigdecimal.scale();
      byte[] abyte = bigdecimal.unscaledValue().toByteArray();
      byte[] abyte2 = new byte[16];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      abyte1[0] = (byte)(j >>> 24);
      abyte1[1] = (byte)(j >>> 16);
      abyte1[2] = (byte)(j >>> 8);
      abyte1[3] = (byte)(j >>> 0);
      System.arraycopy(abyte, 0, abyte1, 16 - abyte.length, abyte.length);
      if (i) {
         spr_u222D__u201D_/* $VF was: spr∭” */(abyte1);
      }

      return abyte1;
   }

   public static byte[] spr_u2446__u203B__uFEFF__u2014_/* $VF was: spr⑆※﻿— */(int i) {
      byte[] abyte = new byte[i];
      boolean flag = true;
      spr_u2542__u2042__uFEFF__u2014_/* $VF was: spr╂⁂﻿— */(abyte);
      return abyte;
   }

   public static String spr_u2516__u2042__uFEFF__u2014_/* $VF was: spr┖⁂﻿— */(long i) {
      String s = Long.toHexString(i).toUpperCase();
      return new StringBuilder().insert(0, spr_u2031_[16 - s.length()]).append(s).toString();
   }

   public static byte spr_u21A0__u25A4_/* $VF was: spr↠▤ */(byte[] abyte, int i) {
      return (byte)spr_u21C7__u203B__uFEFF__u2014_/* $VF was: spr⇇※﻿— */(abyte, i, 1, true);
   }

   static {
      String[] astring = new String[17];
      boolean flag = true;
      astring[0] = "";
      astring[1] = "0";
      astring[2] = sprcxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003M");
      astring[3] = spreym.spr_u2156__u201C_/* $VF was: spr⅖“ */("9s9");
      astring[4] = sprcxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003M\u0003M");
      astring[5] = spreym.spr_u2156__u201C_/* $VF was: spr⅖“ */("9s9s9");
      astring[6] = sprcxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003M\u0003M\u0003M");
      astring[7] = spreym.spr_u2156__u201C_/* $VF was: spr⅖“ */("9s9s9s9");
      astring[8] = sprcxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003M\u0003M\u0003M\u0003M");
      astring[9] = spreym.spr_u2156__u201C_/* $VF was: spr⅖“ */("9s9s9s9s9");
      astring[10] = sprcxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003M\u0003M\u0003M\u0003M\u0003M");
      astring[11] = spreym.spr_u2156__u201C_/* $VF was: spr⅖“ */("s9s9c9s9s9s9");
      astring[12] = sprcxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003M\u0003M\u0003M\u0003M\u0003M\u0003M");
      astring[13] = spreym.spr_u2156__u201C_/* $VF was: spr⅖“ */("9s9s9s9s9s9s9");
      astring[14] = sprcxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003M\u0003M\u0003M\u0003M\u0003M\u0003M\u0003M");
      astring[15] = spreym.spr_u2156__u201C_/* $VF was: spr⅖“ */("s9s9s9s9s9s9s9");
      astring[16] = sprcxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003M\u0003M\u0003M\u0003M\u0003M\u0003M\u0003M\u0003M");
      spr_u2031_ = astring;
   }

   /** @deprecated */
   public static String spr_u257A__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr╺﻿—﻿— */(byte[] abyte) {
      if (abyte == null) {
         return spreym.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fg6e/7");
      }

      StringBuffer stringbuffer = new StringBuffer();
      stringbuffer.append("{");
      int i = abyte.length;

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         stringbuffer.append(spr_u258A__u2042__uFEFF__u2014_/* $VF was: spr▊⁂﻿— */(abyte[j]));
         if (j < i - 1) {
            stringbuffer.append(",");
         }
      }

      stringbuffer.append("}");
      return stringbuffer.toString();
   }

   public static String spr_u2536__u2042__uFEFF__u2014_/* $VF was: spr┶⁂﻿— */(short i) {
      String s = Integer.toHexString(i & 65535).toUpperCase();
      return new StringBuilder().insert(0, spr_u2031_[4 - s.length()]).append(s).toString();
   }

   public static BigDecimal spr_u2026__u2042__uFEFF__u2014_/* $VF was: spr…⁂﻿— */(byte[] abyte, int i, boolean j) {
      if (j) {
         spr_u222D__u201D_/* $VF was: spr∭” */(abyte);
      }

      int k = spr_u252D__u2042__uFEFF__u2014_/* $VF was: spr┭⁂﻿— */(abyte, 0, false);
      byte[] abyte2 = new byte[abyte.length - 4];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      System.arraycopy(abyte, 4, abyte1, 0, abyte1.length);
      BigInteger biginteger = new BigInteger(abyte1);
      return new BigDecimal(biginteger, k);
   }

   public static String spr_u215F__u2042__uFEFF__u2014_/* $VF was: spr⅟⁂﻿— */(byte[] abyte, sprihga sprihga, sprvyfa sprvyfa, boolean i, sprdaga sprdaga) {
      if (abyte == null) {
         return sprcxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f3f1\u007fC");
      }

      StringBuffer stringbuffer = new StringBuffer();
      i = i || sprdaga == sprdaga.spr_u201D_ || sprdaga == sprdaga.spr_u203C_;
      if (i) {
         stringbuffer.append(spreym.spr_u2156__u201C_/* $VF was: spr⅖“ */("8)"));
      }

      int j;
      for (int k = j = 0; k < abyte.length; k = ++j) {
         byte b0 = abyte[j];
         if (j != 0) {
            stringbuffer.append(sprvyfa.spr_u2447__u201C__uFEFF__u2014_/* $VF was: spr⑇“﻿— */());
         }

         if (sprihga.spr_u203C_ == sprihga) {
            String s;
            if ((s = Integer.toHexString(b0 & 255)).length() < 2) {
               stringbuffer.append("0");
            }

            stringbuffer.append(s.toUpperCase());
         } else if (sprihga.spr_u2026_ == sprihga) {
            stringbuffer.append(sprcxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003\u0005"));
            String s2 = Integer.toHexString(b0 & 255);
            if (s2.length() < 2) {
               stringbuffer.append("0");
            }

            stringbuffer.append(s2.toUpperCase());
         } else if (sprihga.spr_u2031_ == sprihga) {
            stringbuffer.append(spreym.spr_u2156__u201C_/* $VF was: spr⅖“ */("kk:}& sq"));
            String s3 = Integer.toHexString(b0 & 255);
            if (s3.length() < 2) {
               stringbuffer.append("0");
            }

            stringbuffer.append(s3.toUpperCase());
         } else if (sprihga.spr_u201D_ == sprihga) {
            stringbuffer.append(Long.toString(b0));
         }
      }

      if (i) {
         stringbuffer.append(sprcxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013\u0000"));
      }

      String s1;
      return (s1 = sprdaga.spr_u253C__u2512_/* $VF was: spr┼┒ */()) != null && !"".equals(s1)
         ? s1.replace(spreym.spr_u2156__u201C_/* $VF was: spr⅖“ */("grst"), new StringBuilder().insert(0, "").append(abyte.length).toString())
            .replace(sprcxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u0006\u0002\u0000"), new StringBuilder().insert(0, "").append(8 * abyte.length).toString())
            .replace(spreym.spr_u2156__u201C_/* $VF was: spr⅖“ */("grqt"), stringbuffer.toString())
         : stringbuffer.toString();
   }

   public static int[] spr_u2476__u2042__uFEFF__u2014_/* $VF was: spr⑶⁂﻿— */(Integer[] ainteger) {
      if (ainteger == null) {
         return null;
      }

      if (ainteger.length == 0) {
         int[] aint1 = new int[0];
         boolean flag = true;
         return aint1;
      }

      int[] aint2 = new int[ainteger.length];
      int l = 1;
      int[] aint = aint2;

      int i;
      for (int j = i = 0; j < ainteger.length; j = i) {
         int k = i;
         l = ainteger[i];
         i++;
         aint[k] = l;
      }

      return aint;
   }

   public static short spr_u2326__u203B__uFEFF__u2014_/* $VF was: spr⌦※﻿— */(byte[] abyte, int i, boolean j) {
      return (short)spr_u21C7__u203B__uFEFF__u2014_/* $VF was: spr⇇※﻿— */(abyte, i, 2, (boolean)j);
   }

   public static int[] spr_u2243__u203B__uFEFF__u2014_/* $VF was: spr≃※﻿— */(List<Integer> list) {
      Integer[] ainteger = new Integer[list.size()];
      boolean flag = true;
      return spr_u2476__u2042__uFEFF__u2014_/* $VF was: spr⑶⁂﻿— */(list.toArray(ainteger));
   }

   public static byte[] spr_u2512__u203B__uFEFF__u2014_/* $VF was: spr┒※﻿— */(double d0, boolean i) {
      byte[] abyte1 = new byte[8];
      boolean flag = true;
      byte[] abyte = abyte1;
      spr_u2590__u2042__uFEFF__u2014_/* $VF was: spr▐⁂﻿— */(d0, abyte, 0, (boolean)i);
      return abyte;
   }

   public static String spr_u2587__u2042__uFEFF__u2014_/* $VF was: spr▇⁂﻿— */(int i) {
      String s = Integer.toHexString(i).toUpperCase();
      return new StringBuilder().insert(0, spr_u2031_[8 - s.length()]).append(s).toString();
   }

   public static byte[] spr_u2513__u203B__uFEFF__u2014_/* $VF was: spr┓※﻿— */(short i, boolean j) {
      byte[] abyte1 = new byte[2];
      boolean flag = true;
      byte[] abyte = abyte1;
      spr_u201D__u203B__uFEFF__u2014_/* $VF was: spr”※﻿— */((short)i, abyte, 0, (boolean)j);
      return abyte;
   }

   public static String spr_u2501__u2042__uFEFF__u2014_/* $VF was: spr━⁂﻿— */(byte[] abyte) {
      if (abyte == null) {
         return "";
      }

      StringBuffer stringbuffer = new StringBuffer();

      int i;
      for (int j = i = 0; j < abyte.length; j = i) {
         String s = Integer.toHexString(abyte[i] & 255).toUpperCase();
         String s1 = spr_u2031_[2 - s.length()];
         i++;
         stringbuffer.append(s1).append(s);
      }

      return stringbuffer.toString().toUpperCase();
   }

   public static byte[] spr_uFE34__u2042__uFEFF__u2014_/* $VF was: spr︴⁂﻿— */(float f, boolean i) {
      byte[] abyte1 = new byte[4];
      boolean flag = true;
      byte[] abyte = abyte1;
      spr_u21C6__u2042__uFEFF__u2014_/* $VF was: spr⇆⁂﻿— */(f, abyte, 0, (boolean)i);
      return abyte;
   }

   public static char[] spr_u322E__u20DE__u2042__uFEFF__u2014_/* $VF was: spr㈮⃞⁂﻿— */(Character[] acharacter) {
      if (acharacter == null) {
         return null;
      }

      if (acharacter.length == 0) {
         char[] achar1 = new char[0];
         boolean flag = true;
         return achar1;
      }

      char[] achar2 = new char[acharacter.length];
      char c0 = '\u0001';
      char[] achar = achar2;

      int i;
      for (int j = i = 0; j < acharacter.length; j = i) {
         int k = i;
         c0 = acharacter[i];
         i++;
         achar[k] = c0;
      }

      return achar;
   }

   public static byte[] spr_u2522__u2042__uFEFF__u2014_/* $VF was: spr┢⁂﻿— */(List<Byte> list) {
      Byte[] abyte = new Byte[list.size()];
      boolean flag = true;
      return spr_u224B__u203B__uFEFF__u2014_/* $VF was: spr≋※﻿— */(list.toArray(abyte));
   }

   public static int spr_u2533__u2042__uFEFF__u2014_/* $VF was: spr┳⁂﻿— */(byte i, byte[] abyte, int j) {
      return spr_u2521__u2042__uFEFF__u2014_/* $VF was: spr┡⁂﻿— */(i, abyte, j, 1, true);
   }

   public static double spr_u2501__u203B__uFEFF__u2014_/* $VF was: spr━※﻿— */(byte[] abyte, int i, boolean j) {
      return Double.longBitsToDouble(spr_u00A7__u203B__uFEFF__u2014_/* $VF was: spr§※﻿— */(abyte, i, (boolean)j));
   }

   public static byte[] spr_u2508__u203B__uFEFF__u2014_/* $VF was: spr┈※﻿— */(long i, boolean j) {
      byte[] abyte1 = new byte[8];
      boolean flag = true;
      byte[] abyte = abyte1;
      spr_u3004__u2042__uFEFF__u2014_/* $VF was: spr〄⁂﻿— */(i, abyte, 0, (boolean)j);
      return abyte;
   }

   public static int spr_u2590__u2042__uFEFF__u2014_/* $VF was: spr▐⁂﻿— */(double d0, byte[] abyte, int i, boolean j) {
      return spr_u2521__u2042__uFEFF__u2014_/* $VF was: spr┡⁂﻿— */(Double.doubleToLongBits(d0), abyte, i, 8, (boolean)j);
   }

   public static void spr_u222D__u201D_/* $VF was: spr∭” */(byte[] abyte) {
      if (abyte != null) {
         int i = 0;

         int j;
         for (int k = j = abyte.length - 1; k > i; k = j) {
            byte b0 = abyte[j];
            abyte[j] = abyte[i];
            j--;
            abyte[i] = b0;
            i++;
         }
      }
   }

   public static float spr_u224C__u203B__uFEFF__u2014_/* $VF was: spr≌※﻿— */(byte[] abyte, int i, boolean j) {
      return Float.intBitsToFloat(spr_u252D__u2042__uFEFF__u2014_/* $VF was: spr┭⁂﻿— */(abyte, i, (boolean)j));
   }

   public static int spr_u21C6__u2042__uFEFF__u2014_/* $VF was: spr⇆⁂﻿— */(float f, byte[] abyte, int i, boolean j) {
      return spr_u2521__u2042__uFEFF__u2014_/* $VF was: spr┡⁂﻿— */(Float.floatToIntBits(f), abyte, i, 4, (boolean)j);
   }

   public static int spr_u252D__u2042__uFEFF__u2014_/* $VF was: spr┭⁂﻿— */(byte[] abyte, int i, boolean j) {
      return (int)spr_u21C7__u203B__uFEFF__u2014_/* $VF was: spr⇇※﻿— */(abyte, i, 4, (boolean)j);
   }

   private static int spr_u2521__u2042__uFEFF__u2014_(long arg0, byte[] arg1, int arg2, int arg3, boolean arg4) {
      int var6 = arg2 / 8;
      if (arg4) {
         if (arg2 % 8 != 0) {
            throw new sprrdia();
         }

         int var7;
         for(int var10000 = var7 = 0; var10000 < arg3; var10000 = var7) {
            arg1[var6 + var7] = (byte)((int)(arg0 & 255L));
            ++var7;
            arg0 >>>= 8;
         }
      } else {
         int var15;
         if (arg2 % 8 == 0) {
            for(int var21 = var15 = arg3 - 1; var21 >= 0; var21 = var15) {
               arg1[var6 + var15] = (byte)((int)(arg0 & 255L));
               --var15;
               arg0 >>>= 8;
            }
         } else {
            var15 = arg2 % 8;
            int var8 = 8 - var15;
            byte var9 = (byte)(255 << var8);
            byte var10 = (byte)(255 >>> var15);

            int var11;
            for(int var22 = var11 = arg3 - 1; var22 >= 0; var22 = var11) {
               byte var12 = arg1[var6 + var11 + 1];
               byte var13 = arg1[var6 + var11];
               byte var14 = (byte)((int)(arg0 & 255L));
               var12 = (byte)(var12 & var10);
               var13 = (byte)(var13 & var9);
               var12 = (byte)(var12 | var14 << var8);
               var13 = (byte)(var13 | (var14 & 255) >> var15);
               arg1[var6 + var11 + 1] = var12;
               arg1[var6 + var11] = var13;
               --var11;
               arg0 >>>= 8;
            }
         }
      }

      return arg3;
   }

   private static long spr_u21C7__u203B__uFEFF__u2014_(byte[] arg0, int arg1, int arg2, boolean arg3) {
      long var4 = 0L;
      if (arg3) {
         if (arg1 % 8 != 0) {
            throw new sprrdia();
         } else {
            int var16 = arg1 / 8;

            int var18;
            for(int var24 = var18 = arg2 - 1; var24 >= 0; var24 = var18) {
               long var14;
               long var25 = var14 = var4 << 8;
               int var27 = arg0[var16 + var18] & 255;
               --var18;
               var4 = var25 | (long)var27;
            }

            return var4;
         }
      } else if (arg1 % 8 == 0) {
         int var15 = arg1 / 8;

         int var17;
         for(int var22 = var17 = 0; var22 < arg2; var22 = var17) {
            long var13;
            long var23 = var13 = var4 << 8;
            int var26 = arg0[var15 + var17] & 255;
            ++var17;
            var4 = var23 | (long)var26;
         }

         return var4;
      } else {
         int var6 = arg1 % 8;
         int var7 = 8 - var6;
         int var8 = arg1 / 8;

         int var11;
         for(int var10000 = var11 = 0; var10000 < arg2; var10000 = var11) {
            var4 <<= 8;
            byte var9 = arg0[var8 + var11];
            byte var10 = arg0[var8 + var11 + 1];
            var9 = (byte)(var9 << var6);
            var10 = (byte)((var10 & 255) >> var7);
            long var21 = var4 | (long)(var9 & 255);
            int var10001 = var10 & 255;
            ++var11;
            var4 = var21 | (long)var10001;
         }

         return var4;
      }
   }

   private static byte spr_u203C__u2042__uFEFF__u2014_(byte arg0, int arg1, int arg2) {
      byte var3 = spr_u2583__u2042__uFEFF__u2014_();
      byte var4 = 1;
      int var5 = 0;
      int var6 = arg2 - 1;

      for(int var10000 = var5; var10000 < 8 - arg1 - 1; var10000 = var5) {
         var10000 = var4 << 1 | (var6 > 0 ? 1 : 0);
         ++var5;
         var4 = (byte)var10000;
         --var6;
      }

      var5 = (byte)(255 ^ var4);
      return (byte)(arg0 & var5 | var3 & var4);
   }

   private static /* synthetic */ void spr_u2532__u2042__uFEFF__u2014_(byte[] arg0, int arg1, int arg2) {
        int n = arg2 - arg1;
        byte[] byArray = new byte[n];
        sprnxfa.spr_u2542__u2042__uFEFF__u2014_(byArray);
        System.arraycopy(byArray, 0, arg0, arg1, n);
    }

   private static byte spr_u2583__u2042__uFEFF__u2014_() {
      java.security.SecureRandom recoveredValue1 = new java.security.SecureRandom();
      int recoveredValue2 = ((java.security.SecureRandom)(recoveredValue1)).nextInt();
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (recoveredValue2 >> 8);
      int recoveredValue5 = recoveredValue4;
      byte recoveredValue6 = (byte)(recoveredValue4);
      return (byte)(recoveredValue6);
   }
}
