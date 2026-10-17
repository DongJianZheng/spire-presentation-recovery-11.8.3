package com.spire.presentation.packages;


import com.spire.presentation.packages.spracfa;
import com.spire.presentation.packages.sprawja;
import com.spire.presentation.packages.sprbgfa;
import com.spire.presentation.packages.sprcafa;
import com.spire.presentation.packages.sprcrfa;
import com.spire.presentation.packages.sprdzea;
import com.spire.presentation.packages.sprgbfa;
import com.spire.presentation.packages.sprgffa;
import com.spire.presentation.packages.spridfa;
import com.spire.presentation.packages.sprjefa;
import com.spire.presentation.packages.sprkmfa;
import com.spire.presentation.packages.sprkzea;
import com.spire.presentation.packages.sprmkaa;
import com.spire.presentation.packages.sprnafa;
import com.spire.presentation.packages.sprnuea;
import com.spire.presentation.packages.sprogfa;
import com.spire.presentation.packages.spromea;
import com.spire.presentation.packages.sprpefa;
import com.spire.presentation.packages.sprpjfa;
import com.spire.presentation.packages.sprqq;
import com.spire.presentation.packages.sprquha;
import com.spire.presentation.packages.sprrdfa;
import com.spire.presentation.packages.sprrdia;
import com.spire.presentation.packages.sprrgga;
import com.spire.presentation.packages.sprsafa;
import com.spire.presentation.packages.sprsjfa;
import com.spire.presentation.packages.sprtyo;
import com.spire.presentation.packages.sprucfa;
import com.spire.presentation.packages.sprvffa;
import com.spire.presentation.packages.sprvof;
import com.spire.presentation.packages.sprvrx;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprxlia;
import com.spire.presentation.packages.sprxzea;
public class sprdbfa {
   private short[][] spr_u2019_;
   private sprnuea spr_u00B6_;
   private spromea spr_u201C_;
   private sprcrfa spr_u2018_ = new sprcrfa();
   private int spr_u2020_;
   private boolean spr_u2026_;
   private sprpjfa spr_u203C_;
   private sprpefa spr_u201D_;
   private sprjefa spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3 ^ 2 ^ 5;
      int l1 = 5 << 4 ^ 1;
      int i2 = 5 << 4 ^ 2 << 1;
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

   public void spr_u222C__u00B6__uFEFF__u2014_/* $VF was: spr∬¶﻿— */(sprvffa sprvffa) {
      sprdbfa sprdbfa = this;

      for (this.spr_u203C_.spr_u2026_ = 0; sprdbfa.spr_u203C_.spr_u2026_ < this.spr_u203C_.spr_u2530__u2513_/* $VF was: spr┰┓ */().size(); this.spr_u203C_.spr_u2026_++) {
         this.spr_u2541__u00B6__uFEFF__u2014_/* $VF was: spr╁¶﻿— */();
         this.spr_u201D_.spr_u250A__u2018_/* $VF was: spr┊‘ */();
         this.spr_u2031_.spr_u250A__u2018_/* $VF was: spr┊‘ */();
         boolean flag = this.spr_u203C_.spr_u257F__u2026__uFEFF__u2014_/* $VF was: spr╿…﻿— */().spr_u201C_.length != 1;
         sprbgfa.spr_u2546__u00A7__uFEFF__u2014_/* $VF was: spr╆§﻿— */(
            sprvffa,
            this.spr_u244A__u21A0_/* $VF was: spr⑊↠ */().spr_u2546__u2026__uFEFF__u2014_/* $VF was: spr╆…﻿— */(),
            this.spr_u244A__u21A0_/* $VF was: spr⑊↠ */().spr_u2530__u2513_/* $VF was: spr┰┓ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(this.spr_u203C_.spr_u2026_)
         );
         int i = flag ? this.spr_u2020_ : sprogfa.spr_u251B__u00B6__uFEFF__u2014_/* $VF was: spr┛¶﻿— */(this.spr_u203C_.spr_u2546__u2026__uFEFF__u2014_/* $VF was: spr╆…﻿— */().spr_u3181_() & 65535, sprnafa.spr_u201C_);

         int j;
         int k;
         for (int l = j = 0; l < i; l = ++j) {
            for (int i1 = k = 0; i1 < this.spr_u203C_.spr_u2546__u2026__uFEFF__u2014_/* $VF was: spr╆…﻿— */().spr_u2582__u00B6__uFEFF__u2014_/* $VF was: spr▂¶﻿— */(); i1 = k) {
               spracfa spracfa = flag ? this.spr_u258D__u00A7__uFEFF__u2014_/* $VF was: spr▍§﻿— */(k, j) : this.spr_u2447__u00A7__uFEFF__u2014_/* $VF was: spr⑇§﻿— */(k, j);
               sprucfa[] asprucfa = this.spr_u201D_.spr_u2021__u00B6__uFEFF__u2014_/* $VF was: spr‡¶﻿— */(spracfa);
               k++;
               this.spr_u2031_.spr_u2509__u00A7__uFEFF__u2014_/* $VF was: spr┉§﻿— */(asprucfa);
            }
         }

         sprdbfa = this;
         this.spr_u2031_.spr_u25A1__u00A7__uFEFF__u2014_/* $VF was: spr□§﻿— */();
      }

      this.spr_u2594__u00A7__uFEFF__u2014_/* $VF was: spr▔§﻿— */();
   }

   public sprdbfa(sprcrfa sprcrfa, spromea spromea, sprkmfa sprkmfa) {
      sprcrfa.spr_u258E__u201C__uFEFF__u2014_/* $VF was: spr▎“﻿— */(this.spr_u2018_);
      this.spr_u2444__u00B6__uFEFF__u2014_/* $VF was: spr⑄¶﻿— */(spromea);
      short[][] ashort1 = new short[sprkmfa.spr_u2588__u00A7__uFEFF__u2014_/* $VF was: spr█§﻿— */()][];
      boolean flag = true;
      this.spr_u2526__u00A7__uFEFF__u2014_/* $VF was: spr┦§﻿— */(ashort1);

      try {
         int i = 0;

         while (i < sprkmfa.spr_u2588__u00A7__uFEFF__u2014_/* $VF was: spr█§﻿— */()) {
            short[][] ashort = this.spr_u2023__u2547_/* $VF was: spr‣╇ */();
            int j = i;
            short[] ashort2 = new short[this.spr_u244A__u21A0_/* $VF was: spr⑊↠ */().spr_u3181__u00B6__uFEFF__u2014_/* $VF was: sprㆁ¶﻿— */()
               * this.spr_u244A__u21A0_/* $VF was: spr⑊↠ */().spr_u25A0__u2026__uFEFF__u2014_/* $VF was: spr■…﻿— */()
               * sprnafa.spr_u2031_];
            boolean flag1 = true;
            i++;
            ashort[j] = ashort2;
         }
      } catch (OutOfMemoryError outofmemoryerror) {
         throw new sprxlia(
            sprvof.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "@\u0003g\u001cc\u0006i\u0003m4~\u0012c\u0001r\u0018i\u001f<QH\u001erQc\u001fi\u0004a\u0019&\u001cc\u001ci\u0003\u007fQr\u001e&\u0001t\u001ee\u0014u\u0002&\u001bv\u0014aQ`\u0018j\u0014("
            ),
            outofmemoryerror
         );
      }
   }

   public short[][] spr_u2023__u2547_/* $VF was: spr‣╇ */() {
      return this.spr_u2019_;
   }

   public void spr_u2526__u00A7__uFEFF__u2014_/* $VF was: spr┦§﻿— */(short[][] ashort) {
      this.spr_u2019_ = ashort;
   }

   public void spr_u2583__u00A7__uFEFF__u2014_/* $VF was: spr▃§﻿— */(sprpjfa sprpjfa) {
      this.spr_u203C_ = sprpjfa;
   }

   public sprpjfa spr_u244A__u21A0_/* $VF was: spr⑊↠ */() {
      return this.spr_u203C_;
   }

   public sprcrfa spr_u2534__u2026_/* $VF was: spr┴… */() {
      return this.spr_u2018_;
   }

   public void spr_u233E__u00B6__uFEFF__u2014_/* $VF was: spr⌾¶﻿— */(sprcrfa sprcrfa) {
      sprcrfa.spr_u258E__u201C__uFEFF__u2014_/* $VF was: spr▎“﻿— */(this.spr_u2018_);
   }

   public sprdbfa(sprcrfa sprcrfa, spromea spromea, sprvffa sprvffa, sprkmfa sprkmfa) {
      this(sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), spromea, sprkmfa);
      this.spr_u203C_.spr_u2042__u2026__uFEFF__u2014_/* $VF was: spr⁂…﻿— */(new sprsjfa(sprvffa));
   }

   public void spr_u2444__u00B6__uFEFF__u2014_/* $VF was: spr⑄¶﻿— */(spromea spromea) {
      sprdbfa sprdbfa;
      this.spr_u201C_ = spromea;
      this.spr_u2583__u00A7__uFEFF__u2014_/* $VF was: spr▃§﻿— */(new sprpjfa());
      this.spr_u203C_.spr_u25D0__u2026__uFEFF__u2014_/* $VF was: spr◐…﻿— */(this.spr_u201C_);
      this.spr_u201D_ = new sprpefa(this.spr_u244A__u21A0_/* $VF was: spr⑊↠ */());
      label97:
      switch (spromea.spr_u2021__u25A4_/* $VF was: spr‡▤ */()) {
         case 0:

            this.spr_u2446__u00B6__uFEFF__u2014_/* $VF was: spr⑆¶﻿— */();
            this.spr_u2026_ = false;
            switch (this.spr_u201C_.spr_u2449__u25A1_/* $VF was: spr⑉□ */()) {
               case 0:

                  this.spr_u2031_ = new sprdzea(this.spr_u244A__u21A0_/* $VF was: spr⑊↠ */());
                  sprpjfa sprpjfa = this.spr_u203C_;
                  sprgffa[] asprgffa1 = new sprgffa[1];
                  boolean flag1 = true;
                  sprpjfa.spr_u25CF__u2026__uFEFF__u2014_/* $VF was: spr●…﻿— */(new sprsafa((byte)-64, asprgffa1));
                  this.spr_u2026_ = false;
                  this.spr_u203C_.spr_u2546__u2026__uFEFF__u2014_/* $VF was: spr╆…﻿— */().spr_u2026__u2026__uFEFF__u2014_/* $VF was: spr……﻿— */()[0] = new sprgffa(
                     (byte)1, (byte)2, (byte)2, (byte)0, (byte)0, (byte)0
                  );
                  this.spr_u203C_.spr_u2580__u2026__uFEFF__u2014_/* $VF was: spr▀…﻿— */(new sprvrx<>());
                  this.spr_u203C_.spr_u2530__u2513_/* $VF was: spr┰┓ */().spr_u3028__u00AC_/* $VF was: spr〨¬ */(new sprbgfa());
                  sprbgfa sprbgfa = this.spr_u203C_.spr_u2530__u2513_/* $VF was: spr┰┓ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(0);
                  int[] aint = new int[1];
                  boolean flag = true;
                  aint[0] = 0;
                  sprbgfa.spr_u201C_ = aint;
                  sprdbfa = this;
                  this.spr_u2020__u00B6__uFEFF__u2014_/* $VF was: spr†¶﻿— */();
                  break label97;
               case 1:
                  throw new sprrdia();
               default:
                  throw new sprawja(sprmkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013u=j\"\u007f#i9u>N)j5"));
            }
         case 1:
            this.spr_u2446__u00B6__uFEFF__u2014_/* $VF was: spr⑆¶﻿— */();
            this.spr_u2026_ = false;
            switch (this.spr_u201C_.spr_u2449__u25A1_/* $VF was: spr⑉□ */()) {
               case 0:
                  sprdbfa = this;


                  this.spr_u2031_ = new sprdzea(this.spr_u244A__u21A0_/* $VF was: spr⑊↠ */());
                  this.spr_u203C_.spr_u25CF__u2026__uFEFF__u2014_/* $VF was: spr●…﻿— */(new sprsafa((byte)-64, spr_u2030__u00B6__uFEFF__u2014_/* $VF was: spr‰¶﻿— */()));
                  this.spr_u2026_ = false;
                  this.spr_u203C_.spr_u2580__u2026__uFEFF__u2014_/* $VF was: spr▀…﻿— */(this.spr_u2541__u00A7__uFEFF__u2014_/* $VF was: spr╁§﻿— */());
                  this.spr_u2020__u00B6__uFEFF__u2014_/* $VF was: spr†¶﻿— */();
                  break label97;
               case 1:
                  sprdbfa = this;
                  this.spr_u2031_ = new sprcafa(this.spr_u244A__u21A0_/* $VF was: spr⑊↠ */());
                  this.spr_u203C_.spr_u25CF__u2026__uFEFF__u2014_/* $VF was: spr●…﻿— */(new sprsafa((byte)-62, spr_u2030__u00B6__uFEFF__u2014_/* $VF was: spr‰¶﻿— */()));
                  this.spr_u203C_.spr_u2580__u2026__uFEFF__u2014_/* $VF was: spr▀…﻿— */(new sprvrx<>(sprvvja.spr_u3020__u2449__uFEFF__u2014_/* $VF was: spr〠⑉﻿— */(this.spr_u2522__u00A7__uFEFF__u2014_/* $VF was: spr┢§﻿— */())));
                  this.spr_u2026_ = true;
                  break label97;
               default:
                  throw new sprawja(sprvof.spr_u2156__u201C_/* $VF was: spr⅖“ */("E\u001ek\u0001t\u0014u\u0002o\u001eh%\u007f\u0001c"));
            }
         case 2:
            this.spr_u21A0__u00B6__uFEFF__u2014_/* $VF was: spr↠¶﻿— */();
            this.spr_u2026_ = true;
            switch (this.spr_u201C_.spr_u2449__u25A1_/* $VF was: spr⑉□ */()) {
               case 0:

                  sprdbfa = this;
                  this.spr_u2031_ = new sprdzea(this.spr_u244A__u21A0_/* $VF was: spr⑊↠ */());
                  this.spr_u203C_.spr_u25CF__u2026__uFEFF__u2014_/* $VF was: spr●…﻿— */(new sprsafa((byte)-64, spr_u2533__u00B6__uFEFF__u2014_/* $VF was: spr┳¶﻿— */()));
                  this.spr_u203C_.spr_u2580__u2026__uFEFF__u2014_/* $VF was: spr▀…﻿— */(this.spr_u251B__u00A7__uFEFF__u2014_/* $VF was: spr┛§﻿— */());
                  break label97;
               case 1:
                  sprdbfa = this;
                  this.spr_u2031_ = new sprcafa(this.spr_u203C_);
                  this.spr_u203C_.spr_u25CF__u2026__uFEFF__u2014_/* $VF was: spr●…﻿— */(new sprsafa((byte)-62, spr_u2533__u00B6__uFEFF__u2014_/* $VF was: spr┳¶﻿— */()));
                  this.spr_u203C_.spr_u2580__u2026__uFEFF__u2014_/* $VF was: spr▀…﻿— */(this.spr_u3020__u00A7__uFEFF__u2014_/* $VF was: spr〠§﻿— */());
                  break label97;
               default:
                  throw new sprawja(sprmkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013u=j\"\u007f#i9u>N)j5"));
            }
         case 3:
            if (this.spr_u201C_.spr_u2595__u00AE__uFEFF__u2014_/* $VF was: spr▕®﻿— */() == null || this.spr_u201C_.spr_u2534__u00A9__uFEFF__u2014_/* $VF was: spr┴©﻿— */() == null) {
               throw new sprquha(sprmkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019y3: h?|9v5ipt5\u007f4\u007f4:$upj5h6u\"wpi1l9t7:9tpY\u001dC\u001b:6u\"w1n~"));
            }

            this.spr_u2516__u00B6__uFEFF__u2014_/* $VF was: spr┖¶﻿— */();
            this.spr_u2026_ = true;
            switch (this.spr_u201C_.spr_u2449__u25A1_/* $VF was: spr⑉□ */()) {
               case 0:

                  sprdbfa = this;
                  this.spr_u2031_ = new sprdzea(this.spr_u244A__u21A0_/* $VF was: spr⑊↠ */());
                  this.spr_u203C_.spr_u25CF__u2026__uFEFF__u2014_/* $VF was: spr●…﻿— */(new sprsafa((byte)-64, spr_u2533__u00B6__uFEFF__u2014_/* $VF was: spr┳¶﻿— */()));
                  this.spr_u203C_.spr_u2580__u2026__uFEFF__u2014_/* $VF was: spr▀…﻿— */(this.spr_u251B__u00A7__uFEFF__u2014_/* $VF was: spr┛§﻿— */());
                  break label97;
               case 1:
                  sprdbfa = this;
                  this.spr_u2031_ = new sprcafa(this.spr_u203C_);
                  this.spr_u203C_.spr_u25CF__u2026__uFEFF__u2014_/* $VF was: spr●…﻿— */(new sprsafa((byte)-62, spr_u2533__u00B6__uFEFF__u2014_/* $VF was: spr┳¶﻿— */()));
                  this.spr_u203C_.spr_u2580__u2026__uFEFF__u2014_/* $VF was: spr▀…﻿— */(this.spr_u3020__u00A7__uFEFF__u2014_/* $VF was: spr〠§﻿— */());
                  break label97;
               default:
                  throw new sprawja(sprvof.spr_u2156__u201C_/* $VF was: spr⅖“ */("E\u001ek\u0001t\u0014u\u0002o\u001eh%\u007f\u0001c"));
            }
         case 4:
            this.spr_u2504__u00A7__uFEFF__u2014_/* $VF was: spr┄§﻿— */();
            this.spr_u2026_ = true;
            switch (this.spr_u201C_.spr_u2449__u25A1_/* $VF was: spr⑉□ */()) {
               case 0:

                  sprdbfa = this;
                  this.spr_u2031_ = new sprdzea(this.spr_u203C_);
                  this.spr_u203C_.spr_u25CF__u2026__uFEFF__u2014_/* $VF was: spr●…﻿— */(new sprsafa((byte)-64, spr_u2121__u00A7__uFEFF__u2014_/* $VF was: spr℡§﻿— */()));
                  this.spr_u203C_.spr_u2580__u2026__uFEFF__u2014_/* $VF was: spr▀…﻿— */(this.spr_u253D__u00A7__uFEFF__u2014_/* $VF was: spr┽§﻿— */());
                  break label97;
               case 1:
                  sprdbfa = this;
                  this.spr_u2031_ = new sprcafa(this.spr_u203C_);
                  this.spr_u203C_.spr_u25CF__u2026__uFEFF__u2014_/* $VF was: spr●…﻿— */(new sprsafa((byte)-62, spr_u2121__u00A7__uFEFF__u2014_/* $VF was: spr℡§﻿— */()));
                  this.spr_u203C_.spr_u2580__u2026__uFEFF__u2014_/* $VF was: spr▀…﻿— */(this.spr_u257A__u00A7__uFEFF__u2014_/* $VF was: spr╺§﻿— */());
                  break label97;
               default:
                  throw new sprawja(sprvof.spr_u2156__u201C_/* $VF was: spr⅖“ */("E\u001ek\u0001t\u0014u\u0002o\u001eh%\u007f\u0001c"));
            }
         default:
            throw new sprawja(sprmkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013u<u\"N)j5"));
      }

      sprdbfa.spr_u203C_.spr_u2546__u2026__uFEFF__u2014_/* $VF was: spr╆…﻿— */().spr_u253E__u2122_/* $VF was: spr┾™ */(this.spr_u2534__u2026_/* $VF was: spr┴… */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() & 65535);
      this.spr_u203C_.spr_u2546__u2026__uFEFF__u2014_/* $VF was: spr╆…﻿— */().spr_u2122__u00A7_/* $VF was: spr™§ */(this.spr_u2534__u2026_/* $VF was: spr┴… */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() & 65535);
      sprgffa[] asprgffa;
      int i = (asprgffa = this.spr_u203C_.spr_u2546__u2026__uFEFF__u2014_/* $VF was: spr╆…﻿— */().spr_u2026__u2026__uFEFF__u2014_/* $VF was: spr……﻿— */()).length;

      int j;
      for (int l = j = 0; l < i; l = j) {
         sprgffa sprgffa = asprgffa[j];
         this.spr_u203C_
            .spr_u2546__u2026__uFEFF__u2014_/* $VF was: spr╆…﻿— */()
            .spr_u2579__u2026__uFEFF__u2014_/* $VF was: spr╹…﻿— */(
               sprrgga.spr_u2042__u2022_/* $VF was: spr⁂• */(
                  this.spr_u203C_.spr_u2546__u2026__uFEFF__u2014_/* $VF was: spr╆…﻿— */().spr_u252A__u2026__uFEFF__u2014_/* $VF was: spr┪…﻿— */(), sprgffa.spr_u2507__u2046_/* $VF was: spr┇⁆ */() & 255
               )
            );
         sprsafa sprsafa = this.spr_u203C_.spr_u2546__u2026__uFEFF__u2014_/* $VF was: spr╆…﻿— */();
         int i1 = this.spr_u203C_.spr_u2546__u2026__uFEFF__u2014_/* $VF was: spr╆…﻿— */().spr_u2154__u2026__uFEFF__u2014_/* $VF was: spr⅔…﻿— */();
         byte b0 = sprgffa.spr_u2154__u06E9_/* $VF was: spr⅔۩ */();
         j++;
         sprsafa.spr_u203C__u2026__uFEFF__u2014_/* $VF was: spr‼…﻿— */(sprrgga.spr_u2042__u2022_/* $VF was: spr⁂• */(i1, b0 & 255));
      }

      this.spr_u2020_ = sprogfa.spr_u251B__u00B6__uFEFF__u2014_/* $VF was: spr┛¶﻿— */(
         this.spr_u203C_.spr_u2546__u2026__uFEFF__u2014_/* $VF was: spr╆…﻿— */().spr_u3181_() & 65535, this.spr_u203C_.spr_u2546__u2026__uFEFF__u2014_/* $VF was: spr╆…﻿— */().spr_u2154__u2026__uFEFF__u2014_/* $VF was: spr⅔…﻿— */() * sprnafa.spr_u201C_
      );
      int k = sprogfa.spr_u215D__u2517_/* $VF was: spr⅝┗ */(
         this.spr_u203C_.spr_u2546__u2026__uFEFF__u2014_/* $VF was: spr╆…﻿— */().spr_u3181_() & 65535, this.spr_u203C_.spr_u2546__u2026__uFEFF__u2014_/* $VF was: spr╆…﻿— */().spr_u2154__u2026__uFEFF__u2014_/* $VF was: spr⅔…﻿— */() * sprnafa.spr_u201C_
      );
      i = sprogfa.spr_u215D__u2517_/* $VF was: spr⅝┗ */(
         this.spr_u203C_.spr_u2546__u2026__uFEFF__u2014_/* $VF was: spr╆…﻿— */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() & 65535,
         this.spr_u203C_.spr_u2546__u2026__uFEFF__u2014_/* $VF was: spr╆…﻿— */().spr_u252A__u2026__uFEFF__u2014_/* $VF was: spr┪…﻿— */() * sprnafa.spr_u201C_
      );
      this.spr_u203C_.spr_u253C__u2026__uFEFF__u2014_/* $VF was: spr┼…﻿— */(sprogfa.spr_u251B__u00B6__uFEFF__u2014_/* $VF was: spr┛¶﻿— */(k, sprnafa.spr_u201C_));
      this.spr_u203C_.spr_u322B__u20E1__u2026__uFEFF__u2014_/* $VF was: spr㈫⃡…﻿— */(sprogfa.spr_u251B__u00B6__uFEFF__u2014_/* $VF was: spr┛¶﻿— */(i, sprnafa.spr_u201C_));
   }

   private static sprgffa[] spr_u2533__u00B6__uFEFF__u2014_() {
      sprgffa[] var10000 = new sprgffa[4];
      boolean var10002 = true;
      sprgffa[] var0 = var10000;
      boolean var10011 = false;
      var0[0] = new sprgffa((byte)1, (byte)1, (byte)1, (byte)0, (byte)0, (byte)0);
      var0[1] = new sprgffa((byte)2, (byte)1, (byte)1, (byte)0, (byte)1, (byte)1);
      var0[2] = new sprgffa((byte)3, (byte)1, (byte)1, (byte)0, (byte)1, (byte)1);
      var0[3] = new sprgffa((byte)4, (byte)1, (byte)1, (byte)0, (byte)0, (byte)0);
      return var0;
   }

      private void spr_u2446__u00B6__uFEFF__u2014_() {
      com.spire.presentation.packages.sprpjfa recoveredValue0 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u244A__u21A0_();
      com.spire.presentation.packages.sprtyo recoveredValue2 = new com.spire.presentation.packages.sprtyo();
      ((com.spire.presentation.packages.sprpjfa)(recoveredValue0)).spr_u2157__u2026__uFEFF__u2014_((com.spire.presentation.packages.sprtyo)(recoveredValue2));
      com.spire.presentation.packages.sprpjfa recoveredValue3 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u244A__u21A0_();
      com.spire.presentation.packages.sprtyo recoveredValue5 = new com.spire.presentation.packages.sprtyo();
      ((com.spire.presentation.packages.sprpjfa)(recoveredValue3)).spr_u2518__u2026__uFEFF__u2014_((com.spire.presentation.packages.sprtyo)(recoveredValue5));
      com.spire.presentation.packages.sprpjfa recoveredValue6 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u244A__u21A0_();
      com.spire.presentation.packages.sprtyo recoveredValue7 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue6)).spr_u2555__u00AE__uFEFF__u2014_();
      java.lang.Byte recoveredValue8 = java.lang.Byte.valueOf((byte)((byte)(0)));
      byte[] recoveredValue9 = com.spire.presentation.packages.sprxzea.spr_u2022_;
      com.spire.presentation.packages.spromea recoveredValue10 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u201C_;
      int recoveredValue11 = ((com.spire.presentation.packages.spromea)(recoveredValue10)).spr_u2588__u00AE__uFEFF__u2014_();
      com.spire.presentation.packages.sprkzea recoveredValue12 = com.spire.presentation.packages.sprkzea.spr_u2554__u00B6__uFEFF__u2014_((byte)((byte)(0)), (byte[])(recoveredValue9), (int)(recoveredValue11), (boolean)(((1 & 1) != 0)));
      ((com.spire.presentation.packages.sprtyo)(recoveredValue7)).spr_u257A__u00AC_((java.lang.Object)(recoveredValue8), (java.lang.Object)(recoveredValue12));
      com.spire.presentation.packages.sprpjfa recoveredValue13 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u244A__u21A0_();
      com.spire.presentation.packages.sprtyo recoveredValue14 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue13)).spr_u2555__u00AE__uFEFF__u2014_();
      java.lang.Byte recoveredValue15 = java.lang.Byte.valueOf((byte)((byte)(1)));
      byte[] recoveredValue16 = com.spire.presentation.packages.sprxzea.spr_u2018_;
      com.spire.presentation.packages.spromea recoveredValue17 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u201C_;
      int recoveredValue18 = ((com.spire.presentation.packages.spromea)(recoveredValue17)).spr_u2588__u00AE__uFEFF__u2014_();
      com.spire.presentation.packages.sprkzea recoveredValue19 = com.spire.presentation.packages.sprkzea.spr_u2554__u00B6__uFEFF__u2014_((byte)((byte)(1)), (byte[])(recoveredValue16), (int)(recoveredValue18), (boolean)(((1 & 1) != 0)));
      ((com.spire.presentation.packages.sprtyo)(recoveredValue14)).spr_u257A__u00AC_((java.lang.Object)(recoveredValue15), (java.lang.Object)(recoveredValue19));
      return;
   }


      private void spr_u2020__u00B6__uFEFF__u2014_() {
      com.spire.presentation.packages.sprpjfa recoveredValue0 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u244A__u21A0_();
      com.spire.presentation.packages.sprtyo recoveredValue1 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue0)).spr_u2122__u00AE__uFEFF__u2014_();
      java.lang.Byte recoveredValue2 = java.lang.Byte.valueOf((byte)((byte)(0)));
      com.spire.presentation.packages.spridfa recoveredValue6 = new com.spire.presentation.packages.spridfa((byte)((byte)(0)), (byte)((byte)(0)), (byte[])((com.spire.presentation.packages.sprxzea.spr_u00AE_)), (byte[])((com.spire.presentation.packages.sprxzea.spr_u00A9_)));
      ((com.spire.presentation.packages.sprtyo)(recoveredValue1)).spr_u257A__u00AC_((java.lang.Object)(recoveredValue2), (java.lang.Object)(recoveredValue6));
      com.spire.presentation.packages.sprpjfa recoveredValue7 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u244A__u21A0_();
      com.spire.presentation.packages.sprtyo recoveredValue8 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue7)).spr_u2122__u00AE__uFEFF__u2014_();
      java.lang.Byte recoveredValue9 = java.lang.Byte.valueOf((byte)((byte)(1)));
      com.spire.presentation.packages.spridfa recoveredValue13 = new com.spire.presentation.packages.spridfa((byte)((byte)(1)), (byte)((byte)(0)), (byte[])((com.spire.presentation.packages.sprxzea.spr_u2031_)), (byte[])((com.spire.presentation.packages.sprxzea.spr_u203C_)));
      ((com.spire.presentation.packages.sprtyo)(recoveredValue8)).spr_u257A__u00AC_((java.lang.Object)(recoveredValue9), (java.lang.Object)(recoveredValue13));
      com.spire.presentation.packages.sprpjfa recoveredValue14 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u244A__u21A0_();
      com.spire.presentation.packages.sprtyo recoveredValue15 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue14)).spr_u2122__u00AE__uFEFF__u2014_();
      java.lang.Byte recoveredValue16 = java.lang.Byte.valueOf((byte)((byte)(16)));
      com.spire.presentation.packages.spridfa recoveredValue20 = new com.spire.presentation.packages.spridfa((byte)((byte)(0)), (byte)((byte)(1)), (byte[])((com.spire.presentation.packages.sprxzea.spr_u2020_)), (byte[])((com.spire.presentation.packages.sprxzea.spr_u201C_)));
      ((com.spire.presentation.packages.sprtyo)(recoveredValue15)).spr_u257A__u00AC_((java.lang.Object)(recoveredValue16), (java.lang.Object)(recoveredValue20));
      com.spire.presentation.packages.sprpjfa recoveredValue21 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u244A__u21A0_();
      com.spire.presentation.packages.sprtyo recoveredValue22 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue21)).spr_u2122__u00AE__uFEFF__u2014_();
      java.lang.Byte recoveredValue23 = java.lang.Byte.valueOf((byte)((byte)(17)));
      com.spire.presentation.packages.spridfa recoveredValue27 = new com.spire.presentation.packages.spridfa((byte)((byte)(1)), (byte)((byte)(1)), (byte[])((com.spire.presentation.packages.sprxzea.spr_u201D_)), (byte[])((com.spire.presentation.packages.sprxzea.spr_u00B6_)));
      ((com.spire.presentation.packages.sprtyo)(recoveredValue22)).spr_u257A__u00AC_((java.lang.Object)(recoveredValue23), (java.lang.Object)(recoveredValue27));
      return;
   }


   private /* synthetic */ sprvrx<sprbgfa> spr_u251B__u00A7__uFEFF__u2014_() {
        int n;
        sprvrx sprvrx2 = new sprvrx();
        int n2 = n = 0;
        while (n2 < 4) {
            sprbgfa sprbgfa2 = new sprbgfa();
            int[] nArray = new int[1];
            nArray[0] = n++;
            sprbgfa2.spr_u201C_ = nArray;
            sprvrx2.spr_u3028__u00AC_((Object)sprbgfa2);
            n2 = n;
        }
        return sprvrx2;
    }

   private /* synthetic */ sprvrx<sprbgfa> spr_u3020__u00A7__uFEFF__u2014_() {
        sprbgfa sprbgfa2;
        int n;
        sprvrx sprvrx2 = new sprvrx();
        int n2 = n = 0;
        while (n2 < 4) {
            sprbgfa2 = new sprbgfa((byte)0, (byte)0, 0, 1, 1);
            int[] nArray = new int[1];
            nArray[0] = n++;
            sprbgfa2.spr_u201C_ = nArray;
            sprvrx2.spr_u3028__u00AC_((Object)sprbgfa2);
            n2 = n;
        }
        int n3 = n = 0;
        while (n3 < 4) {
            sprbgfa2 = new sprbgfa((byte)1, (byte)5, 0, 2, 1);
            int[] nArray = new int[1];
            nArray[0] = n++;
            sprbgfa2.spr_u201C_ = nArray;
            sprvrx2.spr_u3028__u00AC_((Object)sprbgfa2);
            n3 = n;
        }
        int n4 = n = 0;
        while (n4 < 4) {
            sprbgfa2 = new sprbgfa((byte)6, (byte)63, 0, 2, 1);
            int[] nArray = new int[1];
            nArray[0] = n++;
            sprbgfa2.spr_u201C_ = nArray;
            sprvrx2.spr_u3028__u00AC_((Object)sprbgfa2);
            n4 = n;
        }
        int n5 = n = 0;
        while (n5 < 4) {
            sprbgfa2 = new sprbgfa((byte)1, (byte)63, 2, 1, 1);
            int[] nArray = new int[1];
            nArray[0] = n++;
            sprbgfa2.spr_u201C_ = nArray;
            sprvrx2.spr_u3028__u00AC_((Object)sprbgfa2);
            n5 = n;
        }
        int n6 = n = 0;
        while (n6 < 4) {
            sprbgfa2 = new sprbgfa((byte)0, (byte)0, 1, 0, 1);
            int[] nArray = new int[1];
            nArray[0] = n++;
            sprbgfa2.spr_u201C_ = nArray;
            sprvrx2.spr_u3028__u00AC_((Object)sprbgfa2);
            n6 = n;
        }
        int n7 = n = 0;
        while (n7 < 4) {
            sprbgfa2 = new sprbgfa((byte)1, (byte)63, 1, 0, 1);
            int[] nArray = new int[1];
            nArray[0] = n++;
            sprbgfa2.spr_u201C_ = nArray;
            sprvrx2.spr_u3028__u00AC_((Object)sprbgfa2);
            n7 = n;
        }
        return sprvrx2;
    }

   private static /* synthetic */ sprgffa[] spr_u2030__u00B6__uFEFF__u2014_() {
        sprgffa[] sprgffaArray;
        sprgffa[] sprgffaArray2 = sprgffaArray = new sprgffa[3];
        sprgffaArray[0] = new sprgffa((byte)1, (byte)2, (byte)2, (byte)0, (byte)0, (byte)0);
        sprgffaArray2[1] = new sprgffa((byte)2, (byte)1, (byte)1, (byte)1, (byte)1, (byte)1);
        sprgffaArray[2] = new sprgffa((byte)3, (byte)1, (byte)1, (byte)1, (byte)1, (byte)1);
        return sprgffaArray2;
    }

   private static /* synthetic */ sprgffa[] spr_u2121__u00A7__uFEFF__u2014_() {
        sprgffa[] sprgffaArray;
        sprgffa[] sprgffaArray2 = sprgffaArray = new sprgffa[3];
        sprgffaArray[0] = new sprgffa((byte)0, (byte)1, (byte)1, (byte)0, (byte)0, (byte)0);
        sprgffaArray2[1] = new sprgffa((byte)1, (byte)1, (byte)1, (byte)0, (byte)0, (byte)0);
        sprgffaArray[2] = new sprgffa((byte)2, (byte)1, (byte)1, (byte)0, (byte)0, (byte)0);
        return sprgffaArray2;
    }

       private void spr_u2541__u00B6__uFEFF__u2014_() {
      com.spire.presentation.packages.sprpjfa recoveredValue0 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
      com.spire.presentation.packages.sprvrx recoveredValue1 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue0)).spr_u2530__u2513_();
      com.spire.presentation.packages.sprpjfa recoveredValue2 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
      int recoveredValue3 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue2)).spr_u2026_;
      java.lang.Object recoveredValue4 = ((com.spire.presentation.packages.sprvrx)(recoveredValue1)).spr_u232C__u00A9_((int)(recoveredValue3));
      com.spire.presentation.packages.sprbgfa recoveredValue5 = (com.spire.presentation.packages.sprbgfa)((java.lang.Object)(recoveredValue4));
      com.spire.presentation.packages.sprbgfa recoveredValue6 = recoveredValue5;
      int[] recoveredValue7 = ((com.spire.presentation.packages.sprbgfa)(recoveredValue5)).spr_u201C_;
      int recoveredValue8 = recoveredValue7.length;
      if (recoveredValue8 != 1) {
         com.spire.presentation.packages.sprpjfa recoveredValue9 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
         com.spire.presentation.packages.sprsafa recoveredValue10 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue9)).spr_u2546__u2026__uFEFF__u2014_();
         com.spire.presentation.packages.sprpjfa recoveredValue11 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
         com.spire.presentation.packages.sprsafa recoveredValue12 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue11)).spr_u2546__u2026__uFEFF__u2014_();
         int recoveredValue13 = ((com.spire.presentation.packages.sprsafa)(recoveredValue12)).spr_u2546__uFEFF__u2014_();
         int recoveredValue14 = (recoveredValue13 & 65535);
         com.spire.presentation.packages.sprpjfa recoveredValue15 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
         com.spire.presentation.packages.sprsafa recoveredValue16 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue15)).spr_u2546__u2026__uFEFF__u2014_();
         int recoveredValue17 = ((com.spire.presentation.packages.sprsafa)(recoveredValue16)).spr_u252A__u2026__uFEFF__u2014_();
         int recoveredValue18 = com.spire.presentation.packages.sprnafa.spr_u201C_;
         int recoveredValue19 = (recoveredValue17 * recoveredValue18);
         int recoveredValue20 = com.spire.presentation.packages.sprogfa.spr_u251B__u00B6__uFEFF__u2014_((int)(recoveredValue14), (int)(recoveredValue19));
         ((com.spire.presentation.packages.sprsafa)(recoveredValue10)).spr_u2121__u00B6__uFEFF__u2014_((int)(recoveredValue20));
         com.spire.presentation.packages.sprpjfa recoveredValue21 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
         com.spire.presentation.packages.sprpjfa recoveredValue22 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
         com.spire.presentation.packages.sprsafa recoveredValue23 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue22)).spr_u2546__u2026__uFEFF__u2014_();
         int recoveredValue24 = ((com.spire.presentation.packages.sprsafa)(recoveredValue23)).spr_u3181_();
         int recoveredValue25 = (recoveredValue24 & 65535);
         com.spire.presentation.packages.sprpjfa recoveredValue26 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
         com.spire.presentation.packages.sprsafa recoveredValue27 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue26)).spr_u2546__u2026__uFEFF__u2014_();
         int recoveredValue28 = ((com.spire.presentation.packages.sprsafa)(recoveredValue27)).spr_u2154__u2026__uFEFF__u2014_();
         int recoveredValue29 = com.spire.presentation.packages.sprnafa.spr_u201C_;
         int recoveredValue30 = (recoveredValue28 * recoveredValue29);
         int recoveredValue31 = com.spire.presentation.packages.sprogfa.spr_u251B__u00B6__uFEFF__u2014_((int)(recoveredValue25), (int)(recoveredValue30));
         ((com.spire.presentation.packages.sprpjfa)(recoveredValue21)).spr_u251A__u2026__uFEFF__u2014_((int)(recoveredValue31));
         com.spire.presentation.packages.sprpjfa recoveredValue32 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
         ((com.spire.presentation.packages.sprpjfa)(recoveredValue32)).spr_u3004__u00B6__uFEFF__u2014_((int)(0));
         ((com.spire.presentation.packages.sprbgfa)(recoveredValue6)).spr_u2513__u00A7__uFEFF__u2014_((int)(0));
         ((com.spire.presentation.packages.sprbgfa)(recoveredValue6)).spr_u2525__u00A7__uFEFF__u2014_((int)(0));
         int recoveredValue33 = 0;
         int recoveredValue34 = (int)(recoveredValue33);
         int recoveredValue35 = (int)(0);
         looprecoveredValue36: while (true) {
            int[] recoveredValue37 = ((com.spire.presentation.packages.sprbgfa)(recoveredValue6)).spr_u201C_;
            int recoveredValue38 = recoveredValue37.length;
            if (recoveredValue35 >= recoveredValue38) {
               com.spire.presentation.packages.sprpjfa recoveredValue39 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
               com.spire.presentation.packages.sprbgfa recoveredValue40 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue39)).spr_u257F__u2026__uFEFF__u2014_();
               int[] recoveredValue41 = ((com.spire.presentation.packages.sprbgfa)(recoveredValue40)).spr_u201C_;
               int recoveredValue42 = recoveredValue41.length;
               com.spire.presentation.packages.sprgffa[] recoveredValue43 = new com.spire.presentation.packages.sprgffa[recoveredValue42];
               com.spire.presentation.packages.sprgffa[] recoveredValue44 = recoveredValue43;
               int recoveredValue45 = 0;
               int recoveredValue46 = (int)(recoveredValue45);
               int recoveredValue47 = (int)(0);
               looprecoveredValue48: while (true) {
                  com.spire.presentation.packages.sprpjfa recoveredValue49 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
                  com.spire.presentation.packages.sprbgfa recoveredValue50 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue49)).spr_u257F__u2026__uFEFF__u2014_();
                  int[] recoveredValue51 = ((com.spire.presentation.packages.sprbgfa)(recoveredValue50)).spr_u201C_;
                  int recoveredValue52 = recoveredValue51.length;
                  if (recoveredValue47 >= recoveredValue52) {
                     com.spire.presentation.packages.sprnuea recoveredValue60 = new com.spire.presentation.packages.sprnuea((com.spire.presentation.packages.sprgffa[])(recoveredValue44), (int)((((com.spire.presentation.packages.sprsafa)((((com.spire.presentation.packages.sprpjfa)((((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_))).spr_u2546__u2026__uFEFF__u2014_()))).spr_u252A__u2026__uFEFF__u2014_())), (int)((((com.spire.presentation.packages.sprsafa)((((com.spire.presentation.packages.sprpjfa)((((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_))).spr_u2546__u2026__uFEFF__u2014_()))).spr_u2154__u2026__uFEFF__u2014_())));
                     ((com.spire.presentation.packages.sprdbfa)(this)).spr_u00B6_ = recoveredValue60;
                     boolean recoveredValue61 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u2026_;
                     if ((recoveredValue61 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprpjfa recoveredValue62 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprtyo recoveredValue63 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue62)).spr_u2122__u00AE__uFEFF__u2014_();
                        com.spire.presentation.packages.sprpzja recoveredValue64 = ((com.spire.presentation.packages.sprtyo)(recoveredValue63)).spr_u2551__u00AC_();
                        java.util.Iterator recoveredValue65 = ((java.lang.Iterable)(recoveredValue64)).iterator();
                        java.util.Iterator recoveredValue66 = recoveredValue65;
                        looprecoveredValue67: while (true) {
                           boolean recoveredValue68 = ((java.util.Iterator)(recoveredValue66)).hasNext();
                           if ((recoveredValue68 ? 1 : 0) == 0) {
                              return;
                           } else {
                              java.lang.Object recoveredValue69 = ((java.util.Iterator)(recoveredValue66)).next();
                              com.spire.presentation.packages.spridfa recoveredValue70 = (com.spire.presentation.packages.spridfa)((java.lang.Object)(recoveredValue69));
                              com.spire.presentation.packages.spridfa recoveredValue71 = recoveredValue70;
                              boolean recoveredValue72 = ((com.spire.presentation.packages.spridfa)(recoveredValue70)).spr_u2534__u2026__uFEFF__u2014_();
                              if ((recoveredValue72 ? 1 : 0) != 0) {
                                 continue looprecoveredValue67;
                              } else {
                                 com.spire.presentation.packages.sprpjfa recoveredValue73 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
                                 com.spire.presentation.packages.sprsjfa recoveredValue74 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue73)).spr_u2584__u00B6__uFEFF__u2014_();
                                 com.spire.presentation.packages.sprvffa recoveredValue75 = ((com.spire.presentation.packages.sprsjfa)(recoveredValue74)).spr_u2514__u232C_();
                                 com.spire.presentation.packages.spridfa[] recoveredValue76 = new com.spire.presentation.packages.spridfa[1];
                                 ((java.lang.Object[])(recoveredValue76))[0] = recoveredValue71;
                                 com.spire.presentation.packages.spridfa.spr_u2556__u2026__uFEFF__u2014_((com.spire.presentation.packages.sprvffa)(recoveredValue75), (com.spire.presentation.packages.spridfa[])(recoveredValue76));
                                 continue looprecoveredValue67;
                              }
                           }
                        }
                     } else {
                        com.spire.presentation.packages.spridfa[] recoveredValue77 = this.spr_u257E__u00A7__uFEFF__u2014_();
                        com.spire.presentation.packages.spridfa[] recoveredValue78 = recoveredValue77;
                        com.spire.presentation.packages.spridfa[] recoveredValue79 = recoveredValue77;
                        int recoveredValue80 = recoveredValue79.length;
                        int recoveredValue81 = recoveredValue80;
                        int recoveredValue82 = 0;
                        int recoveredValue83 = (int)(recoveredValue82);
                        int recoveredValue84 = (int)(0);
                        looprecoveredValue85: while (true) {
                           if (recoveredValue84 >= recoveredValue81) {
                              com.spire.presentation.packages.sprpjfa recoveredValue86 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
                              com.spire.presentation.packages.sprtyo recoveredValue87 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue86)).spr_u2122__u00AE__uFEFF__u2014_();
                              com.spire.presentation.packages.sprpzja recoveredValue88 = ((com.spire.presentation.packages.sprtyo)(recoveredValue87)).spr_u2551__u00AC_();
                              java.util.Iterator recoveredValue89 = ((java.lang.Iterable)(recoveredValue88)).iterator();
                              java.util.Iterator recoveredValue90 = recoveredValue89;
                              looprecoveredValue91: while (true) {
                                 boolean recoveredValue92 = ((java.util.Iterator)(recoveredValue90)).hasNext();
                                 if ((recoveredValue92 ? 1 : 0) == 0) {
                                    return;
                                 } else {
                                    java.lang.Object recoveredValue93 = ((java.util.Iterator)(recoveredValue90)).next();
                                    com.spire.presentation.packages.spridfa recoveredValue94 = (com.spire.presentation.packages.spridfa)((java.lang.Object)(recoveredValue93));
                                    com.spire.presentation.packages.spridfa recoveredValue95 = recoveredValue94;
                                    boolean recoveredValue96 = ((com.spire.presentation.packages.spridfa)(recoveredValue94)).spr_u2534__u2026__uFEFF__u2014_();
                                    if ((recoveredValue96 ? 1 : 0) != 0) {
                                       continue looprecoveredValue91;
                                    } else {
                                       com.spire.presentation.packages.sprpjfa recoveredValue97 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
                                       com.spire.presentation.packages.sprsjfa recoveredValue98 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue97)).spr_u2584__u00B6__uFEFF__u2014_();
                                       com.spire.presentation.packages.sprvffa recoveredValue99 = ((com.spire.presentation.packages.sprsjfa)(recoveredValue98)).spr_u2514__u232C_();
                                       com.spire.presentation.packages.spridfa[] recoveredValue100 = new com.spire.presentation.packages.spridfa[1];
                                       ((java.lang.Object[])(recoveredValue100))[0] = recoveredValue95;
                                       com.spire.presentation.packages.spridfa.spr_u2556__u2026__uFEFF__u2014_((com.spire.presentation.packages.sprvffa)(recoveredValue99), (com.spire.presentation.packages.spridfa[])(recoveredValue100));
                                       continue looprecoveredValue91;
                                    }
                                 }
                              }
                           } else {
                              com.spire.presentation.packages.spridfa recoveredValue101 = recoveredValue79[recoveredValue83];
                              com.spire.presentation.packages.spridfa recoveredValue102 = recoveredValue101;
                              com.spire.presentation.packages.sprpjfa recoveredValue103 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
                              com.spire.presentation.packages.sprtyo recoveredValue104 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue103)).spr_u2122__u00AE__uFEFF__u2014_();
                              byte recoveredValue105 = ((com.spire.presentation.packages.spridfa)(recoveredValue102)).spr_u2031_;
                              int recoveredValue106 = recoveredValue83 + (1);
                              java.lang.Byte recoveredValue107 = java.lang.Byte.valueOf((byte)(recoveredValue105));
                              ((com.spire.presentation.packages.sprtyo)(recoveredValue104)).spr_u257A__u00AC_((java.lang.Object)(recoveredValue107), (java.lang.Object)(recoveredValue102));
                              int recoveredValue108 = (int)(recoveredValue106);
                              int recoveredValue109 = (int)(recoveredValue106);
                              recoveredValue83 = recoveredValue108;
                              recoveredValue84 = recoveredValue109;
                              continue looprecoveredValue85;
                           }
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprpjfa recoveredValue110 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
                     com.spire.presentation.packages.sprsafa recoveredValue111 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue110)).spr_u2546__u2026__uFEFF__u2014_();
                     com.spire.presentation.packages.sprgffa[] recoveredValue112 = ((com.spire.presentation.packages.sprsafa)(recoveredValue111)).spr_u2026__u2026__uFEFF__u2014_();
                     com.spire.presentation.packages.sprpjfa recoveredValue113 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
                     com.spire.presentation.packages.sprbgfa recoveredValue114 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue113)).spr_u257F__u2026__uFEFF__u2014_();
                     int[] recoveredValue115 = ((com.spire.presentation.packages.sprbgfa)(recoveredValue114)).spr_u201C_;
                     int recoveredValue116 = recoveredValue115[recoveredValue46];
                     com.spire.presentation.packages.sprgffa recoveredValue117 = recoveredValue112[recoveredValue116];
                     int recoveredValue118 = recoveredValue46 + (1);
                     ((java.lang.Object[])(recoveredValue44))[recoveredValue46] = recoveredValue117;
                     int recoveredValue119 = (int)(recoveredValue118);
                     int recoveredValue120 = (int)(recoveredValue118);
                     recoveredValue46 = recoveredValue119;
                     recoveredValue47 = recoveredValue120;
                     continue looprecoveredValue48;
                  }
               }
            } else {
               com.spire.presentation.packages.sprpjfa recoveredValue121 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
               com.spire.presentation.packages.sprsafa recoveredValue122 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue121)).spr_u2546__u2026__uFEFF__u2014_();
               com.spire.presentation.packages.sprgffa[] recoveredValue123 = ((com.spire.presentation.packages.sprsafa)(recoveredValue122)).spr_u2026__u2026__uFEFF__u2014_();
               int[] recoveredValue124 = ((com.spire.presentation.packages.sprbgfa)(recoveredValue6)).spr_u201C_;
               int recoveredValue125 = recoveredValue124[recoveredValue34];
               com.spire.presentation.packages.sprgffa recoveredValue126 = recoveredValue123[recoveredValue125];
               com.spire.presentation.packages.sprgffa recoveredValue127 = recoveredValue126;
               byte recoveredValue128 = ((com.spire.presentation.packages.sprgffa)(recoveredValue127)).spr_u2507__u2046_();
               int recoveredValue129 = (recoveredValue128 & 255);
               ((com.spire.presentation.packages.sprgffa)(recoveredValue127)).spr_u2020__u2026__uFEFF__u2014_((int)(recoveredValue129));
               byte recoveredValue130 = ((com.spire.presentation.packages.sprgffa)(recoveredValue127)).spr_u2154__u06E9_();
               int recoveredValue131 = (recoveredValue130 & 255);
               ((com.spire.presentation.packages.sprgffa)(recoveredValue127)).spr_u3180__u2026__uFEFF__u2014_((int)(recoveredValue131));
               int recoveredValue132 = ((com.spire.presentation.packages.sprbgfa)(recoveredValue6)).spr_u2531__u00A7__uFEFF__u2014_();
               byte recoveredValue133 = ((com.spire.presentation.packages.sprgffa)(recoveredValue127)).spr_u2507__u2046_();
               int recoveredValue134 = (recoveredValue133 & 255);
               int recoveredValue135 = com.spire.presentation.packages.sprrgga.spr_u2042__u2022_((int)(recoveredValue132), (int)(recoveredValue134));
               ((com.spire.presentation.packages.sprbgfa)(recoveredValue6)).spr_u2513__u00A7__uFEFF__u2014_((int)(recoveredValue135));
               int recoveredValue136 = ((com.spire.presentation.packages.sprbgfa)(recoveredValue6)).spr_u2544__u00B6__uFEFF__u2014_();
               byte recoveredValue137 = ((com.spire.presentation.packages.sprgffa)(recoveredValue127)).spr_u2154__u06E9_();
               int recoveredValue138 = (recoveredValue137 & 255);
               int recoveredValue139 = com.spire.presentation.packages.sprrgga.spr_u2042__u2022_((int)(recoveredValue136), (int)(recoveredValue138));
               ((com.spire.presentation.packages.sprbgfa)(recoveredValue6)).spr_u2525__u00A7__uFEFF__u2014_((int)(recoveredValue139));
               int recoveredValue140 = ((com.spire.presentation.packages.sprgffa)(recoveredValue127)).spr_u2449__u2026__uFEFF__u2014_();
               int recoveredValue141 = ((com.spire.presentation.packages.sprgffa)(recoveredValue127)).spr_u2018__u2026__uFEFF__u2014_();
               int recoveredValue142 = (recoveredValue140 * recoveredValue141);
               ((com.spire.presentation.packages.sprgffa)(recoveredValue127)).spr_u2120__u00B6__uFEFF__u2014_((int)(recoveredValue142));
               com.spire.presentation.packages.sprpjfa recoveredValue143 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
               com.spire.presentation.packages.sprsafa recoveredValue144 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue143)).spr_u2546__u2026__uFEFF__u2014_();
               int recoveredValue145 = ((com.spire.presentation.packages.sprsafa)(recoveredValue144)).spr_u2546__uFEFF__u2014_();
               int recoveredValue146 = (recoveredValue145 & 65535);
               byte recoveredValue147 = ((com.spire.presentation.packages.sprgffa)(recoveredValue127)).spr_u2507__u2046_();
               int recoveredValue148 = (recoveredValue147 & 255);
               int recoveredValue149 = (recoveredValue146 * recoveredValue148);
               com.spire.presentation.packages.sprpjfa recoveredValue150 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
               com.spire.presentation.packages.sprsafa recoveredValue151 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue150)).spr_u2546__u2026__uFEFF__u2014_();
               int recoveredValue152 = ((com.spire.presentation.packages.sprsafa)(recoveredValue151)).spr_u252A__u2026__uFEFF__u2014_();
               int recoveredValue153 = com.spire.presentation.packages.sprnafa.spr_u201C_;
               int recoveredValue154 = (recoveredValue152 * recoveredValue153);
               int recoveredValue155 = com.spire.presentation.packages.sprogfa.spr_u251B__u00B6__uFEFF__u2014_((int)(recoveredValue149), (int)(recoveredValue154));
               ((com.spire.presentation.packages.sprgffa)(recoveredValue127)).spr_u2018_ = recoveredValue155;
               com.spire.presentation.packages.sprpjfa recoveredValue156 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
               com.spire.presentation.packages.sprsafa recoveredValue157 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue156)).spr_u2546__u2026__uFEFF__u2014_();
               int recoveredValue158 = ((com.spire.presentation.packages.sprsafa)(recoveredValue157)).spr_u3181_();
               int recoveredValue159 = (recoveredValue158 & 65535);
               byte recoveredValue160 = ((com.spire.presentation.packages.sprgffa)(recoveredValue127)).spr_u2154__u06E9_();
               int recoveredValue161 = (recoveredValue160 & 255);
               int recoveredValue162 = (recoveredValue159 * recoveredValue161);
               com.spire.presentation.packages.sprpjfa recoveredValue163 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
               com.spire.presentation.packages.sprsafa recoveredValue164 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue163)).spr_u2546__u2026__uFEFF__u2014_();
               int recoveredValue165 = ((com.spire.presentation.packages.sprsafa)(recoveredValue164)).spr_u2154__u2026__uFEFF__u2014_();
               int recoveredValue166 = com.spire.presentation.packages.sprnafa.spr_u201C_;
               int recoveredValue167 = (recoveredValue165 * recoveredValue166);
               int recoveredValue168 = com.spire.presentation.packages.sprogfa.spr_u251B__u00B6__uFEFF__u2014_((int)(recoveredValue162), (int)(recoveredValue167));
               ((com.spire.presentation.packages.sprgffa)(recoveredValue127)).spr_u253C__u2026__uFEFF__u2014_((int)(recoveredValue168));
               int recoveredValue169 = ((com.spire.presentation.packages.sprgffa)(recoveredValue127)).spr_u2018_;
               int recoveredValue170 = ((com.spire.presentation.packages.sprgffa)(recoveredValue127)).spr_u2018__u2026__uFEFF__u2014_();
               int recoveredValue171 = (recoveredValue169 % recoveredValue170);
               int recoveredValue172 = recoveredValue171;
               int recoveredValue178;
               joinrecoveredValue173: {
         if (recoveredValue171 != 0) {
                  recoveredValue178 = (int)(recoveredValue172);
                  break joinrecoveredValue173;
               } else {
                  int recoveredValue175 = ((com.spire.presentation.packages.sprgffa)(recoveredValue127)).spr_u2018__u2026__uFEFF__u2014_();
                  int recoveredValue176 = recoveredValue175;
                  recoveredValue178 = (int)(recoveredValue176);
                  break joinrecoveredValue173;
               }
               }
               ((com.spire.presentation.packages.sprgffa)(recoveredValue127)).spr_u2501__u2026__uFEFF__u2014_((int)(recoveredValue178));
               int recoveredValue179 = ((com.spire.presentation.packages.sprgffa)(recoveredValue127)).spr_u3181__u00B6__uFEFF__u2014_();
               int recoveredValue180 = ((com.spire.presentation.packages.sprgffa)(recoveredValue127)).spr_u2449__u2026__uFEFF__u2014_();
               int recoveredValue181 = (recoveredValue179 % recoveredValue180);
               int recoveredValue182 = recoveredValue181;
               int recoveredValue188;
               joinrecoveredValue183: {
         if (recoveredValue181 != 0) {
                  recoveredValue188 = (int)(recoveredValue182);
                  break joinrecoveredValue183;
               } else {
                  int recoveredValue185 = ((com.spire.presentation.packages.sprgffa)(recoveredValue127)).spr_u2449__u2026__uFEFF__u2014_();
                  int recoveredValue186 = recoveredValue185;
                  recoveredValue188 = (int)(recoveredValue186);
                  break joinrecoveredValue183;
               }
               }
               ((com.spire.presentation.packages.sprgffa)(recoveredValue127)).spr_u257E__u2026__uFEFF__u2014_((int)(recoveredValue188));
               int recoveredValue189 = ((com.spire.presentation.packages.sprgffa)(recoveredValue127)).spr_u254B__u00B6__uFEFF__u2014_();
               int recoveredValue190 = recoveredValue189;
               int recoveredValue191 = (int)(recoveredValue190);
               int recoveredValue192 = (int)(recoveredValue189);
               looprecoveredValue193: while (true) {
                  int recoveredValue194 = recoveredValue191 + (-1);
                  if (recoveredValue192 <= 0) {
                     int recoveredValue195 = recoveredValue34 + (1);
                     int recoveredValue196 = (int)(recoveredValue195);
                     int recoveredValue197 = (int)(recoveredValue195);
                     recoveredValue34 = recoveredValue196;
                     recoveredValue35 = recoveredValue197;
                     continue looprecoveredValue36;
                  } else {
                     com.spire.presentation.packages.sprpjfa recoveredValue198 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
                     int recoveredValue199 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue198)).spr_u2153__u00B6__uFEFF__u2014_();
                     int recoveredValue200 = recoveredValue199;
                     com.spire.presentation.packages.sprpjfa recoveredValue201 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
                     int recoveredValue202 = (recoveredValue200 + 1);
                     ((com.spire.presentation.packages.sprpjfa)(recoveredValue201)).spr_u3004__u00B6__uFEFF__u2014_((int)(recoveredValue202));
                     int[] recoveredValue203 = ((com.spire.presentation.packages.sprbgfa)(recoveredValue6)).spr_uFE34__u00B6__uFEFF__u2014_();
                     int[] recoveredValue204 = ((com.spire.presentation.packages.sprbgfa)(recoveredValue6)).spr_u201C_;
                     int recoveredValue205 = recoveredValue204[recoveredValue34];
                     recoveredValue203[recoveredValue200] = recoveredValue205;
                     int recoveredValue206 = (int)(recoveredValue194);
                     int recoveredValue207 = (int)(recoveredValue194);
                     recoveredValue191 = recoveredValue206;
                     recoveredValue192 = recoveredValue207;
                     continue looprecoveredValue193;
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprpjfa recoveredValue208 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
         com.spire.presentation.packages.sprsafa recoveredValue209 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue208)).spr_u2546__u2026__uFEFF__u2014_();
         com.spire.presentation.packages.sprpjfa recoveredValue210 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
         com.spire.presentation.packages.sprsafa recoveredValue211 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue210)).spr_u2546__u2026__uFEFF__u2014_();
         int recoveredValue212 = ((com.spire.presentation.packages.sprsafa)(recoveredValue211)).spr_u2546__uFEFF__u2014_();
         int recoveredValue213 = (recoveredValue212 & 65535);
         int recoveredValue214 = com.spire.presentation.packages.sprnafa.spr_u201C_;
         int recoveredValue215 = com.spire.presentation.packages.sprogfa.spr_u251B__u00B6__uFEFF__u2014_((int)(recoveredValue213), (int)(recoveredValue214));
         ((com.spire.presentation.packages.sprsafa)(recoveredValue209)).spr_u2121__u00B6__uFEFF__u2014_((int)(recoveredValue215));
         com.spire.presentation.packages.sprpjfa recoveredValue216 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
         com.spire.presentation.packages.sprpjfa recoveredValue217 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
         com.spire.presentation.packages.sprsafa recoveredValue218 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue217)).spr_u2546__u2026__uFEFF__u2014_();
         com.spire.presentation.packages.sprgffa[] recoveredValue219 = ((com.spire.presentation.packages.sprsafa)(recoveredValue218)).spr_u2026__u2026__uFEFF__u2014_();
         int[] recoveredValue220 = ((com.spire.presentation.packages.sprbgfa)(recoveredValue6)).spr_u201C_;
         int recoveredValue221 = recoveredValue220[0];
         com.spire.presentation.packages.sprgffa recoveredValue222 = recoveredValue219[recoveredValue221];
         byte recoveredValue223 = ((com.spire.presentation.packages.sprgffa)(recoveredValue222)).spr_u2154__u06E9_();
         int recoveredValue224 = (recoveredValue223 & 255);
         ((com.spire.presentation.packages.sprpjfa)(recoveredValue216)).spr_u251A__u2026__uFEFF__u2014_((int)(recoveredValue224));
         com.spire.presentation.packages.sprpjfa recoveredValue225 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
         com.spire.presentation.packages.sprsafa recoveredValue226 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue225)).spr_u2546__u2026__uFEFF__u2014_();
         com.spire.presentation.packages.sprgffa[] recoveredValue227 = ((com.spire.presentation.packages.sprsafa)(recoveredValue226)).spr_u2026__u2026__uFEFF__u2014_();
         int[] recoveredValue228 = ((com.spire.presentation.packages.sprbgfa)(recoveredValue6)).spr_u201C_;
         int recoveredValue229 = recoveredValue228[0];
         com.spire.presentation.packages.sprgffa recoveredValue230 = recoveredValue227[recoveredValue229];
         ((com.spire.presentation.packages.sprgffa)(recoveredValue230)).spr_u2020__u2026__uFEFF__u2014_((int)(1));
         com.spire.presentation.packages.sprpjfa recoveredValue231 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
         com.spire.presentation.packages.sprsafa recoveredValue232 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue231)).spr_u2546__u2026__uFEFF__u2014_();
         com.spire.presentation.packages.sprgffa[] recoveredValue233 = ((com.spire.presentation.packages.sprsafa)(recoveredValue232)).spr_u2026__u2026__uFEFF__u2014_();
         int[] recoveredValue234 = ((com.spire.presentation.packages.sprbgfa)(recoveredValue6)).spr_u201C_;
         int recoveredValue235 = recoveredValue234[0];
         com.spire.presentation.packages.sprgffa recoveredValue236 = recoveredValue233[recoveredValue235];
         ((com.spire.presentation.packages.sprgffa)(recoveredValue236)).spr_u3180__u2026__uFEFF__u2014_((int)(1));
         com.spire.presentation.packages.sprpjfa recoveredValue237 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
         com.spire.presentation.packages.sprsafa recoveredValue238 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue237)).spr_u2546__u2026__uFEFF__u2014_();
         com.spire.presentation.packages.sprgffa[] recoveredValue239 = ((com.spire.presentation.packages.sprsafa)(recoveredValue238)).spr_u2026__u2026__uFEFF__u2014_();
         int[] recoveredValue240 = ((com.spire.presentation.packages.sprbgfa)(recoveredValue6)).spr_u201C_;
         int recoveredValue241 = recoveredValue240[0];
         com.spire.presentation.packages.sprgffa recoveredValue242 = recoveredValue239[recoveredValue241];
         ((com.spire.presentation.packages.sprgffa)(recoveredValue242)).spr_u2501__u2026__uFEFF__u2014_((int)(1));
         com.spire.presentation.packages.sprpjfa recoveredValue243 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
         com.spire.presentation.packages.sprsafa recoveredValue244 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue243)).spr_u2546__u2026__uFEFF__u2014_();
         com.spire.presentation.packages.sprgffa[] recoveredValue245 = ((com.spire.presentation.packages.sprsafa)(recoveredValue244)).spr_u2026__u2026__uFEFF__u2014_();
         int[] recoveredValue246 = ((com.spire.presentation.packages.sprbgfa)(recoveredValue6)).spr_u201C_;
         int recoveredValue247 = recoveredValue246[0];
         com.spire.presentation.packages.sprgffa recoveredValue248 = recoveredValue245[recoveredValue247];
         ((com.spire.presentation.packages.sprgffa)(recoveredValue248)).spr_u257E__u2026__uFEFF__u2014_((int)(1));
         int[] recoveredValue249 = new int[1];
         ((com.spire.presentation.packages.sprbgfa)(recoveredValue6)).spr_u251A__u00B6__uFEFF__u2014_((int[])(recoveredValue249));
         int[] recoveredValue250 = ((com.spire.presentation.packages.sprbgfa)(recoveredValue6)).spr_uFE34__u00B6__uFEFF__u2014_();
         int[] recoveredValue251 = ((com.spire.presentation.packages.sprbgfa)(recoveredValue6)).spr_u201C_;
         int recoveredValue252 = recoveredValue251[0];
         recoveredValue250[0] = recoveredValue252;
         com.spire.presentation.packages.sprpjfa recoveredValue253 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
         ((com.spire.presentation.packages.sprpjfa)(recoveredValue253)).spr_u3004__u00B6__uFEFF__u2014_((int)(1));
         ((com.spire.presentation.packages.sprbgfa)(recoveredValue6)).spr_u2513__u00A7__uFEFF__u2014_((int)(1));
         ((com.spire.presentation.packages.sprbgfa)(recoveredValue6)).spr_u2525__u00A7__uFEFF__u2014_((int)(1));
         com.spire.presentation.packages.sprpjfa recoveredValue254 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
         com.spire.presentation.packages.sprbgfa recoveredValue255 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue254)).spr_u257F__u2026__uFEFF__u2014_();
         int[] recoveredValue256 = ((com.spire.presentation.packages.sprbgfa)(recoveredValue255)).spr_u201C_;
         int recoveredValue257 = recoveredValue256.length;
         com.spire.presentation.packages.sprgffa[] recoveredValue258 = new com.spire.presentation.packages.sprgffa[recoveredValue257];
         com.spire.presentation.packages.sprgffa[] recoveredValue259 = recoveredValue258;
         int recoveredValue260 = 0;
         int recoveredValue261 = (int)(recoveredValue260);
         int recoveredValue262 = (int)(0);
         looprecoveredValue263: while (true) {
            com.spire.presentation.packages.sprpjfa recoveredValue264 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
            com.spire.presentation.packages.sprbgfa recoveredValue265 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue264)).spr_u257F__u2026__uFEFF__u2014_();
            int[] recoveredValue266 = ((com.spire.presentation.packages.sprbgfa)(recoveredValue265)).spr_u201C_;
            int recoveredValue267 = recoveredValue266.length;
            if (recoveredValue262 >= recoveredValue267) {
               com.spire.presentation.packages.sprnuea recoveredValue275 = new com.spire.presentation.packages.sprnuea((com.spire.presentation.packages.sprgffa[])(recoveredValue259), (int)((((com.spire.presentation.packages.sprsafa)((((com.spire.presentation.packages.sprpjfa)((((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_))).spr_u2546__u2026__uFEFF__u2014_()))).spr_u252A__u2026__uFEFF__u2014_())), (int)((((com.spire.presentation.packages.sprsafa)((((com.spire.presentation.packages.sprpjfa)((((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_))).spr_u2546__u2026__uFEFF__u2014_()))).spr_u2154__u2026__uFEFF__u2014_())));
               ((com.spire.presentation.packages.sprdbfa)(this)).spr_u00B6_ = recoveredValue275;
               boolean recoveredValue276 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u2026_;
               if ((recoveredValue276 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprpjfa recoveredValue277 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
                  com.spire.presentation.packages.sprtyo recoveredValue278 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue277)).spr_u2122__u00AE__uFEFF__u2014_();
                  com.spire.presentation.packages.sprpzja recoveredValue279 = ((com.spire.presentation.packages.sprtyo)(recoveredValue278)).spr_u2551__u00AC_();
                  java.util.Iterator recoveredValue280 = ((java.lang.Iterable)(recoveredValue279)).iterator();
                  java.util.Iterator recoveredValue281 = recoveredValue280;
                  looprecoveredValue282: while (true) {
                     boolean recoveredValue283 = ((java.util.Iterator)(recoveredValue281)).hasNext();
                     if ((recoveredValue283 ? 1 : 0) == 0) {
                        return;
                     } else {
                        java.lang.Object recoveredValue284 = ((java.util.Iterator)(recoveredValue281)).next();
                        com.spire.presentation.packages.spridfa recoveredValue285 = (com.spire.presentation.packages.spridfa)((java.lang.Object)(recoveredValue284));
                        com.spire.presentation.packages.spridfa recoveredValue286 = recoveredValue285;
                        boolean recoveredValue287 = ((com.spire.presentation.packages.spridfa)(recoveredValue285)).spr_u2534__u2026__uFEFF__u2014_();
                        if ((recoveredValue287 ? 1 : 0) != 0) {
                           continue looprecoveredValue282;
                        } else {
                           com.spire.presentation.packages.sprpjfa recoveredValue288 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
                           com.spire.presentation.packages.sprsjfa recoveredValue289 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue288)).spr_u2584__u00B6__uFEFF__u2014_();
                           com.spire.presentation.packages.sprvffa recoveredValue290 = ((com.spire.presentation.packages.sprsjfa)(recoveredValue289)).spr_u2514__u232C_();
                           com.spire.presentation.packages.spridfa[] recoveredValue291 = new com.spire.presentation.packages.spridfa[1];
                           ((java.lang.Object[])(recoveredValue291))[0] = recoveredValue286;
                           com.spire.presentation.packages.spridfa.spr_u2556__u2026__uFEFF__u2014_((com.spire.presentation.packages.sprvffa)(recoveredValue290), (com.spire.presentation.packages.spridfa[])(recoveredValue291));
                           continue looprecoveredValue282;
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.spridfa[] recoveredValue292 = this.spr_u257E__u00A7__uFEFF__u2014_();
                  com.spire.presentation.packages.spridfa[] recoveredValue293 = recoveredValue292;
                  com.spire.presentation.packages.spridfa[] recoveredValue294 = recoveredValue292;
                  int recoveredValue295 = recoveredValue294.length;
                  int recoveredValue296 = recoveredValue295;
                  int recoveredValue297 = 0;
                  int recoveredValue298 = (int)(recoveredValue297);
                  int recoveredValue299 = (int)(0);
                  looprecoveredValue300: while (true) {
                     if (recoveredValue299 >= recoveredValue296) {
                        com.spire.presentation.packages.sprpjfa recoveredValue301 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprtyo recoveredValue302 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue301)).spr_u2122__u00AE__uFEFF__u2014_();
                        com.spire.presentation.packages.sprpzja recoveredValue303 = ((com.spire.presentation.packages.sprtyo)(recoveredValue302)).spr_u2551__u00AC_();
                        java.util.Iterator recoveredValue304 = ((java.lang.Iterable)(recoveredValue303)).iterator();
                        java.util.Iterator recoveredValue305 = recoveredValue304;
                        looprecoveredValue306: while (true) {
                           boolean recoveredValue307 = ((java.util.Iterator)(recoveredValue305)).hasNext();
                           if ((recoveredValue307 ? 1 : 0) == 0) {
                              return;
                           } else {
                              java.lang.Object recoveredValue308 = ((java.util.Iterator)(recoveredValue305)).next();
                              com.spire.presentation.packages.spridfa recoveredValue309 = (com.spire.presentation.packages.spridfa)((java.lang.Object)(recoveredValue308));
                              com.spire.presentation.packages.spridfa recoveredValue310 = recoveredValue309;
                              boolean recoveredValue311 = ((com.spire.presentation.packages.spridfa)(recoveredValue309)).spr_u2534__u2026__uFEFF__u2014_();
                              if ((recoveredValue311 ? 1 : 0) != 0) {
                                 continue looprecoveredValue306;
                              } else {
                                 com.spire.presentation.packages.sprpjfa recoveredValue312 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
                                 com.spire.presentation.packages.sprsjfa recoveredValue313 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue312)).spr_u2584__u00B6__uFEFF__u2014_();
                                 com.spire.presentation.packages.sprvffa recoveredValue314 = ((com.spire.presentation.packages.sprsjfa)(recoveredValue313)).spr_u2514__u232C_();
                                 com.spire.presentation.packages.spridfa[] recoveredValue315 = new com.spire.presentation.packages.spridfa[1];
                                 ((java.lang.Object[])(recoveredValue315))[0] = recoveredValue310;
                                 com.spire.presentation.packages.spridfa.spr_u2556__u2026__uFEFF__u2014_((com.spire.presentation.packages.sprvffa)(recoveredValue314), (com.spire.presentation.packages.spridfa[])(recoveredValue315));
                                 continue looprecoveredValue306;
                              }
                           }
                        }
                     } else {
                        com.spire.presentation.packages.spridfa recoveredValue316 = recoveredValue294[recoveredValue298];
                        com.spire.presentation.packages.spridfa recoveredValue317 = recoveredValue316;
                        com.spire.presentation.packages.sprpjfa recoveredValue318 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprtyo recoveredValue319 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue318)).spr_u2122__u00AE__uFEFF__u2014_();
                        byte recoveredValue320 = ((com.spire.presentation.packages.spridfa)(recoveredValue317)).spr_u2031_;
                        int recoveredValue321 = recoveredValue298 + (1);
                        java.lang.Byte recoveredValue322 = java.lang.Byte.valueOf((byte)(recoveredValue320));
                        ((com.spire.presentation.packages.sprtyo)(recoveredValue319)).spr_u257A__u00AC_((java.lang.Object)(recoveredValue322), (java.lang.Object)(recoveredValue317));
                        int recoveredValue323 = (int)(recoveredValue321);
                        int recoveredValue324 = (int)(recoveredValue321);
                        recoveredValue298 = recoveredValue323;
                        recoveredValue299 = recoveredValue324;
                        continue looprecoveredValue300;
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprpjfa recoveredValue325 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
               com.spire.presentation.packages.sprsafa recoveredValue326 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue325)).spr_u2546__u2026__uFEFF__u2014_();
               com.spire.presentation.packages.sprgffa[] recoveredValue327 = ((com.spire.presentation.packages.sprsafa)(recoveredValue326)).spr_u2026__u2026__uFEFF__u2014_();
               com.spire.presentation.packages.sprpjfa recoveredValue328 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u203C_;
               com.spire.presentation.packages.sprbgfa recoveredValue329 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue328)).spr_u257F__u2026__uFEFF__u2014_();
               int[] recoveredValue330 = ((com.spire.presentation.packages.sprbgfa)(recoveredValue329)).spr_u201C_;
               int recoveredValue331 = recoveredValue330[recoveredValue261];
               com.spire.presentation.packages.sprgffa recoveredValue332 = recoveredValue327[recoveredValue331];
               int recoveredValue333 = recoveredValue261 + (1);
               ((java.lang.Object[])(recoveredValue259))[recoveredValue261] = recoveredValue332;
               int recoveredValue334 = (int)(recoveredValue333);
               int recoveredValue335 = (int)(recoveredValue333);
               recoveredValue261 = recoveredValue334;
               recoveredValue262 = recoveredValue335;
               continue looprecoveredValue263;
            }
         }
      }
   }

    private /* synthetic */ spracfa spr_u258D__u00A7__uFEFF__u2014_(int arg0, int arg1) {
        int n;
        int n2;
        int n3;
        sprbgfa sprbgfa2 = (sprbgfa)this.spr_u203C_.spr_u2530__u2513_().spr_u232C__u00A9_(this.spr_u203C_.spr_u2026_);
        spracfa spracfa2 = new spracfa(this.spr_u203C_.spr_u2153__u00B6__uFEFF__u2014_());
        short[][] sArrayArray = new short[sprnafa.spr_u2026_][];
        int n4 = 0;
        int n5 = n3 = 0;
        while (n5 < sprbgfa2.spr_u201C_.length) {
            n2 = sprbgfa2.spr_u201C_[n3];
            if (sArrayArray[n2] == null) {
                sArrayArray[n2] = new short[sprbgfa2.spr_u2544__u00B6__uFEFF__u2014_() * sprbgfa2.spr_u2531__u00A7__uFEFF__u2014_() * sprnafa.spr_u2031_];
            }
            n5 = ++n3;
        }
        int n6 = n3 = arg1 * sprnafa.spr_u201C_ * sprbgfa2.spr_u2544__u00B6__uFEFF__u2014_();
        while (n6 < (arg1 + 1) * sprnafa.spr_u201C_ * sprbgfa2.spr_u2544__u00B6__uFEFF__u2014_()) {
            int n7 = n2 = 0;
            while (n7 < sprbgfa2.spr_u201C_.length) {
                n = sprbgfa2.spr_u201C_[n2];
                short[] sArray = sArrayArray[sprbgfa2.spr_u201C_[n2]];
                System.arraycopy(this.spr_u2019_[n], (n3 * this.spr_u203C_.spr_u25A0__u2026__uFEFF__u2014_() + arg0 * sprbgfa2.spr_u2531__u00A7__uFEFF__u2014_()) * sprnafa.spr_u201C_, sArray, n4, sprnafa.spr_u201C_ * sprbgfa2.spr_u2531__u00A7__uFEFF__u2014_());
                n7 = ++n2;
            }
            n4 += sprnafa.spr_u201C_ * sprbgfa2.spr_u2531__u00A7__uFEFF__u2014_();
            n6 = ++n3;
        }
        n3 = 0;
        int n8 = n2 = 0;
        while (n8 < sprbgfa2.spr_u201C_.length) {
            int n9;
            n = sprbgfa2.spr_u201C_[n2];
            sprbgfa sprbgfa3 = sprbgfa2;
            sprgffa sprgffa2 = this.spr_u203C_.spr_u2546__u2026__uFEFF__u2014_().spr_u2026__u2026__uFEFF__u2014_()[sprbgfa3.spr_u201C_[n2]];
            short[][] object = new short[sprbgfa3.spr_u2544__u00B6__uFEFF__u2014_() * sprnafa.spr_u201C_][];
            int n10 = n9 = 0;
            while (n10 < sprbgfa2.spr_u2544__u00B6__uFEFF__u2014_() * sprnafa.spr_u201C_) {
                object[n9] = new short[sprbgfa2.spr_u2531__u00A7__uFEFF__u2014_() * sprnafa.spr_u201C_];
                int n11 = n9 * sprbgfa2.spr_u2544__u00B6__uFEFF__u2014_() * sprnafa.spr_u201C_;
                short[] sArray = object[n9];
                System.arraycopy(sArrayArray[n & 0xFF], n11, sArray, 0, sprbgfa2.spr_u2531__u00A7__uFEFF__u2014_() * sprnafa.spr_u201C_);
                n10 = ++n9;
            }
            object = (short[][])this.spr_u00B6_.spr_u252F__u00A7__uFEFF__u2014_(sprgffa2.spr_u2539__u2018_() & 0xFF).spr_u251E__u2019_((short[][])object);
            int n12 = n9 = 0;
            while (n12 < sprgffa2.spr_u2449__u2026__uFEFF__u2014_()) {
                int n13;
                int n14 = n13 = 0;
                while (n14 < sprgffa2.spr_u2018__u2026__uFEFF__u2014_()) {
                    int n15;
                    spracfa2.spr_u2476__u2516_()[n3] = new sprucfa();
                    int n16 = 0;
                    int n17 = n15 = 0;
                    while (n17 < sprnafa.spr_u201C_) {
                        int n18;
                        int n19 = n18 = 0;
                        while (n19 < sprnafa.spr_u201C_) {
                            spracfa2.spr_u2476__u2516_()[n3].spr_u2534__u00AE_()[n16++] = object[n9 * sprnafa.spr_u201C_ + n15][n13 * sprnafa.spr_u201C_ + n18];
                            n19 = ++n18;
                        }
                        n17 = ++n15;
                    }
                    ++n3;
                    n14 = ++n13;
                }
                n12 = ++n9;
            }
            n8 = ++n2;
        }
        return spracfa2;
    }
    private /* synthetic */ spracfa spr_u2447__u00A7__uFEFF__u2014_(int arg0, int arg1) {
        int n;
        int n2 = ((sprbgfa)this.spr_u203C_.spr_u2530__u2513_().spr_u232C__u00A9_((int)this.spr_u203C_.spr_u2026_)).spr_u201C_[0];
        int n3 = 0;
        spracfa spracfa2 = new spracfa(1);
        short[] sArray = new short[sprnafa.spr_u2031_];
        int n4 = n = arg1 * sprnafa.spr_u201C_;
        while (n4 < (arg1 + 1) * sprnafa.spr_u201C_) {
            System.arraycopy(this.spr_u2019_[n2], (n * this.spr_u203C_.spr_u25A0__u2026__uFEFF__u2014_() + arg0) * sprnafa.spr_u201C_, sArray, n3, sprnafa.spr_u201C_);
            n3 += sprnafa.spr_u201C_;
            n4 = ++n;
        }
        spracfa spracfa3 = spracfa2;
        spracfa3.spr_u2476__u2516_()[0] = new sprucfa();
        spracfa3.spr_u2476__u2516_()[0].spr_u25A6__u00B6__uFEFF__u2014_(sArray);
        return spracfa3;
    }
    private /* synthetic */ void spr_u2594__u00A7__uFEFF__u2014_() {
    }
    private /* synthetic */ sprvrx<sprbgfa> spr_u2541__u00A7__uFEFF__u2014_() {
        sprvrx sprvrx2 = new sprvrx();
        sprbgfa sprbgfa2 = new sprbgfa();
        sprvrx sprvrx3 = sprvrx2;
        int[] nArray = new int[3];
        nArray[0] = 0;
        nArray[1] = 1;
        nArray[2] = 2;
        sprbgfa2.spr_u201C_ = nArray;
        sprvrx3.spr_u3028__u00AC_((Object)sprbgfa2);
        return sprvrx3;
    }
    private /* synthetic */ sprbgfa[] spr_u2522__u00A7__uFEFF__u2014_() {
        sprvrx sprvrx2;
        sprvrx sprvrx3 = sprvrx2 = new sprvrx(10);
        sprvrx sprvrx4 = sprvrx2;
        int[] nArray = new int[3];
        nArray[0] = 0;
        nArray[1] = 1;
        nArray[2] = 2;
        sprvrx4.spr_u3028__u00AC_((Object)new sprbgfa((byte)0, (byte)0, (int)0, 1, nArray));
        int[] nArray2 = new int[1];
        nArray2[0] = 0;
        sprvrx2.spr_u3028__u00AC_((Object)new sprbgfa((byte)1, (byte)5, 0, 2, nArray2));
        int[] nArray3 = new int[1];
        nArray3[0] = 2;
        sprvrx4.spr_u3028__u00AC_((Object)new sprbgfa((byte)1, (byte)63, 0, (int)1, nArray3));
        int[] nArray4 = new int[1];
        nArray4[0] = 1;
        sprvrx4.spr_u3028__u00AC_((Object)new sprbgfa((byte)1, (byte)63, 0, (int)1, nArray4));
        int[] nArray5 = new int[1];
        nArray5[0] = 0;
        sprvrx4.spr_u3028__u00AC_((Object)new sprbgfa((byte)6, (byte)63, 0, 2, nArray5));
        int[] nArray6 = new int[1];
        nArray6[0] = 0;
        sprvrx4.spr_u3028__u00AC_((Object)new sprbgfa((byte)1, (byte)63, 2, (int)1, nArray6));
        int[] nArray7 = new int[3];
        nArray7[0] = 0;
        nArray7[1] = 1;
        nArray7[2] = 2;
        sprvrx4.spr_u3028__u00AC_((Object)new sprbgfa((byte)0, (byte)0, 1, (int)0, nArray7));
        int[] nArray8 = new int[1];
        nArray8[0] = 2;
        sprvrx4.spr_u3028__u00AC_((Object)new sprbgfa((byte)1, (byte)63, (int)1, 0, nArray8));
        int[] nArray9 = new int[1];
        nArray9[0] = 1;
        sprvrx3.spr_u3028__u00AC_((Object)new sprbgfa((byte)1, (byte)63, (int)1, 0, nArray9));
        int[] nArray10 = new int[1];
        nArray10[0] = 0;
        sprvrx3.spr_u3028__u00AC_((Object)new sprbgfa((byte)1, (byte)63, (int)1, 0, nArray10));
        return (sprbgfa[])sprvrx3.toArray((Object[])new sprbgfa[0]);
    }
       private void spr_u21A0__u00B6__uFEFF__u2014_() {
      com.spire.presentation.packages.sprpjfa recoveredValue0 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u244A__u21A0_();
      com.spire.presentation.packages.sprtyo recoveredValue2 = new com.spire.presentation.packages.sprtyo();
      ((com.spire.presentation.packages.sprpjfa)(recoveredValue0)).spr_u2157__u2026__uFEFF__u2014_((com.spire.presentation.packages.sprtyo)(recoveredValue2));
      com.spire.presentation.packages.sprpjfa recoveredValue3 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u244A__u21A0_();
      com.spire.presentation.packages.sprtyo recoveredValue5 = new com.spire.presentation.packages.sprtyo();
      ((com.spire.presentation.packages.sprpjfa)(recoveredValue3)).spr_u2518__u2026__uFEFF__u2014_((com.spire.presentation.packages.sprtyo)(recoveredValue5));
      com.spire.presentation.packages.sprpjfa recoveredValue6 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u244A__u21A0_();
      com.spire.presentation.packages.sprtyo recoveredValue7 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue6)).spr_u2555__u00AE__uFEFF__u2014_();
      java.lang.Byte recoveredValue8 = java.lang.Byte.valueOf((byte)((byte)(0)));
      byte[] recoveredValue9 = com.spire.presentation.packages.sprrdfa.spr_u201D_;
      com.spire.presentation.packages.spromea recoveredValue10 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u201C_;
      int recoveredValue11 = ((com.spire.presentation.packages.spromea)(recoveredValue10)).spr_u2588__u00AE__uFEFF__u2014_();
      com.spire.presentation.packages.sprkzea recoveredValue12 = com.spire.presentation.packages.sprkzea.spr_u2554__u00B6__uFEFF__u2014_((byte)((byte)(0)), (byte[])(recoveredValue9), (int)(recoveredValue11), (boolean)(((1 & 1) != 0)));
      ((com.spire.presentation.packages.sprtyo)(recoveredValue7)).spr_u257A__u00AC_((java.lang.Object)(recoveredValue8), (java.lang.Object)(recoveredValue12));
      com.spire.presentation.packages.sprpjfa recoveredValue13 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u244A__u21A0_();
      com.spire.presentation.packages.sprtyo recoveredValue14 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue13)).spr_u2555__u00AE__uFEFF__u2014_();
      java.lang.Byte recoveredValue15 = java.lang.Byte.valueOf((byte)((byte)(1)));
      byte[] recoveredValue16 = com.spire.presentation.packages.sprrdfa.spr_u2031_;
      com.spire.presentation.packages.spromea recoveredValue17 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u201C_;
      int recoveredValue18 = ((com.spire.presentation.packages.spromea)(recoveredValue17)).spr_u2588__u00AE__uFEFF__u2014_();
      com.spire.presentation.packages.sprkzea recoveredValue19 = com.spire.presentation.packages.sprkzea.spr_u2554__u00B6__uFEFF__u2014_((byte)((byte)(1)), (byte[])(recoveredValue16), (int)(recoveredValue18), (boolean)(((1 & 1) != 0)));
      ((com.spire.presentation.packages.sprtyo)(recoveredValue14)).spr_u257A__u00AC_((java.lang.Object)(recoveredValue15), (java.lang.Object)(recoveredValue19));
      return;
   }

       private void spr_u2516__u00B6__uFEFF__u2014_() {
      com.spire.presentation.packages.sprpjfa recoveredValue0 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u244A__u21A0_();
      com.spire.presentation.packages.sprtyo recoveredValue2 = new com.spire.presentation.packages.sprtyo();
      ((com.spire.presentation.packages.sprpjfa)(recoveredValue0)).spr_u2157__u2026__uFEFF__u2014_((com.spire.presentation.packages.sprtyo)(recoveredValue2));
      com.spire.presentation.packages.sprpjfa recoveredValue3 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u244A__u21A0_();
      com.spire.presentation.packages.sprtyo recoveredValue5 = new com.spire.presentation.packages.sprtyo();
      ((com.spire.presentation.packages.sprpjfa)(recoveredValue3)).spr_u2518__u2026__uFEFF__u2014_((com.spire.presentation.packages.sprtyo)(recoveredValue5));
      com.spire.presentation.packages.sprpjfa recoveredValue6 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u244A__u21A0_();
      com.spire.presentation.packages.sprtyo recoveredValue7 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue6)).spr_u2555__u00AE__uFEFF__u2014_();
      java.lang.Byte recoveredValue8 = java.lang.Byte.valueOf((byte)((byte)(0)));
      byte[] recoveredValue9 = com.spire.presentation.packages.sprgbfa.spr_u201D_;
      com.spire.presentation.packages.spromea recoveredValue10 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u201C_;
      int recoveredValue11 = ((com.spire.presentation.packages.spromea)(recoveredValue10)).spr_u2588__u00AE__uFEFF__u2014_();
      com.spire.presentation.packages.sprkzea recoveredValue12 = com.spire.presentation.packages.sprkzea.spr_u2554__u00B6__uFEFF__u2014_((byte)((byte)(0)), (byte[])(recoveredValue9), (int)(recoveredValue11), (boolean)(((1 & 1) != 0)));
      ((com.spire.presentation.packages.sprtyo)(recoveredValue7)).spr_u257A__u00AC_((java.lang.Object)(recoveredValue8), (java.lang.Object)(recoveredValue12));
      com.spire.presentation.packages.sprpjfa recoveredValue13 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u244A__u21A0_();
      com.spire.presentation.packages.sprtyo recoveredValue14 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue13)).spr_u2555__u00AE__uFEFF__u2014_();
      java.lang.Byte recoveredValue15 = java.lang.Byte.valueOf((byte)((byte)(1)));
      byte[] recoveredValue16 = com.spire.presentation.packages.sprgbfa.spr_u2031_;
      com.spire.presentation.packages.spromea recoveredValue17 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u201C_;
      int recoveredValue18 = ((com.spire.presentation.packages.spromea)(recoveredValue17)).spr_u2588__u00AE__uFEFF__u2014_();
      com.spire.presentation.packages.sprkzea recoveredValue19 = com.spire.presentation.packages.sprkzea.spr_u2554__u00B6__uFEFF__u2014_((byte)((byte)(1)), (byte[])(recoveredValue16), (int)(recoveredValue18), (boolean)(((1 & 1) != 0)));
      ((com.spire.presentation.packages.sprtyo)(recoveredValue14)).spr_u257A__u00AC_((java.lang.Object)(recoveredValue15), (java.lang.Object)(recoveredValue19));
      return;
   }

       private void spr_u2504__u00A7__uFEFF__u2014_() {
      com.spire.presentation.packages.sprpjfa recoveredValue0 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u244A__u21A0_();
      com.spire.presentation.packages.sprtyo recoveredValue2 = new com.spire.presentation.packages.sprtyo();
      ((com.spire.presentation.packages.sprpjfa)(recoveredValue0)).spr_u2157__u2026__uFEFF__u2014_((com.spire.presentation.packages.sprtyo)(recoveredValue2));
      com.spire.presentation.packages.sprpjfa recoveredValue3 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u244A__u21A0_();
      com.spire.presentation.packages.sprtyo recoveredValue5 = new com.spire.presentation.packages.sprtyo();
      ((com.spire.presentation.packages.sprpjfa)(recoveredValue3)).spr_u2518__u2026__uFEFF__u2014_((com.spire.presentation.packages.sprtyo)(recoveredValue5));
      com.spire.presentation.packages.sprpjfa recoveredValue6 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u244A__u21A0_();
      com.spire.presentation.packages.sprtyo recoveredValue7 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue6)).spr_u2555__u00AE__uFEFF__u2014_();
      java.lang.Byte recoveredValue8 = java.lang.Byte.valueOf((byte)((byte)(0)));
      byte[] recoveredValue9 = com.spire.presentation.packages.sprxzea.spr_u2022_;
      com.spire.presentation.packages.spromea recoveredValue10 = ((com.spire.presentation.packages.sprdbfa)(this)).spr_u201C_;
      int recoveredValue11 = ((com.spire.presentation.packages.spromea)(recoveredValue10)).spr_u2588__u00AE__uFEFF__u2014_();
      com.spire.presentation.packages.sprkzea recoveredValue12 = com.spire.presentation.packages.sprkzea.spr_u2554__u00B6__uFEFF__u2014_((byte)((byte)(0)), (byte[])(recoveredValue9), (int)(recoveredValue11), (boolean)(((1 & 1) != 0)));
      ((com.spire.presentation.packages.sprtyo)(recoveredValue7)).spr_u257A__u00AC_((java.lang.Object)(recoveredValue8), (java.lang.Object)(recoveredValue12));
      return;
   }

    private /* synthetic */ sprvrx<sprbgfa> spr_u253D__u00A7__uFEFF__u2014_() {
        sprvrx sprvrx2 = new sprvrx();
        sprbgfa sprbgfa2 = new sprbgfa();
        sprvrx sprvrx3 = sprvrx2;
        int[] nArray = new int[3];
        nArray[0] = 0;
        nArray[1] = 1;
        nArray[2] = 2;
        sprbgfa2.spr_u201C_ = nArray;
        sprvrx3.spr_u3028__u00AC_((Object)sprbgfa2);
        return sprvrx3;
    }
    private /* synthetic */ sprvrx<sprbgfa> spr_u257A__u00A7__uFEFF__u2014_() {
        sprbgfa sprbgfa2;
        int n;
        sprvrx sprvrx2 = new sprvrx();
        int n2 = n = 0;
        while (n2 < 3) {
            sprbgfa2 = new sprbgfa((byte)0, (byte)0, (int)0, 1, 1);
            int[] nArray = new int[1];
            nArray[0] = n++;
            sprbgfa2.spr_u201C_ = nArray;
            sprvrx2.spr_u3028__u00AC_((Object)sprbgfa2);
            n2 = n;
        }
        int n3 = n = 0;
        while (n3 < 3) {
            sprbgfa2 = new sprbgfa((byte)1, (byte)5, 0, 2, 1);
            int[] nArray = new int[1];
            nArray[0] = n++;
            sprbgfa2.spr_u201C_ = nArray;
            sprvrx2.spr_u3028__u00AC_((Object)sprbgfa2);
            n3 = n;
        }
        int n4 = n = 0;
        while (n4 < 3) {
            sprbgfa2 = new sprbgfa((byte)6, (byte)63, 0, 2, 1);
            int[] nArray = new int[1];
            nArray[0] = n++;
            sprbgfa2.spr_u201C_ = nArray;
            sprvrx2.spr_u3028__u00AC_((Object)sprbgfa2);
            n4 = n;
        }
        int n5 = n = 0;
        while (n5 < 3) {
            sprbgfa2 = new sprbgfa((byte)1, (byte)63, 2, (int)1, 1);
            int[] nArray = new int[1];
            nArray[0] = n++;
            sprbgfa2.spr_u201C_ = nArray;
            sprvrx2.spr_u3028__u00AC_((Object)sprbgfa2);
            n5 = n;
        }
        int n6 = n = 0;
        while (n6 < 3) {
            sprbgfa2 = new sprbgfa((byte)0, (byte)0, 1, (int)0, 1);
            int[] nArray = new int[1];
            nArray[0] = n++;
            sprbgfa2.spr_u201C_ = nArray;
            sprvrx2.spr_u3028__u00AC_((Object)sprbgfa2);
            n6 = n;
        }
        int n7 = n = 0;
        while (n7 < 3) {
            sprbgfa2 = new sprbgfa((byte)1, (byte)63, (int)1, 0, 1);
            int[] nArray = new int[1];
            nArray[0] = n++;
            sprbgfa2.spr_u201C_ = nArray;
            sprvrx2.spr_u3028__u00AC_((Object)sprbgfa2);
            n7 = n;
        }
        return sprvrx2;
    }

    private /* synthetic */ spridfa[] spr_u257E__u00A7__uFEFF__u2014_() {
        int n;
        sprdbfa sprdbfa2 = this;
        sprdbfa2.spr_u201D_.spr_u250A__u2018_();
        sprdbfa2.spr_u2031_.spr_u2536__u00B6__uFEFF__u2014_();
        boolean bl = sprdbfa2.spr_u203C_.spr_u257F__u2026__uFEFF__u2014_().spr_u201C_.length != 1;
        int n2 = bl ? this.spr_u2020_ : sprogfa.spr_u251B__u00B6__uFEFF__u2014_((int)(this.spr_u203C_.spr_u2546__u2026__uFEFF__u2014_().spr_u3181_() & 0xFFFF), (int)sprnafa.spr_u201C_);
        int n3 = n = 0;
        while (n3 < n2) {
            int n4;
            int n5 = n4 = 0;
            while (n5 < this.spr_u203C_.spr_u2546__u2026__uFEFF__u2014_().spr_u2582__u00B6__uFEFF__u2014_()) {
                sprdbfa sprdbfa3 = this;
                spracfa spracfa2 = bl ? sprdbfa3.spr_u258D__u00A7__uFEFF__u2014_(n4, n) : sprdbfa3.spr_u2447__u00A7__uFEFF__u2014_(n4, n);
                sprdbfa sprdbfa4 = this;
                sprucfa[] sprucfaArray = sprdbfa4.spr_u201D_.spr_u2021__u00B6__uFEFF__u2014_(spracfa2);
                sprdbfa4.spr_u2031_.spr_u2527__u00A7__uFEFF__u2014_(sprucfaArray);
                n5 = ++n4;
            }
            n3 = ++n;
        }
        return this.spr_u2031_.spr_u2522__u00B6__uFEFF__u2014_();
    }
}
