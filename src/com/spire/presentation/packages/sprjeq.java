package com.spire.presentation.packages;

import java.util.Collection;
import java.util.Set;

public abstract class sprjeq extends sprdyp {
   private static transient volatile sprtzia spr_u201D_ = new sprtzia();
   public static final char[] spr_u2031_;

   public static String spr_u257F__u2530_/* $VF was: spr╿┰ */(sprvfia sprvfia, Object object, String s) {
      if (sprvfia == null) {
         throw new sprkyja(sprwmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("WkGhf|B`"));
      }

      if (!sprvfia.spr_u2042__u222F__uFEFF__u2014_/* $VF was: spr⁂∯﻿— */()) {
         throw new sprquha(sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("Eeay1lcsguuyu<|ibh1~t<pr1Y\u007fi|2"), sprwmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("WkGhf|B`"));
      }

      if (object == null) {
         throw new sprkyja("value");
      }

      if (s == null) {
         throw new sprkyja("format");
      }

      long i;
      String s2;
      label62: {
         sprvfia sprvfiax = spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(object.getClass());
         sprvfia sprvfiaxx = spr_u2513__u252F_/* $VF was: spr┓┯ */(sprvfia);
         i = 0L;
         if (sprvfiax.spr_u2042__u222F__uFEFF__u2014_/* $VF was: spr⁂∯﻿— */()) {
            if (sprvfiax != sprvfia) {
               String s3 = sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("^~{yrh1qdoe<sy1hyy1opqt<eeay1}b<ett<trdq?<Ett<eeay1lpobyu<xr1kpo1;j,l;*<ett<trdq1hhlt<f}b<6g a62");
               Object[] aobject1 = new Object[2];
               boolean flag1 = true;
               aobject1[0] = sprvfiax.toString();
               aobject1[1] = sprvfia.toString();
               throw new sprquha(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s3, aobject1));
            }

            if (sprvfiax.spr_u2583__u232E_/* $VF was: spr▃⌮ */().spr_u224C__u222F__uFEFF__u2014_/* $VF was: spr≌∯﻿— */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprybja.class))) {
               i = ((sprjeq)object).spr_u25A7__u2530_/* $VF was: spr▧┰ */();
               s2 = s;
               break label62;
            }

            if (sprvfiax.spr_u224C__u222F__uFEFF__u2014_/* $VF was: spr≌∯﻿— */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(Long.class))
               || sprvfiax.spr_u224C__u222F__uFEFF__u2014_/* $VF was: spr≌∯﻿— */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(long.class))) {
               i = (Long)object;
               s2 = s;
               break label62;
            }

            if (sprvfiax.spr_u224C__u222F__uFEFF__u2014_/* $VF was: spr≌∯﻿— */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(String.class))) {
               i = spr_u215B__u252F_/* $VF was: spr⅛┯ */(sprvfia.spr_u21C7__u2503_/* $VF was: spr⇇┃ */(), (String)object);
               s2 = s;
               break label62;
            }
         } else {
            if (sprvfiax != sprvfiaxx) {
               String s1 = sprwmq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "wkGh\u0012p\\aWw^|[kU%F|B`\u0012d\\a\u0012qZ`\u0012jPoWfF%_pAq\u0012gW%Ad_`\u0012qKuW%]w\u0012jPoWfF+\u0012QKuW%BdAvWa\u0012l\\%EdA%\u0015~\u0002x\u0015>\u0012qZ`\u0012`\\p_%GkV`@iKl\\b\u0012qKuW%EdA%\u0015~\u0003x\u0015+"
               );
               Object[] aobject = new Object[2];
               boolean flag = true;
               aobject[0] = sprvfiax.toString();
               aobject[1] = sprvfiaxx.toString();
               throw new sprquha(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject));
            }

            i = sprpkja.spr_u250B__u2018_/* $VF was: spr┋‘ */(object);
         }

         s2 = s;
      }

      if (s2.length() != 1) {
         throw new sprrpha(sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z~n|}e<Bhcu\u007f{1\u007fpr1~t<~r}e1>V>=<3{301>I>=<3d301>W>=<3z301>U>1sc<3x32"));
      }

      switch (s.charAt(0)) {
         case 'D':
         case 'd':

            return sprraja.spr_u2583__u2515_/* $VF was: spr▃┕ */(i);
         case 'F':
         case 'G':
         case 'f':
         case 'g':
            return spr_u253B__u252F_/* $VF was: spr┻┯ */(sprvfia.spr_u21C7__u2503_/* $VF was: spr⇇┃ */(), i);
         case 'X':
         case 'x':
            return spr_u2020__u252F_/* $VF was: spr†┯ */(i);
         default:
            throw new sprrpha(
               sprwmq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "C]w_dF%aq@l\\b\u0012fSk\u0012gW%]k^|\u0012'u'\u001e%\u0010b\u0010)\u0012'j'\u001e%\u0010}\u0010)\u0012't'\u001e%\u0010c\u0010)\u0012'v'\u0012j@%\u0010a\u0010+"
               )
            );
      }
   }

   public static sprvfia spr_u2513__u252F_/* $VF was: spr┓┯ */(sprvfia sprvfia) {
      return spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(spr_u250E__u252F_/* $VF was: spr┎┯ */(sprvfia.spr_u21C7__u2503_/* $VF was: spr⇇┃ */()));
   }

   public static Class<? extends Number> spr_u250E__u252F_/* $VF was: spr┎┯ */(Class<?> oclass) {
      return spr_u2519__u252F_/* $VF was: spr┙┯ */(oclass).spr_u25A5__u252F_/* $VF was: spr▥┯ */();
   }

   public static boolean spr_u257B__u2530_/* $VF was: spr╻┰ */(sprvfia sprvfia, Object object) {
      if (object instanceof String) {
         return spr_u2121__u2530_/* $VF was: spr℡┰ */(sprvfia, (String)object);
      } else if (object instanceof Long) {
         return spr_u2102__u2530_/* $VF was: sprℂ┰ */(sprvfia, (Long)object);
      } else if (object instanceof Integer) {
         return spr_u2102__u2530_/* $VF was: sprℂ┰ */(sprvfia, ((Integer)object).longValue());
      } else if (object instanceof Short) {
         return spr_u2102__u2530_/* $VF was: sprℂ┰ */(sprvfia, ((Short)object).longValue());
      } else {
         return object instanceof Byte ? spr_u2102__u2530_/* $VF was: sprℂ┰ */(sprvfia, ((Byte)object).longValue()) : false;
      }
   }

   public static long spr_u2550__u252F_/* $VF was: spr═┯ */(Class<?> oclass, String s, Boolean obool) {
      String[] astring;
      if ((astring = sprraia.spr_u257C__u222B__uFEFF__u2014_/* $VF was: spr╼∫﻿— */(s, spr_u2031_)).length == 1) {
         long[] along1 = new long[1];
         boolean flag = true;
         long[] along = along1;
         if (sprraja.spr_u222F__u215A_/* $VF was: spr∯⅚ */(s, 7, null, along)) {
            if (along[0] <= 2147483647L && along[0] >= -2147483648L) {
               return along[0];
            }

            throw new sprskia();
         }
      }

      sprkiq sprkiq = spr_u2519__u252F_/* $VF was: spr┙┯ */(oclass);
      long i = 0L;
      String[] astring1 = astring;
      int j = astring.length;

      int k;
      for (int l = k = 0; l < j; l = k) {
         String s1 = astring1[k];
         String s2 = s1.trim();
         boolean flag1 = obool;
         k++;
         i += sprkiq.spr_u2156__u252F_/* $VF was: spr⅖┯ */(s2, flag1);
      }

      return i;
   }

   public static boolean spr_u2102__u252F_/* $VF was: sprℂ┯ */(sprvfia sprvfia, int i) {
      return spr_u258A__u2530_/* $VF was: spr▊┰ */(sprvfia.spr_u21C7__u2503_/* $VF was: spr⇇┃ */(), Long.valueOf((long)i));
   }

   public static long spr_u3180__u2530_/* $VF was: sprㆀ┰ */(sprvfia sprvfia, String s) {
      return spr_u25A8__u2530_/* $VF was: spr▨┰ */(sprvfia.spr_u21C7__u2503_/* $VF was: spr⇇┃ */(), s);
   }

   public static long spr_u215B__u252F_/* $VF was: spr⅛┯ */(Class<?> oclass, String s) {
      return spr_u2519__u252F_/* $VF was: spr┙┯ */(oclass).spr_u2156__u252F_/* $VF was: spr⅖┯ */(s, false);
   }

   public long spr_u25A7__u2530_/* $VF was: spr▧┰ */() {
      throw new spreica(sprkfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("oysdpu<sy1sgycnxxtx"));
   }

   public static String spr_u2042__u252F_/* $VF was: spr⁂┯ */(Class<?> oclass, long i, String s) {
      throw new sprrdia();
   }

   public static void spr_u251A__u252F_/* $VF was: spr┚┯ */(sprkiq sprkiq) {
      spr_u201D_.put(sprkiq.spr_u253A__u252F_/* $VF was: spr┺┯ */(), sprkiq);
   }

   public static sprvvja spr_u2500__u252F_/* $VF was: spr─┯ */(sprvfia sprvfia) {
      Set set = spr_u2019__u252F_/* $VF was: spr’┯ */(sprvfia.spr_u21C7__u2503_/* $VF was: spr⇇┃ */()).keySet();
      Long[] along = new Long[set.size()];
      boolean flag = true;
      return sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(set.toArray(along));
   }

   public sprjeq spr_u215C__u2530_/* $VF was: spr⅜┰ */() {
      return this;
   }

   public static Object spr_u203C__u252F_/* $VF was: spr‼┯ */(sprvfia sprvfia, Object object) {
      throw new sprrdia();
   }

   public static long spr_u2447__u252F_/* $VF was: spr⑇┯ */(sprvfia sprvfia, String s, Boolean obool) {
      return spr_u2550__u252F_/* $VF was: spr═┯ */(sprvfia.spr_u21C7__u2503_/* $VF was: spr⇇┃ */(), s, obool);
   }

   public static long spr_u25A8__u2530_/* $VF was: spr▨┰ */(Class<?> oclass, String s) {
      return spr_u2550__u252F_/* $VF was: spr═┯ */(oclass, s, false);
   }

   @Deprecated
   public static boolean spr_u258A__u2530_/* $VF was: spr▊┰ */(Class<?> oclass, long i) {
      return spr_u2019__u252F_/* $VF was: spr’┯ */(oclass).containsKey(i);
   }

   public static String[] spr_u2122__u252F_/* $VF was: spr™┯ */(sprvfia sprvfia) {
      Collection collection = spr_u2019__u252F_/* $VF was: spr’┯ */(sprvfia.spr_u21C7__u2503_/* $VF was: spr⇇┃ */()).values();
      String[] astring = new String[0];
      boolean flag = true;
      return (String[])collection.toArray(astring);
   }

   public static boolean spr_u2102__u2530_/* $VF was: sprℂ┰ */(sprvfia sprvfia, long i) {
      return spr_u258A__u2530_/* $VF was: spr▊┰ */(sprvfia.spr_u21C7__u2503_/* $VF was: spr⇇┃ */(), i);
   }

   public String spr_u322D__u20DF__u2530_/* $VF was: spr㈭⃟┰ */() {
      throw new spreica(sprwmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("vZjGiV%P`\u0012jD`@w[aWa"));
   }

   public static Collection<String> spr_u06E9__u252F_/* $VF was: spr۩┯ */(Class<?> oclass) {
      return spr_u2019__u252F_/* $VF was: spr’┯ */(oclass).values();
   }

   public void spr_u25CD__u2530_/* $VF was: spr◍┰ */(sprjeq sprjeq) {
   }

   static {
      char[] achar = new char[1];
      boolean flag = true;
      achar[0] = ',';
      spr_u2031_ = achar;
   }

   public static String spr_u253B__u252F_/* $VF was: spr┻┯ */(Class<?> oclass, long i) {
      return spr_u2519__u252F_/* $VF was: spr┙┯ */(oclass).spr_u2532__u2515_/* $VF was: spr┲┕ */(i);
   }

   public static boolean spr_u2121__u2530_/* $VF was: spr℡┰ */(sprvfia sprvfia, String s) {
      return spr_u2019__u252F_/* $VF was: spr’┯ */(sprvfia.spr_u21C7__u2503_/* $VF was: spr⇇┃ */()).containsValue(s);
   }


private static /* synthetic */ String spr_u2020__u252F_(Object arg0) {
        switch (sprvfia.spr_u2547__u222F__uFEFF__u2014_(spresca.spr_u258F__u2157_(arg0.getClass()))) {
            case 5: {
                byte by = (Byte)arg0;
                return sprmkia.spr_u2026__u222E__uFEFF__u2014_(by, sprkfb.spr_u2156__u201C_("I."), null);
            }
            case 6: {
                byte by = (Byte)arg0;
                return sprlyja.spr_u2026__u222E__uFEFF__u2014_(by, sprwmq.spr_u2156__u201C_("j7"), null);
            }
            case 7: {
                short s = (Short)arg0;
                return sprrbja.spr_u2533__u2326__uFEFF__u2014_(s, sprkfb.spr_u2156__u201C_("I("), null);
            }
            case 8: {
                int n = (Integer)arg0;
                return sprwhha.spr_u06E9__u21C7__uFEFF__u2014_(n, sprwmq.spr_u2156__u201C_("j1"), null);
            }
            case 9: {
                int n = (Integer)arg0;
                return sprmija.spr_u06E9__u21C7__uFEFF__u2014_(n, sprkfb.spr_u2156__u201C_("I$"), null);
            }
            case 10: {
                long l = (Long)arg0;
                return sprhjha.spr_u258C__u21AE__uFEFF__u2014_(l, sprwmq.spr_u2156__u201C_("j="), null);
            }
            case 11: {
                long l = (Long)arg0;
                return sprraja.spr_u258C__u21AE__uFEFF__u2014_(l, sprkfb.spr_u2156__u201C_("D *"), null);
            }
            case 12: {
                long l = (Long)arg0;
                return spryjha.spr_u258C__u21AE__uFEFF__u2014_(l, sprwmq.spr_u2156__u201C_("]\u00033"), null);
            }
        }
        throw new spreica(sprkfb.spr_u2156__u201C_("Drzr~k\u007f<trdq1hhlt2"));
    }

private static /* synthetic */ sprkiq spr_u2519__u252F_(Class<?> arg0) {
        if (!spr_u201D_.containsKey(arg0)) {
            try {
                Class.forName(arg0.getName());
            }
            catch (Exception exception) {
                // empty catch block
            }
            if (!spr_u201D_.containsKey(arg0)) {
                throw new IllegalStateException();
            }
        }
        return (sprkiq)spr_u201D_.get(arg0);
    }

   private static sprkaja spr_u2019__u252F_(Class<?> type) {
      return spr_u2519__u252F_(type).spr_u2031_;
   }

   public void spr_uFEFF__u2014__u252F_(java.lang.Object arg0) {
      com.spire.presentation.packages.sprjeq recoveredValue0 = (com.spire.presentation.packages.sprjeq)((java.lang.Object)(arg0));
      ((com.spire.presentation.packages.sprjeq)(this)).spr_u25CD__u2530_((com.spire.presentation.packages.sprjeq)(recoveredValue0));
      return;
   }

}
