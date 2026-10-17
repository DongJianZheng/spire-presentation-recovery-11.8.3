package com.spire.presentation.packages;

import java.lang.reflect.Array;
import java.util.Comparator;

@sprrsa
public abstract class sprvvja implements sprkq, sprww, sprvz, sproq {

   private sprvvja() {
      super();
      return;
   }


   private static sprjdka spr_u2534__u2449__uFEFF__u2014_(Object value, int rank, boolean flag) {
      if (value == null) return null;
      if (rank < 1) throw new sprquha("rank");
      return rank == 1 ? new sprzdka(value, flag, null) : new sprewja(value, rank, flag, null);
   }

   private static boolean spr_u2508__u2449__uFEFF__u2014_(sprvvja a, int ai, sprvvja b, int bi, int len) {
      if (sprwgga.spr_u222E__u203B__uFEFF__u2014_(sprmcka.spr_u2557__u2449__uFEFF__u2014_(a.spr_u2588__u2446__uFEFF__u2014_()), sprmcka.spr_u2557__u2449__uFEFF__u2014_(b.spr_u2588__u2446__uFEFF__u2014_()))) {
         System.arraycopy(a.spr_u2501__u244A__uFEFF__u2014_(), ai, b.spr_u2501__u244A__uFEFF__u2014_(), bi, len);
         return true;
      }
      return false;
   }

   private static boolean spr_u2476__u251F_(int a, int b, int len) { return a < b && a + len > b || b < a && b + len > a; }

   private static void spr_u2590__u2447__uFEFF__u2014_(sprvvja a, int ai, sprvvja b, int bi, int len, boolean clone) {
      try {
         for (int n = 0; n < len; n++) {
            Object value = a.spr_u2440__u2449__uFEFF__u2014_(ai + n);
            if (clone) value = ((spryhea)value).spr_u215C__u2530_();
            b.spr_u253A__u2449__uFEFF__u2014_(value, bi + n);
         }
      } catch (Exception e) {
         Class<?> left = sprmcka.spr_u2557__u2449__uFEFF__u2014_(a.spr_u2588__u2446__uFEFF__u2014_());
         if (left.equals(Object.class)) throw new sprkfja();
         throw new sprzzja(sprraia.spr_u215C__u2031__uFEFF__u2014_("array copy", new Object[]{left, sprmcka.spr_u2557__u2449__uFEFF__u2014_(b.spr_u2588__u2446__uFEFF__u2014_())}));
      }
   }

   private static Object spr_u2536__u2449__uFEFF__u2014_(sprayfa type, Object array, int index) {
      try { return type.spr_u25A0__u2042__uFEFF__u2014_(array, index); }
      catch (ArrayIndexOutOfBoundsException e) { throw new sprdeja("index", e); }
   }

   private static void spr_u2019__u244A__uFEFF__u2014_(sprayfa type, Object array, int index, Object value) {
      try { type.spr_u2512__u2042__uFEFF__u2014_(array, index, value); }
      catch (ArrayIndexOutOfBoundsException e) { throw new sprawja("index", e); }
      catch (ArrayStoreException e) { throw new sprkfja(e.getMessage()); }
   }

   private static <TKey,TValue> void spr_u2156__u2446__uFEFF__u2014_(TKey[] keys, TValue[] values, int lo, int hi, Comparator<TKey> cmp) {
      int i = lo, j = hi, mid = (lo + hi) / 2; TKey pivot = keys[mid];
      do {
         while (cmp.compare(keys[i], pivot) < 0) i++;
         while (cmp.compare(keys[j], pivot) > 0) j--;
         if (i <= j) { TKey k = keys[i]; keys[i] = keys[j]; keys[j] = k; if (values != null) { TValue v=values[i]; values[i]=values[j]; values[j]=v; } i++; j--; }
      } while (i <= j);
      if (lo < j) spr_u2156__u2446__uFEFF__u2014_(keys, values, lo, j, cmp);
      if (i < hi) spr_u2156__u2446__uFEFF__u2014_(keys, values, i, hi, cmp);
   }

   private static sprvvja spr_u2158__u2446__uFEFF__u2014_(sprvfia type, int[] dims, int[] ignored) {
      if (ignored != null) throw new sprrdia("bounds");
      if (dims == null) throw new sprkyja("length");
      if (dims.length < 1 || dims.length > 32) throw new sprquha("dimensions");
      for (int d : dims) if (d < 0) throw new sprawja("dimension");
      int rank = 0; Class<?> c = type.spr_u21C7__u2503_().getComponentType(); while (c != null) { rank++; c = c.getComponentType(); }
      Object array = dims.length > 1 ? Array.newInstance(type.spr_u21C7__u2503_(), dims) : Array.newInstance(type.spr_u21C7__u2503_(), dims[0]);
      sprvvja result = spr_uFE3B__u2449__uFEFF__u2014_(array, dims.length, rank > 0); result.spr_u250A__u2018_(); return result;
   }

   public static void spr_u21AE__u244A__uFEFF__u2014_(sprvvja value, int i, int j) { value.spr_u2521__u2449__uFEFF__u2014_(j, i); }

   static Object spr_u2529__u2447__uFEFF__u2014_(sprayfa type, Object array, int index) { return type.spr_u25A0__u2042__uFEFF__u2014_(array, index); }
   static void spr_u258A__u2447__uFEFF__u2014_(sprayfa type, Object array, int index, Object value) { type.spr_u2512__u2042__uFEFF__u2014_(array, index, value); }

   private static void spr_u2158__u2447__uFEFF__u2014_(Object[] keys, Object[] values, Comparator cmp, int lo, int hi) {
      int i=lo,j=hi; Object pivot=keys[(lo+hi)/2];
      while(i<=j){while(cmp.compare(keys[i],pivot)<0)i++;while(cmp.compare(keys[j],pivot)>0)j--;if(i<=j){Object t=keys[i];keys[i]=keys[j];keys[j]=t;if(values!=null){t=values[i];values[i]=values[j];values[j]=t;}i++;j--;}}
      if(lo<j)spr_u2158__u2447__uFEFF__u2014_(keys,values,cmp,lo,j);if(i<hi)spr_u2158__u2447__uFEFF__u2014_(keys,values,cmp,i,hi);
   }

   private static <T> void spr_u2023__u244A__uFEFF__u2014_(sprvvja a, sprvvja b, Comparator cmp, int lo, int hi) {
      int i=lo,j=hi; Object pivot=a.spr_u2557__u2018_( (lo+hi)/2 );
      while(i<=j){while(cmp.compare(a.spr_u2557__u2018_(i),pivot)<0)i++;while(cmp.compare(a.spr_u2557__u2018_(j),pivot)>0)j--;if(i<=j){Object x=a.spr_u2557__u2018_(i);a.spr_u2521__u2449__uFEFF__u2014_(a.spr_u2557__u2018_(j),i);a.spr_u2521__u2449__uFEFF__u2014_(x,j);i++;j--;}}
      if(lo<j)spr_u2023__u244A__uFEFF__u2014_(a,b,cmp,lo,j);if(i<hi)spr_u2023__u244A__uFEFF__u2014_(a,b,cmp,i,hi);
   }
   public void spr_u2159__u2447__uFEFF__u2014_/* $VF was: spr⅙⑇﻿— */(Object object, long i) {
      if (i >= 0L && i <= 2147483647L) {
         this.spr_u2521__u2449__uFEFF__u2014_/* $VF was: spr┡⑉﻿— */(object, (int)i);
      } else {
         throw new sprawja("index", sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003s9g028g&fup02k/u\"us;vu.h2\u001c|!!g<\u0018s-D4~ w{"));
      }
   }

   public static sprvvja spr_uFE3B__u2449__uFEFF__u2014_/* $VF was: spr︻⑉﻿— */(Object object, int i, boolean j) {
      return spr_u2534__u2449__uFEFF__u2014_/* $VF was: spr┴⑉﻿— */(object, i, (boolean)j);
   }

   public void spr_u252A__u2449__uFEFF__u2014_/* $VF was: spr┪⑉﻿— */(Object object, long i, long j, long k) {
      if (i < 0L || i > 2147483647L) {
         throw new sprawja(
            sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */(".b#i?="), sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003s9g028g&fup02k/u\"us;vu.h2\u001c|!!g<\u0018s-D4~ w{")
         );
      }

      if (j < 0L || j > 2147483647L) {
         throw new sprawja(
            sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */(".b#i?>"), sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003s9g028g&fup02k/u\"us;vu.h2\u001c|!!g<\u0018s-D4~ w{")
         );
      }

      if (k >= 0L && k <= 2147483647L) {
         int[] aint1 = new int[3];
         boolean flag = true;
         aint1[0] = (int)i;
         aint1[1] = (int)j;
         aint1[2] = (int)k;
         int[] aint = aint1;
         this.spr_u222B__u2447__uFEFF__u2014_/* $VF was: spr∫⑇﻿— */(object, aint);
      } else {
         throw new sprawja(
            sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */(".b#i??"), sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003s9g028g&fup02k/u\"us;vu.h2\u001c|!!g<\u0018s-D4~ w{")
         );
      }
   }

   public static void spr_u2446__u2449__uFEFF__u2014_/* $VF was: spr⑆⑉﻿— */(sprvvja sprvvja, Comparator comparator) {
      if (sprvvja == null) {
         throw new sprkyja("array");
      }

      spr_u215B__u2447__uFEFF__u2014_/* $VF was: spr⅛⑇﻿— */(sprvvja, null, sprvvja.spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(0), sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */(), comparator);
   }

      public static void spr_u2501__u2449__uFEFF__u2014_(com.spire.presentation.packages.sprvvja arg0, long arg1, com.spire.presentation.packages.sprvvja arg2, long arg3, long arg4) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue3 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprlwz.spr_u2156__u201C_((java.lang.String)(("\u007f(y5o\"M5~&u"))))));
         throw recoveredValue3;
      }
      if (!(arg2 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue7 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprlfo.spr_u2156__u201C_((java.lang.String)(("v0a!{;s!{:|\u0014`'s,"))))));
         throw recoveredValue7;
      }
      int recoveredValue8 = (arg1 > -2147483648L ? 1 : arg1 == -2147483648L ? 0 : -1);
      if (recoveredValue8 < 0) {
         com.spire.presentation.packages.sprawja recoveredValue14 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprlwz.spr_u2156__u201C_((java.lang.String)(("\u007f(y5o\"E)h\"t"))))), (java.lang.String)((com.spire.presentation.packages.sprlfo.spr_u2156__u201C_((java.lang.String)(("\u0018g&fup02<|uf=wu[;ff u`4|2w{"))))));
         throw recoveredValue14;
      } else {
         int recoveredValue15 = (arg1 > 2147483647L ? 1 : arg1 == 2147483647L ? 0 : -1);
         if (!(recoveredValue15 <= 0)) {
            com.spire.presentation.packages.sprawja recoveredValue21 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprlwz.spr_u2156__u201C_((java.lang.String)(("\u007f(y5o\"E)h\"t"))))), (java.lang.String)((com.spire.presentation.packages.sprlfo.spr_u2156__u201C_((java.lang.String)(("\u0018g&fup02<|uf=wu[;ff u`4|2w{"))))));
            throw recoveredValue21;
         }
         int recoveredValue22 = (arg3 > -2147483648L ? 1 : arg3 == -2147483648L ? 0 : -1);
         if (recoveredValue22 < 0) {
            com.spire.presentation.packages.sprawja recoveredValue28 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprlwz.spr_u2156__u201C_((java.lang.String)(("#i4x.b&x.c)E)h\"t"))))), (java.lang.String)((com.spire.presentation.packages.sprlfo.spr_u2156__u201C_((java.lang.String)(("\u0018g&fup02<|uf=wu[;ff u`4|2w{"))))));
            throw recoveredValue28;
         } else {
            int recoveredValue29 = (arg3 > 2147483647L ? 1 : arg3 == 2147483647L ? 0 : -1);
            if (!(recoveredValue29 <= 0)) {
               com.spire.presentation.packages.sprawja recoveredValue35 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprlwz.spr_u2156__u201C_((java.lang.String)(("#i4x.b&x.c)E)h\"t"))))), (java.lang.String)((com.spire.presentation.packages.sprlfo.spr_u2156__u201C_((java.lang.String)(("\u0018g&fup02<|uf=wu[;ff u`4|2w{"))))));
               throw recoveredValue35;
            }
            int recoveredValue36 = (arg4 > 0L ? 1 : arg4 == 0L ? 0 : -1);
            if (recoveredValue36 < 0) {
               com.spire.presentation.packages.sprawja recoveredValue41 = new com.spire.presentation.packages.sprawja((java.lang.String)(("length")), (java.lang.String)((com.spire.presentation.packages.sprlwz.spr_u2156__u201C_((java.lang.String)(("Z&`2iga2\u007f3,%ig2z,w,&b#,{1gE)xt>iA&t\u0011m+y\"\""))))));
               throw recoveredValue41;
            } else {
               int recoveredValue42 = (arg4 > 2147483647L ? 1 : arg4 == 2147483647L ? 0 : -1);
               if (!(recoveredValue42 <= 0)) {
                  com.spire.presentation.packages.sprawja recoveredValue47 = new com.spire.presentation.packages.sprawja((java.lang.String)(("length")), (java.lang.String)((com.spire.presentation.packages.sprlwz.spr_u2156__u201C_((java.lang.String)(("Z&`2iga2\u007f3,%ig2z,w,&b#,{1gE)xt>iA&t\u0011m+y\"\""))))));
                  throw recoveredValue47;
               }
               int recoveredValue48 = (int)(arg1);
               int recoveredValue49 = (int)(arg3);
               int recoveredValue50 = (int)(arg4);
               com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg0), (int)(recoveredValue48), (com.spire.presentation.packages.sprvvja)(arg2), (int)(recoveredValue49), (int)(recoveredValue50));
               return;
            }
         }
      }
   }


   @Override
   public void removeAt(int i) {
      throw new sprmmia(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016}9~0q!{:|ue4au}32423{-w12&{/w{"));
   }

   public int spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() {
      return sprmcka.spr_u2156__u2449__uFEFF__u2014_/* $VF was: spr⅖⑉﻿— */(this.spr_u2588__u2446__uFEFF__u2014_/* $VF was: spr█⑆﻿— */());
   }

   public static <T> void spr_u21A0__u2449__uFEFF__u2014_/* $VF was: spr↠⑉﻿— */(T[][] aobject, int i) {
      if (i < 0) {
         throw new sprawja(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("B(bjb\"k&x.z\",)y*n\"~g~\"}2e5i#\""));
      }

      if (aobject[0] == null) {
         sprvvja sprvvja = spr_u232D__u2042__uFEFF__u2014_/* $VF was: spr⌭⁂﻿— */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(aobject.getClass().getComponentType().getComponentType()), i);
         aobject[0] = (T[])spr_u3028__u2449__uFEFF__u2014_/* $VF was: spr〨⑉﻿— */(sprvvja);
      } else {
         int j;
         if ((j = aobject[0].length) != i) {
            int k = 0;

            Class oclass;
            for (Class oclass1 = oclass = aobject[0].getClass().getComponentType(); oclass1 != null; oclass = oclass1) {
               oclass1 = oclass.getComponentType();
               k++;
            }

            sprvvja sprvvjax = spr_u232D__u2042__uFEFF__u2014_/* $VF was: spr⌭⁂﻿— */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(aobject[0].getClass().getComponentType()), i);
            if (j != 0) {
               spr_u2508__u2449__uFEFF__u2014_/* $VF was: spr┈⑉﻿— */(spr_uFE3B__u2449__uFEFF__u2014_/* $VF was: spr︻⑉﻿— */(aobject[0], 1, k > 0), 0, sprvvjax, 0, sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(i, j));
            }

            aobject[0] = (T[])spr_u3028__u2449__uFEFF__u2014_/* $VF was: spr〨⑉﻿— */(sprvvjax);
         }
      }
   }

   public static sprvvja spr_u232D__u2042__uFEFF__u2014_/* $VF was: spr⌭⁂﻿— */(sprvfia sprvfia, int i) {
      int[] aint1 = new int[1];
      boolean flag = true;
      aint1[0] = i;
      int[] aint = aint1;
      return spr_u2328__u2042__uFEFF__u2014_/* $VF was: spr⌨⁂﻿— */(sprvfia, aint);
   }

   public static int spr_u2504__u244A__uFEFF__u2014_/* $VF was: spr┄⑊﻿— */(sprvvja sprvvja, Object object) {
      if (sprvvja == null) {
         throw new sprkyja("array");
      } else if (object == null) {
         return -1;
      } else if (sprvvja.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() > 1) {
         throw new sprbhia(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a|9kua<|2~021{8w;a<};24`'s,aus'wua b%}'f0v{"));
      } else if (sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */() == 0) {
         return -1;
      } else if (!(object instanceof Comparable)) {
         throw new spreica(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001m.`\"hgx(,$c*|&~\",3{(,\"`\"a\"b3\u007fge),3d\",&~5m>\""));
      } else {
         return spr_u258E__u2449__uFEFF__u2014_/* $VF was: spr▎⑉﻿— */(sprvvja, sprvvja.spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(0), sprvvja.spr_u2018__u250A_/* $VF was: spr‘┊ */(0), object, null);
      }
   }

   public Object spr_u222E__u2449__uFEFF__u2014_/* $VF was: spr∮⑉﻿— */(long i, long j, long k) {
      if (i < 0L || i > 2147483647L) {
         throw new sprawja(
            sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("{;v0jd"), sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z&`2iga2\u007f3,%ig2z,w,&b#,{1gE)xt>iA&t\u0011m+y\"\"")
         );
      } else if (j < 0L || j > 2147483647L) {
         throw new sprawja(
            sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("{;v0jg"), sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z&`2iga2\u007f3,%ig2z,w,&b#,{1gE)xt>iA&t\u0011m+y\"\"")
         );
      } else if (k >= 0L && k <= 2147483647L) {
         return this.spr_u215C__u2446__uFEFF__u2014_/* $VF was: spr⅜⑆﻿— */((int)i, (int)j, (int)k);
      } else {
         throw new sprawja(
            sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("{;v0jf"), sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z&`2iga2\u007f3,%ig2z,w,&b#,{1gE)xt>iA&t\u0011m+y\"\"")
         );
      }
   }

   public static <T> int spr_u3004__u2449__uFEFF__u2014_/* $VF was: spr〄⑉﻿— */(T[] aobject, T object, int i) {
      if (aobject == null) {
         throw new sprkyja("array");
      } else {
         return spr_u25D0__u2042__uFEFF__u2014_/* $VF was: spr◐⁂﻿— */(aobject, object, i, spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject).spr_u2031__u2013_/* $VF was: spr‱– */() - i);
      }
   }

   public static <T> void spr_u232E__u2042__uFEFF__u2014_/* $VF was: spr⌮⁂﻿— */(T[] aobject, Comparator<T> comparator) {
      if (aobject == null) {
         throw new sprkyja("array");
      }

      spr_u203B__u244A__uFEFF__u2014_/* $VF was: spr※⑊﻿— */(aobject, 0, aobject.length, comparator);
   }

   public static <T> void spr_u00B6__u244A__uFEFF__u2014_/* $VF was: spr¶⑊﻿— */(sprvvja sprvvja, int i, sprvvja sprvvja2, int j, int k, sprldka<T> sprldka) {
      if (sprvvja == null) {
         throw new sprkyja(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("&} `6w\u0014`'s,"));
      }

      if (sprvvja == null) {
         throw new sprkyja(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("#i4x.b&x.c)M5~&u"));
      }

      if (k < 0) {
         throw new sprawja("length", sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b};?;w2s!{#wu| \u007f7w'2'w$g<`0v{"));
      }

      if (i < 0) {
         throw new sprawja(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f(y5o\"E)h\"t"), sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b};?;w2s!{#wu| \u007f7w'2'w$g<`0v{"));
      }

      if (j < 0) {
         throw new sprawja(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("#i4x.b&x.c)E)h\"t"), sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b};?;w2s!{#wu| \u007f7w'2'w$g<`0v{"));
      }

      if (i > sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */() - k) {
         throw new sprquha("length");
      }

      if (j > sprvvja2.spr_u2031__u2013_/* $VF was: spr‱– */() - k) {
         String[] astring = new String[2];
         boolean flag1 = true;
         astring[0] = sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("H\"\u007f3e)m3e(bgm5~&ug{&\u007fgb(xg`(b ,\"b(y di,\u0004d\"o,,");
         astring[1] = sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("v0a![;v0jus;vu~0|2f=>us;vuf=wus'`4krau~:e0`up:g;v&");
         String s = sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
         throw new sprquha(s, sprraia.spr_u201D_);
      }

      if (sprvvja.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() != sprvvja.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */()) {
         throw new sprbhia(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006~5m>\u007fga2\u007f3,%igc!,4m*ig\u007f.v\"\""));
      }

      Class oclass = sprmcka.spr_u2557__u2449__uFEFF__u2014_/* $VF was: spr╗⑉﻿— */(sprvvja.spr_u2588__u2446__uFEFF__u2014_/* $VF was: spr█⑆﻿— */());
      Class oclass1 = sprmcka.spr_u2557__u2449__uFEFF__u2014_/* $VF was: spr╗⑉﻿— */(sprvvja.spr_u2588__u2446__uFEFF__u2014_/* $VF was: spr█⑆﻿— */());
      boolean flag;
      if ((flag = spryhea.class.isAssignableFrom(oclass))
         || sprvvja.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() != 1
         || !spr_u2508__u2449__uFEFF__u2014_/* $VF was: spr┈⑉﻿— */(sprvvja, i, sprvvja, j, k)) {
         if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(spr_u3028__u2449__uFEFF__u2014_/* $VF was: spr〨⑉﻿— */(sprvvja), spr_u3028__u2449__uFEFF__u2014_/* $VF was: spr〨⑉﻿— */(sprvvja))
            && spr_u2476__u251F_/* $VF was: spr⑶┟ */(i, j, k)) {
            sprvvja sprvvjax;
            sprvvja sprvvjaxx = sprvvjax = spr_u2510__u2449__uFEFF__u2014_/* $VF was: spr┐⑉﻿— */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(oclass).spr_u21C7__u2503_/* $VF was: spr⇇┃ */(), k, sprldka);
            spr_u2590__u2447__uFEFF__u2014_/* $VF was: spr▐⑇﻿— */(sprvvja, i, sprvvjax, 0, k, flag);
            spr_u2590__u2447__uFEFF__u2014_/* $VF was: spr▐⑇﻿— */(sprvvjaxx, 0, sprvvja, j, k, false);
         } else {
            spr_u2590__u2447__uFEFF__u2014_/* $VF was: spr▐⑇﻿— */(sprvvja, i, sprvvja, j, k, flag);
         }
      }
   }

   public static int spr_u232E__u244A__uFEFF__u2014_/* $VF was: spr⌮⑊﻿— */(sprvvja sprvvja, Object object, int i) {
      if (sprvvja == null) {
         throw new sprkyja("array");
      } else {
         return spr_u2554__u2449__uFEFF__u2014_/* $VF was: spr╔⑉﻿— */(sprvvja, object, i, sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */() - i);
      }
   }

   public void spr_u253A__u2449__uFEFF__u2014_/* $VF was: spr┺⑉﻿— */(Object object, int i) {
      throw new spreica(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("S'`4kue4au|:fusu};wxv<\u007f0|&{:|4~us'`4k{"));
   }

      public static void spr_u3181__u2449__uFEFF__u2014_(com.spire.presentation.packages.sprvvja arg0, com.spire.presentation.packages.sprvvja arg1) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue3 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprlwz.spr_u2156__u201C_((java.lang.String)((",i>\u007f"))))));
         throw recoveredValue3;
      }
      int recoveredValue4 = ((com.spire.presentation.packages.sprvvja)(arg0)).spr_u2440__u244A__uFEFF__u2014_((int)(0));
      int recoveredValue5 = ((com.spire.presentation.packages.sprvvja)(arg0)).spr_u2031__u2013_();
      com.spire.presentation.packages.sprvvja.spr_u215B__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg0), (com.spire.presentation.packages.sprvvja)(arg1), (int)(recoveredValue4), (int)(recoveredValue5), (java.util.Comparator)(null));
      return;
   }


   public static sprvvja spr_u246B__u2042__uFEFF__u2014_/* $VF was: spr⑫⁂﻿— */(sprvfia sprvfia, int[] aint, int[] aint1) {
      if (sprvfia == null) {
         throw new sprkyja(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("0~0\u007f0|!F,b0"));
      }

      if (aint == null) {
         throw new sprkyja(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\"b x/\u007f"));
      }

      if (aint1 == null) {
         throw new sprkyja(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("9}\"w'P:g;v&"));
      }

      if (sprvfia.spr_u224C__u222F__uFEFF__u2014_/* $VF was: spr≌∯﻿— */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(void.class))) {
         throw new sprmmia(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006~5m>,3u7igo&bgb(xgn\",1c.h"));
      }

      if (aint.length < 1) {
         throw new sprquha(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018g&fub'}#{1wus!29w4a!2:|02's;y{"));
      }

      if (aint.length != aint1.length) {
         throw new sprquha(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("B2a%i5,(jg`\"b x/\u007fgm)hg`({\"~\u0005c2b#\u007fga2\u007f3,*m3o/\""));
      }

      int i;
      for (int j = i = 0; j < aint1.length; j = ++i) {
         if (aint[i] < 0) {
            throw new sprawja(
               new StringBuilder().insert(0, sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("~0|2f=a\u000e")).append(i).append("]").toString(),
               sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("B(bjb\"k&x.z\",)y*n\"~g~\"}2e5i#\"")
            );
         }

         if ((long)aint1[i] + aint[i] > 2147483647L) {
            throw new sprawja(
               sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("9w;u!z&"),
               sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bi)k3dg'gn(y)hga2\u007f3,)c3,\"t$i\"hgE)xt>iA&t\u0011m+y\"\"")
            );
         }
      }

      if (aint.length > 32) {
         throw new sprxkha(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("S'`4kuz4auf:}u\u007f4|,21{8w;a<};a{"));
      } else {
         return spr_u2158__u2446__uFEFF__u2014_/* $VF was: spr⅘⑆﻿— */(sprvfia, aint, aint1);
      }
   }

   public static int spr_u2120__u2449__uFEFF__u2014_/* $VF was: spr℠⑉﻿— */(sprvvja sprvvja, Object object, int i) {
      if (sprvvja == null) {
         throw new sprkyja("array");
      } else {
         return spr_u2592__u2447__uFEFF__u2014_/* $VF was: spr▒⑇﻿— */(sprvvja, object, i, i - sprvvja.spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(0) + 1);
      }
   }

      public static void spr_u244A__u2449__uFEFF__u2014_(com.spire.presentation.packages.sprvvja arg0, com.spire.presentation.packages.sprvvja arg1, int arg2, int arg3) {
      com.spire.presentation.packages.sprvvja.spr_u215B__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg0), (com.spire.presentation.packages.sprvvja)(arg1), (int)(arg2), (int)(arg3), (java.util.Comparator)(null));
      return;
   }


   @Override
   public Object spr_u232C__u00A9_/* $VF was: spr⌬© */(int i) {
      if (i < this.spr_u2031__u2013_/* $VF was: spr‱– */() && i >= 0) {
         if (this.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() > 1) {
            throw new sprquha(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a|9kua<|2~021{8w;a<};24`'s,aus'wua b%}'f0v{"));
         } else {
            return this.spr_u2440__u2449__uFEFF__u2014_/* $VF was: spr⑀⑉﻿— */(i);
         }
      } else {
         throw new sprawja("index");
      }
   }

   @Override
   public sprtca iterator() {
      return this.spr_u253E__u2446__uFEFF__u2014_/* $VF was: spr┾⑆﻿— */(0, this.spr_u2031__u2013_/* $VF was: spr‱– */());
   }

   public static <T> int spr_u2550__u2042__uFEFF__u2014_/* $VF was: spr═⁂﻿— */(T[] aobject, T object) {
      if (aobject == null) {
         throw new sprkyja("array");
      } else {
         return spr_u2447__u203B__uFEFF__u2014_/* $VF was: spr⑇※﻿— */(aobject, 0, spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject).spr_u2031__u2013_/* $VF was: spr‱– */(), object, null);
      }
   }

   public abstract sprayfa spr_u2507__u244A__uFEFF__u2014_/* $VF was: spr┇⑊﻿— */();

   @Override
   public boolean spr_u232B__u00A9_/* $VF was: spr⌫© */() {
      return false;
   }

   public static Object spr_u3028__u2449__uFEFF__u2014_/* $VF was: spr〨⑉﻿— */(sprvvja sprvvja) {
      if (sprvvja == null) {
         throw new sprkyja(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("m5~&uge4,)y+`"));
      } else {
         return sprvvja.spr_u2501__u244A__uFEFF__u2014_/* $VF was: spr━⑊﻿— */();
      }
   }

   public Object spr_u2506__u2449__uFEFF__u2014_/* $VF was: spr┆⑉﻿— */(long i) {
      if (i >= 0L && i <= 2147483647L) {
         return this.spr_u2557__u2018_/* $VF was: spr╗‘ */((int)i);
      } else {
         throw new sprawja("index", sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003s9g028g&fup02k/u\"us;vu.h2\u001c|!!g<\u0018s-D4~ w{"));
      }
   }

      public static void spr_u2528__u2449__uFEFF__u2014_(com.spire.presentation.packages.sprvvja arg0, int arg1, com.spire.presentation.packages.sprvvja arg2, int arg3, int arg4) {
      com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg0), (int)(arg1), (com.spire.presentation.packages.sprvvja)(arg2), (int)(arg3), (int)(arg4));
      return;
   }


   public static <T> int spr_u222D__u203B__uFEFF__u2014_/* $VF was: spr∭※﻿— */(T[] aobject, int i, int j, T object) {
      return spr_u2447__u203B__uFEFF__u2014_/* $VF was: spr⑇※﻿— */(aobject, i, j, object, null);
   }

   public static sprvvja spr_u2328__u2042__uFEFF__u2014_/* $VF was: spr⌨⁂﻿— */(sprvfia sprvfia, int... aint) {
      if (sprvfia == null) {
         throw new sprkyja(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("i+i*i)x\u0013u7i"));
      } else if (aint == null) {
         throw new sprkyja(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("9w;u!z&"));
      } else if (aint.length > 32) {
         throw new sprxkha(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006~5m>,/m4,3c(,*m)ugh.a\"b4e(b4\""));
      } else {
         Object object = null;
         if (sprvfia.spr_u224C__u222F__uFEFF__u2014_/* $VF was: spr≌∯﻿— */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(void.class))) {
            throw new sprmmia(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("S'`4kuf,b026s;2;}!27wud:{1"));
         } else {
            return spr_u2158__u2446__uFEFF__u2014_/* $VF was: spr⅘⑆﻿— */(sprvfia, aint, (int[])object);
         }
      }
   }

   public static void spr_u2516__u2449__uFEFF__u2014_/* $VF was: spr┖⑉﻿— */(sprvvja sprvvja) {
      if (sprvvja == null) {
         throw new sprkyja("array");
      }

      spr_u215B__u2447__uFEFF__u2014_/* $VF was: spr⅛⑇﻿— */(sprvvja, null, sprvvja.spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(0), sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */(), null);
   }

   public int spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(int i) {
      if (i < 0) {
         throw new sprdeja(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("1{8w;a<};2<au~0a&2!z4|uh0`:"));
      } else if (i >= this.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */()) {
         throw new sprdeja(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("#e*i)\u007f.c),.\u007fgi6y&`gx(,(~gk5i&x\"~gx/m),\u0015m)g"));
      } else {
         return 0;
      }
   }

   public Object spr_u250C__u2449__uFEFF__u2014_/* $VF was: spr┌⑉﻿— */(int... aint) {
      Object object = this.spr_u2501__u244A__uFEFF__u2014_/* $VF was: spr━⑊﻿— */();
      int i = aint.length - 1;

      int j;
      for (int k = j = 0; k < i; k = j) {
         object = spr_u2536__u2449__uFEFF__u2014_/* $VF was: spr┶⑉﻿— */(sprayfa.spr_u2506__u2042__uFEFF__u2014_/* $VF was: spr┆⁂﻿— */(), object, aint[j++]);
      }

      return spr_u2536__u2449__uFEFF__u2014_/* $VF was: spr┶⑉﻿— */(this.spr_u2507__u244A__uFEFF__u2014_/* $VF was: spr┇⑊﻿— */(), object, aint[i]);
   }

   @Override
   public int indexOf(Object object) {
      if (this.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() > 1) {
         throw new sprbhia(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a|9kua<|2~021{8w;a<};24`'s,aus'wua b%}'f0v{"));
      }

      int i = this.spr_u2031__u2013_/* $VF was: spr‱– */();

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         if (sprriia.spr_u2533__u2019_/* $VF was: spr┳’ */(this.spr_u2440__u2449__uFEFF__u2014_/* $VF was: spr⑀⑉﻿— */(j), object)) {
            return j + this.spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(0);
         }
      }

      return this.spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(0) - 1;
   }

   public static int spr_u258E__u2449__uFEFF__u2014_/* $VF was: spr▎⑉﻿— */(sprvvja sprvvja, int i, int j, Object object, Comparator comparator) {
      if (comparator == null) {
         comparator = sprhzja.spr_u203C_;
      }

      int k = i;
      int l = i + j - 1;
      int i1 = 0;

      while (k <= l) {
         int j1 = k + (l - k) / 2;
         Object object1 = sprvvja.spr_u2440__u2449__uFEFF__u2014_/* $VF was: spr⑀⑉﻿— */(j1);

         try {
            i1 = comparator.compare(object1, object);
         } catch (Exception exception) {
            throw new sprquha(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("z&`2ige4,)c3,(jgx/ig\u007f&a\",3u7i"), exception);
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

   public void spr_u222D__u2449__uFEFF__u2014_/* $VF was: spr∭⑉﻿— */(Object object, long i, long j) {
      if (i < 0L || i > 2147483647L) {
         throw new sprawja(
            sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("{;v0jd"), sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z&`2iga2\u007f3,%ig2z,w,&b#,{1gE)xt>iA&t\u0011m+y\"\"")
         );
      }

      if (j >= 0L && j <= 2147483647L) {
         int[] aint1 = new int[2];
         boolean flag = true;
         aint1[0] = (int)i;
         aint1[1] = (int)j;
         int[] aint = aint1;
         this.spr_u222B__u2447__uFEFF__u2014_/* $VF was: spr∫⑇﻿— */(object, aint);
      } else {
         throw new sprawja(
            sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("{;v0jg"), sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z&`2iga2\u007f3,%ig2z,w,&b#,{1gE)xt>iA&t\u0011m+y\"\"")
         );
      }
   }

   @Override
   public void spr_u2527__u00AC_/* $VF was: spr┧¬ */(Object object) {
      throw new sprmmia(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016}9~0q!{:|ue4au}32423{-w12&{/w{"));
   }

   public static <T> void spr_u203B__u244A__uFEFF__u2014_/* $VF was: spr※⑊﻿— */(T[] aobject, int i, int j, Comparator<T> comparator) {
      if (aobject == null) {
         throw new sprkyja("array");
      }

      if (i >= 0 && j >= 0) {
         if (aobject.length - i < j) {
            throw new sprquha(
               sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "]3t&w!24|129w;u!zue0`02:g!2:tup:g;v&23}'2!z024`'s,2:`uq:g;fu{&22`0s!w'2!z4|uf=wu| \u007f7w'2:tuw9w8w;f&23`:\u007fu{;v0juf:2!z020|12:tuf=wua:g'q026}9~0q!{:|{"
               )
            );
         }

         if (j > 1) {
            if (comparator != null && comparator != sprqtq.spr_u2592__u2534_/* $VF was: spr▒┴ */()) {
               spr_u00AC__u2447__uFEFF__u2014_/* $VF was: spr¬⑇﻿— */(aobject, null, i, j, comparator);
               return;
            }

            spr_u00AC__u2447__uFEFF__u2014_/* $VF was: spr¬⑇﻿— */(aobject, null, i, j, sprqtq.spr_u2592__u2534_/* $VF was: spr▒┴ */());
         }
      } else {
         throw new sprawja(j < 0 ? "length" : "index", sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tc)!)i m3e1igb2a%i5,5i6y.~\"h"));
      }
   }

   public long spr_u2547__u2449__uFEFF__u2014_/* $VF was: spr╇⑉﻿— */() {
      return sprmcka.spr_u232C__u2449__uFEFF__u2014_/* $VF was: spr⌬⑉﻿— */(this.spr_u2588__u2446__uFEFF__u2014_/* $VF was: spr█⑆﻿— */());
   }

   public static <T> void spr_u253D__u2449__uFEFF__u2014_/* $VF was: spr┽⑉﻿— */(T[] aobject, sprucha<T> sprucha) {
      if (aobject == null) {
         throw new sprkyja("array");
      }

      if (sprucha == null) {
         throw new sprkyja(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("$c*|&~.\u007f(b"));
      }

      sprveka sprveka = new sprveka(sprucha);
      spr_u232E__u2042__uFEFF__u2014_/* $VF was: spr⌮⁂﻿— */(aobject, sprveka);
   }

   @Override
   public void spr_u2328__u00A9_/* $VF was: spr⌨© */(int i, Object object) {
      throw new sprmmia(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016}9~0q!{:|ue4au}32423{-w12&{/w{"));
   }

   public static sprvvja spr_u251C__u2042__uFEFF__u2014_/* $VF was: spr├⁂﻿— */(sprvfia sprvfia, int i, int j, int k) {
      int[] aint1 = new int[3];
      boolean flag = true;
      aint1[0] = i;
      aint1[1] = j;
      aint1[2] = k;
      int[] aint = aint1;
      return spr_u2328__u2042__uFEFF__u2014_/* $VF was: spr⌨⁂﻿— */(sprvfia, aint);
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      if (sprvvja == null) {
         throw new sprkyja("array");
      }

      if (this.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() > 1) {
         throw new sprbhia(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("C)`>,4e)k+igh.a\"b4e(bgm5~&u4,&~\",4y7|(~3i#\""));
      }

      if (i + this.spr_u2018__u250A_/* $VF was: spr‘┊ */(0) > sprvvja.spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(0) + sprvvja.spr_u2018__u250A_/* $VF was: spr‘┊ */(0)) {
         String[] astring = new String[3];
         boolean flag = true;
         astring[0] = sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011w&f<|4f<};24`'s,2\"s&2;}!29};uu");
         astring[1] = sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"b(y di,\u0004d\"o,,#i4x\u000eb#i?,&b#,+i)k3dk,&b#,3d\",&~5m>+4,");
         astring[2] = sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("9}\"w'27} |1a{");
         throw new sprquha(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
      }

      if (sprvvja.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() > 1) {
         throw new sprbhia(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("C)`>,4e)k+igh.a\"b4e(bgm5~&u4,&~\",4y7|(~3i#\""));
      }

      if (i < 0) {
         throw new sprawja("index", sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b};?;w2s!{#wu| \u007f7w'2'w$g<`0v{"));
      }

      spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(this, this.spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(0), sprvvja, i, this.spr_u2018__u250A_/* $VF was: spr‘┊ */(0));
   }

   public Object spr_u2326__u244A__uFEFF__u2014_/* $VF was: spr⌦⑊﻿— */(long i, long j) {
      if (i < 0L || i > 2147483647L) {
         throw new sprawja(
            sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */(".b#i?="), sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003s9g028g&fup02k/u\"us;vu.h2\u001c|!!g<\u0018s-D4~ w{")
         );
      } else if (j >= 0L && j <= 2147483647L) {
         return this.spr_u25CD__u2447__uFEFF__u2014_/* $VF was: spr◍⑇﻿— */((int)i, (int)j);
      } else {
         throw new sprawja(
            sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */(".b#i?>"), sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003s9g028g&fup02k/u\"us;vu.h2\u001c|!!g<\u0018s-D4~ w{")
         );
      }
   }

   public static void spr_u257E__u2449__uFEFF__u2014_/* $VF was: spr╾⑉﻿— */(sprvvja sprvvja, int i, int j) {
      spr_u215B__u2447__uFEFF__u2014_/* $VF was: spr⅛⑇﻿— */(sprvvja, null, i, j, null);
   }

   public void spr_u2521__u2449__uFEFF__u2014_/* $VF was: spr┡⑉﻿— */(Object object, int i) {
      if (this.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() != 1) {
         throw new sprquha(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006~5m>,0m4,)c3,&,(b\"!#e*i)\u007f.c)m+,&~5m>\""));
      }

      if (i >= this.spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(0) && i <= this.spr_u232E__u2447__uFEFF__u2014_/* $VF was: spr⌮⑇﻿— */(0)) {
         this.spr_u253A__u2449__uFEFF__u2014_/* $VF was: spr┺⑉﻿— */(object, i - this.spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(0));
      } else {
         throw new sprdeja(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("<|1w-2<au} f&{1wuf=wu`4|2wu}32#s9{12<|1w-w&23}'2!z026g'`0|!2\u0014`'s,"));
      }
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   public abstract Object spr_u2501__u244A__uFEFF__u2014_/* $VF was: spr━⑊﻿— */();

   public static void spr_u2026__u244A__uFEFF__u2014_/* $VF was: spr…⑊﻿— */(sprvvja sprvvja, int i, int j, Comparator comparator) {
      spr_u215B__u2447__uFEFF__u2014_/* $VF was: spr⅛⑇﻿— */(sprvvja, null, i, j, comparator);
   }

   public void spr_u2539__u2449__uFEFF__u2014_/* $VF was: spr┹⑉﻿— */(Object object, int i, int j) {
      if (this.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() != 2) {
         throw new sprquha(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("X/igo2~5i)xgM5~&ugh(i4,)c3,/m1igi?m$x+ugx0cgh.a\"b4e(b4\""));
      }

      if (i < this.spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(0) || i > this.spr_u232E__u2447__uFEFF__u2014_/* $VF was: spr⌮⑇﻿— */(0)) {
         throw new sprdeja(
            sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c|1w-#u{&2:g!a<v02!z02's;u02:tud4~<vu{;v0j0aut:`uf=wuq:`'w&b:|1{;uuv<\u007f0|&{:|u}32!z026g'`0|!2\u0014`'s,")
         );
      }

      if (j >= this.spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(1) && j <= this.spr_u232E__u2447__uFEFF__u2014_/* $VF was: spr⌮⑇﻿— */(1)) {
         int[] aint1 = new int[2];
         boolean flag = true;
         aint1[0] = i;
         aint1[1] = j;
         int[] aint = aint1;
         this.spr_u2247__u2447__uFEFF__u2014_/* $VF was: spr≇⑇﻿— */(object, aint);
      } else {
         throw new sprdeja(
            sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "E)h\"tu,.\u007fgc2x4e#igx/ig~&b igc!,1m+e#,.b#i?i4,!c5,3d\",$c5~\"\u007f7c)h.b ,#e*i)\u007f.c),(jgx/igo2~5i)xgM5~&u"
            )
         );
      }
   }

   public static <T> sprvvja spr_u2510__u2449__uFEFF__u2014_/* $VF was: spr┐⑉﻿— */(Class<T> oclass, int i, sprldka<T> sprldka) {
      sprvvja sprvvja;
      sprasa sprasax = (sprvvja = spr_u2243__u2158_/* $VF was: spr≃⅘ */(Array.newInstance(oclass, i))).spr_u253E__u2446__uFEFF__u2014_/* $VF was: spr┾⑆﻿— */(0, i);

      label18:
      while (true) {
         while (sprasax.hasNext()) {
            if (sprasax.next() != null) {
               continue label18;
            }

            sprasax = sprasax;
            sprasax.spr_u322E__u20DE__u2019_/* $VF was: spr㈮⃞’ */(sprldka.spr_uFE3C__u2018_/* $VF was: spr︼‘ */());
         }

         return sprvvja;
      }
   }

   public static int spr_u2527__u2449__uFEFF__u2014_/* $VF was: spr┧⑉﻿— */(sprvvja sprvvja, int i, int j, Object object, Comparator comparator) {
      if (sprvvja == null) {
         throw new sprkyja("array");
      } else if (sprvvja.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() > 1) {
         throw new sprbhia(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a|9kua<|2~021{8w;a<};24`'s,aus'wua b%}'f0v{"));
      } else if (i < sprvvja.spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(0)) {
         throw new sprawja("index", sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */(".b#i?,.\u007fg`\"\u007f4,3d&bgx/ig`({\"~gn(y)hgc!,&~5m>\""));
      } else if (j < 0) {
         throw new sprawja("length", sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b};?;w2s!{#wu| \u007f7w'2'w$g<`0v{"));
      } else if (i > sprvvja.spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(0) + sprvvja.spr_u2018__u250A_/* $VF was: spr‘┊ */(0) - j) {
         throw new sprquha(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("e)h\"tgm)hg`\"b x/,#cgb(xg\u007f7i$e!ugmgz&`.hg~&b ige),&~5m>\""));
      } else if (sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */() == 0) {
         return -1;
      } else if (comparator == null && object != null && !(object instanceof Comparable)) {
         throw new sprquha(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("q:\u007f%s'w'2<au| ~924|12#s9g021}0au|:fua b%}'fu[\u0016}8b4`4p9w{"));
      } else {
         return spr_u258E__u2449__uFEFF__u2014_/* $VF was: spr▎⑉﻿— */(sprvvja, i, j, object, comparator);
      }
   }

      public static void spr_u215B__u2447__uFEFF__u2014_(com.spire.presentation.packages.sprvvja arg0, com.spire.presentation.packages.sprvvja arg1, int arg2, int arg3, java.util.Comparator arg4) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue3 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprlwz.spr_u2156__u201C_((java.lang.String)((",i>\u007f"))))));
         throw recoveredValue3;
      }
      int recoveredValue4 = ((com.spire.presentation.packages.sprvvja)(arg0)).spr_u2030__u244A__uFEFF__u2014_();
      if (recoveredValue4 != 1) {
         com.spire.presentation.packages.sprbhia recoveredValue8 = new com.spire.presentation.packages.sprbhia((java.lang.String)((com.spire.presentation.packages.sprlfo.spr_u2156__u201C_((java.lang.String)(("];~,2&{;u9wuv<\u007f0|&{:|us'`4k&24`02&g%b:`!w1"))))));
         throw recoveredValue8;
      } else {
         if (arg1 == null) {
            if (arg1 == null) {
               int recoveredValue9 = ((com.spire.presentation.packages.sprvvja)(arg0)).spr_u2440__u244A__uFEFF__u2014_((int)(0));
               if (arg2 < recoveredValue9) {
                  java.lang.String recoveredValue16;
                  java.lang.String recoveredValue17;
                  java.lang.String recoveredValue18;
                  com.spire.presentation.packages.sprawja recoveredValue19 = new com.spire.presentation.packages.sprawja((switch (0) { default -> {
                     joinrecoveredValue11: {
            if (arg3 >= 0) {
                     java.lang.String recoveredValue12 = "index";
                     recoveredValue16 = (java.lang.String)(recoveredValue12);
                     break joinrecoveredValue11;
                  } else {
                     java.lang.String recoveredValue14 = "length";
                     recoveredValue16 = (java.lang.String)(recoveredValue14);
                     break joinrecoveredValue11;
                  }
                  }
                     recoveredValue17 = "\\:|x|0u4f<d02;g8p0`u`0c {'w1";
                     recoveredValue18 = com.spire.presentation.packages.sprlfo.spr_u2156__u201C_((java.lang.String)(recoveredValue17));
                     yield (java.lang.String)(recoveredValue16);
                  } }), (java.lang.String)(recoveredValue18));
                  throw recoveredValue19;
               } else {
                  if (!(arg3 >= 0)) {
                     java.lang.String recoveredValue26;
                     java.lang.String recoveredValue27;
                     java.lang.String recoveredValue28;
                     com.spire.presentation.packages.sprawja recoveredValue29 = new com.spire.presentation.packages.sprawja((switch (0) { default -> {
                        joinrecoveredValue21: {
               if (arg3 >= 0) {
                        java.lang.String recoveredValue22 = "index";
                        recoveredValue26 = (java.lang.String)(recoveredValue22);
                        break joinrecoveredValue21;
                     } else {
                        java.lang.String recoveredValue24 = "length";
                        recoveredValue26 = (java.lang.String)(recoveredValue24);
                        break joinrecoveredValue21;
                     }
                     }
                        recoveredValue27 = "\\:|x|0u4f<d02;g8p0`u`0c {'w1";
                        recoveredValue28 = com.spire.presentation.packages.sprlfo.spr_u2156__u201C_((java.lang.String)(recoveredValue27));
                        yield (java.lang.String)(recoveredValue26);
                     } }), (java.lang.String)(recoveredValue28));
                     throw recoveredValue29;
                  }
                  int recoveredValue30 = ((com.spire.presentation.packages.sprvvja)(arg0)).spr_u2031__u2013_();
                  int recoveredValue31 = ((com.spire.presentation.packages.sprvvja)(arg0)).spr_u2440__u244A__uFEFF__u2014_((int)(0));
                  int recoveredValue32 = (arg2 - recoveredValue31);
                  int recoveredValue33 = (recoveredValue30 - recoveredValue32);
                  if (recoveredValue33 < arg3) {
                     com.spire.presentation.packages.sprquha recoveredValue37 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprlwz.spr_u2156__u201C_((java.lang.String)(("\bj!\u007f\"xgm)hg`\"b x/,0i5igc2xgc!,%c2b#\u007fgj(~gx/igm5~&ugc5,$c2b3,.\u007fgk5i&x\"~gx/m),3d\",)y*n\"~gc!,\"`\"a\"b3\u007fgj5c*,.b#i?,3cgx/igi)hgc!,3d\",4c2~$igo(`+i$x.c)\""))))));
                     throw recoveredValue37;
                  } else {
                     if (arg1 == null) {
                        if (arg3 <= 1) {
                           return;
                        } else {
                           java.lang.Object recoveredValue38 = com.spire.presentation.packages.sprvvja.spr_u3028__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg0));
                           java.lang.Object recoveredValue39 = recoveredValue38;
                           java.lang.Object recoveredValue44;
                           joinrecoveredValue40: {
                     if (arg1 == null) {
                              recoveredValue44 = (java.lang.Object)(null);
                              break joinrecoveredValue40;
                           } else {
                              java.lang.Object recoveredValue42 = com.spire.presentation.packages.sprvvja.spr_u3028__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg1));
                              recoveredValue44 = (java.lang.Object)(recoveredValue42);
                              break joinrecoveredValue40;
                           }
                           }
                           java.lang.Object recoveredValue45 = recoveredValue44;
                           boolean recoveredValue46 = ((java.lang.Object)(recoveredValue39) instanceof java.lang.Object[]);
                           java.lang.Object[] recoveredValue52;
                           joinrecoveredValue47: {
                     if ((recoveredValue46 ? 1 : 0) == 0) {
                              recoveredValue52 = (java.lang.Object[])(null);
                              break joinrecoveredValue47;
                           } else {
                              java.lang.Object[] recoveredValue49 = (java.lang.Object[])((java.lang.Object)(recoveredValue39));
                              java.lang.Object[] recoveredValue50 = (java.lang.Object[])((java.lang.Object)(recoveredValue49));
                              recoveredValue52 = (java.lang.Object[])(recoveredValue50);
                              break joinrecoveredValue47;
                           }
                           }
                           java.lang.Object[] recoveredValue53 = recoveredValue52;
                           java.lang.Object recoveredValue54 = null;
                           java.lang.Object[] recoveredValue66;
                           joinrecoveredValue55: {
                     if (recoveredValue53 == null) {
                              recoveredValue66 = (java.lang.Object[])((java.lang.Object[])(recoveredValue54));
                              break joinrecoveredValue55;
                           } else {
                              boolean recoveredValue57 = ((java.lang.Object)(recoveredValue45) instanceof java.lang.Object[]);
                              java.lang.Object[] recoveredValue63;
                              joinrecoveredValue58: {
                        if ((recoveredValue57 ? 1 : 0) == 0) {
                                 recoveredValue63 = (java.lang.Object[])(null);
                                 break joinrecoveredValue58;
                              } else {
                                 java.lang.Object[] recoveredValue60 = (java.lang.Object[])((java.lang.Object)(recoveredValue45));
                                 java.lang.Object[] recoveredValue61 = (java.lang.Object[])((java.lang.Object)(recoveredValue60));
                                 recoveredValue63 = (java.lang.Object[])(recoveredValue61);
                                 break joinrecoveredValue58;
                              }
                              }
                              java.lang.Object[] recoveredValue64 = recoveredValue63;
                              recoveredValue66 = (java.lang.Object[])(recoveredValue64);
                              break joinrecoveredValue55;
                           }
                           }
                           java.util.Comparator recoveredValue72;
                           joinrecoveredValue67: {
                     if (arg4 != null) {
                              recoveredValue72 = (java.util.Comparator)(arg4);
                              break joinrecoveredValue67;
                           } else {
                              com.spire.presentation.packages.sprqtq recoveredValue69 = com.spire.presentation.packages.sprqtq.spr_u2592__u2534_();
                              com.spire.presentation.packages.sprqtq recoveredValue70 = recoveredValue69;
                              recoveredValue72 = (java.util.Comparator)(recoveredValue70);
                              break joinrecoveredValue67;
                           }
                           }
                           if (recoveredValue53 == null) {
                              int recoveredValue73 = (arg2 + arg3);
                              int recoveredValue74 = (recoveredValue73 - 1);
                              com.spire.presentation.packages.sprvvja.spr_u2023__u244A__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg0), (com.spire.presentation.packages.sprvvja)(arg1), (java.util.Comparator)(recoveredValue72), (int)(arg2), (int)(recoveredValue74));
                              return;
                           } else {
                              if (arg1 == null) {
                                 int recoveredValue75 = (arg2 + arg3);
                                 int recoveredValue76 = (recoveredValue75 - 1);
                                 com.spire.presentation.packages.sprvvja.spr_u2158__u2447__uFEFF__u2014_((java.lang.Object[])(recoveredValue53), (java.lang.Object[])(recoveredValue66), (java.util.Comparator)(recoveredValue72), (int)(arg2), (int)(recoveredValue76));
                                 return;
                              } else {
                                 if (!(recoveredValue66 == null)) {
                                    int recoveredValue77 = (arg2 + arg3);
                                    int recoveredValue78 = (recoveredValue77 - 1);
                                    com.spire.presentation.packages.sprvvja.spr_u2158__u2447__uFEFF__u2014_((java.lang.Object[])(recoveredValue53), (java.lang.Object[])(recoveredValue66), (java.util.Comparator)(recoveredValue72), (int)(arg2), (int)(recoveredValue78));
                                    return;
                                 }
                                 int recoveredValue79 = (arg2 + arg3);
                                 int recoveredValue80 = (recoveredValue79 - 1);
                                 com.spire.presentation.packages.sprvvja.spr_u2023__u244A__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg0), (com.spire.presentation.packages.sprvvja)(arg1), (java.util.Comparator)(recoveredValue72), (int)(arg2), (int)(recoveredValue80));
                                 return;
                              }
                           }
                        }
                     } else {
                        int recoveredValue81 = ((com.spire.presentation.packages.sprvvja)(arg1)).spr_u2440__u244A__uFEFF__u2014_((int)(0));
                        int recoveredValue82 = (arg2 - recoveredValue81);
                        int recoveredValue83 = ((com.spire.presentation.packages.sprvvja)(arg1)).spr_u2031__u2013_();
                        int recoveredValue84 = (recoveredValue83 - arg3);
                        if (!(recoveredValue82 <= recoveredValue84)) {
                           com.spire.presentation.packages.sprquha recoveredValue88 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprlwz.spr_u2156__u201C_((java.lang.String)(("\bj!\u007f\"xgm)hg`\"b x/,0i5igc2xgc!,%c2b#\u007fgj(~gx/igm5~&ugc5,$c2b3,.\u007fgk5i&x\"~gx/m),3d\",)y*n\"~gc!,\"`\"a\"b3\u007fgj5c*,.b#i?,3cgx/igi)hgc!,3d\",4c2~$igo(`+i$x.c)\""))))));
                           throw recoveredValue88;
                        }
                        if (arg3 <= 1) {
                           return;
                        } else {
                           java.lang.Object recoveredValue89 = com.spire.presentation.packages.sprvvja.spr_u3028__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg0));
                           java.lang.Object recoveredValue90 = recoveredValue89;
                           java.lang.Object recoveredValue95;
                           joinrecoveredValue91: {
                     if (arg1 == null) {
                              recoveredValue95 = (java.lang.Object)(null);
                              break joinrecoveredValue91;
                           } else {
                              java.lang.Object recoveredValue93 = com.spire.presentation.packages.sprvvja.spr_u3028__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg1));
                              recoveredValue95 = (java.lang.Object)(recoveredValue93);
                              break joinrecoveredValue91;
                           }
                           }
                           java.lang.Object recoveredValue96 = recoveredValue95;
                           boolean recoveredValue97 = ((java.lang.Object)(recoveredValue90) instanceof java.lang.Object[]);
                           java.lang.Object[] recoveredValue103;
                           joinrecoveredValue98: {
                     if ((recoveredValue97 ? 1 : 0) == 0) {
                              recoveredValue103 = (java.lang.Object[])(null);
                              break joinrecoveredValue98;
                           } else {
                              java.lang.Object[] recoveredValue100 = (java.lang.Object[])((java.lang.Object)(recoveredValue90));
                              java.lang.Object[] recoveredValue101 = (java.lang.Object[])((java.lang.Object)(recoveredValue100));
                              recoveredValue103 = (java.lang.Object[])(recoveredValue101);
                              break joinrecoveredValue98;
                           }
                           }
                           java.lang.Object[] recoveredValue104 = recoveredValue103;
                           java.lang.Object recoveredValue105 = null;
                           java.lang.Object[] recoveredValue117;
                           joinrecoveredValue106: {
                     if (recoveredValue104 == null) {
                              recoveredValue117 = (java.lang.Object[])((java.lang.Object[])(recoveredValue105));
                              break joinrecoveredValue106;
                           } else {
                              boolean recoveredValue108 = ((java.lang.Object)(recoveredValue96) instanceof java.lang.Object[]);
                              java.lang.Object[] recoveredValue114;
                              joinrecoveredValue109: {
                        if ((recoveredValue108 ? 1 : 0) == 0) {
                                 recoveredValue114 = (java.lang.Object[])(null);
                                 break joinrecoveredValue109;
                              } else {
                                 java.lang.Object[] recoveredValue111 = (java.lang.Object[])((java.lang.Object)(recoveredValue96));
                                 java.lang.Object[] recoveredValue112 = (java.lang.Object[])((java.lang.Object)(recoveredValue111));
                                 recoveredValue114 = (java.lang.Object[])(recoveredValue112);
                                 break joinrecoveredValue109;
                              }
                              }
                              java.lang.Object[] recoveredValue115 = recoveredValue114;
                              recoveredValue117 = (java.lang.Object[])(recoveredValue115);
                              break joinrecoveredValue106;
                           }
                           }
                           java.util.Comparator recoveredValue123;
                           joinrecoveredValue118: {
                     if (arg4 != null) {
                              recoveredValue123 = (java.util.Comparator)(arg4);
                              break joinrecoveredValue118;
                           } else {
                              com.spire.presentation.packages.sprqtq recoveredValue120 = com.spire.presentation.packages.sprqtq.spr_u2592__u2534_();
                              com.spire.presentation.packages.sprqtq recoveredValue121 = recoveredValue120;
                              recoveredValue123 = (java.util.Comparator)(recoveredValue121);
                              break joinrecoveredValue118;
                           }
                           }
                           if (recoveredValue104 == null) {
                              int recoveredValue124 = (arg2 + arg3);
                              int recoveredValue125 = (recoveredValue124 - 1);
                              com.spire.presentation.packages.sprvvja.spr_u2023__u244A__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg0), (com.spire.presentation.packages.sprvvja)(arg1), (java.util.Comparator)(recoveredValue123), (int)(arg2), (int)(recoveredValue125));
                              return;
                           } else {
                              if (arg1 == null) {
                                 int recoveredValue126 = (arg2 + arg3);
                                 int recoveredValue127 = (recoveredValue126 - 1);
                                 com.spire.presentation.packages.sprvvja.spr_u2158__u2447__uFEFF__u2014_((java.lang.Object[])(recoveredValue104), (java.lang.Object[])(recoveredValue117), (java.util.Comparator)(recoveredValue123), (int)(arg2), (int)(recoveredValue127));
                                 return;
                              } else {
                                 if (!(recoveredValue117 == null)) {
                                    int recoveredValue128 = (arg2 + arg3);
                                    int recoveredValue129 = (recoveredValue128 - 1);
                                    com.spire.presentation.packages.sprvvja.spr_u2158__u2447__uFEFF__u2014_((java.lang.Object[])(recoveredValue104), (java.lang.Object[])(recoveredValue117), (java.util.Comparator)(recoveredValue123), (int)(arg2), (int)(recoveredValue129));
                                    return;
                                 }
                                 int recoveredValue130 = (arg2 + arg3);
                                 int recoveredValue131 = (recoveredValue130 - 1);
                                 com.spire.presentation.packages.sprvvja.spr_u2023__u244A__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg0), (com.spire.presentation.packages.sprvvja)(arg1), (java.util.Comparator)(recoveredValue123), (int)(arg2), (int)(recoveredValue131));
                                 return;
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               int recoveredValue132 = ((com.spire.presentation.packages.sprvvja)(arg0)).spr_u2440__u244A__uFEFF__u2014_((int)(0));
               int recoveredValue133 = ((com.spire.presentation.packages.sprvvja)(arg1)).spr_u2440__u244A__uFEFF__u2014_((int)(0));
               if (!(recoveredValue132 == recoveredValue133)) {
                  com.spire.presentation.packages.sprquha recoveredValue137 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprlwz.spr_u2156__u201C_((java.lang.String)(("@({\"~gn(y)h4,*y4xga&x$d"))))));
                  throw recoveredValue137;
               }
               int recoveredValue138 = ((com.spire.presentation.packages.sprvvja)(arg0)).spr_u2440__u244A__uFEFF__u2014_((int)(0));
               if (arg2 < recoveredValue138) {
                  java.lang.String recoveredValue145;
                  java.lang.String recoveredValue146;
                  java.lang.String recoveredValue147;
                  com.spire.presentation.packages.sprawja recoveredValue148 = new com.spire.presentation.packages.sprawja((switch (0) { default -> {
                     joinrecoveredValue140: {
            if (arg3 >= 0) {
                     java.lang.String recoveredValue141 = "index";
                     recoveredValue145 = (java.lang.String)(recoveredValue141);
                     break joinrecoveredValue140;
                  } else {
                     java.lang.String recoveredValue143 = "length";
                     recoveredValue145 = (java.lang.String)(recoveredValue143);
                     break joinrecoveredValue140;
                  }
                  }
                     recoveredValue146 = "\\:|x|0u4f<d02;g8p0`u`0c {'w1";
                     recoveredValue147 = com.spire.presentation.packages.sprlfo.spr_u2156__u201C_((java.lang.String)(recoveredValue146));
                     yield (java.lang.String)(recoveredValue145);
                  } }), (java.lang.String)(recoveredValue147));
                  throw recoveredValue148;
               } else {
                  if (!(arg3 >= 0)) {
                     java.lang.String recoveredValue155;
                     java.lang.String recoveredValue156;
                     java.lang.String recoveredValue157;
                     com.spire.presentation.packages.sprawja recoveredValue158 = new com.spire.presentation.packages.sprawja((switch (0) { default -> {
                        joinrecoveredValue150: {
               if (arg3 >= 0) {
                        java.lang.String recoveredValue151 = "index";
                        recoveredValue155 = (java.lang.String)(recoveredValue151);
                        break joinrecoveredValue150;
                     } else {
                        java.lang.String recoveredValue153 = "length";
                        recoveredValue155 = (java.lang.String)(recoveredValue153);
                        break joinrecoveredValue150;
                     }
                     }
                        recoveredValue156 = "\\:|x|0u4f<d02;g8p0`u`0c {'w1";
                        recoveredValue157 = com.spire.presentation.packages.sprlfo.spr_u2156__u201C_((java.lang.String)(recoveredValue156));
                        yield (java.lang.String)(recoveredValue155);
                     } }), (java.lang.String)(recoveredValue157));
                     throw recoveredValue158;
                  }
                  int recoveredValue159 = ((com.spire.presentation.packages.sprvvja)(arg0)).spr_u2031__u2013_();
                  int recoveredValue160 = ((com.spire.presentation.packages.sprvvja)(arg0)).spr_u2440__u244A__uFEFF__u2014_((int)(0));
                  int recoveredValue161 = (arg2 - recoveredValue160);
                  int recoveredValue162 = (recoveredValue159 - recoveredValue161);
                  if (recoveredValue162 < arg3) {
                     com.spire.presentation.packages.sprquha recoveredValue166 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprlwz.spr_u2156__u201C_((java.lang.String)(("\bj!\u007f\"xgm)hg`\"b x/,0i5igc2xgc!,%c2b#\u007fgj(~gx/igm5~&ugc5,$c2b3,.\u007fgk5i&x\"~gx/m),3d\",)y*n\"~gc!,\"`\"a\"b3\u007fgj5c*,.b#i?,3cgx/igi)hgc!,3d\",4c2~$igo(`+i$x.c)\""))))));
                     throw recoveredValue166;
                  } else {
                     if (arg1 == null) {
                        if (arg3 <= 1) {
                           return;
                        } else {
                           java.lang.Object recoveredValue167 = com.spire.presentation.packages.sprvvja.spr_u3028__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg0));
                           java.lang.Object recoveredValue168 = recoveredValue167;
                           java.lang.Object recoveredValue173;
                           joinrecoveredValue169: {
                     if (arg1 == null) {
                              recoveredValue173 = (java.lang.Object)(null);
                              break joinrecoveredValue169;
                           } else {
                              java.lang.Object recoveredValue171 = com.spire.presentation.packages.sprvvja.spr_u3028__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg1));
                              recoveredValue173 = (java.lang.Object)(recoveredValue171);
                              break joinrecoveredValue169;
                           }
                           }
                           java.lang.Object recoveredValue174 = recoveredValue173;
                           boolean recoveredValue175 = ((java.lang.Object)(recoveredValue168) instanceof java.lang.Object[]);
                           java.lang.Object[] recoveredValue181;
                           joinrecoveredValue176: {
                     if ((recoveredValue175 ? 1 : 0) == 0) {
                              recoveredValue181 = (java.lang.Object[])(null);
                              break joinrecoveredValue176;
                           } else {
                              java.lang.Object[] recoveredValue178 = (java.lang.Object[])((java.lang.Object)(recoveredValue168));
                              java.lang.Object[] recoveredValue179 = (java.lang.Object[])((java.lang.Object)(recoveredValue178));
                              recoveredValue181 = (java.lang.Object[])(recoveredValue179);
                              break joinrecoveredValue176;
                           }
                           }
                           java.lang.Object[] recoveredValue182 = recoveredValue181;
                           java.lang.Object recoveredValue183 = null;
                           java.lang.Object[] recoveredValue195;
                           joinrecoveredValue184: {
                     if (recoveredValue182 == null) {
                              recoveredValue195 = (java.lang.Object[])((java.lang.Object[])(recoveredValue183));
                              break joinrecoveredValue184;
                           } else {
                              boolean recoveredValue186 = ((java.lang.Object)(recoveredValue174) instanceof java.lang.Object[]);
                              java.lang.Object[] recoveredValue192;
                              joinrecoveredValue187: {
                        if ((recoveredValue186 ? 1 : 0) == 0) {
                                 recoveredValue192 = (java.lang.Object[])(null);
                                 break joinrecoveredValue187;
                              } else {
                                 java.lang.Object[] recoveredValue189 = (java.lang.Object[])((java.lang.Object)(recoveredValue174));
                                 java.lang.Object[] recoveredValue190 = (java.lang.Object[])((java.lang.Object)(recoveredValue189));
                                 recoveredValue192 = (java.lang.Object[])(recoveredValue190);
                                 break joinrecoveredValue187;
                              }
                              }
                              java.lang.Object[] recoveredValue193 = recoveredValue192;
                              recoveredValue195 = (java.lang.Object[])(recoveredValue193);
                              break joinrecoveredValue184;
                           }
                           }
                           java.util.Comparator recoveredValue201;
                           joinrecoveredValue196: {
                     if (arg4 != null) {
                              recoveredValue201 = (java.util.Comparator)(arg4);
                              break joinrecoveredValue196;
                           } else {
                              com.spire.presentation.packages.sprqtq recoveredValue198 = com.spire.presentation.packages.sprqtq.spr_u2592__u2534_();
                              com.spire.presentation.packages.sprqtq recoveredValue199 = recoveredValue198;
                              recoveredValue201 = (java.util.Comparator)(recoveredValue199);
                              break joinrecoveredValue196;
                           }
                           }
                           if (recoveredValue182 == null) {
                              int recoveredValue202 = (arg2 + arg3);
                              int recoveredValue203 = (recoveredValue202 - 1);
                              com.spire.presentation.packages.sprvvja.spr_u2023__u244A__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg0), (com.spire.presentation.packages.sprvvja)(arg1), (java.util.Comparator)(recoveredValue201), (int)(arg2), (int)(recoveredValue203));
                              return;
                           } else {
                              if (arg1 == null) {
                                 int recoveredValue204 = (arg2 + arg3);
                                 int recoveredValue205 = (recoveredValue204 - 1);
                                 com.spire.presentation.packages.sprvvja.spr_u2158__u2447__uFEFF__u2014_((java.lang.Object[])(recoveredValue182), (java.lang.Object[])(recoveredValue195), (java.util.Comparator)(recoveredValue201), (int)(arg2), (int)(recoveredValue205));
                                 return;
                              } else {
                                 if (!(recoveredValue195 == null)) {
                                    int recoveredValue206 = (arg2 + arg3);
                                    int recoveredValue207 = (recoveredValue206 - 1);
                                    com.spire.presentation.packages.sprvvja.spr_u2158__u2447__uFEFF__u2014_((java.lang.Object[])(recoveredValue182), (java.lang.Object[])(recoveredValue195), (java.util.Comparator)(recoveredValue201), (int)(arg2), (int)(recoveredValue207));
                                    return;
                                 }
                                 int recoveredValue208 = (arg2 + arg3);
                                 int recoveredValue209 = (recoveredValue208 - 1);
                                 com.spire.presentation.packages.sprvvja.spr_u2023__u244A__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg0), (com.spire.presentation.packages.sprvvja)(arg1), (java.util.Comparator)(recoveredValue201), (int)(arg2), (int)(recoveredValue209));
                                 return;
                              }
                           }
                        }
                     } else {
                        int recoveredValue210 = ((com.spire.presentation.packages.sprvvja)(arg1)).spr_u2440__u244A__uFEFF__u2014_((int)(0));
                        int recoveredValue211 = (arg2 - recoveredValue210);
                        int recoveredValue212 = ((com.spire.presentation.packages.sprvvja)(arg1)).spr_u2031__u2013_();
                        int recoveredValue213 = (recoveredValue212 - arg3);
                        if (!(recoveredValue211 <= recoveredValue213)) {
                           com.spire.presentation.packages.sprquha recoveredValue217 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprlwz.spr_u2156__u201C_((java.lang.String)(("\bj!\u007f\"xgm)hg`\"b x/,0i5igc2xgc!,%c2b#\u007fgj(~gx/igm5~&ugc5,$c2b3,.\u007fgk5i&x\"~gx/m),3d\",)y*n\"~gc!,\"`\"a\"b3\u007fgj5c*,.b#i?,3cgx/igi)hgc!,3d\",4c2~$igo(`+i$x.c)\""))))));
                           throw recoveredValue217;
                        }
                        if (arg3 <= 1) {
                           return;
                        } else {
                           java.lang.Object recoveredValue218 = com.spire.presentation.packages.sprvvja.spr_u3028__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg0));
                           java.lang.Object recoveredValue219 = recoveredValue218;
                           java.lang.Object recoveredValue224;
                           joinrecoveredValue220: {
                     if (arg1 == null) {
                              recoveredValue224 = (java.lang.Object)(null);
                              break joinrecoveredValue220;
                           } else {
                              java.lang.Object recoveredValue222 = com.spire.presentation.packages.sprvvja.spr_u3028__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg1));
                              recoveredValue224 = (java.lang.Object)(recoveredValue222);
                              break joinrecoveredValue220;
                           }
                           }
                           java.lang.Object recoveredValue225 = recoveredValue224;
                           boolean recoveredValue226 = ((java.lang.Object)(recoveredValue219) instanceof java.lang.Object[]);
                           java.lang.Object[] recoveredValue232;
                           joinrecoveredValue227: {
                     if ((recoveredValue226 ? 1 : 0) == 0) {
                              recoveredValue232 = (java.lang.Object[])(null);
                              break joinrecoveredValue227;
                           } else {
                              java.lang.Object[] recoveredValue229 = (java.lang.Object[])((java.lang.Object)(recoveredValue219));
                              java.lang.Object[] recoveredValue230 = (java.lang.Object[])((java.lang.Object)(recoveredValue229));
                              recoveredValue232 = (java.lang.Object[])(recoveredValue230);
                              break joinrecoveredValue227;
                           }
                           }
                           java.lang.Object[] recoveredValue233 = recoveredValue232;
                           java.lang.Object recoveredValue234 = null;
                           java.lang.Object[] recoveredValue246;
                           joinrecoveredValue235: {
                     if (recoveredValue233 == null) {
                              recoveredValue246 = (java.lang.Object[])((java.lang.Object[])(recoveredValue234));
                              break joinrecoveredValue235;
                           } else {
                              boolean recoveredValue237 = ((java.lang.Object)(recoveredValue225) instanceof java.lang.Object[]);
                              java.lang.Object[] recoveredValue243;
                              joinrecoveredValue238: {
                        if ((recoveredValue237 ? 1 : 0) == 0) {
                                 recoveredValue243 = (java.lang.Object[])(null);
                                 break joinrecoveredValue238;
                              } else {
                                 java.lang.Object[] recoveredValue240 = (java.lang.Object[])((java.lang.Object)(recoveredValue225));
                                 java.lang.Object[] recoveredValue241 = (java.lang.Object[])((java.lang.Object)(recoveredValue240));
                                 recoveredValue243 = (java.lang.Object[])(recoveredValue241);
                                 break joinrecoveredValue238;
                              }
                              }
                              java.lang.Object[] recoveredValue244 = recoveredValue243;
                              recoveredValue246 = (java.lang.Object[])(recoveredValue244);
                              break joinrecoveredValue235;
                           }
                           }
                           java.util.Comparator recoveredValue252;
                           joinrecoveredValue247: {
                     if (arg4 != null) {
                              recoveredValue252 = (java.util.Comparator)(arg4);
                              break joinrecoveredValue247;
                           } else {
                              com.spire.presentation.packages.sprqtq recoveredValue249 = com.spire.presentation.packages.sprqtq.spr_u2592__u2534_();
                              com.spire.presentation.packages.sprqtq recoveredValue250 = recoveredValue249;
                              recoveredValue252 = (java.util.Comparator)(recoveredValue250);
                              break joinrecoveredValue247;
                           }
                           }
                           if (recoveredValue233 == null) {
                              int recoveredValue253 = (arg2 + arg3);
                              int recoveredValue254 = (recoveredValue253 - 1);
                              com.spire.presentation.packages.sprvvja.spr_u2023__u244A__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg0), (com.spire.presentation.packages.sprvvja)(arg1), (java.util.Comparator)(recoveredValue252), (int)(arg2), (int)(recoveredValue254));
                              return;
                           } else {
                              if (arg1 == null) {
                                 int recoveredValue255 = (arg2 + arg3);
                                 int recoveredValue256 = (recoveredValue255 - 1);
                                 com.spire.presentation.packages.sprvvja.spr_u2158__u2447__uFEFF__u2014_((java.lang.Object[])(recoveredValue233), (java.lang.Object[])(recoveredValue246), (java.util.Comparator)(recoveredValue252), (int)(arg2), (int)(recoveredValue256));
                                 return;
                              } else {
                                 if (!(recoveredValue246 == null)) {
                                    int recoveredValue257 = (arg2 + arg3);
                                    int recoveredValue258 = (recoveredValue257 - 1);
                                    com.spire.presentation.packages.sprvvja.spr_u2158__u2447__uFEFF__u2014_((java.lang.Object[])(recoveredValue233), (java.lang.Object[])(recoveredValue246), (java.util.Comparator)(recoveredValue252), (int)(arg2), (int)(recoveredValue258));
                                    return;
                                 }
                                 int recoveredValue259 = (arg2 + arg3);
                                 int recoveredValue260 = (recoveredValue259 - 1);
                                 com.spire.presentation.packages.sprvvja.spr_u2023__u244A__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg0), (com.spire.presentation.packages.sprvvja)(arg1), (java.util.Comparator)(recoveredValue252), (int)(arg2), (int)(recoveredValue260));
                                 return;
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            int recoveredValue261 = ((com.spire.presentation.packages.sprvvja)(arg1)).spr_u2030__u244A__uFEFF__u2014_();
            if (!(recoveredValue261 == 1)) {
               com.spire.presentation.packages.sprbhia recoveredValue265 = new com.spire.presentation.packages.sprbhia((java.lang.String)((com.spire.presentation.packages.sprlfo.spr_u2156__u201C_((java.lang.String)(("];~,2&{;u9wuv<\u007f0|&{:|us'`4k&24`02&g%b:`!w1"))))));
               throw recoveredValue265;
            }
            if (arg1 == null) {
               int recoveredValue266 = ((com.spire.presentation.packages.sprvvja)(arg0)).spr_u2440__u244A__uFEFF__u2014_((int)(0));
               if (arg2 < recoveredValue266) {
                  java.lang.String recoveredValue273;
                  java.lang.String recoveredValue274;
                  java.lang.String recoveredValue275;
                  com.spire.presentation.packages.sprawja recoveredValue276 = new com.spire.presentation.packages.sprawja((switch (0) { default -> {
                     joinrecoveredValue268: {
            if (arg3 >= 0) {
                     java.lang.String recoveredValue269 = "index";
                     recoveredValue273 = (java.lang.String)(recoveredValue269);
                     break joinrecoveredValue268;
                  } else {
                     java.lang.String recoveredValue271 = "length";
                     recoveredValue273 = (java.lang.String)(recoveredValue271);
                     break joinrecoveredValue268;
                  }
                  }
                     recoveredValue274 = "\\:|x|0u4f<d02;g8p0`u`0c {'w1";
                     recoveredValue275 = com.spire.presentation.packages.sprlfo.spr_u2156__u201C_((java.lang.String)(recoveredValue274));
                     yield (java.lang.String)(recoveredValue273);
                  } }), (java.lang.String)(recoveredValue275));
                  throw recoveredValue276;
               } else {
                  if (!(arg3 >= 0)) {
                     java.lang.String recoveredValue283;
                     java.lang.String recoveredValue284;
                     java.lang.String recoveredValue285;
                     com.spire.presentation.packages.sprawja recoveredValue286 = new com.spire.presentation.packages.sprawja((switch (0) { default -> {
                        joinrecoveredValue278: {
               if (arg3 >= 0) {
                        java.lang.String recoveredValue279 = "index";
                        recoveredValue283 = (java.lang.String)(recoveredValue279);
                        break joinrecoveredValue278;
                     } else {
                        java.lang.String recoveredValue281 = "length";
                        recoveredValue283 = (java.lang.String)(recoveredValue281);
                        break joinrecoveredValue278;
                     }
                     }
                        recoveredValue284 = "\\:|x|0u4f<d02;g8p0`u`0c {'w1";
                        recoveredValue285 = com.spire.presentation.packages.sprlfo.spr_u2156__u201C_((java.lang.String)(recoveredValue284));
                        yield (java.lang.String)(recoveredValue283);
                     } }), (java.lang.String)(recoveredValue285));
                     throw recoveredValue286;
                  }
                  int recoveredValue287 = ((com.spire.presentation.packages.sprvvja)(arg0)).spr_u2031__u2013_();
                  int recoveredValue288 = ((com.spire.presentation.packages.sprvvja)(arg0)).spr_u2440__u244A__uFEFF__u2014_((int)(0));
                  int recoveredValue289 = (arg2 - recoveredValue288);
                  int recoveredValue290 = (recoveredValue287 - recoveredValue289);
                  if (recoveredValue290 < arg3) {
                     com.spire.presentation.packages.sprquha recoveredValue294 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprlwz.spr_u2156__u201C_((java.lang.String)(("\bj!\u007f\"xgm)hg`\"b x/,0i5igc2xgc!,%c2b#\u007fgj(~gx/igm5~&ugc5,$c2b3,.\u007fgk5i&x\"~gx/m),3d\",)y*n\"~gc!,\"`\"a\"b3\u007fgj5c*,.b#i?,3cgx/igi)hgc!,3d\",4c2~$igo(`+i$x.c)\""))))));
                     throw recoveredValue294;
                  } else {
                     if (arg1 == null) {
                        if (arg3 <= 1) {
                           return;
                        } else {
                           java.lang.Object recoveredValue295 = com.spire.presentation.packages.sprvvja.spr_u3028__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg0));
                           java.lang.Object recoveredValue296 = recoveredValue295;
                           java.lang.Object recoveredValue301;
                           joinrecoveredValue297: {
                     if (arg1 == null) {
                              recoveredValue301 = (java.lang.Object)(null);
                              break joinrecoveredValue297;
                           } else {
                              java.lang.Object recoveredValue299 = com.spire.presentation.packages.sprvvja.spr_u3028__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg1));
                              recoveredValue301 = (java.lang.Object)(recoveredValue299);
                              break joinrecoveredValue297;
                           }
                           }
                           java.lang.Object recoveredValue302 = recoveredValue301;
                           boolean recoveredValue303 = ((java.lang.Object)(recoveredValue296) instanceof java.lang.Object[]);
                           java.lang.Object[] recoveredValue309;
                           joinrecoveredValue304: {
                     if ((recoveredValue303 ? 1 : 0) == 0) {
                              recoveredValue309 = (java.lang.Object[])(null);
                              break joinrecoveredValue304;
                           } else {
                              java.lang.Object[] recoveredValue306 = (java.lang.Object[])((java.lang.Object)(recoveredValue296));
                              java.lang.Object[] recoveredValue307 = (java.lang.Object[])((java.lang.Object)(recoveredValue306));
                              recoveredValue309 = (java.lang.Object[])(recoveredValue307);
                              break joinrecoveredValue304;
                           }
                           }
                           java.lang.Object[] recoveredValue310 = recoveredValue309;
                           java.lang.Object recoveredValue311 = null;
                           java.lang.Object[] recoveredValue323;
                           joinrecoveredValue312: {
                     if (recoveredValue310 == null) {
                              recoveredValue323 = (java.lang.Object[])((java.lang.Object[])(recoveredValue311));
                              break joinrecoveredValue312;
                           } else {
                              boolean recoveredValue314 = ((java.lang.Object)(recoveredValue302) instanceof java.lang.Object[]);
                              java.lang.Object[] recoveredValue320;
                              joinrecoveredValue315: {
                        if ((recoveredValue314 ? 1 : 0) == 0) {
                                 recoveredValue320 = (java.lang.Object[])(null);
                                 break joinrecoveredValue315;
                              } else {
                                 java.lang.Object[] recoveredValue317 = (java.lang.Object[])((java.lang.Object)(recoveredValue302));
                                 java.lang.Object[] recoveredValue318 = (java.lang.Object[])((java.lang.Object)(recoveredValue317));
                                 recoveredValue320 = (java.lang.Object[])(recoveredValue318);
                                 break joinrecoveredValue315;
                              }
                              }
                              java.lang.Object[] recoveredValue321 = recoveredValue320;
                              recoveredValue323 = (java.lang.Object[])(recoveredValue321);
                              break joinrecoveredValue312;
                           }
                           }
                           java.util.Comparator recoveredValue329;
                           joinrecoveredValue324: {
                     if (arg4 != null) {
                              recoveredValue329 = (java.util.Comparator)(arg4);
                              break joinrecoveredValue324;
                           } else {
                              com.spire.presentation.packages.sprqtq recoveredValue326 = com.spire.presentation.packages.sprqtq.spr_u2592__u2534_();
                              com.spire.presentation.packages.sprqtq recoveredValue327 = recoveredValue326;
                              recoveredValue329 = (java.util.Comparator)(recoveredValue327);
                              break joinrecoveredValue324;
                           }
                           }
                           if (recoveredValue310 == null) {
                              int recoveredValue330 = (arg2 + arg3);
                              int recoveredValue331 = (recoveredValue330 - 1);
                              com.spire.presentation.packages.sprvvja.spr_u2023__u244A__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg0), (com.spire.presentation.packages.sprvvja)(arg1), (java.util.Comparator)(recoveredValue329), (int)(arg2), (int)(recoveredValue331));
                              return;
                           } else {
                              if (arg1 == null) {
                                 int recoveredValue332 = (arg2 + arg3);
                                 int recoveredValue333 = (recoveredValue332 - 1);
                                 com.spire.presentation.packages.sprvvja.spr_u2158__u2447__uFEFF__u2014_((java.lang.Object[])(recoveredValue310), (java.lang.Object[])(recoveredValue323), (java.util.Comparator)(recoveredValue329), (int)(arg2), (int)(recoveredValue333));
                                 return;
                              } else {
                                 if (!(recoveredValue323 == null)) {
                                    int recoveredValue334 = (arg2 + arg3);
                                    int recoveredValue335 = (recoveredValue334 - 1);
                                    com.spire.presentation.packages.sprvvja.spr_u2158__u2447__uFEFF__u2014_((java.lang.Object[])(recoveredValue310), (java.lang.Object[])(recoveredValue323), (java.util.Comparator)(recoveredValue329), (int)(arg2), (int)(recoveredValue335));
                                    return;
                                 }
                                 int recoveredValue336 = (arg2 + arg3);
                                 int recoveredValue337 = (recoveredValue336 - 1);
                                 com.spire.presentation.packages.sprvvja.spr_u2023__u244A__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg0), (com.spire.presentation.packages.sprvvja)(arg1), (java.util.Comparator)(recoveredValue329), (int)(arg2), (int)(recoveredValue337));
                                 return;
                              }
                           }
                        }
                     } else {
                        int recoveredValue338 = ((com.spire.presentation.packages.sprvvja)(arg1)).spr_u2440__u244A__uFEFF__u2014_((int)(0));
                        int recoveredValue339 = (arg2 - recoveredValue338);
                        int recoveredValue340 = ((com.spire.presentation.packages.sprvvja)(arg1)).spr_u2031__u2013_();
                        int recoveredValue341 = (recoveredValue340 - arg3);
                        if (!(recoveredValue339 <= recoveredValue341)) {
                           com.spire.presentation.packages.sprquha recoveredValue345 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprlwz.spr_u2156__u201C_((java.lang.String)(("\bj!\u007f\"xgm)hg`\"b x/,0i5igc2xgc!,%c2b#\u007fgj(~gx/igm5~&ugc5,$c2b3,.\u007fgk5i&x\"~gx/m),3d\",)y*n\"~gc!,\"`\"a\"b3\u007fgj5c*,.b#i?,3cgx/igi)hgc!,3d\",4c2~$igo(`+i$x.c)\""))))));
                           throw recoveredValue345;
                        }
                        if (arg3 <= 1) {
                           return;
                        } else {
                           java.lang.Object recoveredValue346 = com.spire.presentation.packages.sprvvja.spr_u3028__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg0));
                           java.lang.Object recoveredValue347 = recoveredValue346;
                           java.lang.Object recoveredValue352;
                           joinrecoveredValue348: {
                     if (arg1 == null) {
                              recoveredValue352 = (java.lang.Object)(null);
                              break joinrecoveredValue348;
                           } else {
                              java.lang.Object recoveredValue350 = com.spire.presentation.packages.sprvvja.spr_u3028__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg1));
                              recoveredValue352 = (java.lang.Object)(recoveredValue350);
                              break joinrecoveredValue348;
                           }
                           }
                           java.lang.Object recoveredValue353 = recoveredValue352;
                           boolean recoveredValue354 = ((java.lang.Object)(recoveredValue347) instanceof java.lang.Object[]);
                           java.lang.Object[] recoveredValue360;
                           joinrecoveredValue355: {
                     if ((recoveredValue354 ? 1 : 0) == 0) {
                              recoveredValue360 = (java.lang.Object[])(null);
                              break joinrecoveredValue355;
                           } else {
                              java.lang.Object[] recoveredValue357 = (java.lang.Object[])((java.lang.Object)(recoveredValue347));
                              java.lang.Object[] recoveredValue358 = (java.lang.Object[])((java.lang.Object)(recoveredValue357));
                              recoveredValue360 = (java.lang.Object[])(recoveredValue358);
                              break joinrecoveredValue355;
                           }
                           }
                           java.lang.Object[] recoveredValue361 = recoveredValue360;
                           java.lang.Object recoveredValue362 = null;
                           java.lang.Object[] recoveredValue374;
                           joinrecoveredValue363: {
                     if (recoveredValue361 == null) {
                              recoveredValue374 = (java.lang.Object[])((java.lang.Object[])(recoveredValue362));
                              break joinrecoveredValue363;
                           } else {
                              boolean recoveredValue365 = ((java.lang.Object)(recoveredValue353) instanceof java.lang.Object[]);
                              java.lang.Object[] recoveredValue371;
                              joinrecoveredValue366: {
                        if ((recoveredValue365 ? 1 : 0) == 0) {
                                 recoveredValue371 = (java.lang.Object[])(null);
                                 break joinrecoveredValue366;
                              } else {
                                 java.lang.Object[] recoveredValue368 = (java.lang.Object[])((java.lang.Object)(recoveredValue353));
                                 java.lang.Object[] recoveredValue369 = (java.lang.Object[])((java.lang.Object)(recoveredValue368));
                                 recoveredValue371 = (java.lang.Object[])(recoveredValue369);
                                 break joinrecoveredValue366;
                              }
                              }
                              java.lang.Object[] recoveredValue372 = recoveredValue371;
                              recoveredValue374 = (java.lang.Object[])(recoveredValue372);
                              break joinrecoveredValue363;
                           }
                           }
                           java.util.Comparator recoveredValue380;
                           joinrecoveredValue375: {
                     if (arg4 != null) {
                              recoveredValue380 = (java.util.Comparator)(arg4);
                              break joinrecoveredValue375;
                           } else {
                              com.spire.presentation.packages.sprqtq recoveredValue377 = com.spire.presentation.packages.sprqtq.spr_u2592__u2534_();
                              com.spire.presentation.packages.sprqtq recoveredValue378 = recoveredValue377;
                              recoveredValue380 = (java.util.Comparator)(recoveredValue378);
                              break joinrecoveredValue375;
                           }
                           }
                           if (recoveredValue361 == null) {
                              int recoveredValue381 = (arg2 + arg3);
                              int recoveredValue382 = (recoveredValue381 - 1);
                              com.spire.presentation.packages.sprvvja.spr_u2023__u244A__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg0), (com.spire.presentation.packages.sprvvja)(arg1), (java.util.Comparator)(recoveredValue380), (int)(arg2), (int)(recoveredValue382));
                              return;
                           } else {
                              if (arg1 == null) {
                                 int recoveredValue383 = (arg2 + arg3);
                                 int recoveredValue384 = (recoveredValue383 - 1);
                                 com.spire.presentation.packages.sprvvja.spr_u2158__u2447__uFEFF__u2014_((java.lang.Object[])(recoveredValue361), (java.lang.Object[])(recoveredValue374), (java.util.Comparator)(recoveredValue380), (int)(arg2), (int)(recoveredValue384));
                                 return;
                              } else {
                                 if (!(recoveredValue374 == null)) {
                                    int recoveredValue385 = (arg2 + arg3);
                                    int recoveredValue386 = (recoveredValue385 - 1);
                                    com.spire.presentation.packages.sprvvja.spr_u2158__u2447__uFEFF__u2014_((java.lang.Object[])(recoveredValue361), (java.lang.Object[])(recoveredValue374), (java.util.Comparator)(recoveredValue380), (int)(arg2), (int)(recoveredValue386));
                                    return;
                                 }
                                 int recoveredValue387 = (arg2 + arg3);
                                 int recoveredValue388 = (recoveredValue387 - 1);
                                 com.spire.presentation.packages.sprvvja.spr_u2023__u244A__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg0), (com.spire.presentation.packages.sprvvja)(arg1), (java.util.Comparator)(recoveredValue380), (int)(arg2), (int)(recoveredValue388));
                                 return;
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               int recoveredValue389 = ((com.spire.presentation.packages.sprvvja)(arg0)).spr_u2440__u244A__uFEFF__u2014_((int)(0));
               int recoveredValue390 = ((com.spire.presentation.packages.sprvvja)(arg1)).spr_u2440__u244A__uFEFF__u2014_((int)(0));
               if (!(recoveredValue389 == recoveredValue390)) {
                  com.spire.presentation.packages.sprquha recoveredValue394 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprlwz.spr_u2156__u201C_((java.lang.String)(("@({\"~gn(y)h4,*y4xga&x$d"))))));
                  throw recoveredValue394;
               }
               int recoveredValue395 = ((com.spire.presentation.packages.sprvvja)(arg0)).spr_u2440__u244A__uFEFF__u2014_((int)(0));
               if (arg2 < recoveredValue395) {
                  java.lang.String recoveredValue402;
                  java.lang.String recoveredValue403;
                  java.lang.String recoveredValue404;
                  com.spire.presentation.packages.sprawja recoveredValue405 = new com.spire.presentation.packages.sprawja((switch (0) { default -> {
                     joinrecoveredValue397: {
            if (arg3 >= 0) {
                     java.lang.String recoveredValue398 = "index";
                     recoveredValue402 = (java.lang.String)(recoveredValue398);
                     break joinrecoveredValue397;
                  } else {
                     java.lang.String recoveredValue400 = "length";
                     recoveredValue402 = (java.lang.String)(recoveredValue400);
                     break joinrecoveredValue397;
                  }
                  }
                     recoveredValue403 = "\\:|x|0u4f<d02;g8p0`u`0c {'w1";
                     recoveredValue404 = com.spire.presentation.packages.sprlfo.spr_u2156__u201C_((java.lang.String)(recoveredValue403));
                     yield (java.lang.String)(recoveredValue402);
                  } }), (java.lang.String)(recoveredValue404));
                  throw recoveredValue405;
               } else {
                  if (!(arg3 >= 0)) {
                     java.lang.String recoveredValue412;
                     java.lang.String recoveredValue413;
                     java.lang.String recoveredValue414;
                     com.spire.presentation.packages.sprawja recoveredValue415 = new com.spire.presentation.packages.sprawja((switch (0) { default -> {
                        joinrecoveredValue407: {
               if (arg3 >= 0) {
                        java.lang.String recoveredValue408 = "index";
                        recoveredValue412 = (java.lang.String)(recoveredValue408);
                        break joinrecoveredValue407;
                     } else {
                        java.lang.String recoveredValue410 = "length";
                        recoveredValue412 = (java.lang.String)(recoveredValue410);
                        break joinrecoveredValue407;
                     }
                     }
                        recoveredValue413 = "\\:|x|0u4f<d02;g8p0`u`0c {'w1";
                        recoveredValue414 = com.spire.presentation.packages.sprlfo.spr_u2156__u201C_((java.lang.String)(recoveredValue413));
                        yield (java.lang.String)(recoveredValue412);
                     } }), (java.lang.String)(recoveredValue414));
                     throw recoveredValue415;
                  }
                  int recoveredValue416 = ((com.spire.presentation.packages.sprvvja)(arg0)).spr_u2031__u2013_();
                  int recoveredValue417 = ((com.spire.presentation.packages.sprvvja)(arg0)).spr_u2440__u244A__uFEFF__u2014_((int)(0));
                  int recoveredValue418 = (arg2 - recoveredValue417);
                  int recoveredValue419 = (recoveredValue416 - recoveredValue418);
                  if (recoveredValue419 < arg3) {
                     com.spire.presentation.packages.sprquha recoveredValue423 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprlwz.spr_u2156__u201C_((java.lang.String)(("\bj!\u007f\"xgm)hg`\"b x/,0i5igc2xgc!,%c2b#\u007fgj(~gx/igm5~&ugc5,$c2b3,.\u007fgk5i&x\"~gx/m),3d\",)y*n\"~gc!,\"`\"a\"b3\u007fgj5c*,.b#i?,3cgx/igi)hgc!,3d\",4c2~$igo(`+i$x.c)\""))))));
                     throw recoveredValue423;
                  } else {
                     if (arg1 == null) {
                        if (arg3 <= 1) {
                           return;
                        } else {
                           java.lang.Object recoveredValue424 = com.spire.presentation.packages.sprvvja.spr_u3028__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg0));
                           java.lang.Object recoveredValue425 = recoveredValue424;
                           java.lang.Object recoveredValue430;
                           joinrecoveredValue426: {
                     if (arg1 == null) {
                              recoveredValue430 = (java.lang.Object)(null);
                              break joinrecoveredValue426;
                           } else {
                              java.lang.Object recoveredValue428 = com.spire.presentation.packages.sprvvja.spr_u3028__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg1));
                              recoveredValue430 = (java.lang.Object)(recoveredValue428);
                              break joinrecoveredValue426;
                           }
                           }
                           java.lang.Object recoveredValue431 = recoveredValue430;
                           boolean recoveredValue432 = ((java.lang.Object)(recoveredValue425) instanceof java.lang.Object[]);
                           java.lang.Object[] recoveredValue438;
                           joinrecoveredValue433: {
                     if ((recoveredValue432 ? 1 : 0) == 0) {
                              recoveredValue438 = (java.lang.Object[])(null);
                              break joinrecoveredValue433;
                           } else {
                              java.lang.Object[] recoveredValue435 = (java.lang.Object[])((java.lang.Object)(recoveredValue425));
                              java.lang.Object[] recoveredValue436 = (java.lang.Object[])((java.lang.Object)(recoveredValue435));
                              recoveredValue438 = (java.lang.Object[])(recoveredValue436);
                              break joinrecoveredValue433;
                           }
                           }
                           java.lang.Object[] recoveredValue439 = recoveredValue438;
                           java.lang.Object recoveredValue440 = null;
                           java.lang.Object[] recoveredValue452;
                           joinrecoveredValue441: {
                     if (recoveredValue439 == null) {
                              recoveredValue452 = (java.lang.Object[])((java.lang.Object[])(recoveredValue440));
                              break joinrecoveredValue441;
                           } else {
                              boolean recoveredValue443 = ((java.lang.Object)(recoveredValue431) instanceof java.lang.Object[]);
                              java.lang.Object[] recoveredValue449;
                              joinrecoveredValue444: {
                        if ((recoveredValue443 ? 1 : 0) == 0) {
                                 recoveredValue449 = (java.lang.Object[])(null);
                                 break joinrecoveredValue444;
                              } else {
                                 java.lang.Object[] recoveredValue446 = (java.lang.Object[])((java.lang.Object)(recoveredValue431));
                                 java.lang.Object[] recoveredValue447 = (java.lang.Object[])((java.lang.Object)(recoveredValue446));
                                 recoveredValue449 = (java.lang.Object[])(recoveredValue447);
                                 break joinrecoveredValue444;
                              }
                              }
                              java.lang.Object[] recoveredValue450 = recoveredValue449;
                              recoveredValue452 = (java.lang.Object[])(recoveredValue450);
                              break joinrecoveredValue441;
                           }
                           }
                           java.util.Comparator recoveredValue458;
                           joinrecoveredValue453: {
                     if (arg4 != null) {
                              recoveredValue458 = (java.util.Comparator)(arg4);
                              break joinrecoveredValue453;
                           } else {
                              com.spire.presentation.packages.sprqtq recoveredValue455 = com.spire.presentation.packages.sprqtq.spr_u2592__u2534_();
                              com.spire.presentation.packages.sprqtq recoveredValue456 = recoveredValue455;
                              recoveredValue458 = (java.util.Comparator)(recoveredValue456);
                              break joinrecoveredValue453;
                           }
                           }
                           if (recoveredValue439 == null) {
                              int recoveredValue459 = (arg2 + arg3);
                              int recoveredValue460 = (recoveredValue459 - 1);
                              com.spire.presentation.packages.sprvvja.spr_u2023__u244A__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg0), (com.spire.presentation.packages.sprvvja)(arg1), (java.util.Comparator)(recoveredValue458), (int)(arg2), (int)(recoveredValue460));
                              return;
                           } else {
                              if (arg1 == null) {
                                 int recoveredValue461 = (arg2 + arg3);
                                 int recoveredValue462 = (recoveredValue461 - 1);
                                 com.spire.presentation.packages.sprvvja.spr_u2158__u2447__uFEFF__u2014_((java.lang.Object[])(recoveredValue439), (java.lang.Object[])(recoveredValue452), (java.util.Comparator)(recoveredValue458), (int)(arg2), (int)(recoveredValue462));
                                 return;
                              } else {
                                 if (!(recoveredValue452 == null)) {
                                    int recoveredValue463 = (arg2 + arg3);
                                    int recoveredValue464 = (recoveredValue463 - 1);
                                    com.spire.presentation.packages.sprvvja.spr_u2158__u2447__uFEFF__u2014_((java.lang.Object[])(recoveredValue439), (java.lang.Object[])(recoveredValue452), (java.util.Comparator)(recoveredValue458), (int)(arg2), (int)(recoveredValue464));
                                    return;
                                 }
                                 int recoveredValue465 = (arg2 + arg3);
                                 int recoveredValue466 = (recoveredValue465 - 1);
                                 com.spire.presentation.packages.sprvvja.spr_u2023__u244A__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg0), (com.spire.presentation.packages.sprvvja)(arg1), (java.util.Comparator)(recoveredValue458), (int)(arg2), (int)(recoveredValue466));
                                 return;
                              }
                           }
                        }
                     } else {
                        int recoveredValue467 = ((com.spire.presentation.packages.sprvvja)(arg1)).spr_u2440__u244A__uFEFF__u2014_((int)(0));
                        int recoveredValue468 = (arg2 - recoveredValue467);
                        int recoveredValue469 = ((com.spire.presentation.packages.sprvvja)(arg1)).spr_u2031__u2013_();
                        int recoveredValue470 = (recoveredValue469 - arg3);
                        if (!(recoveredValue468 <= recoveredValue470)) {
                           com.spire.presentation.packages.sprquha recoveredValue474 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprlwz.spr_u2156__u201C_((java.lang.String)(("\bj!\u007f\"xgm)hg`\"b x/,0i5igc2xgc!,%c2b#\u007fgj(~gx/igm5~&ugc5,$c2b3,.\u007fgk5i&x\"~gx/m),3d\",)y*n\"~gc!,\"`\"a\"b3\u007fgj5c*,.b#i?,3cgx/igi)hgc!,3d\",4c2~$igo(`+i$x.c)\""))))));
                           throw recoveredValue474;
                        }
                        if (arg3 <= 1) {
                           return;
                        } else {
                           java.lang.Object recoveredValue475 = com.spire.presentation.packages.sprvvja.spr_u3028__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg0));
                           java.lang.Object recoveredValue476 = recoveredValue475;
                           java.lang.Object recoveredValue481;
                           joinrecoveredValue477: {
                     if (arg1 == null) {
                              recoveredValue481 = (java.lang.Object)(null);
                              break joinrecoveredValue477;
                           } else {
                              java.lang.Object recoveredValue479 = com.spire.presentation.packages.sprvvja.spr_u3028__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg1));
                              recoveredValue481 = (java.lang.Object)(recoveredValue479);
                              break joinrecoveredValue477;
                           }
                           }
                           java.lang.Object recoveredValue482 = recoveredValue481;
                           boolean recoveredValue483 = ((java.lang.Object)(recoveredValue476) instanceof java.lang.Object[]);
                           java.lang.Object[] recoveredValue489;
                           joinrecoveredValue484: {
                     if ((recoveredValue483 ? 1 : 0) == 0) {
                              recoveredValue489 = (java.lang.Object[])(null);
                              break joinrecoveredValue484;
                           } else {
                              java.lang.Object[] recoveredValue486 = (java.lang.Object[])((java.lang.Object)(recoveredValue476));
                              java.lang.Object[] recoveredValue487 = (java.lang.Object[])((java.lang.Object)(recoveredValue486));
                              recoveredValue489 = (java.lang.Object[])(recoveredValue487);
                              break joinrecoveredValue484;
                           }
                           }
                           java.lang.Object[] recoveredValue490 = recoveredValue489;
                           java.lang.Object recoveredValue491 = null;
                           java.lang.Object[] recoveredValue503;
                           joinrecoveredValue492: {
                     if (recoveredValue490 == null) {
                              recoveredValue503 = (java.lang.Object[])((java.lang.Object[])(recoveredValue491));
                              break joinrecoveredValue492;
                           } else {
                              boolean recoveredValue494 = ((java.lang.Object)(recoveredValue482) instanceof java.lang.Object[]);
                              java.lang.Object[] recoveredValue500;
                              joinrecoveredValue495: {
                        if ((recoveredValue494 ? 1 : 0) == 0) {
                                 recoveredValue500 = (java.lang.Object[])(null);
                                 break joinrecoveredValue495;
                              } else {
                                 java.lang.Object[] recoveredValue497 = (java.lang.Object[])((java.lang.Object)(recoveredValue482));
                                 java.lang.Object[] recoveredValue498 = (java.lang.Object[])((java.lang.Object)(recoveredValue497));
                                 recoveredValue500 = (java.lang.Object[])(recoveredValue498);
                                 break joinrecoveredValue495;
                              }
                              }
                              java.lang.Object[] recoveredValue501 = recoveredValue500;
                              recoveredValue503 = (java.lang.Object[])(recoveredValue501);
                              break joinrecoveredValue492;
                           }
                           }
                           java.util.Comparator recoveredValue509;
                           joinrecoveredValue504: {
                     if (arg4 != null) {
                              recoveredValue509 = (java.util.Comparator)(arg4);
                              break joinrecoveredValue504;
                           } else {
                              com.spire.presentation.packages.sprqtq recoveredValue506 = com.spire.presentation.packages.sprqtq.spr_u2592__u2534_();
                              com.spire.presentation.packages.sprqtq recoveredValue507 = recoveredValue506;
                              recoveredValue509 = (java.util.Comparator)(recoveredValue507);
                              break joinrecoveredValue504;
                           }
                           }
                           if (recoveredValue490 == null) {
                              int recoveredValue510 = (arg2 + arg3);
                              int recoveredValue511 = (recoveredValue510 - 1);
                              com.spire.presentation.packages.sprvvja.spr_u2023__u244A__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg0), (com.spire.presentation.packages.sprvvja)(arg1), (java.util.Comparator)(recoveredValue509), (int)(arg2), (int)(recoveredValue511));
                              return;
                           } else {
                              if (arg1 == null) {
                                 int recoveredValue512 = (arg2 + arg3);
                                 int recoveredValue513 = (recoveredValue512 - 1);
                                 com.spire.presentation.packages.sprvvja.spr_u2158__u2447__uFEFF__u2014_((java.lang.Object[])(recoveredValue490), (java.lang.Object[])(recoveredValue503), (java.util.Comparator)(recoveredValue509), (int)(arg2), (int)(recoveredValue513));
                                 return;
                              } else {
                                 if (!(recoveredValue503 == null)) {
                                    int recoveredValue514 = (arg2 + arg3);
                                    int recoveredValue515 = (recoveredValue514 - 1);
                                    com.spire.presentation.packages.sprvvja.spr_u2158__u2447__uFEFF__u2014_((java.lang.Object[])(recoveredValue490), (java.lang.Object[])(recoveredValue503), (java.util.Comparator)(recoveredValue509), (int)(arg2), (int)(recoveredValue515));
                                    return;
                                 }
                                 int recoveredValue516 = (arg2 + arg3);
                                 int recoveredValue517 = (recoveredValue516 - 1);
                                 com.spire.presentation.packages.sprvvja.spr_u2023__u244A__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg0), (com.spire.presentation.packages.sprvvja)(arg1), (java.util.Comparator)(recoveredValue509), (int)(arg2), (int)(recoveredValue517));
                                 return;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }


   public static sprapa spr_u2157__u2449__uFEFF__u2014_/* $VF was: spr⅗⑉﻿— */(sprvvja sprvvja) {
      return spr_u3028__u2449__uFEFF__u2014_/* $VF was: spr〨⑉﻿— */(sprvvja) instanceof Object[] ? new sprkeka(sprvvja) : new sprtbka(sprvvja);
   }

   public static void spr_u232B__u244A__uFEFF__u2014_/* $VF was: spr⌫⑊﻿— */(sprvvja sprvvja, int i, int j) {
      if (sprvvja == null) {
         throw new sprkyja("array");
      }

      if (sprvvja.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() > 1) {
         throw new sprbhia(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a|9kua<|2~021{8w;a<};24`'s,aus'wua b%}'f0v{"));
      }

      if (i >= sprvvja.spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(0) && j >= 0) {
         if (i > sprvvja.spr_u232E__u2447__uFEFF__u2014_/* $VF was: spr⌮⑇﻿— */(0) + 1 - j) {
            throw new sprquha(
               sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "]3t&w!24|129w;u!zue0`02:g!2:tup:g;v&23}'2!z024`'s,2:`uq:g;fu{&22`0s!w'2!z4|uf=wu| \u007f7w'2:tuw9w8w;f&23`:\u007fu{;v0juf:2!z020|12:tuf=wua:g'q026}9~0q!{:|{"
               )
            );
         }

         int k = i + j - 1;
         Object object;
         Object[] aobject = (object = spr_u3028__u2449__uFEFF__u2014_/* $VF was: spr〨⑉﻿— */(sprvvja)) instanceof Object[] ? (Object[])object : null;
         if (aobject != null) {
            for (int l = i; l < k; l = i) {
               Object object1 = aobject[i];
               aobject[i] = aobject[k];
               i++;
               aobject[k] = object1;
               k--;
            }
         } else {
            sprapa sprapa = spr_u2157__u2449__uFEFF__u2014_/* $VF was: spr⅗⑉﻿— */(sprvvja);

            for (int i1 = i; i1 < k; i1 = i) {
               sprapa.spr_u2109__u201C_/* $VF was: spr℉“ */(i++, k);
               k--;
            }
         }
      } else {
         throw new sprawja(i < 0 ? "index" : "length", sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("B(bjb\"k&x.z\",)y*n\"~g~\"}2e5i#\""));
      }
   }

      public static void spr_u203B__u2449__uFEFF__u2014_(com.spire.presentation.packages.sprvvja arg0, com.spire.presentation.packages.sprvvja arg1, long arg2) {
      int recoveredValue0 = (arg2 > 0L ? 1 : arg2 == 0L ? 0 : -1);
      if (recoveredValue0 < 0) {
         com.spire.presentation.packages.sprawja recoveredValue5 = new com.spire.presentation.packages.sprawja((java.lang.String)(("length")), (java.lang.String)((com.spire.presentation.packages.sprlwz.spr_u2156__u201C_((java.lang.String)(("Z&`2iga2\u007f3,%ig2z,w,&b#,{1gE)xt>iA&t\u0011m+y\"\""))))));
         throw recoveredValue5;
      } else {
         int recoveredValue6 = (arg2 > 2147483647L ? 1 : arg2 == 2147483647L ? 0 : -1);
         if (!(recoveredValue6 <= 0)) {
            com.spire.presentation.packages.sprawja recoveredValue11 = new com.spire.presentation.packages.sprawja((java.lang.String)(("length")), (java.lang.String)((com.spire.presentation.packages.sprlwz.spr_u2156__u201C_((java.lang.String)(("Z&`2iga2\u007f3,%ig2z,w,&b#,{1gE)xt>iA&t\u0011m+y\"\""))))));
            throw recoveredValue11;
         }
         int recoveredValue12 = (int)(arg2);
         com.spire.presentation.packages.sprvvja.spr_u215D__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg0), (com.spire.presentation.packages.sprvvja)(arg1), (int)(recoveredValue12));
         return;
      }
   }


   public static int spr_u250F__u2449__uFEFF__u2014_/* $VF was: spr┏⑉﻿— */(sprvvja sprvvja, Object object) {
      if (sprvvja == null) {
         throw new sprkyja("array");
      } else {
         return sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */() == 0
            ? sprvvja.spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(0) - 1
            : spr_u2120__u2449__uFEFF__u2014_/* $VF was: spr℠⑉﻿— */(sprvvja, object, sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */() - 1);
      }
   }

   public int spr_u2031__u2013_/* $VF was: spr‱– */() {
      return (int)sprmcka.spr_u232C__u2449__uFEFF__u2014_/* $VF was: spr⌬⑉﻿— */(this.spr_u2588__u2446__uFEFF__u2014_/* $VF was: spr█⑆﻿— */());
   }

      public static void spr_u2449__u244A__uFEFF__u2014_(com.spire.presentation.packages.sprvvja arg0, com.spire.presentation.packages.sprvvja arg1, java.util.Comparator arg2) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue3 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprlfo.spr_u2156__u201C_((java.lang.String)(("y0k&"))))));
         throw recoveredValue3;
      }
      int recoveredValue4 = ((com.spire.presentation.packages.sprvvja)(arg0)).spr_u2440__u244A__uFEFF__u2014_((int)(0));
      int recoveredValue5 = ((com.spire.presentation.packages.sprvvja)(arg0)).spr_u2031__u2013_();
      com.spire.presentation.packages.sprvvja.spr_u215B__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg0), (com.spire.presentation.packages.sprvvja)(arg1), (int)(recoveredValue4), (int)(recoveredValue5), (java.util.Comparator)(arg2));
      return;
   }


   public static int spr_u2554__u2449__uFEFF__u2014_/* $VF was: spr╔⑉﻿— */(sprvvja sprvvja, Object object, int i, int j) {
      if (sprvvja == null) {
         throw new sprkyja("array");
      }

      if (sprvvja.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() > 1) {
         throw new sprbhia(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a|9kua<|2~021{8w;a<};24`'s,aus'wua b%}'f0v{"));
      }

      if (j >= 0 && i >= sprvvja.spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(0) && i - 1 <= sprvvja.spr_u232E__u2447__uFEFF__u2014_/* $VF was: spr⌮⑇﻿— */(0) - j) {
         int k = i + j;

         int l;
         for (int i1 = l = i; i1 < k; i1 = ++l) {
            if (sprriia.spr_u2533__u2019_/* $VF was: spr┳’ */(sprvvja.spr_u2440__u2449__uFEFF__u2014_/* $VF was: spr⑀⑉﻿— */(l), object)) {
               return l;
            }
         }

         return sprvvja.spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(0) - 1;
      } else {
         sprawja sprawja = new sprawja();
         String s;
         int j1;
         if (j < 0) {
            s = "count";
            j1 = j;
         } else {
            s = sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("4x&~3E)h\"t");
            j1 = j;
         }

         sprawja = new sprawja(
            s,
            j1 < 0
               ? sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016} |!28g&fup02%}&{!{#wus;vuq:g;fu\u007f a!2'w3w'2!}usu~:q4f<};2\"{!z<|uf=wua!`<|2=4`'s,=6}9~0q!{:|{")
               : sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eb#i?,0m4,(y3,(jg~&b ii,\ny4xgn\",)c)!)i m3e1igm)hg`\"\u007f4,3d&bgx/ig\u007f.v\",(jgx/igo(`+i$x.c)\"")
         );
         throw sprawja;
      }
   }

   public static <T> void spr_u2522__u2449__uFEFF__u2014_/* $VF was: spr┢⑉﻿— */(T[] aobject) {
      if (aobject == null) {
         throw new sprkyja("array");
      }

      spr_u203B__u244A__uFEFF__u2014_/* $VF was: spr※⑊﻿— */(aobject, spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject).spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(0), aobject.length, null);
   }

   public static <T> sprdz<T> spr_u3020__u2449__uFEFF__u2014_/* $VF was: spr〠⑉﻿— */(T[] aobject) {
      sprvvja sprvvja;
      return (sprvvja = spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject)) == null ? null : spr_u257A__u2447__uFEFF__u2014_/* $VF was: spr╺⑇﻿— */(sprvvja);
   }

   public static <T> int spr_u2030__u2042__uFEFF__u2014_/* $VF was: spr‰⁂﻿— */(T[] aobject, T object, int i, int j) {
      if (aobject == null) {
         throw new sprkyja("array");
      }

      if (i >= spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject).spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(0) && i <= spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject).spr_u232E__u2447__uFEFF__u2014_/* $VF was: spr⌮⑇﻿— */(0)) {
         if (j >= 0 && i - j + 1 >= spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject).spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(0)) {
            sprggka sprggka = new sprggka();

            int k;
            for (int l = k = i; l >= i - j + 1; l = --k) {
               if (sprggka.spr_u2533__u2019_/* $VF was: spr┳’ */(aobject[k], object)) {
                  return k;
               }
            }

            return -1;
         } else {
            throw new sprawja(
               "count",
               sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016} |!28g&fup02%}&{!{#wus;vuq:g;fu\u007f a!2'w3w'2!}usu~:q4f<};2\"{!z<|uf=wua!`<|2=4`'s,=6}9~0q!{:|{")
            );
         }
      } else {
         throw new sprawja(
            sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("a!s'f\u001c|1w-"),
            sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eb#i?,0m4,(y3,(jg~&b ii,\ny4xgn\",)c)!)i m3e1igm)hg`\"\u007f4,3d&bgx/ig\u007f.v\",(jgx/igo(`+i$x.c)\"")
         );
      }
   }

   public static void spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja sprvvja, int i, sprvvja sprvvja2, int j, int k) {
      if (sprvvja == null) {
         throw new sprkyja(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f(y5o\"M5~&u"));
      }

      if (sprvvja2 == null) {
         throw new sprkyja(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("v0a!{;s!{:|\u0014`'s,"));
      }

      if (k < 0) {
         throw new sprawja("length", sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("B(bjb\"k&x.z\",)y*n\"~g~\"}2e5i#\""));
      }

      if (i < 0) {
         throw new sprawja(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("&} `6w\u001c|1w-"), sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("B(bjb\"k&x.z\",)y*n\"~g~\"}2e5i#\""));
      }

      if (j < 0) {
         throw new sprawja(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("v0a!{;s!{:|\u001c|1w-"), sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("B(bjb\"k&x.z\",)y*n\"~g~\"}2e5i#\""));
      }

      if (i > sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */() - k) {
         throw new sprquha("length");
      }

      if (j > sprvvja2.spr_u2031__u2013_/* $VF was: spr‱– */() - k) {
         String[] astring = new String[2];
         boolean flag1 = true;
         astring[0] = sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011w&f<|4f<};24`'s,2\"s&2;}!29};uuw;} u=<uQ=w6yu");
         astring[1] = sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("#i4x\u000eb#i?,&b#,+i)k3dk,&b#,3d\",&~5m>+4,+c0i5,%c2b#\u007f");
         String s = sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
         throw new sprquha(s, sprraia.spr_u201D_);
      }

      if (sprvvja.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() != sprvvja2.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */()) {
         throw new sprbhia(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("S'`4k&28g&fup02:tua4\u007f02&{/w{"));
      }

      Class oclass = sprmcka.spr_u2557__u2449__uFEFF__u2014_/* $VF was: spr╗⑉﻿— */(sprvvja.spr_u2588__u2446__uFEFF__u2014_/* $VF was: spr█⑆﻿— */());
      Class oclass1 = sprmcka.spr_u2557__u2449__uFEFF__u2014_/* $VF was: spr╗⑉﻿— */(sprvvja2.spr_u2588__u2446__uFEFF__u2014_/* $VF was: spr█⑆﻿— */());
      boolean flag;
      if ((flag = spryhea.class.isAssignableFrom(oclass))
         || sprvvja.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() != 1
         || !spr_u2508__u2449__uFEFF__u2014_/* $VF was: spr┈⑉﻿— */(sprvvja, i, sprvvja2, j, k)) {
         if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(spr_u3028__u2449__uFEFF__u2014_/* $VF was: spr〨⑉﻿— */(sprvvja), spr_u3028__u2449__uFEFF__u2014_/* $VF was: spr〨⑉﻿— */(sprvvja2))
            && spr_u2476__u251F_/* $VF was: spr⑶┟ */(i, j, k)) {
            sprvvja sprvvjax;
            sprvvja sprvvjaxx = sprvvjax = spr_u232D__u2042__uFEFF__u2014_/* $VF was: spr⌭⁂﻿— */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(oclass), k);
            spr_u2590__u2447__uFEFF__u2014_/* $VF was: spr▐⑇﻿— */(sprvvja, i, sprvvjax, 0, k, flag);
            spr_u2590__u2447__uFEFF__u2014_/* $VF was: spr▐⑇﻿— */(sprvvjaxx, 0, sprvvja, j, k, false);
         } else {
            spr_u2590__u2447__uFEFF__u2014_/* $VF was: spr▐⑇﻿— */(sprvvja, i, sprvvja2, j, k, flag);
         }
      }
   }

   public Object spr_u2440__u2449__uFEFF__u2014_/* $VF was: spr⑀⑉﻿— */(int i) {
      return spr_u2536__u2449__uFEFF__u2014_/* $VF was: spr┶⑉﻿— */(this.spr_u2507__u244A__uFEFF__u2014_/* $VF was: spr┇⑊﻿— */(), this.spr_u2501__u244A__uFEFF__u2014_/* $VF was: spr━⑊﻿— */(), i);
   }

   public static sprvvja spr_u2243__u2158_/* $VF was: spr≃⅘ */(Object object) {
      return spr_u2534__u2449__uFEFF__u2014_/* $VF was: spr┴⑉﻿— */(object, 1, false);
   }

   public Object spr_u2557__u2018_/* $VF was: spr╗‘ */(int i) {
      if (this.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() != 1) {
         throw new sprquha(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006~5m>,0m4,)c3,&,(b\"!#e*i)\u007f.c)m+,&~5m>\""));
      } else if (i >= this.spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(0) && i <= this.spr_u232E__u2447__uFEFF__u2014_/* $VF was: spr⌮⑇﻿— */(0)) {
         return this.spr_u2440__u2449__uFEFF__u2014_/* $VF was: spr⑀⑉﻿— */(i);
      } else {
         throw new sprdeja(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("<|1w-2<au} f&{1wuf=wu`4|2wu}32#s9{12<|1w-w&23}'2!z026g'`0|!2\u0014`'s,"));
      }
   }

   public Object spr_u258D__u2449__uFEFF__u2014_/* $VF was: spr▍⑉﻿— */(int... aint) {
      if (aint == null) {
         throw new sprkyja(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("e)h.o\"\u007f"));
      } else if (this.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() != aint.length) {
         throw new sprquha(
            sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001z02;g8p0`u}321{8w;a<};au{;2!z026g'`0|!2\u0014`'s,2<au|:fuw$g4~uf:2!z02;g8p0`u}320~0\u007f0|!au{;2<|1{6w&")
         );
      } else {
         return this.spr_u250C__u2449__uFEFF__u2014_/* $VF was: spr┌⑉﻿— */(aint);
      }
   }

   public static <TKey, TValue> void spr_u2328__u2449__uFEFF__u2014_/* $VF was: spr⌨⑉﻿— */(TKey[] aobject, TValue[] aobject1, int i, int j) {
      spr_u00AC__u2447__uFEFF__u2014_/* $VF was: spr¬⑇﻿— */(aobject, aobject1, i, j, null);
   }

   public static <T> int spr_u25D0__u2042__uFEFF__u2014_/* $VF was: spr◐⁂﻿— */(T[] aobject, T object, int i, int j) {
      if (aobject == null) {
         throw new sprkyja("array");
      }

      if (j >= 0
         && i >= spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject).spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(0)
         && i - 1 <= spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject).spr_u232E__u2447__uFEFF__u2014_/* $VF was: spr⌮⑇﻿— */(0) - j) {
         int k = i + j;
         sprggka sprggka = new sprggka();

         int l;
         for (int i1 = l = i; i1 < k; i1 = ++l) {
            if (sprggka.spr_u2533__u2019_/* $VF was: spr┳’ */(aobject[l], object)) {
               return l;
            }
         }

         return -1;
      } else {
         sprawja sprawja = new sprawja();
         String s;
         int j1;
         if (j < 0) {
            s = "count";
            j1 = j;
         } else {
            s = sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("4x&~3E)h\"t");
            j1 = j;
         }

         sprawja = new sprawja(
            s,
            j1 < 0
               ? sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016} |!28g&fup02%}&{!{#wus;vuq:g;fu\u007f a!2'w3w'2!}usu~:q4f<};2\"{!z<|uf=wua!`<|2=4`'s,=6}9~0q!{:|{")
               : sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eb#i?,0m4,(y3,(jg~&b ii,\ny4xgn\",)c)!)i m3e1igm)hg`\"\u007f4,3d&bgx/ig\u007f.v\",(jgx/igo(`+i$x.c)\"")
         );
         throw sprawja;
      }
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      if (this.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() > 1) {
         throw new sprrdia();
      }

      sprmcka sprmcka = this.spr_u2588__u2446__uFEFF__u2014_();
      sprvvja sprvvja;
      this.copyTo(
         sprvvja = spr_u232D__u2042__uFEFF__u2014_/* $VF was: spr⌭⁂﻿— */(
            spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprmcka.spr_u2557__u2449__uFEFF__u2014_/* $VF was: spr╗⑉﻿— */(sprmcka)),
            (int)sprmcka.spr_u232C__u2449__uFEFF__u2014_/* $VF was: spr⌬⑉﻿— */(sprmcka)
         ),
         0
      );
      return sprvvja;
   }

   @Override
   public int spr_u3028__u00AC_/* $VF was: spr〨¬ */(Object object) {
      throw new sprmmia(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016}9~0q!{:|ue4au}32423{-w12&{/w{"));
   }

   public static int spr_u2551__u2449__uFEFF__u2014_/* $VF was: spr║⑉﻿— */(sprvvja sprvvja, Object object) {
      if (sprvvja == null) {
         throw new sprkyja("array");
      } else {
         return spr_u2554__u2449__uFEFF__u2014_/* $VF was: spr╔⑉﻿— */(sprvvja, object, 0, sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */());
      }
   }

   public static <T> int spr_u250B__u203B__uFEFF__u2014_/* $VF was: spr┋※﻿— */(T[] aobject, T object, Comparator<T> comparator) {
      if (aobject == null) {
         throw new sprkyja("array");
      } else {
         return spr_u2447__u203B__uFEFF__u2014_/* $VF was: spr⑇※﻿— */(aobject, 0, spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject).spr_u2031__u2013_/* $VF was: spr‱– */(), object, comparator);
      }
   }

   public static void spr_u2556__u2449__uFEFF__u2014_/* $VF was: spr╖⑉﻿— */(sprvvja sprvvja) {
      if (sprvvja == null) {
         throw new sprkyja("array");
      }

      spr_u232B__u244A__uFEFF__u2014_/* $VF was: spr⌫⑊﻿— */(sprvvja, sprvvja.spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(0), sprvvja.spr_u2018__u250A_/* $VF was: spr‘┊ */(0));
   }

   public void spr_u2593__u2449__uFEFF__u2014_/* $VF was: spr▓⑉﻿— */(sprvvja sprvvja, long i) {
      if (i >= 0L && i <= 2147483647L) {
         this.copyTo(sprvvja, (int)i);
      } else {
         throw new sprawja("index", sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z&`2iga2\u007f3,%ig2z,w,&b#,{1gE)xt>iA&t\u0011m+y\"\""));
      }
   }

      public static void spr_u215D__u2449__uFEFF__u2014_(com.spire.presentation.packages.sprvvja arg0, com.spire.presentation.packages.sprvvja arg1, int arg2) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue3 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprlfo.spr_u2156__u201C_((java.lang.String)(("&} `6w\u0014`'s,"))))));
         throw recoveredValue3;
      }
      if (!(arg1 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue7 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprlwz.spr_u2156__u201C_((java.lang.String)(("#i4x.b&x.c)M5~&u"))))));
         throw recoveredValue7;
      }
      int recoveredValue8 = ((com.spire.presentation.packages.sprvvja)(arg0)).spr_u2440__u244A__uFEFF__u2014_((int)(0));
      int recoveredValue9 = ((com.spire.presentation.packages.sprvvja)(arg1)).spr_u2440__u244A__uFEFF__u2014_((int)(0));
      com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(arg0), (int)(recoveredValue8), (com.spire.presentation.packages.sprvvja)(arg1), (int)(recoveredValue9), (int)(arg2));
      return;
   }


   public static <TKey, TValue> void spr_u25A9__u2446__uFEFF__u2014_/* $VF was: spr▩⑆﻿— */(TKey[] aobject, TValue[] aobject1, Comparator<TKey> comparator) {
      if (aobject == null) {
         throw new sprkyja(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("y0k&"));
      }

      spr_u00AC__u2447__uFEFF__u2014_/* $VF was: spr¬⑇﻿— */(aobject, aobject1, 0, aobject.length, comparator);
   }

   @Override
   public boolean spr_u233E__u00A9_/* $VF was: spr⌾© */() {
      return true;
   }

   @Override
   public void spr_u2500__u00AC_/* $VF was: spr─¬ */(int i, Object object) {
      if (i < this.spr_u2031__u2013_/* $VF was: spr‱– */() && i >= 0) {
         if (this.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() > 1) {
            throw new sprquha(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a|9kua<|2~021{8w;a<};24`'s,aus'wua b%}'f0v{"));
         }

         this.spr_u253A__u2449__uFEFF__u2014_/* $VF was: spr┺⑉﻿— */(object, i);
      } else {
         throw new sprawja("index");
      }
   }

   public static int spr_u2592__u2447__uFEFF__u2014_/* $VF was: spr▒⑇﻿— */(sprvvja sprvvja, Object object, int i, int j) {
      if (sprvvja == null) {
         throw new sprkyja("array");
      }

      if (sprvvja.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() > 1) {
         throw new sprbhia(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("C)`>,4e)k+igh.a\"b4e(bgm5~&u4,&~\",4y7|(~3i#\""));
      }

      int k = sprvvja.spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(0);
      if (sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */() == 0) {
         return k - 1;
      }

      if (i >= k && i <= sprvvja.spr_u232E__u2447__uFEFF__u2014_/* $VF was: spr⌮⑇﻿— */(0)) {
         if (j >= 0 && i - j + 1 >= k) {
            int l;
            for (int i1 = l = i; i1 >= i - j + 1; i1 = --l) {
               if (sprriia.spr_u2533__u2019_/* $VF was: spr┳’ */(sprvvja.spr_u2440__u2449__uFEFF__u2014_/* $VF was: spr⑀⑉﻿— */(l), object)) {
                  return l;
               }
            }

            return k - 1;
         } else {
            throw new sprawja(
               "count",
               sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016} |!28g&fup02%}&{!{#wus;vuq:g;fu\u007f a!2'w3w'2!}usu~:q4f<};2\"{!z<|uf=wua!`<|2=4`'s,=6}9~0q!{:|{")
            );
         }
      } else {
         throw new sprawja(
            sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("a!s'f\u001c|1w-"),
            sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eb#i?,0m4,(y3,(jg~&b ii,\ny4xgn\",)c)!)i m3e1igm)hg`\"\u007f4,3d&bgx/ig\u007f.v\",(jgx/igo(`+i$x.c)\"")
         );
      }
   }

   public static int spr_u258B__u2447__uFEFF__u2014_/* $VF was: spr▋⑇﻿— */(sprvvja sprvvja, int i, int j, Object object) {
      if (sprvvja == null) {
         throw new sprkyja("array");
      } else if (sprvvja.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() > 1) {
         throw new sprbhia(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("C)`>,4e)k+igh.a\"b4e(bgm5~&u4,&~\",4y7|(~3i#\""));
      } else if (i < sprvvja.spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(0)) {
         throw new sprawja("index", sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("{;v0ju{&29w&auf=s;2!z029}\"w'27} |12:tus'`4k{"));
      } else if (j < 0) {
         throw new sprawja("length", sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("B(bjb\"k&x.z\",)y*n\"~g~\"}2e5i#\""));
      } else if (i > sprvvja.spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(0) + sprvvja.spr_u2018__u250A_/* $VF was: spr‘┊ */(0) - j) {
         throw new sprquha(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("<|1w-24|129w;u!zuv:2;}!2&b0q<t,242#s9{12's;u02<|us'`4k{"));
      } else if (sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */() == 0) {
         return -1;
      } else if (object != null && !(object instanceof Comparable)) {
         throw new sprquha(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("1m+y\",#c\"\u007fgb(xg\u007f2|7c5xgE\u0004c*|&~&n+i"));
      } else {
         return spr_u258E__u2449__uFEFF__u2014_/* $VF was: spr▎⑉﻿— */(sprvvja, i, j, object, null);
      }
   }

   public static <T> sprsvja<T> spr_u2520__u2447__uFEFF__u2014_/* $VF was: spr┠⑇﻿— */(T[] aobject) {
      if (aobject == null) {
         throw new sprkyja("array");
      } else {
         return new sprsvja<>(spr_u3020__u2449__uFEFF__u2014_/* $VF was: spr〠⑉﻿— */((T[])aobject));
      }
   }

   public abstract sprmcka spr_u2588__u2446__uFEFF__u2014_/* $VF was: spr█⑆﻿— */();

   public static <T> sprdz<T> spr_u257A__u2447__uFEFF__u2014_/* $VF was: spr╺⑇﻿— */(sprvvja sprvvja) {
      return new sprmaka<>(sprvvja, null);
   }

   public int spr_u232E__u2447__uFEFF__u2014_/* $VF was: spr⌮⑇﻿— */(int i) {
      if (i < 0) {
         throw new sprdeja(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("1{8w;a<};2<au~0a&2!z4|uh0`:"));
      } else if (i >= this.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */()) {
         throw new sprdeja(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("#e*i)\u007f.c),.\u007fgi6y&`gx(,(~gk5i&x\"~gx/m),\u0015m)g"));
      } else {
         return sprmcka.spr_u2339__u2449__uFEFF__u2014_/* $VF was: spr⌹⑉﻿— */(this.spr_u2588__u2446__uFEFF__u2014_/* $VF was: spr█⑆﻿— */())[i];
      }
   }

   public static sprvvja spr_u253D__u2042__uFEFF__u2014_/* $VF was: spr┽⁂﻿— */(sprvfia sprvfia, int i, int j) {
      int[] aint1 = new int[2];
      boolean flag = true;
      aint1[0] = i;
      aint1[1] = j;
      int[] aint = aint1;
      return spr_u2328__u2042__uFEFF__u2014_/* $VF was: spr⌨⁂﻿— */(sprvfia, aint);
   }

   public void spr_u222B__u2447__uFEFF__u2014_/* $VF was: spr∫⑇﻿— */(Object object, int... aint) {
      if (aint == null) {
         throw new sprkyja(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("<|1{6w&"));
      }

      if (this.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() != aint.length) {
         throw new sprquha(
            sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("X/igb2a%i5,(jgh.a\"b4e(b4,.bgx/igo2~5i)xgM5~&uge4,)c3,\"}2m+,3cgx/igb2a%i5,(jgi+i*i)x4,.bge)h.o\"\u007f")
         );
      }

      this.spr_u2247__u2447__uFEFF__u2014_/* $VF was: spr≇⑇﻿— */(object, aint);
   }

   public static <T> int spr_u2447__u203B__uFEFF__u2014_/* $VF was: spr⑇※﻿— */(T[] aobject, int i, int j, T object, Comparator<T> comparator) {
      if (aobject == null) {
         throw new sprkyja("array");
      }

      if (i < 0) {
         throw new sprawja("index", sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b};?;w2s!{#wu| \u007f7w'2'w$g<`0v{"));
      }

      if (j < 0) {
         throw new sprawja("length", sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("B(bjb\"k&x.z\",)y*n\"~g~\"}2e5i#\""));
      }

      if (i > spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject).spr_u2031__u2013_/* $VF was: spr‱– */() - j) {
         throw new sprquha(
            sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "]3t&w!24|129w;u!zue0`02:g!2:tup:g;v&23}'2!z024`'s,2:`uq:g;fu{&22`0s!w'2!z4|uf=wu| \u007f7w'2:tuw9w8w;f&23`:\u007fu{;v0juf:2!z020|12:tuf=wua:g'q026}9~0q!{:|{"
            )
         );
      }

      if (comparator == null) {
         comparator = sprqtq.spr_u2592__u2534_/* $VF was: spr▒┴ */();
      }

      int k = i;
      int l = i + j - 1;
      int i1 = 0;

      try {
         while (k <= l) {
            int j1 = k + (l - k) / 2;
            if ((i1 = comparator.compare(object, aobject[j1])) == 0) {
               return j1;
            }

            if (i1 < 0) {
               l = j1 - 1;
            } else {
               k = j1 + 1;
            }
         }
      } catch (sprcqq sprcqq) {
         throw new spreica(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004c*|&~\"~gx/~\"{gm),\"t$i7x.c)\""), sprcqq);
      }

      return ~k;
   }

   public void spr_u25A6__u2447__uFEFF__u2014_/* $VF was: spr▦⑇﻿— */(Object object, int i, int j, int k) {
      if (this.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() != 3) {
         throw new sprquha(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001z026g'`0|!2\u0014`'s,21}0au|:fuz4d020j4q!~,2!z'w021{8w;a<};a{"));
      }

      if (i < this.spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(0) || i > this.spr_u232E__u2447__uFEFF__u2014_/* $VF was: spr⌮⑇﻿— */(0)) {
         throw new sprdeja(
            sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "E)h\"tv,.\u007fgc2x4e#igx/ig~&b igc!,1m+e#,.b#i?i4,!c5,3d\",$c5~\"\u007f7c)h.b ,#e*i)\u007f.c),(jgx/igo2~5i)xgM5~&u"
            )
         );
      }

      if (j < this.spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(1) || j > this.spr_u232E__u2447__uFEFF__u2014_/* $VF was: spr⌮⑇﻿— */(1)) {
         throw new sprdeja(
            sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c|1w- u{&2:g!a<v02!z02's;u02:tud4~<vu{;v0j0aut:`uf=wuq:`'w&b:|1{;uuv<\u007f0|&{:|u}32!z026g'`0|!2\u0014`'s,")
         );
      }

      if (k >= this.spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(2) && k <= this.spr_u232E__u2447__uFEFF__u2014_/* $VF was: spr⌮⑇﻿— */(2)) {
         int[] aint1 = new int[3];
         boolean flag = true;
         aint1[0] = i;
         aint1[1] = j;
         aint1[2] = k;
         int[] aint = aint1;
         this.spr_u2247__u2447__uFEFF__u2014_/* $VF was: spr≇⑇﻿— */(object, aint);
      } else {
         throw new sprdeja(
            sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "E)h\"tt,.\u007fgc2x4e#igx/ig~&b igc!,1m+e#,.b#i?i4,!c5,3d\",$c5~\"\u007f7c)h.b ,#e*i)\u007f.c),(jgx/igo2~5i)xgM5~&u"
            )
         );
      }
   }

   public abstract sprasa spr_u253E__u2446__uFEFF__u2014_/* $VF was: spr┾⑆﻿— */(int i, int j);

   @Override
   public int size() {
      return this.spr_u2031__u2013_/* $VF was: spr‱– */();
   }

   public static <T> int spr_u254B__u2447__uFEFF__u2014_/* $VF was: spr╋⑇﻿— */(T[] aobject, T object) {
      if (aobject == null) {
         throw new sprkyja("array");
      } else {
         return spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject).spr_u2031__u2013_/* $VF was: spr‱– */() == 0
            ? -1
            : spr_u257E__u2447__uFEFF__u2014_/* $VF was: spr╾⑇﻿— */(aobject, object, spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject).spr_u2031__u2013_/* $VF was: spr‱– */() - 1);
      }
   }

   public Object spr_u25CD__u2447__uFEFF__u2014_/* $VF was: spr◍⑇﻿— */(int i, int j) {
      if (this.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() != 2) {
         throw new sprquha(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001z026g'`0|!2\u0014`'s,21}0au|:fuz4d020j4q!~,2!e:21{8w;a<};a{"));
      } else if (i < this.spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(0) || i > this.spr_u232E__u2447__uFEFF__u2014_/* $VF was: spr⌮⑇﻿— */(0)) {
         throw new sprdeja(
            sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "E)h\"tv,.\u007fgc2x4e#igx/ig~&b igc!,1m+e#,.b#i?i4,!c5,3d\",$c5~\"\u007f7c)h.b ,#e*i)\u007f.c),(jgx/igo2~5i)xgM5~&u"
            )
         );
      } else if (j >= this.spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(1) && j <= this.spr_u232E__u2447__uFEFF__u2014_/* $VF was: spr⌮⑇﻿— */(1)) {
         int[] aint1 = new int[2];
         boolean flag = true;
         aint1[0] = i;
         aint1[1] = j;
         int[] aint = aint1;
         return this.spr_u250C__u2449__uFEFF__u2014_/* $VF was: spr┌⑉﻿— */(aint);
      } else {
         throw new sprdeja(
            sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c|1w- u{&2:g!a<v02!z02's;u02:tud4~<vu{;v0j0aut:`uf=wuq:`'w&b:|1{;uuv<\u007f0|&{:|u}32!z026g'`0|!2\u0014`'s,")
         );
      }
   }

   public static <TKey, TValue> void spr_u00AC__u2447__uFEFF__u2014_/* $VF was: spr¬⑇﻿— */(TKey[] aobject, TValue[] aobject1, int i, int j, Comparator<TKey> comparator) {
      if (aobject == null) {
         throw new sprkyja(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */(",i>\u007f"));
      }

      if (i >= 0 && j >= 0) {
         if (aobject.length - i >= j && (aobject1 == null || i <= aobject1.length - j)) {
            if (comparator == null) {
               comparator = sprqtq.spr_u2592__u2534_/* $VF was: spr▒┴ */();
            }

            if (j > 1) {
               if (comparator != null && comparator != sprqtq.spr_u2592__u2534_/* $VF was: spr▒┴ */()) {
                  spr_u2156__u2446__uFEFF__u2014_/* $VF was: spr⅖⑆﻿— */(aobject, aobject1, i, i + j - 1, comparator);
                  return;
               }

               spr_u2156__u2446__uFEFF__u2014_/* $VF was: spr⅖⑆﻿— */(aobject, aobject1, i, i + j - 1, sprqtq.spr_u2592__u2534_/* $VF was: spr▒┴ */());
            }
         } else {
            throw new sprquha(
               sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\bj!\u007f\"xgm)hg`\"b x/,0i5igc2xgc!,%c2b#\u007fgj(~gx/igm5~&ugc5,$c2b3,.\u007fgk5i&x\"~gx/m),3d\",)y*n\"~gc!,\"`\"a\"b3\u007fgj5c*,.b#i?,3cgx/igi)hgc!,3d\",4c2~$igo(`+i$x.c)\""
               )
            );
         }
      } else {
         throw new sprawja(j < 0 ? "length" : "index", sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\:|x|0u4f<d02;g8p0`u`0c {'w1"));
      }
   }

   public Object spr_u215C__u2446__uFEFF__u2014_/* $VF was: spr⅜⑆﻿— */(int i, int j, int k) {
      if (this.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() != 3) {
         throw new sprquha(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001z026g'`0|!2\u0014`'s,21}0au|:fuz4d020j4q!~,2!z'w021{8w;a<};a{"));
      } else if (i < this.spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(0) || i > this.spr_u232E__u2447__uFEFF__u2014_/* $VF was: spr⌮⑇﻿— */(0)) {
         throw new sprdeja(
            sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "E)h\"tv,.\u007fgc2x4e#igx/ig~&b igc!,1m+e#,.b#i?i4,!c5,3d\",$c5~\"\u007f7c)h.b ,#e*i)\u007f.c),(jgx/igo2~5i)xgM5~&u"
            )
         );
      } else if (j < this.spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(1) || j > this.spr_u232E__u2447__uFEFF__u2014_/* $VF was: spr⌮⑇﻿— */(1)) {
         throw new sprdeja(
            sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c|1w- u{&2:g!a<v02!z02's;u02:tud4~<vu{;v0j0aut:`uf=wuq:`'w&b:|1{;uuv<\u007f0|&{:|u}32!z026g'`0|!2\u0014`'s,")
         );
      } else if (k >= this.spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(2) && k <= this.spr_u232E__u2447__uFEFF__u2014_/* $VF was: spr⌮⑇﻿— */(2)) {
         int[] aint1 = new int[3];
         boolean flag = true;
         aint1[0] = i;
         aint1[1] = j;
         aint1[2] = k;
         int[] aint = aint1;
         return this.spr_u250C__u2449__uFEFF__u2014_/* $VF was: spr┌⑉﻿— */(aint);
      } else {
         throw new sprdeja(
            sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "E)h\"tt,.\u007fgc2x4e#igx/ig~&b igc!,1m+e#,.b#i?i4,!c5,3d\",$c5~\"\u007f7c)h.b ,#e*i)\u007f.c),(jgx/igo2~5i)xgM5~&u"
            )
         );
      }
   }

   public static <T> void spr_u322F__u20E0__u2447__uFEFF__u2014_/* $VF was: spr㈯⃠⑇﻿— */(T[] aobject, int i, int j) {
      spr_u203B__u244A__uFEFF__u2014_/* $VF was: spr※⑊﻿— */(aobject, i, j, null);
   }

   public static sprvvja spr_u2583__u2447__uFEFF__u2014_/* $VF was: spr▃⑇﻿— */(Object object, int i) {
      return spr_u2534__u2449__uFEFF__u2014_/* $VF was: spr┴⑉﻿— */(object, i, false);
   }

   public int spr_u2018__u250A_/* $VF was: spr‘┊ */(int i) {
      if (i < 0) {
         throw new sprdeja(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("1{8w;a<};2<au~0a&2!z4|uh0`:"));
      } else if (i >= this.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */()) {
         throw new sprdeja(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("#e*i)\u007f.c),.\u007fgi6y&`gx(,(~gk5i&x\"~gx/m),\u0015m)g"));
      } else {
         return sprmcka.spr_u2339__u2449__uFEFF__u2014_/* $VF was: spr⌹⑉﻿— */(this.spr_u2588__u2446__uFEFF__u2014_/* $VF was: spr█⑆﻿— */())[i] + 1;
      }
   }

   @Override
   public void clear() {
      spr_u246B__u2447__uFEFF__u2014_/* $VF was: spr⑫⑇﻿— */(this, this.spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(0), this.spr_u2031__u2013_/* $VF was: spr‱– */());
   }

   @Override
   public boolean contains(Object object) {
      if (this.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() > 1) {
         throw new sprbhia(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a|9kua<|2~021{8w;a<};24`'s,aus'wua b%}'f0v{"));
      }

      int i = this.spr_u2031__u2013_/* $VF was: spr‱– */();

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         if (sprriia.spr_u2533__u2019_/* $VF was: spr┳’ */(this.spr_u2440__u2449__uFEFF__u2014_/* $VF was: spr⑀⑉﻿— */(j), object)) {
            return true;
         }
      }

      return false;
   }

   public static void spr_u246B__u2447__uFEFF__u2014_/* $VF was: spr⑫⑇﻿— */(sprvvja sprvvja, int i, int j) {
      if (sprvvja == null) {
         throw new sprkyja("array");
      }

      if (j < 0) {
         throw new sprdeja(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("B(bjb\"k&x.z\",)y*n\"~g~\"}2e5i#\""));
      }

      int k = sprvvja.spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(0);
      if (i < k) {
         throw new sprdeja(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("<|1w-2i29}\"w'27} |1"));
      }

      if ((i = i - k) > sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */() - j) {
         throw new sprdeja(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("e)h\"tg'g`\"b x/,y,4e=i"));
      }

      sprasa sprasax = sprvvja.spr_u253E__u2446__uFEFF__u2014_/* $VF was: spr┾⑆﻿— */(i, j);
      Class oclass = sprmcka.spr_u2557__u2449__uFEFF__u2014_/* $VF was: spr╗⑉﻿— */(sprvvja.spr_u2588__u2446__uFEFF__u2014_/* $VF was: spr█⑆﻿— */());
      while (sprasax.hasNext()) {
         sprasax = sprasax;
         sprasax.spr_u322E__u20DE__u2019_/* $VF was: spr㈮⃞’ */(spresca.spr_u00A9__u2158_/* $VF was: spr©⅘ */(oclass));
      }
   }

   public void spr_u250A__u2018_/* $VF was: spr┊‘ */() {
      sprasa sprasax = this.spr_u253E__u2446__uFEFF__u2014_/* $VF was: spr┾⑆﻿— */(0, this.spr_u2031__u2013_/* $VF was: spr‱– */());
      Class oclass;
      Object object;
      if ((object = spresca.spr_u00A9__u2158_/* $VF was: spr©⅘ */(oclass = sprmcka.spr_u2557__u2449__uFEFF__u2014_/* $VF was: spr╗⑉﻿— */(this.spr_u2588__u2446__uFEFF__u2014_/* $VF was: spr█⑆﻿— */()))) != null) {
         if (sprasax.hasNext() && sprasax.next() == null) {
            sprasax.spr_u322E__u20DE__u2019_/* $VF was: spr㈮⃞’ */(object);
         }

         label24:
         while (true) {
            while (sprasax.hasNext()) {
               object = spresca.spr_u00A9__u2158_/* $VF was: spr©⅘ */(oclass);
               if (sprasax.next() != null) {
                  continue label24;
               }

               sprasax = sprasax;
               sprasax.spr_u322E__u20DE__u2019_/* $VF was: spr㈮⃞’ */(object);
            }

            return;
         }
      }
   }

   public void spr_u2247__u2447__uFEFF__u2014_/* $VF was: spr≇⑇﻿— */(Object object, int... aint) {
      Class oclass = sprmcka.spr_u2557__u2449__uFEFF__u2014_/* $VF was: spr╗⑉﻿— */(this.spr_u2588__u2446__uFEFF__u2014_/* $VF was: spr█⑆﻿— */());
      if (object == null && oclass.isPrimitive()) {
         object = spresca.spr_u00A9__u2158_/* $VF was: spr©⅘ */(oclass);
      }

      if (object == null
         || sprwgga.spr_u2155__u2042__uFEFF__u2014_/* $VF was: spr⅕⁂﻿— */(object.getClass(), oclass)
         || !oclass.isPrimitive() && sprwgga.spr_u2157__u2042__uFEFF__u2014_/* $VF was: spr⅗⁂﻿— */(oclass) == null) {
         Object object1 = this.spr_u2501__u244A__uFEFF__u2014_/* $VF was: spr━⑊﻿— */();
         int i = aint.length - 1;

         int j;
         for (int k = j = 0; k < i; k = j) {
            object1 = spr_u2536__u2449__uFEFF__u2014_/* $VF was: spr┶⑉﻿— */(sprayfa.spr_u2506__u2042__uFEFF__u2014_/* $VF was: spr┆⁂﻿— */(), object1, aint[j++]);
         }

         try {
            spr_u2019__u244A__uFEFF__u2014_/* $VF was: spr’⑊﻿— */(this.spr_u2507__u244A__uFEFF__u2014_/* $VF was: spr┇⑊﻿— */(), object1, aint[i], object);
         } catch (sprawja sprawja) {
            throw sprawja;
         } catch (Exception exception) {
            throw new sprkfja(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("O&b)c3,4m1igz&`2ige),3d.\u007fgm5~&u"));
         }
      } else {
         throw new sprquha(
            sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "Q4|;}!2\"{1w;23`:\u007fua:g'q02!k%wuf:2!s'u0fuf,b020{!z0`up0q4g&wuf=wua:g'q02!k%wu{&242;}!242%`<\u007f<f<d02!k%wu}'2!z026};d0`&{:|uq4|;}!27wus6q:\u007f%~<a=w1"
            )
         );
      }
   }

   public static <T> int spr_u2440__u2531_/* $VF was: spr⑀┱ */(T[] aobject, T object) {
      if (aobject == null) {
         throw new sprkyja("array");
      } else {
         return spr_u25D0__u2042__uFEFF__u2014_/* $VF was: spr◐⁂﻿— */(aobject, object, 0, spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject).spr_u2031__u2013_/* $VF was: spr‱– */());
      }
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }

   public static <T> int spr_u257E__u2447__uFEFF__u2014_/* $VF was: spr╾⑇﻿— */(T[] aobject, T object, int i) {
      if (aobject == null) {
         throw new sprkyja("array");
      } else {
         return spr_u2030__u2042__uFEFF__u2014_/* $VF was: spr‰⁂﻿— */(aobject, object, i, i + 1);
      }
   }

   public static int spr_u2120__u2446__uFEFF__u2014_/* $VF was: spr℠⑆﻿— */(sprvvja sprvvja, Object object, Comparator comparator) {
      if (sprvvja == null) {
         throw new sprkyja("array");
      } else if (sprvvja.spr_u2030__u244A__uFEFF__u2014_/* $VF was: spr‰⑊﻿— */() > 1) {
         throw new sprbhia(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a|9kua<|2~021{8w;a<};24`'s,aus'wua b%}'f0v{"));
      } else if (sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */() == 0) {
         return -1;
      } else if (comparator == null && object != null && !(object instanceof Comparable)) {
         throw new sprquha(sprlwz.spr_u2156__u201C_/* $VF was: spr⅖“ */("$c*|&~\"~ge4,)y+`gm)hgz&`2igh(i4,)c3,4y7|(~3,\u000eO(a7m5m%`\"\""));
      } else {
         return spr_u258E__u2449__uFEFF__u2014_/* $VF was: spr▎⑉﻿— */(sprvvja, sprvvja.spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(0), sprvvja.spr_u2018__u250A_/* $VF was: spr‘┊ */(0), object, comparator);
      }
   }

   public static <TKey, TValue> void spr_u2578__u2447__uFEFF__u2014_/* $VF was: spr╸⑇﻿— */(TKey[] aobject, TValue[] aobject1) {
      if (aobject == null) {
         throw new sprkyja(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("y0k&"));
      }

      spr_u00AC__u2447__uFEFF__u2014_/* $VF was: spr¬⑇﻿— */(aobject, aobject1, 0, aobject.length, null);
   }

   public static void spr_u2514__u2449__uFEFF__u2014_(com.spire.presentation.packages.sprvvja arg0, int arg1, int arg2) {
      arg0.spr_u2556__u2446__uFEFF__u2014_((int)(arg1), (int)(arg2));
      return;
   }

   private void spr_u2556__u2446__uFEFF__u2014_(int arg0, int arg1) {
      java.lang.Object recoveredValue0 = ((com.spire.presentation.packages.sprvvja)(this)).spr_u2440__u2449__uFEFF__u2014_((int)(arg0));
      java.lang.Object recoveredValue1 = recoveredValue0;
      java.lang.Object recoveredValue2 = ((com.spire.presentation.packages.sprvvja)(this)).spr_u2557__u2018_((int)(arg1));
      ((com.spire.presentation.packages.sprvvja)(this)).spr_u253A__u2449__uFEFF__u2014_((java.lang.Object)(recoveredValue2), (int)(arg0));
      ((com.spire.presentation.packages.sprvvja)(this)).spr_u253A__u2449__uFEFF__u2014_((java.lang.Object)(recoveredValue1), (int)(arg1));
      return;
   }

   public sprvvja(com.spire.presentation.packages.sprkeka arg0) {
      this();
      return;
   }

}
