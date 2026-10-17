package com.spire.presentation.packages;

import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.util.Comparator;

/** @deprecated */
public final class sprjgga {
   public static int spr_u233B__u2042__uFEFF__u2014_/* $VF was: spr⌻⁂﻿— */(Object object, int i) {
      if (object == null) {
         throw new sprdmia(sprsdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\u0013u\u0000~An\u0012'\u000fr\rk"));
      } else {
         return spr_u2505__u2042__uFEFF__u2014_/* $VF was: spr┅⁂﻿— */(object, i) + 1;
      }
   }

   public static <T> T[] spr_u215A__u2042__uFEFF__u2014_/* $VF was: spr⅚⁂﻿— */(Class<T> oclass, int i) {
      boolean flag = spryhea.class.isAssignableFrom(oclass);
      Object[] aobject = (Object[])Array.newInstance(oclass, i);
      if (flag) {
         try {
            Class[] aclass = new Class[0];
            boolean flag1 = true;
            Constructor constructor = oclass.getConstructor(aclass);
            int j = 0;

            while (j < aobject.length) {
               int k = j;
               Object[] aobject1 = new Object[0];
               boolean flag2 = true;
               Object object = constructor.newInstance(aobject1);
               j++;
               aobject[k] = object;
            }
         } catch (Exception exception) {
            throw new RuntimeException(exception);
         }
      }

      return (T[])aobject;
   }

   public static void spr_u2440__u2042__uFEFF__u2014_/* $VF was: spr⑀⁂﻿— */(boolean[] aboolean) {
      spr_u2247__u2042__uFEFF__u2014_/* $VF was: spr≇⁂﻿— */(aboolean, 0, aboolean.length);
   }

   public static Object[] spr_u246B__u2042__uFEFF__u2014_/* $VF was: spr⑫⁂﻿— */(sprvfia sprvfia, int[] aint, int[] aint1) {
      throw new sprrdia();
   }

   public static int spr_u250B__u203B__uFEFF__u2014_/* $VF was: spr┋※﻿— */(Object[] aobject, Object object, Comparator comparator) {
      if (aobject == null) {
         throw new sprkyja("array");
      } else if (spr_u00B6__u203B__uFEFF__u2014_/* $VF was: spr¶※﻿— */(aobject) > 1) {
         throw new sprbhia(sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017r4exo1r?p=<<u5y6o1s6<9n*}!ox}*yxo-l(s*h=xv"));
      } else if (aobject.length == 0) {
         return -1;
      } else if (comparator == null && object != null && !(object instanceof Comparable)) {
         throw new sprquha(
            sprsdz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0002h\fw\u0000u\u0004uAn\u0012'\u000fr\rkAf\u000fcAq\u0000k\u0014bAc\u000eb\u0012'\u000fh\u0015'\u0012r\u0011w\u000eu\u0015'(D\u000ej\u0011f\u0013f\u0003k\u0004)"
            )
         );
      } else {
         return spr_u2507__u203B__uFEFF__u2014_/* $VF was: spr┇※﻿— */(aobject, spr_u2158__u2042__uFEFF__u2014_/* $VF was: spr⅘⁂﻿— */(aobject, 0), spr_u233B__u2042__uFEFF__u2014_/* $VF was: spr⌻⁂﻿— */(aobject, 0), object, comparator);
      }
   }

   public static String spr_u2524__u2042__uFEFF__u2014_/* $VF was: spr┤⁂﻿— */(double[] adouble, int i, int j) {
      StringBuilder stringbuilder = new StringBuilder("[");

      for (int k = j; k > 0; k = --j) {
         StringBuilder stringbuilder1 = new StringBuilder().append(adouble[i]);
         String s = sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("'x");
         i++;
         stringbuilder.append(stringbuilder1.append(s).toString());
      }

      return stringbuilder.append("]").toString();
   }

   public static void spr_u2476__u203B__uFEFF__u2014_/* $VF was: spr⑶※﻿— */(Object[] aobject) {
      spr_u222F__u203B__uFEFF__u2014_/* $VF was: spr∯※﻿— */(aobject, 0, aobject.length);
   }

   public static void spr_u250B__u2042__uFEFF__u2014_/* $VF was: spr┋⁂﻿— */(int[] aint, int i, int j) {
      Arrays.sort(aint, i, i + j);
   }

   public static String spr_u06E9__u252B_/* $VF was: spr۩┫ */(byte[] abyte, int i, int j) {
      StringBuilder stringbuilder = new StringBuilder();
      j -= i;
      int k = i;
      int l = 16;

      for (int i1 = k; i1 < j; i1 = k) {
         if (k + l > j) {
            l = j - k;
         }

         StringBuilder stringbuilder1 = stringbuilder.append(spr_u251B__u252B_/* $VF was: spr┛┫ */(abyte, k, l)).append(sprsdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\u001d'"));
         String s = spr_u2532__u2523_/* $VF was: spr┲┣ */(abyte, k, l);
         k += 16;
         stringbuilder1.append(s).append("\n");
      }

      return stringbuilder.toString();
   }

   public static Object[] spr_u232D__u2042__uFEFF__u2014_/* $VF was: spr⌭⁂﻿— */(sprvfia sprvfia, int i) {
      Class oclass;
      Object[] aobject = spr_u215A__u2042__uFEFF__u2014_/* $VF was: spr⅚⁂﻿— */(oclass = sprvfia.spr_u21C7__u2503_/* $VF was: spr⇇┃ */(), i);
      if (sprvfia.spr_u2503__u2022__uFEFF__u2014_/* $VF was: spr┃•﻿— */()) {
         int j = 0;
         int k = aobject.length;

         for (int l = j; l < k; l = ++j) {
            if (oclass.equals(Boolean.class)) {
               aobject[j] = false;
            } else if (oclass.equals(Character.class)) {
               aobject[j] = '\u0000';
            } else if (oclass.equals(Double.class)) {
               aobject[j] = 0.0;
            } else if (oclass.equals(Float.class)) {
               aobject[j] = 0.0F;
            } else if (oclass.equals(Byte.class)) {
               aobject[j] = (byte)0;
            } else if (oclass.equals(Integer.class)) {
               aobject[j] = 0;
            } else if (oclass.equals(Long.class)) {
               aobject[j] = 0L;
            } else {
               aobject[j] = 0;
            }
         }
      }

      return aobject;
   }

   public static void spr_u2500__u2042__uFEFF__u2014_/* $VF was: spr─⁂﻿— */(char[] achar, int i, int j) {
      if (achar == null) {
         throw new sprkyja("array");
      }

      if (i >= 0 && j >= 0) {
         if (achar.length - i < j) {
            throw new sprawja("length");
         }

         int k = i;
         int l = i + j - 1;

         for (int i1 = k; i1 < l; i1 = k) {
            char c0 = achar[k];
            achar[k] = achar[l];
            k++;
            achar[l] = c0;
            l--;
         }
      } else {
         throw new sprawja(i < 0 ? "index" : "length");
      }
   }

   public static int spr_u2046__u2042__uFEFF__u2014_/* $VF was: spr⁆⁂﻿— */(char[] achar, char i, int j, int k) {
      if (achar == null) {
         throw new NullPointerException("array");
      }

      if (j >= 0 && j <= achar.length) {
         int l = j + k;
         if (k >= 0 && l <= achar.length) {
            int i1;
            for (int j1 = i1 = j; j1 < l; j1 = ++i1) {
               if (i == achar[i1]) {
                  return i1;
               }
            }

            return -1;
         } else {
            throw new sprawja("count");
         }
      } else {
         throw new sprawja(sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("o,}*h\u0011r<y "));
      }
   }

   public static int spr_u2550__u2042__uFEFF__u2014_/* $VF was: spr═⁂﻿— */(Object[] aobject, Object object) {
      if (aobject == null) {
         throw new sprkyja("array");
      } else if (object == null) {
         return -1;
      } else if (spr_u00B6__u203B__uFEFF__u2014_/* $VF was: spr¶※﻿— */(aobject) > 1) {
         throw new sprbhia(
            sprsdz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "H\u000fk\u0018'\u0012n\u000f`\rbAc\bj\u0004i\u0012n\u000eiAf\u0013u\u0000~\u0012'\u0000u\u0004'\u0012r\u0011w\u000eu\u0015b\u0005)"
            )
         );
      } else if (aobject.length == 0) {
         return -1;
      } else if (!(object instanceof Comparable)) {
         throw new sprquha(sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */(".}4i=<<s=oxr7hxo-l(s*hxU\u001bs5l9n9~4yv"));
      } else {
         return spr_u2507__u203B__uFEFF__u2014_/* $VF was: spr┇※﻿— */(aobject, spr_u2158__u2042__uFEFF__u2014_/* $VF was: spr⅘⁂﻿— */(aobject, 0), spr_u233B__u2042__uFEFF__u2014_/* $VF was: spr⌻⁂﻿— */(aobject, 0), object, null);
      }
   }

   public static void spr_u2327__u203B__uFEFF__u2014_/* $VF was: spr⌧※﻿— */(byte[] abyte, int i, int j) {
      if (abyte == null) {
         throw new sprkyja(sprsdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0018s\u0004t"));
      }

      if (j < 0) {
         throw new sprawja("length");
      }

      if (i < 0) {
         throw new sprawja("offset");
      }

      if (i > abyte.length - j) {
         throw new sprawja(sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("7z>o=hx7xp=r?h0"));
      }
   }

   public static void spr_u322D__u20DF__u2042__uFEFF__u2014_/* $VF was: spr㈭⃟⁂﻿— */(char[] achar) {
      spr_u2500__u2042__uFEFF__u2014_/* $VF was: spr─⁂﻿— */(achar, 0, achar.length);
   }

   public static void spr_u252E__u2242_/* $VF was: spr┮≂ */(byte[] abyte, int i, int j) {
      Arrays.fill(abyte, i, i + j, (byte)0);
   }

   public static int spr_u2440__u2531_/* $VF was: spr⑀┱ */(Object[] aobject, Object object) {
      return spr_u25D0__u2042__uFEFF__u2014_/* $VF was: spr◐⁂﻿— */(aobject, object, 0, aobject.length);
   }

   public static boolean spr_u2547__u2523_/* $VF was: spr╇┣ */(byte[] abyte, byte[] abyte1) {
      if (abyte != null && abyte1 != null) {
         byte b0 = abyte1[0];
         int i = abyte.length;
         int j;
         if ((j = abyte1.length) > i) {
            return false;
         }

         int k;
         for (int l1 = k = 0; l1 < i; l1 = ++k) {
            if (abyte[k] == b0) {
               int l;
               int i1;
               if ((i1 = (l = k + 1) + j - 1) > i) {
                  return false;
               }

               int j1 = 1;

               for (int k1 = l; k1 < i1; j1++) {
                  if (abyte[l] != abyte1[j1]) {
                     return false;
                  }

                  k1 = ++l;
               }

               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static <T extends sprdyp<T>> void spr_uFE34__u203B__uFEFF__u2014_/* $VF was: spr︴※﻿— */(T[] asprdyp, int i, T[] asprdyp1, int j, int k) {
      if (asprdyp == null) {
         throw new sprkyja("src");
      }

      if (asprdyp1 == null) {
         throw new sprkyja(sprsdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005b\u0012s"));
      }

      if (k < 0) {
         throw new sprawja("length", sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016s616y?},u.yxr-q:y*<*y)i1n=xv"));
      }

      if (i < 0) {
         throw new sprawja(sprsdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012u\u0002W\u000et"), sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016s616y?},u.yxr-q:y*<*y)i1n=xv"));
      }

      if (j < 0) {
         throw new sprawja(sprsdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("c\u0004t\u0015W\u000et"), sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016s616y?},u.yxr-q:y*<*y)i1n=xv"));
      }

      if (i > asprdyp.length - k) {
         throw new sprquha("length");
      }

      if (j > asprdyp1.length - k) {
         String[] astring = new String[2];
         boolean flag = true;
         astring[0] = sprsdz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "C\u0004t\u0015n\u000ff\u0015n\u000eiAf\u0013u\u0000~Ap\u0000tAi\u000esAk\u000ei\u0006'\u0004i\u000er\u0006oO'\"o\u0004d\n'"
         );
         astring[1] = sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("x=o,U6x=dx}6xxp=r?h0");
         String s = sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
         throw new sprquha(s, sprraia.spr_u201D_);
      }

      int l = i + k;
      int i1 = j;

      int j1;
      for (int k1 = j1 = i; k1 < l; k1 = j1) {
         T sprdyp = (T)asprdyp[j1].spr_u215C__u2530_/* $VF was: spr⅜┰ */();
         j1++;
         asprdyp1[i1] = sprdyp;
         i1++;
      }
   }

   public static int spr_u2030__u2042__uFEFF__u2014_/* $VF was: spr‰⁂﻿— */(Object[] aobject, Object object, int i, int j) {
      if (aobject == null) {
         throw new sprkyja("array");
      }

      if (aobject.length == 0) {
         return -1;
      }

      if (i >= 0 && i < aobject.length) {
         if (j >= 0 && j <= i + 1) {
            int k = i - j + 1;

            int l;
            for (int i1 = l = i; i1 >= k; i1 = --l) {
               if (sprriia.spr_u2533__u2019_/* $VF was: spr┳’ */(object, aobject[l])) {
                  return l;
               }
            }

            return -1;
         } else {
            throw new sprawja("count");
         }
      } else {
         throw new sprawja(sprsdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012s\u0000u\u0015N\u000fc\u0004\u007f"));
      }
   }

   public static void spr_u233E__u2020_/* $VF was: spr⌾† */(int[] aint) {
      Arrays.sort(aint);
   }

   public static int spr_u2505__u2042__uFEFF__u2014_/* $VF was: spr┅⁂﻿— */(Object object, int i) {
      if (object == null) {
         throw new sprdmia(sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("9n*}!<1oxr-p4"));
      }

      if (i >= 0 && spr_u00B6__u203B__uFEFF__u2014_/* $VF was: spr¶※﻿— */(object) - 1 >= i) {
         int j;
         for (int k = j = 0; k < i; k = ++j) {
            if ((object = Array.get(object, 0)) == null) {
               return -1;
            }
         }

         return Array.getLength(object) - 1;
      } else {
         throw new sprquha(sprsdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u000fq\u0000k\bcAc\bj\u0004i\u0012n\u000ei"));
      }
   }

   public static void spr_u2502__u2042__uFEFF__u2014_/* $VF was: spr│⁂﻿— */(int[] aint, int i, int j) {
      if (j < 0) {
         throw new sprawja("length");
      }

      if (i < 0) {
         throw new sprawja("offset");
      }

      if (i > aint.length - j) {
         throw new sprawja(sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("7z>o=hx7xp=r?h0"));
      }
   }

   public static void spr_u2545__u2042__uFEFF__u2014_/* $VF was: spr╅⁂﻿— */(float[] afloat) {
      spr_u2595__u2042__uFEFF__u2014_/* $VF was: spr▕⁂﻿— */(afloat, 0, afloat.length);
   }

   public static Object[] spr_u250A__u2042__uFEFF__u2014_/* $VF was: spr┊⁂﻿— */(sprvfia sprvfia, long... along) {
      throw new sprrdia();
   }

   public static int spr_u2158__u2042__uFEFF__u2014_/* $VF was: spr⅘⁂﻿— */(Object object, int i) {
      if (object == null) {
         throw new sprdmia();
      } else if (i >= 0 && spr_u00B6__u203B__uFEFF__u2014_/* $VF was: spr¶※﻿— */(object) - 1 >= i) {
         return 0;
      } else {
         throw new sprquha(sprsdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u000fq\u0000k\bcAc\bj\u0004i\u0012n\u000ei"));
      }
   }

   public static Object[] spr_u251C__u2042__uFEFF__u2014_/* $VF was: spr├⁂﻿— */(sprvfia sprvfia, int i, int j, int k) {
      throw new sprrdia();
   }

   public static int spr_u25D0__u2042__uFEFF__u2014_/* $VF was: spr◐⁂﻿— */(Object[] aobject, Object object, int i, int j) {
      if (aobject == null) {
         throw new sprkyja("array");
      }

      if (i >= 0 && i <= aobject.length) {
         int k = i + j;
         if (j >= 0 && k <= aobject.length) {
            int l;
            if (object == null) {
               for (int j1 = l = i; j1 < k; j1 = ++l) {
                  if (aobject[l] == null) {
                     return l;
                  }
               }
            } else {
               for (int i1 = l = i; i1 < k; i1 = ++l) {
                  if (object.equals(aobject[l])) {
                     return l;
                  }
               }
            }

            return -1;
         } else {
            throw new sprawja("count");
         }
      } else {
         throw new sprawja(sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("o,}*h\u0011r<y "));
      }
   }

   public static int spr_u2447__u203B__uFEFF__u2014_/* $VF was: spr⑇※﻿— */(Object[] aobject, int i, int j, Object object, Comparator comparator) {
      if (aobject == null) {
         throw new sprkyja("array");
      } else if (spr_u00B6__u203B__uFEFF__u2014_/* $VF was: spr¶※﻿— */(aobject) > 1) {
         throw new sprbhia(
            sprsdz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "H\u000fk\u0018'\u0012n\u000f`\rbAc\bj\u0004i\u0012n\u000eiAf\u0013u\u0000~\u0012'\u0000u\u0004'\u0012r\u0011w\u000eu\u0015b\u0005)"
            )
         );
      } else if (i < spr_u2158__u2042__uFEFF__u2014_/* $VF was: spr⅘⁂﻿— */(aobject, 0)) {
         throw new sprawja("index", sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("u6x=dxu+<4y+oxh0}6<,t=<4s/y*<:s-r<<7zx}*n9ev"));
      } else if (j < 0) {
         throw new sprawja("length", sprsdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u0000k\u0014bAo\u0000tAs\u000e'\u0003bA9\\'Q)"));
      } else if (i > spr_u2158__u2042__uFEFF__u2014_/* $VF was: spr⅘⁂﻿— */(aobject, 0) + spr_u233B__u2042__uFEFF__u2014_/* $VF was: spr⌻⁂﻿— */(aobject, 0) - j) {
         throw new sprquha(sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("1r<y <9r<<4y6{,txx7<6s,<+l=\u007f1z!<9<.}4u<<*}6{=<1rx}*n9ev"));
      } else if (aobject.length == 0) {
         return -1;
      } else if (comparator == null && object != null && !(object instanceof Comparable)) {
         throw new sprquha(
            sprsdz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0002h\fw\u0000u\u0004uAn\u0012'\u000fr\rkAf\u000fcAq\u0000k\u0014bAc\u000eb\u0012'\u000fh\u0015'\u0012r\u0011w\u000eu\u0015'(D\u000ej\u0011f\u0013f\u0003k\u0004)"
            )
         );
      } else {
         return spr_u2507__u203B__uFEFF__u2014_/* $VF was: spr┇※﻿— */(aobject, i, j, object, comparator);
      }
   }

   public static String spr_u2532__u2523_/* $VF was: spr┲┣ */(byte[] abyte, int i, int j) {
      StringBuilder stringbuilder = new StringBuilder();
      int k = j;

      while (k > 0) {
         char c0;
         StringBuilder stringbuilder1;
         if (Character.isISOControl(c0 = (char)abyte[i])) {
            c0 = '.';
            stringbuilder1 = stringbuilder;
         } else {
            if (c0 > 127) {
               c0 = (char)(c0 + 1168);
            }

            stringbuilder1 = stringbuilder;
         }

         stringbuilder1.append(c0);
         k = --j;
         i++;
      }

      return stringbuilder.toString();
   }

   public static void spr_u251A__u2042__uFEFF__u2014_/* $VF was: spr┚⁂﻿— */(byte[] abyte, int i, int j) {
      if (abyte == null) {
         throw new sprkyja("array");
      }

      if (i >= 0 && j >= 0) {
         if (abyte.length - i < j) {
            throw new sprawja("length");
         }

         int k = i;
         int l = i + j - 1;

         for (int i1 = k; i1 < l; i1 = k) {
            byte b0 = abyte[k];
            abyte[k] = abyte[l];
            k++;
            abyte[l] = b0;
            l--;
         }
      } else {
         throw new sprawja(i < 0 ? "index" : "length");
      }
   }

   public static Object[] spr_u253D__u2042__uFEFF__u2014_/* $VF was: spr┽⁂﻿— */(sprvfia sprvfia, int i, int j) {
      throw new sprrdia();
   }

   public static void spr_u3180__u2042__uFEFF__u2014_/* $VF was: sprㆀ⁂﻿— */(char[] achar, int i, int j) {
      Arrays.fill(achar, i, i + j, '\u0000');
   }

   public static void spr_u2449__u2042__uFEFF__u2014_/* $VF was: spr⑉⁂﻿— */(Object[] aobject, int i, int j) {
      Arrays.fill(aobject, i, i + j, null);
   }

   public static void spr_u25D1__u2042__uFEFF__u2014_/* $VF was: spr◑⁂﻿— */(boolean[] aboolean, int i, int j) {
      Arrays.fill(aboolean, i, i + j, false);
   }

   public static short[] spr_u322F__u20E0__u2449_/* $VF was: spr㈯⃠⑉ */(byte[] abyte) {
      short[] ashort1 = new short[abyte.length];
      short short1 = 1;
      short[] ashort = ashort1;

      int i;
      for (int j = i = 0; j < abyte.length; j = i) {
         int k = i;
         short1 = (short)(abyte[i] & 0xFF);
         i++;
         ashort[k] = short1;
      }

      return ashort;
   }

   public static int spr_u00B6__u203B__uFEFF__u2014_/* $VF was: spr¶※﻿— */(Object object) {
      int i = 0;

      Class oclass;
      for (Class oclass1 = oclass = object.getClass(); oclass1.isArray(); oclass = oclass1) {
         oclass1 = oclass.getComponentType();
         i++;
      }

      return i;
   }

   public static void spr_u257B__u2042__uFEFF__u2014_/* $VF was: spr╻⁂﻿— */(short[] ashort, int i, int j) {
      Arrays.fill(ashort, i, i + j, (short)0);
   }

   public static void spr_u2595__u2042__uFEFF__u2014_/* $VF was: spr▕⁂﻿— */(float[] afloat, int i, int j) {
      if (afloat == null) {
         throw new sprkyja("array");
      }

      if (i >= 0 && j >= 0) {
         if (afloat.length - i < j) {
            throw new sprawja("length");
         }

         int k = i;
         int l = i + j - 1;

         for (int i1 = k; i1 < l; i1 = k) {
            float f = afloat[k];
            afloat[k] = afloat[l];
            k++;
            afloat[l] = f;
            l--;
         }
      } else {
         throw new sprawja(i < 0 ? "index" : "length");
      }
   }

   public static void spr_u233A__u2042__uFEFF__u2014_/* $VF was: spr⌺⁂﻿— */(String[] astring) {
      Arrays.sort(astring);
   }

   public static String spr_u2534__u2042__uFEFF__u2014_/* $VF was: spr┴⁂﻿— */(float[] afloat, int i, int j) {
      StringBuilder stringbuilder = new StringBuilder("[");

      for (int k = j; k > 0; k = --j) {
         StringBuilder stringbuilder1 = new StringBuilder().append(afloat[i]);
         String s = sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("'x");
         i++;
         stringbuilder.append(stringbuilder1.append(s).toString());
      }

      return stringbuilder.append("]").toString();
   }

   public static byte[] spr_u251B__u244A_/* $VF was: spr┛⑊ */(short[] ashort) {
      byte[] abyte1 = new byte[ashort.length];
      byte b0 = 1;
      byte[] abyte = abyte1;

      int i;
      for (int j = i = 0; j < abyte.length; j = i) {
         int k = i;
         b0 = (byte)(ashort[i] & 0xFF);
         i++;
         abyte[k] = b0;
      }

      return abyte;
   }

   public static int spr_u2153__u2042__uFEFF__u2014_/* $VF was: spr⅓⁂﻿— */(int[] aint, int i, int j, int k) {
      if (aint == null) {
         throw new sprkyja("array");
      }

      if (aint.length == 0) {
         return -1;
      }

      if (j >= 0 && j < aint.length) {
         if (k >= 0 && k <= j + 1) {
            int l = j - k + 1;

            int i1;
            for (int j1 = i1 = j; j1 >= l; j1 = --i1) {
               if (i == aint[i1]) {
                  return i1;
               }
            }

            return -1;
         } else {
            throw new sprawja("count");
         }
      } else {
         throw new sprawja(sprsdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012s\u0000u\u0015N\u000fc\u0004\u007f"));
      }
   }

   public static void spr_u252B__u2042__uFEFF__u2014_/* $VF was: spr┫⁂﻿— */(String[] astring, Comparator comparator) {
      Arrays.sort(astring, comparator);
   }

   public static void spr_u2247__u2042__uFEFF__u2014_/* $VF was: spr≇⁂﻿— */(boolean[] aboolean, int i, int j) {
      if (aboolean == null) {
         throw new sprkyja("array");
      }

      if (i >= 0 && j >= 0) {
         if (aboolean.length - i < j) {
            throw new sprawja("length");
         }

         int k = i;
         int l = i + j - 1;

         for (int i1 = k; i1 < l; i1 = k) {
            boolean flag = aboolean[k];
            aboolean[k] = aboolean[l];
            k++;
            aboolean[l] = flag;
            l--;
         }
      } else {
         throw new sprawja(i < 0 ? "index" : "length");
      }
   }

   public static void spr_u232E__u2042__uFEFF__u2014_/* $VF was: spr⌮⁂﻿— */(Object[] aobject, Comparator comparator) {
      Arrays.sort(aobject, comparator);
   }

   public static Object[] spr_u2328__u2042__uFEFF__u2014_/* $VF was: spr⌨⁂﻿— */(sprvfia sprvfia, int... aint) {
      throw new sprrdia();
   }

   public static void spr_u2557__u222C_/* $VF was: spr╗∬ */(byte[] abyte, int i, int j, byte k) {
      Arrays.fill(abyte, i, i + j, (byte)k);
   }

   public static <T> T[][] spr_u2514__u2042__uFEFF__u2014_/* $VF was: spr└⁂﻿— */(Class<T> oclass, int i, int j) {
      int[] aint = new int[2];
      boolean flag = true;
      aint[0] = i;
      aint[1] = j;
      Object[][] aobject = (Object[][])Array.newInstance(oclass, aint);

      int k;
      int l;
      for (int j1 = k = 0; j1 < i; j1 = ++k) {
         for (int i1 = l = 0; i1 < j; i1 = l) {
            Object object = null;

            try {
               object = oclass.newInstance();
            } catch (Exception exception) {
               throw new RuntimeException(exception);
            }

            aobject[k][l++] = object;
         }
      }

      return (T[][])aobject;
   }

   public static void spr_u232E__u203B__uFEFF__u2014_/* $VF was: spr⌮※﻿— */(Object object, Object object1, int i) {
      if (object == null) {
         throw new sprdmia();
      }

      Array.set(object, i, object1);
   }

   public static Object spr_u25A4__u2042__uFEFF__u2014_/* $VF was: spr▤⁂﻿— */(Object object) {
      if (object instanceof int[]) {
         return ((int[])object).clone();
      } else if (object instanceof Object[]) {
         return ((Object[])object).clone();
      } else if (object instanceof byte[]) {
         return ((byte[])object).clone();
      } else if (object instanceof char[]) {
         return ((char[])object).clone();
      } else if (object instanceof short[]) {
         return ((short[])object).clone();
      } else if (object instanceof long[]) {
         return ((long[])object).clone();
      } else if (object instanceof float[]) {
         return ((float[])object).clone();
      } else {
         return object instanceof double[] ? ((double[])object).clone() : null;
      }
   }

   public static void spr_u2589__u201D__uFEFF__u2014_/* $VF was: spr▉”﻿— */(long[] along, int i, int j) {
      Arrays.fill(along, i, i + j, 0L);
   }

   public static void spr_u222D__u201D_/* $VF was: spr∭” */(byte[] abyte) {
      spr_u251A__u2042__uFEFF__u2014_/* $VF was: spr┚⁂﻿— */(abyte, 0, abyte.length);
   }

   public static String spr_u251B__u252B_/* $VF was: spr┛┫ */(byte[] abyte, int i, int j) {
      StringBuilder stringbuilder = new StringBuilder();

      for (int k = j; k > 0; k = --j) {
         String s = sprmija.spr_u2506__u21C7__uFEFF__u2014_/* $VF was: spr┆⇇﻿— */(abyte[i] & 255, "x2");
         i++;
         stringbuilder.append(s).append(" ");
      }

      return stringbuilder.toString();
   }

   public static void spr_u232B__u203B__uFEFF__u2014_/* $VF was: spr⌫※﻿— */(int[] aint, int i, int j) {
      if (aint == null) {
         throw new sprkyja("array");
      }

      if (i >= 0 && j >= 0) {
         if (aint.length - i < j) {
            throw new sprawja("length");
         }

         int k = i;
         int l = i + j - 1;

         for (int j1 = k; j1 < l; j1 = k) {
            int i1 = aint[k];
            aint[k] = aint[l];
            k++;
            aint[l] = i1;
            l--;
         }
      } else {
         throw new sprawja(i < 0 ? "index" : "length");
      }
   }

   public static void spr_u2532__u201D__uFEFF__u2014_/* $VF was: spr┲”﻿— */(int[] aint, int i, int j) {
      Arrays.fill(aint, i, i + j, 0);
   }

   public static int spr_u222D__u2042__uFEFF__u2014_/* $VF was: spr∭⁂﻿— */(int[] aint, int i) {
      return spr_u2585__u2042__uFEFF__u2014_/* $VF was: spr▅⁂﻿— */(aint, i, 0, aint.length);
   }

   public static void spr_u251B__u2042__uFEFF__u2014_/* $VF was: spr┛⁂﻿— */(Object object, int i, Object object1, int j, int k) {
      if (object1 == null) {
         throw new sprkyja(sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("x=o,"));
      }

      if (!spr_u215E__u2042__uFEFF__u2014_/* $VF was: spr⅞⁂﻿— */(object) || !spr_u215E__u2042__uFEFF__u2014_/* $VF was: spr⅞⁂﻿— */(object1)) {
         if (object.getClass().getComponentType() != object1.getClass().getComponentType()
            && object.getClass().getComponentType() != Object.class
            && object1.getClass().getComponentType() != Object.class) {
            throw new sprkfja(object.getClass().getComponentType() + sprsdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("A&\\'") + object1.getClass().getComponentType());
         }

         if (!spryhea.class.isAssignableFrom(object.getClass().getComponentType())) {
            System.arraycopy(object, i, object1, j, k);
         } else {
            Object[] aobject1 = new Object[k];
            boolean flag = true;
            Object[] aobject = aobject1;

            int l;
            for (int i1 = l = 0; i1 < k; i1 = l) {
               int j1 = l;
               Object object2 = Array.get(object, i + l);
               l++;
               Array.set(aobject, j1, ((spryhea)object2).spr_u215C__u2530_/* $VF was: spr⅜┰ */());
            }

            System.arraycopy(aobject, 0, object1, j, k);
         }
      }
   }

   public static void spr_u2592__u2042__uFEFF__u2014_/* $VF was: spr▒⁂﻿— */(byte[] abyte, int i, int j) {
      Arrays.sort(abyte, i, i + j);
   }

   public static int spr_u2585__u2042__uFEFF__u2014_/* $VF was: spr▅⁂﻿— */(int[] aint, int i, int j, int k) {
      if (aint == null) {
         throw new NullPointerException("array");
      }

      if (j >= 0 && j <= aint.length) {
         int l = j + k;
         if (k >= 0 && l <= aint.length) {
            int i1;
            for (int j1 = i1 = j; j1 < l; j1 = ++i1) {
               if (i == aint[i1]) {
                  return i1;
               }
            }

            return -1;
         } else {
            throw new sprawja("count");
         }
      } else {
         throw new sprawja(sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("o,}*h\u0011r<y "));
      }
   }

   public static void spr_u222F__u203B__uFEFF__u2014_/* $VF was: spr∯※﻿— */(Object[] aobject, int i, int j) {
      if (aobject == null) {
         throw new sprkyja("array");
      }

      if (i >= 0 && j >= 0) {
         if (aobject.length - i < j) {
            throw new sprawja("length");
         }

         int k = i;
         int l = i + j - 1;

         for (int i1 = k; i1 < l; i1 = k) {
            Object object = aobject[k];
            aobject[k] = aobject[l];
            k++;
            aobject[l] = object;
            l--;
         }
      } else {
         throw new sprawja(i < 0 ? "index" : "length");
      }
   }

   public static int spr_u2507__u203B__uFEFF__u2014_/* $VF was: spr┇※﻿— */(Object[] aobject, int i, int j, Object object, Comparator comparator) {
      if (comparator == null) {
         comparator = sprhzja.spr_u203C_;
      }

      int k = i;
      int l = i + j - 1;
      int i1 = 0;

      while (k <= l) {
         int j1 = k + (l - k) / 2;
         Object object1 = aobject[j1];

         try {
            i1 = comparator.compare(object1, object);
         } catch (Exception exception) {
            throw new spreica(sprsdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("q\u0000k\u0014bAn\u0012'\u000fh\u0015'\u000eaAs\tbAt\u0000j\u0004'\u0015~\u0011b"), exception);
         }

         if (i1 == 0) {
            return j1;
         }

         if (i1 > 0) {
            l = j1 - 1;
         } else {
            k = j1 + 1;
         }
      }

      return ~k;
   }

   public static int spr_u2523__u2042__uFEFF__u2014_/* $VF was: spr┣⁂﻿— */(byte[] abyte, byte i, int j, int k) {
      if (abyte == null) {
         throw new sprkyja("array");
      }

      if (j >= 0 && j <= abyte.length) {
         int l = j + k;
         if (k >= 0 && l <= abyte.length) {
            int i1;
            for (int j1 = i1 = j; j1 < l; j1 = ++i1) {
               if (i == abyte[i1]) {
                  return i1;
               }
            }

            return -1;
         } else {
            throw new sprawja("count");
         }
      } else {
         throw new sprawja(sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("o,}*h\u0011r<y "));
      }
   }

   public static int spr_u222D__u203B__uFEFF__u2014_/* $VF was: spr∭※﻿— */(Object[] aobject, int i, int j, Object object) {
      if (aobject == null) {
         throw new sprkyja("array");
      } else if (spr_u00B6__u203B__uFEFF__u2014_/* $VF was: spr¶※﻿— */(aobject) > 1) {
         throw new sprbhia(
            sprsdz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "H\u000fk\u0018'\u0012n\u000f`\rbAc\bj\u0004i\u0012n\u000eiAf\u0013u\u0000~\u0012'\u0000u\u0004'\u0012r\u0011w\u000eu\u0015b\u0005)"
            )
         );
      } else if (i < spr_u2158__u2042__uFEFF__u2014_/* $VF was: spr⅘⁂﻿— */(aobject, 0)) {
         throw new sprawja("index", sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("u6x=dxu+<4y+oxh0}6<,t=<4s/y*<:s-r<<7zx}*n9ev"));
      } else if (j < 0) {
         throw new sprawja("length", sprsdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u0000k\u0014bAo\u0000tAs\u000e'\u0003bA9\\'Q)"));
      } else if (i > spr_u2158__u2042__uFEFF__u2014_/* $VF was: spr⅘⁂﻿— */(aobject, 0) + spr_u233B__u2042__uFEFF__u2014_/* $VF was: spr⌻⁂﻿— */(aobject, 0) - j) {
         throw new sprquha(sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("1r<y <9r<<4y6{,txx7<6s,<+l=\u007f1z!<9<.}4u<<*}6{=<1rx}*n9ev"));
      } else if (aobject.length == 0) {
         return -1;
      } else if (object != null && !(object instanceof Comparable)) {
         throw new sprquha(sprsdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017f\rr\u0004'\u0005h\u0004tAi\u000esAt\u0014w\u0011h\u0013sAN\"h\fw\u0000u\u0000e\rb"));
      } else {
         return spr_u2507__u203B__uFEFF__u2014_/* $VF was: spr┇※﻿— */(aobject, i, j, object, null);
      }
   }


   private static boolean spr_u215E__u2042__uFEFF__u2014_(Object object) {
      if (object == null) {
         return true;
      }
      int i = 0;
      while (i < java.lang.reflect.Array.getLength(object)) {
         if (java.lang.reflect.Array.get(object, i) != null) {
            return false;
         }
         i++;
      }
      return true;
   }
}
