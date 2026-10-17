package com.spire.presentation.packages;

import java.util.Iterator;

public class sprehda {
   private sprwvn spr_u2018_;
   private sprosda spr_u2020_;
   private sprwvn spr_u2026_;
   private sprwvn spr_u203C_;
   private sprwvn spr_u201D_;
   private sprwvn spr_u2031_;

   public byte[] spr_u00A7__u00AC_/* $VF was: spr§¬ */() {
      return this.spr_u2020_.spr_u00A7__u00AC_/* $VF was: spr§¬ */();
   }

   public sprehda() {
   }

   public String[] spr_u2103__u215C_/* $VF was: spr℃⅜ */() {
      if (this.spr_u2026_ == null) {
         String[] astring = new String[0];
         boolean flag = true;
         return astring;
      } else {
         return spresca.spr_u2502__u2158_/* $VF was: spr│⅘ */(this.spr_u2026_.spr_u2527__u2510_/* $VF was: spr┧┐ */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(String.class)), String[].class);
      }
   }

   public sprehda(sprosda sprosda) {
      super();
      int l = 0;

      for (int i = 0; l < sprosda.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); l = ++i) {
         switch (sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(i).spr_u232E__u00AC_/* $VF was: spr⌮¬ */() & 0xFF) {
            case 129:

               if (this.spr_u2018_ == null) {
                  this.spr_u2018_ = new sprwvn();
               }

               this.spr_u2018_
                  .spr_u3028__u00AC_/* $VF was: spr〨¬ */(
                     sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2532__u2518_/* $VF was: spr┲┘ */(sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(i).spr_u2540_/* $VF was: spr╀ */())
                  );
               break;
            case 130:
               if (this.spr_u201D_ == null) {
                  this.spr_u201D_ = new sprwvn();
               }

               this.spr_u201D_
                  .spr_u3028__u00AC_/* $VF was: spr〨¬ */(
                     sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2532__u2518_/* $VF was: spr┲┘ */(sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(i).spr_u2540_/* $VF was: spr╀ */())
                  );
               break;
            case 132:
            case 164:
               if (this.spr_u2026_ == null) {
                  this.spr_u2026_ = new sprwvn();
               }

               this.spr_u2026_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprtyda.spr_u25D0__u215E_/* $VF was: spr◐⅞ */(sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(i).spr_u232C__u00A9_/* $VF was: spr⌬© */(0)));
               break;
            case 134:
               if (this.spr_u2031_ == null) {
                  this.spr_u2031_ = new sprwvn();
               }

               this.spr_u2031_
                  .spr_u3028__u00AC_/* $VF was: spr〨¬ */(
                     sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2532__u2518_/* $VF was: spr┲┘ */(sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(i).spr_u2540_/* $VF was: spr╀ */())
                  );
               break;
            case 135:
               if (this.spr_u203C_ == null) {
                  this.spr_u203C_ = new sprwvn();
               }

               byte[] abyte;
               String s = (abyte = sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(i).spr_u2540_/* $VF was: spr╀ */()).length == 4 ? "." : ":";
               sprghha sprghha = new sprghha();

               int j;
               for (int k = j = 0; k < abyte.length; k = ++j) {
                  sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprlyja.spr_uFE34__u2503_/* $VF was: spr︴┃ */(abyte[j]));
                  if (j < abyte.length - 1) {
                     sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(s);
                  }
               }

               this.spr_u203C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprghha.toString());
               if (this.spr_u203C_ == null) {
                  this.spr_u203C_ = new sprwvn();
               }
         }
      }
   }

   public String[] spr_u215D__u215C_/* $VF was: spr⅝⅜ */() {
      if (this.spr_u2018_ == null) {
         String[] astring = new String[0];
         boolean flag = true;
         return astring;
      } else {
         return spresca.spr_u2502__u2158_/* $VF was: spr│⅘ */(this.spr_u2018_.spr_u2527__u2510_/* $VF was: spr┧┐ */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(String.class)), String[].class);
      }
   }

   public String[] spr_u25A1__u215D_/* $VF was: spr□⅝ */() {
      if (this.spr_u2031_ == null) {
         String[] astring = new String[0];
         boolean flag = true;
         return astring;
      } else {
         return spresca.spr_u2502__u2158_/* $VF was: spr│⅘ */(this.spr_u2031_.spr_u2527__u2510_/* $VF was: spr┧┐ */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(String.class)), String[].class);
      }
   }

   @Override
   public String toString() {
      sprghha sprghha = new sprghha();
      if (this.spr_u2018_ != null) {
         Iterator iterator;
         Iterator iterator9 = iterator = this.spr_u2018_.iterator();

         while (iterator9.hasNext()) {
            String s = (String)iterator.next();
            iterator9 = iterator;
            sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sproyh.spr_u2156__u201C_/* $VF was: spr⅖“ */("D<UB$H64w\u0017sG"));
            sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(s);
            sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprbcja.spr_u2595__u232D__uFEFF__u2014_/* $VF was: spr▕⌭﻿— */());
         }
      }

      if (this.spr_u201D_ != null) {
         Iterator iterator1;
         Iterator iterator5 = iterator1 = this.spr_u201D_.iterator();

         while (iterator5.hasNext()) {
            String s1 = (String)iterator1.next();
            iterator5 = iterator1;
            sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("5e\"\u000b?J\u001cNL"));
            sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(s1);
            sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprbcja.spr_u2595__u232D__uFEFF__u2014_/* $VF was: spr▕⌭﻿— */());
         }
      }

      if (this.spr_u2026_ != null) {
         Iterator iterator2;
         Iterator iterator6 = iterator2 = this.spr_u2026_.iterator();

         while (iterator6.hasNext()) {
            String s2 = (String)iterator2.next();
            iterator6 = iterator2;
            sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sproyh.spr_u2156__u201C_/* $VF was: spr⅖“ */(">\u007f\bs\u0019b\u0015d\u00036;r\u001ed\u001fe\t,Z"));
            sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(s2);
            sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprbcja.spr_u2595__u232D__uFEFF__u2014_/* $VF was: spr▕⌭﻿— */());
         }
      }

      if (this.spr_u2031_ != null) {
         Iterator iterator3;
         Iterator iterator7 = iterator3 = this.spr_u2031_.iterator();

         while (iterator7.hasNext()) {
            String s3 = (String)iterator3.next();
            iterator7 = iterator3;
            sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("~#gL"));
            sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(s3);
            sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprbcja.spr_u2595__u232D__uFEFF__u2014_/* $VF was: spr▕⌭﻿— */());
         }
      }

      if (this.spr_u203C_ != null) {
         Iterator iterator4;
         Iterator iterator8 = iterator4 = this.spr_u203C_.iterator();

         while (iterator8.hasNext()) {
            String s4 = (String)iterator4.next();
            iterator8 = iterator4;
            sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sproyh.spr_u2156__u201C_/* $VF was: spr⅖“ */("3FZW\u001er\bs\teG"));
            sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(s4);
            sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprbcja.spr_u2595__u232D__uFEFF__u2014_/* $VF was: spr▕⌭﻿— */());
         }
      }

      return sprghha.toString();
   }

   public String[] spr_u2159__u215C_/* $VF was: spr⅙⅜ */() {
      if (this.spr_u201D_ == null) {
         String[] astring = new String[0];
         boolean flag = true;
         return astring;
      } else {
         return spresca.spr_u2502__u2158_/* $VF was: spr│⅘ */(this.spr_u201D_.spr_u2527__u2510_/* $VF was: spr┧┐ */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(String.class)), String[].class);
      }
   }

   public sprehda(String[] astring, String[] astring1, String[] astring2, String[] astring3) {
      this.spr_u2020_ = new sprosda((byte)48);
      if (astring != null) {
         this.spr_u2018_ = new sprwvn();
         String[] astring4 = astring;
         int i = astring.length;

         int j;
         for (int k3 = j = 0; k3 < i; k3 = j) {
            String s = astring4[j];
            this.spr_u2020_.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(new sprosda((byte)-127, sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2557__u2513_/* $VF was: spr╗┓ */(s)));
            j++;
            this.spr_u2018_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(astring);
         }
      }

      if (astring1 != null) {
         this.spr_u201D_ = new sprwvn();
         String[] astring6 = astring1;
         int l = astring1.length;

         int k1;
         for (int j2 = k1 = 0; j2 < l; j2 = k1) {
            String s1 = astring6[k1];
            this.spr_u2020_.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(new sprosda((byte)-126, sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2557__u2513_/* $VF was: spr╗┓ */(s1)));
            k1++;
            this.spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(s1);
         }
      }

      if (astring2 != null) {
         this.spr_u203C_ = new sprwvn();
         String[] astring7 = astring2;
         int i1 = astring2.length;

         int l1;
         for (int k2 = l1 = 0; k2 < i1; k2 = l1) {
            String s2;
            String s4 = s2 = astring7[l1];
            char[] achar = new char[2];
            boolean flag = true;
            achar[0] = '.';
            achar[1] = ':';
            String[] astring5;
            byte[] abyte1 = new byte[(astring5 = sprraia.spr_u257C__u222B__uFEFF__u2014_/* $VF was: spr╼∫﻿— */(s4, achar)).length];
            byte b0 = 1;
            byte[] abyte = abyte1;

            int k;
            for (int l2 = k = 0; l2 < astring5.length; l2 = k) {
               int j3 = k;
               b0 = sprlyja.spr_u251E__u2512_/* $VF was: spr┞┒ */(astring5[k]);
               k++;
               abyte[j3] = b0;
            }

            this.spr_u2020_.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(new sprosda((byte)-121, abyte));
            l1++;
            this.spr_u203C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(s2);
         }
      }

      if (astring3 != null) {
         this.spr_u2031_ = new sprwvn();
         String[] astring8 = astring3;
         int j1 = astring3.length;

         int i2;
         for (int i3 = i2 = 0; i3 < j1; i3 = i2) {
            String s3 = astring8[i2];
            this.spr_u2020_.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(new sprosda((byte)-122, sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2557__u2513_/* $VF was: spr╗┓ */(s3)));
            i2++;
            this.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(s3);
         }
      }
   }

   public String[] spr_u252E__u215D_/* $VF was: spr┮⅝ */() {
      if (this.spr_u203C_ == null) {
         String[] astring = new String[0];
         boolean flag = true;
         return astring;
      } else {
         return spresca.spr_u2502__u2158_/* $VF was: spr│⅘ */(this.spr_u203C_.spr_u2527__u2510_/* $VF was: spr┧┐ */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(String.class)), String[].class);
      }
   }
}
