package com.spire.presentation.packages;

@sprtea
public class sprmon {
   private static final String spr_u2019_ = "((\\-|\\+)?(([0-9]+(\\.[0-9]+)?)|(\\.[0-9]+))((e|E)(\\-|\\+)?[0-9]+)?)( ?, ?)((\\-|\\+)?(([0-9]+(\\.[0-9]+)?)|(\\.[0-9]+))((e|E)(\\-|\\+)?[0-9]+)?)(((\\-|\\+)?(([0-9]+(\\.[0-9]+)?)|(\\.[0-9]+))((e|E)(\\-|\\+)?[0-9]+)?)( ?, ?)((\\-|\\+)?(([0-9]+(\\.[0-9]+)?)|(\\.[0-9]+))((e|E)(\\-|\\+)?[0-9]+)?))*";
   private char[] spr_u00B6_;
   private static final String spr_u201C_ = "((\\-|\\+)?(([0-9]+(\\.[0-9]+)?)|(\\.[0-9]+))((e|E)(\\-|\\+)?[0-9]+)?)";
   private static final String spr_u2018_ = "(\\+?(([0-9]+(\\.[0-9]+)?)|(\\.[0-9]+))((e|E)(\\-|\\+)?[0-859 9]+)?) (\\+?(([0-9]+(\\.[0-9]+)?)|(\\.[0-9]+))((e|E)(\\-|\\+)?[0-9]+)?)( (\\+?(([0-9]+(\\.[0-860 9]+)?)|(\\.[0-9]+))((e|E)(\\-|\\+)?[0-9]+)?) (\\+?(([0-9]+(\\.[0-9]+)?)|(\\.[0-9]+))((e|E)(\\-861 |\\+)?[0-9]+)?))*";
   private char[] spr_u2020_;
   private char spr_u2026_;
   private int spr_u203C_;
   private char[] spr_u201D_;
   private String spr_u2031_;

   public char spr_u2121__u2507_/* $VF was: spr℡┇ */() {
      int i;
      return (i = sprraia.spr_u2516__u222B__uFEFF__u2014_/* $VF was: spr┖∫﻿— */(this.spr_u2031_, this.spr_u2020_, this.spr_u203C_)) == -1 ? '\u0000' : this.spr_u2031_.charAt(i);
   }

   @sprtea
   public static float spr_u3027__u2507_/* $VF was: spr〧┇ */(String s) {
      float f = 0.0F;
      float[] afloat1 = new float[1];
      boolean flag1 = true;
      afloat1[0] = f;
      float[] afloat = afloat1;
      boolean flag = sprpaia.spr_u215C__u215B_/* $VF was: spr⅜⅛ */(s, 511, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */(), afloat);
      f = afloat1[0];
      if (flag) {
         f = sprpaia.spr_u258C__u215A_/* $VF was: spr▌⅚ */(s, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
      }

      return f;
   }

   public sprmon(String s) {
      char[] achar2 = new char[1];
      boolean flag2 = true;
      achar2[0] = ',';
      this.spr_u201D_ = achar2;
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
      this.spr_u2020_ = achar;
      this.spr_u2031_ = s;
      this.spr_u203C_ = 0;
   }

   public boolean spr_u251D__u2508_/* $VF was: spr┝┈ */(float[] afloat) {
      afloat[0] = 0.0F;
      sprxwha sprxwha;
      if ((sprxwha = sprruha.spr_u25A2__u215C_/* $VF was: spr▢⅜ */(this.spr_u2031_.substring(this.spr_u203C_), "((\\-|\\+)?(([0-9]+(\\.[0-9]+)?)|(\\.[0-9]+))((e|E)(\\-|\\+)?[0-9]+)?)"))
         .spr_u2587__u2019__uFEFF__u2014_/* $VF was: spr▇’﻿— */()) {
         this.spr_u2529__u2507_/* $VF was: spr┩┇ */(
            sprxwha.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() + sprxwha.spr_u258E__u222B__uFEFF__u2014_/* $VF was: spr▎∫﻿— */().spr_u257E__u222B__uFEFF__u2014_/* $VF was: spr╾∫﻿— */(0).spr_u2540_/* $VF was: spr╀ */().length()
         );
         afloat[0] = spr_u3027__u2507_/* $VF was: spr〧┇ */(sprxwha.spr_u258E__u222B__uFEFF__u2014_/* $VF was: spr▎∫﻿— */().spr_u257E__u222B__uFEFF__u2014_/* $VF was: spr╾∫﻿— */(0).spr_u2540_/* $VF was: spr╀ */());
         return true;
      } else {
         return false;
      }
   }

   public int spr_u2031__u2013_/* $VF was: spr‱– */() {
      return this.spr_u2031_.length();
   }

   public char spr_u257F__u2508_/* $VF was: spr╿┈ */() {
      int i;
      if ((i = sprraia.spr_u2516__u222B__uFEFF__u2014_/* $VF was: spr┖∫﻿— */(this.spr_u2031_, this.spr_u2020_, this.spr_u203C_)) == -1) {
         return '\u0000';
      }

      this.spr_u2026_ = this.spr_u2031_.charAt(i);
      this.spr_u203C_ = i + 1;
      return this.spr_u2026_;
   }

   public sprsuja[] spr_u2521__u2508_/* $VF was: spr┡┈ */() {
      sprvrx sprvrx = new sprvrx();
      Object object = null;
      sprsuja[] asprsuja1 = new sprsuja[1];
      boolean flag = true;
      asprsuja1[0] = (sprsuja)object;
      sprsuja[] asprsuja = asprsuja1;
      sprmon sprmon = this;

      while (!sprmon.spr_u2513__u2508_/* $VF was: spr┓┈ */() && this.spr_u2587__u2508_/* $VF was: spr▇┈ */(asprsuja)) {
         object = asprsuja[0];
         sprmon = this;
         sprvrx.add(object);
      }

      return (sprsuja[])sprvrx.toArray();
   }

   public boolean spr_u244A__u2508_/* $VF was: spr⑊┈ */() {
      return this.spr_u203C_ == this.spr_u2031_.length() || sprraia.spr_u2516__u222B__uFEFF__u2014_/* $VF was: spr┖∫﻿— */(this.spr_u2031_, this.spr_u2020_, this.spr_u203C_) == -1;
   }

   public int spr_u2517__u2507_/* $VF was: spr┗┇ */() {
      int i;
      return (i = sprraia.spr_u2516__u222B__uFEFF__u2014_/* $VF was: spr┖∫﻿— */(this.spr_u2031_, this.spr_u2020_, this.spr_u203C_)) == -1 ? this.spr_u2031_.length() : i;
   }

   public void spr_u2529__u2507_/* $VF was: spr┩┇ */(int i) {
      this.spr_u203C_ += i;
   }

   public int spr_u25A6_/* $VF was: spr▦ */() {
      return this.spr_u203C_;
   }

   public boolean spr_u2587__u2508_/* $VF was: spr▇┈ */(sprsuja[] asprsuja) {
      asprsuja[0] = sprsuja.spr_u2518__u25A0_/* $VF was: spr┘■ */();
      int i = this.spr_u2517__u2507_/* $VF was: spr┗┇ */() - this.spr_u203C_;
      sprxwha sprxwha;
      if ((sprxwha = sprruha.spr_u25A2__u215C_/* $VF was: spr▢⅜ */(
            this.spr_u2031_.substring(this.spr_u203C_, this.spr_u203C_ + i),
            "((\\-|\\+)?(([0-9]+(\\.[0-9]+)?)|(\\.[0-9]+))((e|E)(\\-|\\+)?[0-9]+)?)( ?, ?)((\\-|\\+)?(([0-9]+(\\.[0-9]+)?)|(\\.[0-9]+))((e|E)(\\-|\\+)?[0-9]+)?)(((\\-|\\+)?(([0-9]+(\\.[0-9]+)?)|(\\.[0-9]+))((e|E)(\\-|\\+)?[0-9]+)?)( ?, ?)((\\-|\\+)?(([0-9]+(\\.[0-9]+)?)|(\\.[0-9]+))((e|E)(\\-|\\+)?[0-9]+)?))*"
         ))
         .spr_u2587__u2019__uFEFF__u2014_/* $VF was: spr▇’﻿— */()) {
         String s;
         String s1 = s = sprxwha.spr_u258E__u222B__uFEFF__u2014_/* $VF was: spr▎∫﻿— */().spr_u257E__u222B__uFEFF__u2014_/* $VF was: spr╾∫﻿— */(0).spr_u2540_/* $VF was: spr╀ */();
         this.spr_u2529__u2507_/* $VF was: spr┩┇ */(sprxwha.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() + s.length());
         String[] astring = sprraia.spr_u257C__u222B__uFEFF__u2014_/* $VF was: spr╼∫﻿— */(s1, this.spr_u201D_);
         boolean flag = false;
         asprsuja[0] = new sprsuja(
            spr_u3027__u2507_/* $VF was: spr〧┇ */(sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(astring[0])),
            spr_u3027__u2507_/* $VF was: spr〧┇ */(sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(astring[1]))
         );
         return true;
      } else {
         return false;
      }
   }

   public void spr_u252A__u2508_/* $VF was: spr┪┈ */(int i) {
      this.spr_u203C_ = i;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 5 << 1;
      int l1 = (2 ^ 5) << 3 ^ 3 ^ 5;
      int i2 = (3 ^ 5) << 4 ^ 1 << 1;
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

   private boolean spr_u2513__u2508_() {
      java.lang.String recoveredValue0 = this.spr_u2031_;
      char[] recoveredValue1 = this.spr_u2020_;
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
