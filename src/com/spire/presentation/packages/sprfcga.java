package com.spire.presentation.packages;

public abstract class sprfcga {
   public static int spr_u252E__u203C__uFEFF__u2014_/* $VF was: spr┮‼﻿— */(Object object) {
      if (object instanceof String) {
         return 1;
      }

      if (object instanceof Boolean) {
         return 2;
      }

      if (object instanceof sprxxga) {
         return 3;
      }

      if (object instanceof Double || object instanceof Integer) {
         return 0;
      }

      if (object instanceof sprzzga) {
         return 4;
      }

      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = sprabi.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014L\u000bC\u0011K\u0019\u0002\u0013M\u0019G]V\u0004R\u0018\u0018]");
      astring[1] = sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(object).toString();
      throw new sprmxga(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
   }

   public Object spr_u253F__u203C__uFEFF__u2014_/* $VF was: spr┿‼﻿— */() {
      switch (this.spr_u246B__u2018_/* $VF was: spr⑫‘ */()) {
         case 0:

            return this.spr_u222C__u203C__uFEFF__u2014_/* $VF was: spr∬‼﻿— */();
         case 1:
            return this.spr_u2109__u203B__uFEFF__u2014_/* $VF was: spr℉※﻿— */();
         case 2:
            return this.spr_u25A9__u203B__uFEFF__u2014_/* $VF was: spr▩※﻿— */();
         default:
            return null;
      }
   }

   public int spr_u257B__u203C__uFEFF__u2014_/* $VF was: spr╻‼﻿— */(sprnaha sprnaha) {
      return this.spr_u246B__u2018_/* $VF was: spr⑫‘ */();
   }

   public String spr_u2109__u203B__uFEFF__u2014_/* $VF was: spr℉※﻿— */() {
      return this.spr_u2595__u203C__uFEFF__u2014_/* $VF was: spr▕‼﻿— */() ? sprpyga.spr_u2444__u2019_/* $VF was: spr⑄’ */(this.spr_u253F__u203C__uFEFF__u2014_/* $VF was: spr┿‼﻿— */()) : null;
   }

   public abstract int spr_u246B__u2018_/* $VF was: spr⑫‘ */();

   public abstract Object spr_u251D__u203B__uFEFF__u2014_/* $VF was: spr┝※﻿— */(sprnaha sprnaha);

   public boolean spr_u2593__u203C__uFEFF__u2014_/* $VF was: spr▓‼﻿— */() {
      return false;
   }

   public double spr_u253D__u203C__uFEFF__u2014_/* $VF was: spr┽‼﻿— */(sprnaha sprnaha) {
      Object object;
      int i;
      int j;
      if ((i = this.spr_u257B__u203C__uFEFF__u2014_/* $VF was: spr╻‼﻿— */(sprnaha)) == 3) {
         object = this.spr_u250A__u203B__uFEFF__u2014_/* $VF was: spr┊※﻿— */(sprnaha);
         j = i = 1;
      } else {
         object = this.spr_u251D__u203B__uFEFF__u2014_/* $VF was: spr┝※﻿— */(sprnaha);
         j = i;
      }

      if (j == 5) {
         i = spr_u252E__u203C__uFEFF__u2014_/* $VF was: spr┮‼﻿— */(object);
      }

      switch (i) {
         case 0:

            if (object instanceof Double) {
               return (Double)object;
            } else {
               return object instanceof sprdva ? ((sprdva)object).spr_u3028__u201C_/* $VF was: spr〨“ */(sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()) : (Double)object;
            }
         case 1:
            return sprpyga.spr_u2531__u21A1__uFEFF__u2014_/* $VF was: spr┱↡﻿— */((String)object);
         case 2:
            if ((Boolean)object) {
               return 1.0;
            }

            return 0.0;
         case 3:
            return sprpyga.spr_u2531__u21A1__uFEFF__u2014_/* $VF was: spr┱↡﻿— */(this.spr_u250A__u203B__uFEFF__u2014_/* $VF was: spr┊※﻿— */(sprnaha));
         case 4:
            return sprpyga.spr_u2531__u21A1__uFEFF__u2014_/* $VF was: spr┱↡﻿— */(((sprzzga)object).spr_u2540_/* $VF was: spr╀ */());
         default:
            throw new sprmxga(sprbql.spr_u2156__u201C_/* $VF was: spr⅖“ */("NXQWK_C\u0016IYCS\u0007B^FB"));
      }
   }

   public boolean spr_u250E__u203C__uFEFF__u2014_/* $VF was: spr┎‼﻿— */(sprnaha sprnaha) {
      Object object = this.spr_u251D__u203B__uFEFF__u2014_/* $VF was: spr┝※﻿— */(sprnaha);
      int i;
      if ((i = this.spr_u257B__u203C__uFEFF__u2014_/* $VF was: spr╻‼﻿— */(sprnaha)) == 5) {
         i = spr_u252E__u203C__uFEFF__u2014_/* $VF was: spr┮‼﻿— */(object);
      }

      switch (i) {
         case 0:

            double d0;
            return (d0 = sprpkja.spr_u250A__u2019_/* $VF was: spr┊’ */(object)) != 0.0 && d0 != -0.0 && !Double.isNaN(d0);
         case 1:
            if (((String)object).length() != 0) {
               return true;
            }

            return false;
         case 2:
            return (Boolean)object;
         case 3:
            sprnaha sprnahax;
            if ((sprnahax = (sprnaha)object) != null && sprnahax.spr_u258A__u00AC_/* $VF was: spr▊¬ */()) {
               return true;
            }

            return false;
         case 4:
            return ((sprzzga)object).spr_u224B__u2030_/* $VF was: spr≋‰ */();
         default:
            throw new sprmxga(sprabi.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014L\u000bC\u0011K\u0019\u0002\u0013M\u0019G]V\u0004R\u0018"));
      }
   }

   public boolean spr_u25A9__u203B__uFEFF__u2014_/* $VF was: spr▩※﻿— */() {
      return this.spr_u2595__u203C__uFEFF__u2014_/* $VF was: spr▕‼﻿— */() ? sprpyga.spr_u253F__u2018_/* $VF was: spr┿‘ */(this.spr_u253F__u203C__uFEFF__u2014_/* $VF was: spr┿‼﻿— */()) : false;
   }

   public sprnaha spr_u2589__u203B__uFEFF__u2014_/* $VF was: spr▉※﻿— */(sprnaha sprnaha) {
      int i;
      switch (i = this.spr_u257B__u203C__uFEFF__u2014_/* $VF was: spr╻‼﻿— */(sprnaha)) {
         case 3:
         case 4:
         case 5:

            Object object;
            sprxxga sprxxgax = (object = this.spr_u251D__u203B__uFEFF__u2014_/* $VF was: spr┝※﻿— */(sprnaha)) instanceof sprxxga ? (sprxxga)object : null;
            sprnaha sprnahax = null;
            if (sprxxgax != null) {
               sprnahax = sprxxgax instanceof sprnaha ? (sprnaha)sprxxgax : null;
               if (sprnahax == null) {
                  sprnahax = new sprvwga(sprxxgax, sprnaha.spr_u2440__u2030__uFEFF__u2014_/* $VF was: spr⑀‰﻿— */());
               }

               return sprnahax;
            } else {
               sprzzga sprzzga = object instanceof sprzzga ? (sprzzga)object : null;
               if (sprzzga != null) {
                  sprxxga sprxxgax__local161_27;
                  sprnahax = (sprxxgax__local161_27 = sprzzga.spr_u233E__uFE3C__uFEFF__u2014_/* $VF was: spr⌾︼﻿— */(9)) instanceof sprnaha ? (sprnaha)sprxxgax__local161_27 : null;
                  if (sprnahax == null && sprxxgax__local161_27 != null) {
                     sprnahax = new sprvwga(sprxxgax__local161_27, sprnaha.spr_u2440__u2030__uFEFF__u2014_/* $VF was: spr⑀‰﻿— */());
                  }
               }

               if (sprnahax != null) {
                  return sprnahax;
               } else if (object == null) {
                  return new sprpvga(sprnaha);
               } else {
                  i = spr_u252E__u203C__uFEFF__u2014_/* $VF was: spr┮‼﻿— */(object);
               }
            }
         default:
            String s = sprbql.spr_u2156__u201C_/* $VF was: spr⅖“ */("BNWSDBBR\u0007XHRBEBB\u0007TRB\u0007AFE\u0007M\u0016K\u001d\u0016\\\u0006Z");
            Object[] aobject = new Object[2];
            boolean flag = true;
            aobject[0] = this.toString();
            aobject[1] = i;
            throw new sprmxga(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
      }
   }

   public sprfcga spr_u2583__u203C__uFEFF__u2014_/* $VF was: spr▃‼﻿— */() {
      return this;
   }

   public boolean spr_u2595__u203C__uFEFF__u2014_/* $VF was: spr▕‼﻿— */() {
      return false;
   }

   public int spr_u2547__u203C__uFEFF__u2014_/* $VF was: spr╇‼﻿— */() {
      return 9;
   }

   public sprzzga spr_u253E__u203B__uFEFF__u2014_/* $VF was: spr┾※﻿— */() {
      Object object;
      return (object = this.spr_u253F__u203C__uFEFF__u2014_/* $VF was: spr┿‼﻿— */()) instanceof sprzzga ? (sprzzga)object : null;
   }

   public double spr_u222C__u203C__uFEFF__u2014_/* $VF was: spr∬‼﻿— */() {
      return this.spr_u2595__u203C__uFEFF__u2014_/* $VF was: spr▕‼﻿— */() ? sprpyga.spr_u254B__u21A1__uFEFF__u2014_/* $VF was: spr╋↡﻿— */(this.spr_u253F__u203C__uFEFF__u2014_/* $VF was: spr┿‼﻿— */()) : 0.0;
   }

   public String spr_u250A__u203B__uFEFF__u2014_/* $VF was: spr┊※﻿— */(sprnaha sprnaha) {
      Object object = this.spr_u251D__u203B__uFEFF__u2014_/* $VF was: spr┝※﻿— */(sprnaha);
      int i;
      if ((i = this.spr_u257B__u203C__uFEFF__u2014_/* $VF was: spr╻‼﻿— */(sprnaha)) == 5) {
         i = spr_u252E__u203C__uFEFF__u2014_/* $VF was: spr┮‼﻿— */(object);
      }

      switch (i) {
         case 0:

            return sprpyga.spr_u250F__u06E9__uFEFF__u2014_/* $VF was: spr┏۩﻿— */((Double)object);
         case 1:
            return (String)object;
         case 2:
            if ((Boolean)object) {
               return "true";
            }

            return "false";
         case 3:
            sprnaha sprnahax;
            if ((sprnahax = (sprnaha)object) != null && sprnahax.spr_u258A__u00AC_/* $VF was: spr▊¬ */()) {
               return sprnahax.spr_u2102__u2511_/* $VF was: sprℂ┑ */().spr_u2540_/* $VF was: spr╀ */();
            }

            return "";
         case 4:
            return ((sprzzga)object).spr_u2540_/* $VF was: spr╀ */();
         default:
            throw new sprmxga(sprabi.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014L\u000bC\u0011K\u0019\u0002\u0013M\u0019G]V\u0004R\u0018"));
      }
   }

   public Object spr_u2540__u2042__uFEFF__u2014_/* $VF was: spr╀⁂﻿— */(sprnaha sprnaha, int i) {
      switch (i) {
         case 0:

            return this.spr_u253D__u203C__uFEFF__u2014_/* $VF was: spr┽‼﻿— */(sprnaha);
         case 1:
            return this.spr_u250A__u203B__uFEFF__u2014_/* $VF was: spr┊※﻿— */(sprnaha);
         case 2:
            return this.spr_u250E__u203C__uFEFF__u2014_/* $VF was: spr┎‼﻿— */(sprnaha);
         case 3:
            return this.spr_u2589__u203B__uFEFF__u2014_/* $VF was: spr▉※﻿— */(sprnaha);
         default:
            return this.spr_u251D__u203B__uFEFF__u2014_/* $VF was: spr┝※﻿— */(sprnaha);
      }
   }

   public boolean spr_u21A1__u2023_/* $VF was: spr↡‣ */() {
      return false;
   }

   public boolean spr_u2555__u2042__uFEFF__u2014_/* $VF was: spr╕⁂﻿— */() {
      return false;
   }
}
