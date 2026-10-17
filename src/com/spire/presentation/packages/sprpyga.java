package com.spire.presentation.packages;

public class sprpyga {
   public static boolean spr_u2440__u21A0__uFEFF__u2014_/* $VF was: spr⑀↠﻿— */(boolean i) {
      return (boolean)i;
   }

   public static boolean spr_u252F__u21A0__uFEFF__u2014_/* $VF was: spr┯↠﻿— */(sprnaha sprnaha) {
      return sprnaha != null && sprnaha.spr_u258A__u00AC_/* $VF was: spr▊¬ */();
   }

   public static double spr_u254B__u21A1__uFEFF__u2014_/* $VF was: spr╋↡﻿— */(Object object) {
      if (object == null) {
         throw new sprkyja();
      }

      if (object instanceof sprnaha || object instanceof sprzzga) {
         object = spr_u2444__u2019_/* $VF was: spr⑄’ */(object);
      }

      if (object instanceof String) {
         return spr_u2531__u21A1__uFEFF__u2014_/* $VF was: spr┱↡﻿— */((String)object);
      } else if (object instanceof Double) {
         return (Double)object;
      } else if (object instanceof Boolean) {
         return sprpkja.spr_u2247__u2446__uFEFF__u2014_/* $VF was: spr≇⑆﻿— */((Boolean)object);
      } else {
         throw new sprquha();
      }
   }

   public static boolean spr_u250E__u3020_/* $VF was: spr┎〠 */(String s) {
      return s != null && s.length() > 0;
   }

   public static String spr_u2444__u2019_/* $VF was: spr⑄’ */(Object object) {
      if (object == null) {
         throw new sprkyja();
      } else if (object instanceof String) {
         return (String)object;
      } else if (object instanceof Boolean) {
         return (Boolean)object ? "true" : "false";
      } else if (object instanceof Double) {
         return spr_u2444__u2019_/* $VF was: spr⑄’ */((Double)object);
      } else if (object instanceof sprxxga) {
         sprxxga sprxxga;
         return !(sprxxga = (sprxxga)object).spr_u258A__u00AC_/* $VF was: spr▊¬ */() ? "" : sprxxga.spr_u2102__u2511_/* $VF was: sprℂ┑ */().spr_u2540_/* $VF was: spr╀ */();
      } else if (object instanceof sprzzga) {
         return ((sprzzga)object).spr_u2540_/* $VF was: spr╀ */();
      } else {
         throw new sprquha();
      }
   }

   public static boolean spr_u2522__u21A1__uFEFF__u2014_/* $VF was: spr┢↡﻿— */(double d0) {
      return d0 != 0.0 && !Double.isNaN(d0);
   }

   public static boolean spr_u253F__u2018_/* $VF was: spr┿‘ */(Object object) {
      if (object == null) {
         throw new sprkyja();
      } else if (object instanceof Boolean) {
         return (Boolean)object;
      } else if (object instanceof Double) {
         double d0;
         return (d0 = (Double)object) != 0.0 && !Double.isNaN(d0);
      } else if (object instanceof String) {
         return ((String)object).length() != 0;
      } else if (object instanceof sprxxga) {
         sprxxga sprxxga;
         return (sprxxga = (sprxxga)object).spr_u258A__u00AC_/* $VF was: spr▊¬ */();
      } else if (object instanceof sprzzga) {
         return spr_u253F__u2018_/* $VF was: spr┿‘ */(((sprzzga)object).spr_u233E__uFE3C__uFEFF__u2014_/* $VF was: spr⌾︼﻿— */(9));
      } else {
         throw new sprquha();
      }
   }

   public static double spr_u2531__u21A1__uFEFF__u2014_/* $VF was: spr┱↡﻿— */(String s) {
      if (s == null) {
         throw new sprkyja();
      }

      String s1;
      if ((s1 = sprraia.spr_u250E__u222B__uFEFF__u2014_/* $VF was: spr┎∫﻿— */(s, sprazga.spr_u203C_)).length() == 0) {
         return Double.NaN;
      }

      try {
         if (s1.charAt(0) == '.') {
            Object[] aobject = new Object[2];
            boolean flag = true;
            aobject[0] = '.';
            aobject[1] = s1;
            s1 = sprraia.spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(aobject);
         }

         return sprssja.spr_u25A1__u215A_/* $VF was: spr□⅚ */(s1, 39, sprxija.spr_u2550__u232C__uFEFF__u2014_/* $VF was: spr═⌬﻿— */());
      } catch (sprskia sprskia) {
         return Double.NaN;
      } catch (sprrpha sprrpha) {
         return Double.NaN;
      }
   }

   public static String spr_u250F__u06E9__uFEFF__u2014_/* $VF was: spr┏۩﻿— */(double d0) {
      if (d0 == Double.NEGATIVE_INFINITY) {
         return "-Infinity";
      } else {
         return d0 == Double.POSITIVE_INFINITY
            ? "Infinity"
            : sprssja.spr_u2506__u233E__uFEFF__u2014_/* $VF was: spr┆⌾﻿— */(d0, sprppr.spr_u2156__u201C_/* $VF was: spr⅖“ */("%"), sprxija.spr_u2550__u232C__uFEFF__u2014_/* $VF was: spr═⌬﻿— */());
      }
   }
}
