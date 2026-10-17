package com.spire.presentation.packages;



public class sprchr {

   private static final String spr_u2019_ = "(\\+?(([0-9]+(\\.[0-9]+)?)|(\\.[0-9]+))((e|E)(\\-|\\+)?[0-859 9]+)?) (\\+?(([0-9]+(\\.[0-9]+)?)|(\\.[0-9]+))((e|E)(\\-|\\+)?[0-9]+)?)( (\\+?(([0-9]+(\\.[0-860 9]+)?)|(\\.[0-9]+))((e|E)(\\-|\\+)?[0-9]+)?) (\\+?(([0-9]+(\\.[0-9]+)?)|(\\.[0-9]+))((e|E)(\\-861 |\\+)?[0-9]+)?))*";

   private char[] spr_u00B6_;

   private char[] spr_u201C_;

   private static final String spr_u2018_ = "((\\-|\\+)?(([0-9]+(\\.[0-9]+)?)|(\\.[0-9]+))((e|E)(\\-|\\+)?[0-9]+)?)";

   private char[] spr_u2020_;

   private String spr_u2026_;

   private int spr_u203C_;

   private static final String spr_u201D_ = "((\\-|\\+)?(([0-9]+(\\.[0-9]+)?)|(\\.[0-9]+))((e|E)(\\-|\\+)?[0-9]+)?)( ?, ?)((\\-|\\+)?(([0-9]+(\\.[0-9]+)?)|(\\.[0-9]+))((e|E)(\\-|\\+)?[0-9]+)?)(((\\-|\\+)?(([0-9]+(\\.[0-9]+)?)|(\\.[0-9]+))((e|E)(\\-|\\+)?[0-9]+)?)( ?, ?)((\\-|\\+)?(([0-9]+(\\.[0-9]+)?)|(\\.[0-9]+))((e|E)(\\-|\\+)?[0-9]+)?))*";

   private char spr_u2031_;



   public static float spr_u3027__u2507_/* $VF was: spr〧┇ */(String s) {

      float fx = 0.0F;

      double[] adouble1 = new double[1];

      boolean flag1 = true;

      adouble1[0] = fx;

      double[] adouble = adouble1;

      boolean a = sprssja.spr_u258D__u2042__uFEFF__u2014_/* $VF was: spr▍⁂﻿— */(s, 511, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */(), adouble);
      fx = (float)adouble1[0];

      if (a) {

         fx = sprpaia.spr_u258C__u215A_/* $VF was: spr▌⅚ */(s, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());

      }



      return fx;

   }



   public char spr_u2121__u2507_/* $VF was: spr℡┇ */() {

      int a;

      return (a = sprraia.spr_u2516__u222B__uFEFF__u2014_/* $VF was: spr┖∫﻿— */(this.spr_u2026_, this.spr_u201C_, this.spr_u203C_)) == -1 ? '\u0000' : this.spr_u2026_.charAt(a);

   }



   public int spr_u25A6_/* $VF was: spr▦ */() {

      return this.spr_u203C_;

   }



   public boolean spr_u251D__u2508_/* $VF was: spr┝┈ */(float[] afloat) {

      afloat[0] = 0.0F;

      sprxwha a;

      if ((a = sprruha.spr_u25A2__u215C_/* $VF was: spr▢⅜ */(this.spr_u2026_.substring(this.spr_u203C_), "((\\-|\\+)?(([0-9]+(\\.[0-9]+)?)|(\\.[0-9]+))((e|E)(\\-|\\+)?[0-9]+)?)"))

         .spr_u2587__u2019__uFEFF__u2014_/* $VF was: spr▇’﻿— */()) {

         this.spr_u2529__u2507_/* $VF was: spr┩┇ */(

            a.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() + a.spr_u258E__u222B__uFEFF__u2014_/* $VF was: spr▎∫﻿— */().spr_u257E__u222B__uFEFF__u2014_/* $VF was: spr╾∫﻿— */(0).spr_u2540_/* $VF was: spr╀ */().length()

         );

         afloat[0] = spr_u3027__u2507_/* $VF was: spr〧┇ */(a.spr_u258E__u222B__uFEFF__u2014_/* $VF was: spr▎∫﻿— */().spr_u257E__u222B__uFEFF__u2014_/* $VF was: spr╾∫﻿— */(0).spr_u2540_/* $VF was: spr╀ */());

         return true;

      } else {

         return false;

      }

   }



   public boolean spr_u2587__u2508_/* $VF was: spr▇┈ */(sprsuja[] asprsuja) {

      asprsuja[0] = sprsuja.spr_u2518__u25A0_/* $VF was: spr┘■ */();

      int a = this.spr_u2517__u2507_/* $VF was: spr┗┇ */() - this.spr_u203C_;

      sprxwha ax;

      if ((ax = sprruha.spr_u25A2__u215C_/* $VF was: spr▢⅜ */(

            this.spr_u2026_.substring(this.spr_u203C_, this.spr_u203C_ + a),

            "((\\-|\\+)?(([0-9]+(\\.[0-9]+)?)|(\\.[0-9]+))((e|E)(\\-|\\+)?[0-9]+)?)( ?, ?)((\\-|\\+)?(([0-9]+(\\.[0-9]+)?)|(\\.[0-9]+))((e|E)(\\-|\\+)?[0-9]+)?)(((\\-|\\+)?(([0-9]+(\\.[0-9]+)?)|(\\.[0-9]+))((e|E)(\\-|\\+)?[0-9]+)?)( ?, ?)((\\-|\\+)?(([0-9]+(\\.[0-9]+)?)|(\\.[0-9]+))((e|E)(\\-|\\+)?[0-9]+)?))*"

         ))

         .spr_u2587__u2019__uFEFF__u2014_/* $VF was: spr▇’﻿— */()) {

         String s;

         String s1 = s = ax.spr_u258E__u222B__uFEFF__u2014_/* $VF was: spr▎∫﻿— */().spr_u257E__u222B__uFEFF__u2014_/* $VF was: spr╾∫﻿— */(0).spr_u2540_/* $VF was: spr╀ */();

         this.spr_u2529__u2507_/* $VF was: spr┩┇ */(ax.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() + s.length());

         String[] axx = sprraia.spr_u257C__u222B__uFEFF__u2014_/* $VF was: spr╼∫﻿— */(s1, this.spr_u2020_);

         boolean flag = false;

         asprsuja[0] = new sprsuja(

            spr_u3027__u2507_/* $VF was: spr〧┇ */(sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(axx[0])), spr_u3027__u2507_/* $VF was: spr〧┇ */(sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(axx[1]))

         );

         return true;

      } else {

         return false;

      }

   }



   public int spr_u2031__u2013_/* $VF was: spr‱– */() {

      return this.spr_u2026_.length();

   }



   public boolean spr_u244A__u2508_/* $VF was: spr⑊┈ */() {

      return this.spr_u203C_ == this.spr_u2026_.length() || sprraia.spr_u2516__u222B__uFEFF__u2014_/* $VF was: spr┖∫﻿— */(this.spr_u2026_, this.spr_u201C_, this.spr_u203C_) == -1;

   }



   public sprsuja[] spr_u2521__u2508_/* $VF was: spr┡┈ */() {

      sprvrx sprvrx = new sprvrx();

      sprsuja[] asprsuja2 = new sprsuja[1];

      boolean flag = true;

      sprsuja[] asprsuja = asprsuja2;

      sprchr sprchr = this;



      while (!sprchr.spr_u2513__u2508_/* $VF was: spr┓┈ */() && this.spr_u2587__u2508_/* $VF was: spr▇┈ */(asprsuja)) {

         sprchr = this;

         sprvrx.add(asprsuja);

      }



      asprsuja2 = new sprsuja[sprvrx.size()];

      flag = true;

      sprsuja[] asprsuja1 = asprsuja2;



      int a;

      for (int j = a = 0; j < asprsuja1.length; j = a) {

         int k = a;

         sprsuja sprsuja = (sprsuja)sprvrx.get(a);

         a++;

         asprsuja1[k] = sprsuja;

      }



      return asprsuja1;

   }



   public void spr_u252A__u2508_/* $VF was: spr┪┈ */(int i) {

      this.spr_u203C_ = i;

   }



   public void spr_u2529__u2507_/* $VF was: spr┩┇ */(int i) {

      this.spr_u203C_ += i;

   }



   public sprchr(String s) {

      char[] achar2 = new char[1];

      boolean flag2 = true;

      achar2[0] = ',';

      this.spr_u2020_ = achar2;

      char[] achar1 = new char[1];

      boolean flag1 = true;

      achar1[0] = ' ';

      this.spr_u00B6_ = achar1;

      char[] achar = new char[20];

      boolean flag = true;

      achar[0] = 'F';

      achar[1] = 'f';

      achar[2] = 'm';

      achar[3] = 'M';

      achar[4] = 'l';

      achar[5] = 'L';

      achar[6] = 'h';

      achar[7] = 'H';

      achar[8] = 'v';

      achar[9] = 'V';

      achar[10] = 'c';

      achar[11] = 'C';

      achar[12] = 'q';

      achar[13] = 'Q';

      achar[14] = 's';

      achar[15] = 'S';

      achar[16] = 'a';

      achar[17] = 'A';

      achar[18] = 'z';

      achar[19] = 'Z';

      this.spr_u201C_ = achar;

      this.spr_u2026_ = s;

      this.spr_u203C_ = 0;

   }



   public int spr_u2517__u2507_/* $VF was: spr┗┇ */() {

      int a;

      return (a = sprraia.spr_u2516__u222B__uFEFF__u2014_/* $VF was: spr┖∫﻿— */(this.spr_u2026_, this.spr_u201C_, this.spr_u203C_)) == -1 ? this.spr_u2026_.length() : a;

   }



   public char spr_u257F__u2508_/* $VF was: spr╿┈ */() {

      int a;

      if ((a = sprraia.spr_u2516__u222B__uFEFF__u2014_/* $VF was: spr┖∫﻿— */(this.spr_u2026_, this.spr_u201C_, this.spr_u203C_)) == -1) {

         return '\u0000';

      }



      this.spr_u2031_ = this.spr_u2026_.charAt(a);

      this.spr_u203C_ = a + 1;

      return this.spr_u2031_;

   }


   private boolean spr_u2513__u2508_() {
      java.lang.String recoveredValue0 = this.spr_u2026_;
      char[] recoveredValue1 = this.spr_u201C_;
      int recoveredValue2 = this.spr_u203C_;
      int recoveredValue3 = com.spire.presentation.packages.sprraia.spr_u2516__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue0), (char[])(recoveredValue1), (int)(recoveredValue2));
      int recoveredValue4 = this.spr_u203C_;
      int recoveredValue5 = (recoveredValue4 + 1);
      if (recoveredValue3 != recoveredValue5) {
         return ((0 & 1) != 0);
      } else {
         return ((1 & 1) != 0);
      }
   }
}
