package com.spire.presentation.packages;

@sprrsa
public class spridja extends spriez {
   public static spridja spr_u203B_ = new sprzfja();
   private boolean spr_u00A7_;
   private byte[] spr_u2046_;
   private static final int spr_u2122_ = 1024;
   private sprszca spr_u2021_;
   private boolean spr_u2022_;
   private int spr_u00AE_;
   private sprghha spr_u00A9_;
   private char[] spr_u2019_;
   private static final int spr_u00B6_ = 128;
   private static final int spr_u201C_ = 4096;
   private int spr_u2018_;
   private int spr_u2020_;
   private static final boolean spr_u2026_ = false;
   private spreen spr_u203C_;
   private sprndda spr_u201D_;
   private int spr_u2031_;

   @Override
   public String spr_u232C__u2590_/* $VF was: spr⌬▐ */() {
      this.spr_u2557__uFE3C__uFEFF__u2014_/* $VF was: spr╗︼﻿— */();
      sprghha sprghha = new sprghha();
      int i;
      char[] achar1 = new char[i = this.spr_u2019_.length];
      boolean flag = true;
      char[] achar = achar1;
      spridja spridja = this;

      int j;
      while ((j = spridja.spr_u2532__u2514_/* $VF was: spr┲└ */(achar, 0, i)) > 0) {
         spridja = this;
         sprghha.spr_u254B__u21C7__uFEFF__u2014_/* $VF was: spr╋⇇﻿— */(achar, 0, j);
      }

      return sprghha.toString();
   }

   @Override
   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
   }

   

   

   public void spr_u2538__u2326__uFEFF__u2014_/* $VF was: spr┸⌦﻿— */(spreen spreen, sprszca sprszca, boolean i, int j) {
      if (null == spreen) {
         throw new sprkyja("stream");
      }

      if (null == sprszca) {
         throw new sprkyja("encoding");
      }

      if (!spreen.spr_u251D__u2502_/* $VF was: spr┝│ */()) {
         throw new sprquha(sprlvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("- \u0000/\u00015N3\u000b \na\u001d5\u001c$\u000f,"));
      }

      if (j <= 0) {
         throw new sprawja(
            sprsjfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(".1*\")6\u001f-6!"),
            sprlvd.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0015\u0006$N,\u0007/\u0007,\u001b,N2\u0007;\u000ba\u0001'N5\u0006$N#\u001b'\b$\u001ca\u00034\u001d5N#\u000ba\u001e.\u001d(\u001a(\u0018$"
            )
         );
      }

      if (j < 128) {
         j = 128;
      }

      int k = sprszca.spr_u2503__u2018_/* $VF was: spr┃‘ */(j) + 1;
      spridja spridja;
      if (this.spr_u2046_ == null) {
         spridja = this;
         byte[] abyte1 = new byte[j];
         boolean flag1 = true;
         this.spr_u2046_ = abyte1;
      } else {
         spridja = this;
         sprjgga.spr_u252E__u2242_/* $VF was: spr┮≂ */(this.spr_u2046_, 0, j);
      }

      if (spridja.spr_u2019_ == null) {
         spridja = this;
         char[] achar = new char[k];
         boolean flag = true;
         this.spr_u2019_ = achar;
      } else {
         spridja = this;
         sprjgga.spr_u3180__u2042__uFEFF__u2014_/* $VF was: sprㆀ⁂﻿— */(this.spr_u2019_, 0, k);
      }

      spridja.spr_u203C_ = spreen;
      this.spr_u00AE_ = j;
      this.spr_u2021_ = sprszca;
      this.spr_u201D_ = sprszca.spr_u25A9__u215B_/* $VF was: spr▩⅛ */();
      byte[] abyte = sprszca.spr_u2529__u215B_/* $VF was: spr┩⅛ */();
      this.spr_u2020_ = i ? 1 : 0;
      this.spr_u2020_ += abyte.length == 0 ? 0 : 2;
      this.spr_u2018_ = 0;
      this.spr_u2031_ = 0;
   }

   public void spr_uFE3C__u2022__uFEFF__u2014_/* $VF was: spr︼•﻿— */() {
      this.spr_u2557__uFE3C__uFEFF__u2014_/* $VF was: spr╗︼﻿— */();
      this.spr_u2031_ = this.spr_u2018_ = 0;
      this.spr_u00A7_ = false;
      this.spr_u201D_ = this.spr_u2021_.spr_u25A9__u215B_/* $VF was: spr▩⅛ */();
   }

   

   

   public byte spr_u258F__u2326__uFEFF__u2014_/* $VF was: spr▏⌦﻿— */() {
      this.spr_u2557__uFE3C__uFEFF__u2014_/* $VF was: spr╗︼﻿— */();
      return this.spr_u2031_ >= this.spr_u2018_ && this.spr_u2326__u2019_/* $VF was: spr⌦’ */() == 0 ? -1 : this.spr_u2046_[this.spr_u2031_++];
   }

   

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public String spr_u3004__u233A_/* $VF was: spr〄⌺ */() {
      this.spr_u2557__uFE3C__uFEFF__u2014_/* $VF was: spr╗︼﻿— */();
      if (this.spr_u2031_ >= this.spr_u2018_ && this.spr_u2326__u2019_/* $VF was: spr⌦’ */() == 0) {
         return null;
      }

      int i = this.spr_u2031_;
      int j;
      if ((j = this.spr_u2019__u2022__uFEFF__u2014_/* $VF was: spr’•﻿— */()) < this.spr_u2018_ && j >= i) {
         return sprraia.spr_u3027__u21C6__uFEFF__u2014_/* $VF was: spr〧⇆﻿— */(this.spr_u2019_, i, j - i);
      }

      if (j == -2) {
         return this.spr_u00A9_.spr_u2579__u21C7__uFEFF__u2014_/* $VF was: spr╹⇇﻿— */(0, this.spr_u00A9_.spr_u2031__u2013_/* $VF was: spr‱– */());
      }

      spridja spridja;
      if (this.spr_u00A9_ == null) {
         this.spr_u00A9_ = new sprghha();
         spridja = this;
      } else {
         this.spr_u00A9_.spr_u215B__u2505_/* $VF was: spr⅛┅ */(0);
         spridja = this;
      }

      while (true) {
         if (spridja.spr_u2022_) {
            this.spr_u2018_--;
         }

         this.spr_u00A9_.spr_u254B__u21C7__uFEFF__u2014_/* $VF was: spr╋⇇﻿— */(this.spr_u2019_, i, this.spr_u2018_ - i);
         if (this.spr_u2326__u2019_/* $VF was: spr⌦’ */() == 0) {
            if (this.spr_u00A9_.spr_u232D__u2507_/* $VF was: spr⌭┇ */() > 32768) {
               sprghha sprghha = this.spr_u00A9_;
               this.spr_u00A9_ = null;
               return sprghha.spr_u2579__u21C7__uFEFF__u2014_/* $VF was: spr╹⇇﻿— */(0, sprghha.spr_u2031__u2013_/* $VF was: spr‱– */());
            }

            return this.spr_u00A9_.spr_u2579__u21C7__uFEFF__u2014_/* $VF was: spr╹⇇﻿— */(0, this.spr_u00A9_.spr_u2031__u2013_/* $VF was: spr‱– */());
         }

         i = this.spr_u2031_;
         if ((j = this.spr_u2019__u2022__uFEFF__u2014_/* $VF was: spr’•﻿— */()) < this.spr_u2018_ && j >= i) {
            this.spr_u00A9_.spr_u254B__u21C7__uFEFF__u2014_/* $VF was: spr╋⇇﻿— */(this.spr_u2019_, i, j - i);
            if (this.spr_u00A9_.spr_u232D__u2507_/* $VF was: spr⌭┇ */() > 32768) {
               sprghha sprghhax = this.spr_u00A9_;
               this.spr_u00A9_ = null;
               return sprghhax.spr_u2579__u21C7__uFEFF__u2014_/* $VF was: spr╹⇇﻿— */(0, sprghhax.spr_u2031__u2013_/* $VF was: spr‱– */());
            }

            return this.spr_u00A9_.spr_u2579__u21C7__uFEFF__u2014_/* $VF was: spr╹⇇﻿— */(0, this.spr_u00A9_.spr_u2031__u2013_/* $VF was: spr‱– */());
         }

         if (j == -2) {
            return this.spr_u00A9_.spr_u2579__u21C7__uFEFF__u2014_/* $VF was: spr╹⇇﻿— */(0, this.spr_u00A9_.spr_u2031__u2013_/* $VF was: spr‱– */());
         }

         spridja = this;
      }
   }

   public boolean spr_u222D__u232B__uFEFF__u2014_/* $VF was: spr∭⌫﻿— */() {
      return this.spr_u2031_ < this.spr_u2018_;
   }

   @Override
   public int spr_u00A7_/* $VF was: spr§ */() {
      this.spr_u2557__uFE3C__uFEFF__u2014_/* $VF was: spr╗︼﻿— */();
      return this.spr_u2031_ >= this.spr_u2018_ && this.spr_u2326__u2019_/* $VF was: spr⌦’ */() == 0 ? -1 : this.spr_u2019_[this.spr_u2031_++];
   }

   @Override
   public int spr_u2579__u2506_/* $VF was: spr╹┆ */() {
      this.spr_u2557__uFE3C__uFEFF__u2014_/* $VF was: spr╗︼﻿— */();
      return this.spr_u2031_ >= this.spr_u2018_ && this.spr_u2326__u2019_/* $VF was: spr⌦’ */() == 0 ? -1 : this.spr_u2019_[this.spr_u2031_];
   }

   public spreen spr_u251A__u250B_/* $VF was: spr┚┋ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u257A__u2502_(boolean arg0) {
      if ((arg0 ? 1 : 0) == 0) {
         this.spr_u2046_ = null;
         this.spr_u2019_ = null;
         this.spr_u2021_ = null;
         this.spr_u201D_ = null;
         this.spr_u203C_ = null;
         super.spr_u257A__u2502_((boolean)(arg0));
         return;
      } else {
         com.spire.presentation.packages.spreen recoveredValue0 = this.spr_u203C_;
         if (recoveredValue0 == null) {
            this.spr_u2046_ = null;
            this.spr_u2019_ = null;
            this.spr_u2021_ = null;
            this.spr_u201D_ = null;
            this.spr_u203C_ = null;
            super.spr_u257A__u2502_((boolean)(arg0));
            return;
         } else {
            com.spire.presentation.packages.spreen recoveredValue1 = this.spr_u203C_;
            ((com.spire.presentation.packages.spreen)(recoveredValue1)).spr_u222C__uFEFF__u2014_();
            this.spr_u2046_ = null;
            this.spr_u2019_ = null;
            this.spr_u2021_ = null;
            this.spr_u201D_ = null;
            this.spr_u203C_ = null;
            super.spr_u257A__u2502_((boolean)(arg0));
            return;
         }
      }
   }

   @Override
   public int spr_u2532__u2514_/* $VF was: spr┲└ */(@sprbqa @sprkua char[] achar, int i, int j) {
      if (achar == null) {
         throw new sprkyja(sprsjfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(".1*\")6"));
      }

      if (i < 0) {
         throw new sprawja("index", sprlvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("}Nq"));
      }

      if (j < 0) {
         throw new sprawja("count", sprsjfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("xlt"));
      }

      if (i > achar.length - j) {
         throw new sprquha(sprlvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u0000%\u000b9NjN\"\u00014\u00005N\u007fN#\u001b'\b$\u001co\"$\u0000&\u001a)"));
      }

      this.spr_u2557__uFE3C__uFEFF__u2014_/* $VF was: spr╗︼﻿— */();
      int k = 0;

      while (j > 0) {
         if (this.spr_u2031_ >= this.spr_u2018_ && this.spr_u2326__u2019_/* $VF was: spr⌦’ */() == 0) {
            if (k > 0) {
               return k;
            }

            return 0;
         }

         int l = Math.min(this.spr_u2018_ - this.spr_u2031_, j);
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2019_), this.spr_u2031_, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(achar), i, l);
         this.spr_u2031_ += l;
         i += l;
         j -= l;
         k += l;
         if (this.spr_u00A7_) {
            return k;
         }
      }

      return k;
   }

   public sprszca spr_u2531__u2326__uFEFF__u2014_/* $VF was: spr┱⌦﻿— */() {
      if (this.spr_u2021_ == null) {
         throw new RuntimeException();
      } else {
         return this.spr_u2021_;
      }
   }

   

   

   public boolean spr_u2328__u2326__uFEFF__u2014_/* $VF was: spr⌨⌦﻿— */() {
      return this.spr_u2579__u2506_/* $VF was: spr╹┆ */() < 0;
   }

   

   

   


   private void spr_u2557__uFE3C__uFEFF__u2014_() {
      if (this.spr_u203C_ == null) {
         throw new sprofia(sprsjfa.spr_u2156__u201C_("\u001f0>!-)\u001e!- )6"), sprlvd.spr_u2156__u201C_("- \u0000/\u00015N3\u000b \na\b3\u0001,N N\"\u0002.\u001d$\na=5\u001c$\u000f,<$\u000f%\u000b3"));
      }
   }

   private int spr_u2326__u2019_() {
      ((com.spire.presentation.packages.spridja)(this)).spr_u2031_ = 0;
      int recoveredValue0 = 0;
      ((com.spire.presentation.packages.spridja)(this)).spr_u2018_ = 0;
      int recoveredValue1 = 0;
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(recoveredValue1);
      looprecoveredValue4: while (true) {
         com.spire.presentation.packages.spreen recoveredValue5 = ((com.spire.presentation.packages.spridja)(this)).spr_u203C_;
         byte[] recoveredValue6 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
         int recoveredValue7 = ((com.spire.presentation.packages.spridja)(this)).spr_u00AE_;
         int recoveredValue8 = ((com.spire.presentation.packages.spreen)(recoveredValue5)).spr_u2586__u00AC_((byte[])(recoveredValue6), (int)(0), (int)(recoveredValue7));
         int recoveredValue9 = recoveredValue8;
         if (recoveredValue8 > 0) {
            int recoveredValue10 = ((com.spire.presentation.packages.spridja)(this)).spr_u00AE_;
            if (recoveredValue9 >= recoveredValue10) {
               ((com.spire.presentation.packages.spridja)(this)).spr_u00A7_ = ((0 & 1) != 0);
               int recoveredValue11 = ((com.spire.presentation.packages.spridja)(this)).spr_u2020_;
               if (recoveredValue11 <= 0) {
                  int recoveredValue12 = ((com.spire.presentation.packages.spridja)(this)).spr_u2018_;
                  com.spire.presentation.packages.sprndda recoveredValue13 = ((com.spire.presentation.packages.spridja)(this)).spr_u201D_;
                  byte[] recoveredValue14 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                  char[] recoveredValue15 = ((com.spire.presentation.packages.spridja)(this)).spr_u2019_;
                  int recoveredValue16 = ((com.spire.presentation.packages.sprndda)(recoveredValue13)).spr_u2157__u215B_((byte[])(recoveredValue14), (int)(recoveredValue3), (int)(recoveredValue9), (char[])(recoveredValue15), (int)(0));
                  int recoveredValue17 = (recoveredValue12 + recoveredValue16);
                  ((com.spire.presentation.packages.spridja)(this)).spr_u2018_ = recoveredValue17;
                  int recoveredValue18 = 0;
                  int recoveredValue19 = ((com.spire.presentation.packages.spridja)(this)).spr_u2018_;
                  if (recoveredValue19 == 0) {
                     int recoveredValue20 = (int)(recoveredValue9);
                     int recoveredValue21 = (int)(recoveredValue18);
                     recoveredValue2 = recoveredValue20;
                     recoveredValue3 = recoveredValue21;
                     continue looprecoveredValue4;
                  } else {
                     int recoveredValue22 = ((com.spire.presentation.packages.spridja)(this)).spr_u2018_;
                     return (int)(recoveredValue22);
                  }
               } else {
                  com.spire.presentation.packages.sprszca recoveredValue23 = ((com.spire.presentation.packages.spridja)(this)).spr_u2021_;
                  com.spire.presentation.packages.sprszca recoveredValue24 = recoveredValue23;
                  int recoveredValue25 = this.spr_u215A__u2326__uFEFF__u2014_((int)(recoveredValue9));
                  int recoveredValue26 = recoveredValue25;
                  com.spire.presentation.packages.sprszca recoveredValue27 = ((com.spire.presentation.packages.spridja)(this)).spr_u2021_;
                  if (((java.lang.Object)(recoveredValue24)) == ((java.lang.Object)(recoveredValue27))) {
                     ((com.spire.presentation.packages.spridja)(this)).spr_u2020_ = 0;
                     int recoveredValue28 = (recoveredValue9 - recoveredValue26);
                     int recoveredValue29 = recoveredValue28;
                     int recoveredValue30 = ((com.spire.presentation.packages.spridja)(this)).spr_u2018_;
                     com.spire.presentation.packages.sprndda recoveredValue31 = ((com.spire.presentation.packages.spridja)(this)).spr_u201D_;
                     byte[] recoveredValue32 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                     char[] recoveredValue33 = ((com.spire.presentation.packages.spridja)(this)).spr_u2019_;
                     int recoveredValue34 = ((com.spire.presentation.packages.sprndda)(recoveredValue31)).spr_u2157__u215B_((byte[])(recoveredValue32), (int)(recoveredValue26), (int)(recoveredValue29), (char[])(recoveredValue33), (int)(0));
                     int recoveredValue35 = (recoveredValue30 + recoveredValue34);
                     ((com.spire.presentation.packages.spridja)(this)).spr_u2018_ = recoveredValue35;
                     int recoveredValue36 = 0;
                     int recoveredValue37 = ((com.spire.presentation.packages.spridja)(this)).spr_u2018_;
                     if (recoveredValue37 == 0) {
                        int recoveredValue38 = (int)(recoveredValue29);
                        int recoveredValue39 = (int)(recoveredValue36);
                        recoveredValue2 = recoveredValue38;
                        recoveredValue3 = recoveredValue39;
                        continue looprecoveredValue4;
                     } else {
                        int recoveredValue40 = ((com.spire.presentation.packages.spridja)(this)).spr_u2018_;
                        return (int)(recoveredValue40);
                     }
                  } else {
                     int recoveredValue41 = ((com.spire.presentation.packages.spridja)(this)).spr_u00AE_;
                     int recoveredValue42 = ((com.spire.presentation.packages.sprszca)(recoveredValue24)).spr_u2503__u2018_((int)(recoveredValue41));
                     int recoveredValue43 = (recoveredValue42 + 1);
                     int recoveredValue44 = recoveredValue43;
                     com.spire.presentation.packages.sprszca recoveredValue45 = ((com.spire.presentation.packages.spridja)(this)).spr_u2021_;
                     int recoveredValue46 = ((com.spire.presentation.packages.spridja)(this)).spr_u00AE_;
                     int recoveredValue47 = ((com.spire.presentation.packages.sprszca)(recoveredValue45)).spr_u2503__u2018_((int)(recoveredValue46));
                     int recoveredValue48 = (recoveredValue47 + 1);
                     int recoveredValue49 = recoveredValue48;
                     if (recoveredValue44 == recoveredValue49) {
                        com.spire.presentation.packages.sprszca recoveredValue50 = ((com.spire.presentation.packages.spridja)(this)).spr_u2021_;
                        com.spire.presentation.packages.sprndda recoveredValue51 = ((com.spire.presentation.packages.sprszca)(recoveredValue50)).spr_u25A9__u215B_();
                        ((com.spire.presentation.packages.spridja)(this)).spr_u201D_ = recoveredValue51;
                        ((com.spire.presentation.packages.spridja)(this)).spr_u2020_ = 0;
                        int recoveredValue52 = (recoveredValue9 - recoveredValue26);
                        int recoveredValue53 = recoveredValue52;
                        int recoveredValue54 = ((com.spire.presentation.packages.spridja)(this)).spr_u2018_;
                        com.spire.presentation.packages.sprndda recoveredValue55 = ((com.spire.presentation.packages.spridja)(this)).spr_u201D_;
                        byte[] recoveredValue56 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                        char[] recoveredValue57 = ((com.spire.presentation.packages.spridja)(this)).spr_u2019_;
                        int recoveredValue58 = ((com.spire.presentation.packages.sprndda)(recoveredValue55)).spr_u2157__u215B_((byte[])(recoveredValue56), (int)(recoveredValue26), (int)(recoveredValue53), (char[])(recoveredValue57), (int)(0));
                        int recoveredValue59 = (recoveredValue54 + recoveredValue58);
                        ((com.spire.presentation.packages.spridja)(this)).spr_u2018_ = recoveredValue59;
                        int recoveredValue60 = 0;
                        int recoveredValue61 = ((com.spire.presentation.packages.spridja)(this)).spr_u2018_;
                        if (recoveredValue61 == 0) {
                           int recoveredValue62 = (int)(recoveredValue53);
                           int recoveredValue63 = (int)(recoveredValue60);
                           recoveredValue2 = recoveredValue62;
                           recoveredValue3 = recoveredValue63;
                           continue looprecoveredValue4;
                        } else {
                           int recoveredValue64 = ((com.spire.presentation.packages.spridja)(this)).spr_u2018_;
                           return (int)(recoveredValue64);
                        }
                     } else {
                        char[] recoveredValue65 = new char[recoveredValue49];
                        ((com.spire.presentation.packages.spridja)(this)).spr_u2019_ = recoveredValue65;
                        com.spire.presentation.packages.sprszca recoveredValue66 = ((com.spire.presentation.packages.spridja)(this)).spr_u2021_;
                        com.spire.presentation.packages.sprndda recoveredValue67 = ((com.spire.presentation.packages.sprszca)(recoveredValue66)).spr_u25A9__u215B_();
                        ((com.spire.presentation.packages.spridja)(this)).spr_u201D_ = recoveredValue67;
                        ((com.spire.presentation.packages.spridja)(this)).spr_u2020_ = 0;
                        int recoveredValue68 = (recoveredValue9 - recoveredValue26);
                        int recoveredValue69 = recoveredValue68;
                        int recoveredValue70 = ((com.spire.presentation.packages.spridja)(this)).spr_u2018_;
                        com.spire.presentation.packages.sprndda recoveredValue71 = ((com.spire.presentation.packages.spridja)(this)).spr_u201D_;
                        byte[] recoveredValue72 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                        char[] recoveredValue73 = ((com.spire.presentation.packages.spridja)(this)).spr_u2019_;
                        int recoveredValue74 = ((com.spire.presentation.packages.sprndda)(recoveredValue71)).spr_u2157__u215B_((byte[])(recoveredValue72), (int)(recoveredValue26), (int)(recoveredValue69), (char[])(recoveredValue73), (int)(0));
                        int recoveredValue75 = (recoveredValue70 + recoveredValue74);
                        ((com.spire.presentation.packages.spridja)(this)).spr_u2018_ = recoveredValue75;
                        int recoveredValue76 = 0;
                        int recoveredValue77 = ((com.spire.presentation.packages.spridja)(this)).spr_u2018_;
                        if (recoveredValue77 == 0) {
                           int recoveredValue78 = (int)(recoveredValue69);
                           int recoveredValue79 = (int)(recoveredValue76);
                           recoveredValue2 = recoveredValue78;
                           recoveredValue3 = recoveredValue79;
                           continue looprecoveredValue4;
                        } else {
                           int recoveredValue80 = ((com.spire.presentation.packages.spridja)(this)).spr_u2018_;
                           return (int)(recoveredValue80);
                        }
                     }
                  }
               }
            } else {
               ((com.spire.presentation.packages.spridja)(this)).spr_u00A7_ = ((1 & 1) != 0);
               int recoveredValue81 = ((com.spire.presentation.packages.spridja)(this)).spr_u2020_;
               if (recoveredValue81 <= 0) {
                  int recoveredValue82 = ((com.spire.presentation.packages.spridja)(this)).spr_u2018_;
                  com.spire.presentation.packages.sprndda recoveredValue83 = ((com.spire.presentation.packages.spridja)(this)).spr_u201D_;
                  byte[] recoveredValue84 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                  char[] recoveredValue85 = ((com.spire.presentation.packages.spridja)(this)).spr_u2019_;
                  int recoveredValue86 = ((com.spire.presentation.packages.sprndda)(recoveredValue83)).spr_u2157__u215B_((byte[])(recoveredValue84), (int)(recoveredValue3), (int)(recoveredValue9), (char[])(recoveredValue85), (int)(0));
                  int recoveredValue87 = (recoveredValue82 + recoveredValue86);
                  ((com.spire.presentation.packages.spridja)(this)).spr_u2018_ = recoveredValue87;
                  int recoveredValue88 = 0;
                  int recoveredValue89 = ((com.spire.presentation.packages.spridja)(this)).spr_u2018_;
                  if (recoveredValue89 == 0) {
                     int recoveredValue90 = (int)(recoveredValue9);
                     int recoveredValue91 = (int)(recoveredValue88);
                     recoveredValue2 = recoveredValue90;
                     recoveredValue3 = recoveredValue91;
                     continue looprecoveredValue4;
                  } else {
                     int recoveredValue92 = ((com.spire.presentation.packages.spridja)(this)).spr_u2018_;
                     return (int)(recoveredValue92);
                  }
               } else {
                  com.spire.presentation.packages.sprszca recoveredValue93 = ((com.spire.presentation.packages.spridja)(this)).spr_u2021_;
                  com.spire.presentation.packages.sprszca recoveredValue94 = recoveredValue93;
                  int recoveredValue95 = this.spr_u215A__u2326__uFEFF__u2014_((int)(recoveredValue9));
                  int recoveredValue96 = recoveredValue95;
                  com.spire.presentation.packages.sprszca recoveredValue97 = ((com.spire.presentation.packages.spridja)(this)).spr_u2021_;
                  if (((java.lang.Object)(recoveredValue94)) == ((java.lang.Object)(recoveredValue97))) {
                     ((com.spire.presentation.packages.spridja)(this)).spr_u2020_ = 0;
                     int recoveredValue98 = (recoveredValue9 - recoveredValue96);
                     int recoveredValue99 = recoveredValue98;
                     int recoveredValue100 = ((com.spire.presentation.packages.spridja)(this)).spr_u2018_;
                     com.spire.presentation.packages.sprndda recoveredValue101 = ((com.spire.presentation.packages.spridja)(this)).spr_u201D_;
                     byte[] recoveredValue102 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                     char[] recoveredValue103 = ((com.spire.presentation.packages.spridja)(this)).spr_u2019_;
                     int recoveredValue104 = ((com.spire.presentation.packages.sprndda)(recoveredValue101)).spr_u2157__u215B_((byte[])(recoveredValue102), (int)(recoveredValue96), (int)(recoveredValue99), (char[])(recoveredValue103), (int)(0));
                     int recoveredValue105 = (recoveredValue100 + recoveredValue104);
                     ((com.spire.presentation.packages.spridja)(this)).spr_u2018_ = recoveredValue105;
                     int recoveredValue106 = 0;
                     int recoveredValue107 = ((com.spire.presentation.packages.spridja)(this)).spr_u2018_;
                     if (recoveredValue107 == 0) {
                        int recoveredValue108 = (int)(recoveredValue99);
                        int recoveredValue109 = (int)(recoveredValue106);
                        recoveredValue2 = recoveredValue108;
                        recoveredValue3 = recoveredValue109;
                        continue looprecoveredValue4;
                     } else {
                        int recoveredValue110 = ((com.spire.presentation.packages.spridja)(this)).spr_u2018_;
                        return (int)(recoveredValue110);
                     }
                  } else {
                     int recoveredValue111 = ((com.spire.presentation.packages.spridja)(this)).spr_u00AE_;
                     int recoveredValue112 = ((com.spire.presentation.packages.sprszca)(recoveredValue94)).spr_u2503__u2018_((int)(recoveredValue111));
                     int recoveredValue113 = (recoveredValue112 + 1);
                     int recoveredValue114 = recoveredValue113;
                     com.spire.presentation.packages.sprszca recoveredValue115 = ((com.spire.presentation.packages.spridja)(this)).spr_u2021_;
                     int recoveredValue116 = ((com.spire.presentation.packages.spridja)(this)).spr_u00AE_;
                     int recoveredValue117 = ((com.spire.presentation.packages.sprszca)(recoveredValue115)).spr_u2503__u2018_((int)(recoveredValue116));
                     int recoveredValue118 = (recoveredValue117 + 1);
                     int recoveredValue119 = recoveredValue118;
                     if (recoveredValue114 == recoveredValue119) {
                        com.spire.presentation.packages.sprszca recoveredValue120 = ((com.spire.presentation.packages.spridja)(this)).spr_u2021_;
                        com.spire.presentation.packages.sprndda recoveredValue121 = ((com.spire.presentation.packages.sprszca)(recoveredValue120)).spr_u25A9__u215B_();
                        ((com.spire.presentation.packages.spridja)(this)).spr_u201D_ = recoveredValue121;
                        ((com.spire.presentation.packages.spridja)(this)).spr_u2020_ = 0;
                        int recoveredValue122 = (recoveredValue9 - recoveredValue96);
                        int recoveredValue123 = recoveredValue122;
                        int recoveredValue124 = ((com.spire.presentation.packages.spridja)(this)).spr_u2018_;
                        com.spire.presentation.packages.sprndda recoveredValue125 = ((com.spire.presentation.packages.spridja)(this)).spr_u201D_;
                        byte[] recoveredValue126 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                        char[] recoveredValue127 = ((com.spire.presentation.packages.spridja)(this)).spr_u2019_;
                        int recoveredValue128 = ((com.spire.presentation.packages.sprndda)(recoveredValue125)).spr_u2157__u215B_((byte[])(recoveredValue126), (int)(recoveredValue96), (int)(recoveredValue123), (char[])(recoveredValue127), (int)(0));
                        int recoveredValue129 = (recoveredValue124 + recoveredValue128);
                        ((com.spire.presentation.packages.spridja)(this)).spr_u2018_ = recoveredValue129;
                        int recoveredValue130 = 0;
                        int recoveredValue131 = ((com.spire.presentation.packages.spridja)(this)).spr_u2018_;
                        if (recoveredValue131 == 0) {
                           int recoveredValue132 = (int)(recoveredValue123);
                           int recoveredValue133 = (int)(recoveredValue130);
                           recoveredValue2 = recoveredValue132;
                           recoveredValue3 = recoveredValue133;
                           continue looprecoveredValue4;
                        } else {
                           int recoveredValue134 = ((com.spire.presentation.packages.spridja)(this)).spr_u2018_;
                           return (int)(recoveredValue134);
                        }
                     } else {
                        char[] recoveredValue135 = new char[recoveredValue119];
                        ((com.spire.presentation.packages.spridja)(this)).spr_u2019_ = recoveredValue135;
                        com.spire.presentation.packages.sprszca recoveredValue136 = ((com.spire.presentation.packages.spridja)(this)).spr_u2021_;
                        com.spire.presentation.packages.sprndda recoveredValue137 = ((com.spire.presentation.packages.sprszca)(recoveredValue136)).spr_u25A9__u215B_();
                        ((com.spire.presentation.packages.spridja)(this)).spr_u201D_ = recoveredValue137;
                        ((com.spire.presentation.packages.spridja)(this)).spr_u2020_ = 0;
                        int recoveredValue138 = (recoveredValue9 - recoveredValue96);
                        int recoveredValue139 = recoveredValue138;
                        int recoveredValue140 = ((com.spire.presentation.packages.spridja)(this)).spr_u2018_;
                        com.spire.presentation.packages.sprndda recoveredValue141 = ((com.spire.presentation.packages.spridja)(this)).spr_u201D_;
                        byte[] recoveredValue142 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                        char[] recoveredValue143 = ((com.spire.presentation.packages.spridja)(this)).spr_u2019_;
                        int recoveredValue144 = ((com.spire.presentation.packages.sprndda)(recoveredValue141)).spr_u2157__u215B_((byte[])(recoveredValue142), (int)(recoveredValue96), (int)(recoveredValue139), (char[])(recoveredValue143), (int)(0));
                        int recoveredValue145 = (recoveredValue140 + recoveredValue144);
                        ((com.spire.presentation.packages.spridja)(this)).spr_u2018_ = recoveredValue145;
                        int recoveredValue146 = 0;
                        int recoveredValue147 = ((com.spire.presentation.packages.spridja)(this)).spr_u2018_;
                        if (recoveredValue147 == 0) {
                           int recoveredValue148 = (int)(recoveredValue139);
                           int recoveredValue149 = (int)(recoveredValue146);
                           recoveredValue2 = recoveredValue148;
                           recoveredValue3 = recoveredValue149;
                           continue looprecoveredValue4;
                        } else {
                           int recoveredValue150 = ((com.spire.presentation.packages.spridja)(this)).spr_u2018_;
                           return (int)(recoveredValue150);
                        }
                     }
                  }
               }
            }
         } else {
            return (int)(0);
         }
      }
   }

   private int spr_u2019__u2022__uFEFF__u2014_() {
      char var1 = '\u0000';

      for(spridja var10000 = this; var10000.spr_u2031_ < this.spr_u2018_; ++this.spr_u2031_) {
         if ((var1 = this.spr_u2019_[this.spr_u2031_]) == '\n') {
            ++this.spr_u2031_;
            int var2 = this.spr_u2022_ ? this.spr_u2031_ - 2 : this.spr_u2031_ - 1;
            if (var2 < 0) {
               var2 = 0;
            }

            this.spr_u2022_ = false;
            return var2;
         }

         if (this.spr_u2022_) {
            this.spr_u2022_ = false;
            if (this.spr_u2031_ == 0) {
               return -2;
            }

            return this.spr_u2031_ - 1;
         }

         this.spr_u2022_ = var1 == '\r';
         var10000 = this;
      }

      return -1;
   }


   public spridja(com.spire.presentation.packages.spreen arg0, com.spire.presentation.packages.sprszca arg1, boolean arg2, int arg3) {
      super();
      ((com.spire.presentation.packages.spridja)(this)).spr_u2538__u2326__uFEFF__u2014_((com.spire.presentation.packages.spreen)(arg0), (com.spire.presentation.packages.sprszca)(arg1), (boolean)(arg2), (int)(arg3));
      return;
   }

   public spridja(java.lang.String arg0, com.spire.presentation.packages.sprszca arg1, boolean arg2, int arg3) {
      super();
      if (!(((java.lang.Object)(null)) != ((java.lang.Object)(arg0)))) {
         com.spire.presentation.packages.sprkyja recoveredValue2 = new com.spire.presentation.packages.sprkyja((java.lang.String)(("path")));
         throw recoveredValue2;
      }
      java.lang.String recoveredValue3 = com.spire.presentation.packages.sprraia.spr_u201D_;
      boolean recoveredValue4 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue3), (java.lang.String)(arg0));
      if (!((recoveredValue4 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprquha recoveredValue8 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprsjfa.spr_u2156__u201C_((java.lang.String)(("\t)<05d<%8,l*#0l% (#3) "))))));
         throw recoveredValue8;
      }
      if (!(((java.lang.Object)(null)) != ((java.lang.Object)(arg1)))) {
         com.spire.presentation.packages.sprkyja recoveredValue11 = new com.spire.presentation.packages.sprkyja((java.lang.String)(("encoding")));
         throw recoveredValue11;
      }
      if (!(arg3 > 0)) {
         com.spire.presentation.packages.sprawja recoveredValue17 = new com.spire.presentation.packages.sprawja((java.lang.String)((com.spire.presentation.packages.sprlvd.spr_u2156__u201C_((java.lang.String)(("\f4\b'\u000b3=(\u0014$"))))), (java.lang.String)((com.spire.presentation.packages.sprsjfa.spr_u2156__u201C_((java.lang.String)(("\u0010$!l)%*%)9)l7%>)d#\"l0$!l&9\"*!>d!1?0l&)d<+?-8-:!"))))));
         throw recoveredValue17;
      }
      com.spire.presentation.packages.sprgfja recoveredValue18 = com.spire.presentation.packages.sprbhja.spr_u203C__u2326__uFEFF__u2014_((java.lang.String)(arg0));
      com.spire.presentation.packages.sprgfja recoveredValue19 = recoveredValue18;
      ((com.spire.presentation.packages.spridja)(this)).spr_u2538__u2326__uFEFF__u2014_((com.spire.presentation.packages.spreen)(recoveredValue19), (com.spire.presentation.packages.sprszca)(arg1), (boolean)(arg2), (int)(arg3));
      return;
   }

   private spridja() {
      super();
      return;
   }

   public spridja(java.lang.String arg0, com.spire.presentation.packages.sprszca arg1, boolean arg2) {
      this((java.lang.String)(arg0), (com.spire.presentation.packages.sprszca)(arg1), (boolean)(arg2), (int)(4096));
      return;
   }

   public spridja(com.spire.presentation.packages.spreen arg0, com.spire.presentation.packages.sprszca arg1, boolean arg2) {
      this((com.spire.presentation.packages.spreen)(arg0), (com.spire.presentation.packages.sprszca)(arg1), (boolean)(arg2), (int)(1024));
      return;
   }

   public spridja(java.lang.String arg0, com.spire.presentation.packages.sprszca arg1) {
      this((java.lang.String)(arg0), (com.spire.presentation.packages.sprszca)(arg1), (boolean)(((1 & 1) != 0)), (int)(4096));
      return;
   }

   public spridja(com.spire.presentation.packages.sprkija arg0) {
      this();
      return;
   }

   public spridja(com.spire.presentation.packages.spreen arg0, boolean arg1) {
      com.spire.presentation.packages.sprszca recoveredValue0 = com.spire.presentation.packages.sprszca.spr_u2517__u2536_();
      this((com.spire.presentation.packages.spreen)(arg0), (com.spire.presentation.packages.sprszca)(recoveredValue0), (boolean)(arg1), (int)(1024));
      return;
   }

   public spridja(com.spire.presentation.packages.spreen arg0) {
      com.spire.presentation.packages.sprszca recoveredValue0 = com.spire.presentation.packages.sprszca.spr_u2517__u2536_();
      this((com.spire.presentation.packages.spreen)(arg0), (com.spire.presentation.packages.sprszca)(recoveredValue0), (boolean)(((1 & 1) != 0)), (int)(1024));
      return;
   }

   public spridja(java.lang.String arg0, boolean arg1) {
      com.spire.presentation.packages.sprszca recoveredValue0 = com.spire.presentation.packages.sprszca.spr_u2517__u2536_();
      this((java.lang.String)(arg0), (com.spire.presentation.packages.sprszca)(recoveredValue0), (boolean)(arg1), (int)(4096));
      return;
   }

   public spridja(com.spire.presentation.packages.spreen arg0, com.spire.presentation.packages.sprszca arg1) {
      this((com.spire.presentation.packages.spreen)(arg0), (com.spire.presentation.packages.sprszca)(arg1), (boolean)(((1 & 1) != 0)), (int)(1024));
      return;
   }

   public spridja(java.lang.String arg0) {
      com.spire.presentation.packages.sprszca recoveredValue0 = com.spire.presentation.packages.sprszca.spr_u2517__u2536_();
      this((java.lang.String)(arg0), (com.spire.presentation.packages.sprszca)(recoveredValue0), (boolean)(((1 & 1) != 0)), (int)(4096));
      return;
   }

   private int spr_u215A__u2326__uFEFF__u2014_(int arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.spridja)(this)).spr_u2020_;
      int recoveredValue1 = (recoveredValue0 & 2);
      if (recoveredValue1 != 2) {
         int recoveredValue2 = ((com.spire.presentation.packages.spridja)(this)).spr_u2020_;
         int recoveredValue3 = (recoveredValue2 & 1);
         joinrecoveredValue4: {
   if (recoveredValue3 != 1) {
            
            break joinrecoveredValue4;
         } else {
            if (!(arg0 >= 2)) {
               return (int)(0);
            }
            byte[] recoveredValue6 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
            byte recoveredValue7 = recoveredValue6[0];
            int recoveredValue8 = (recoveredValue7 & 255);
            joinrecoveredValue9: {
      if (recoveredValue8 != 254) {
               
               break joinrecoveredValue9;
            } else {
               byte[] recoveredValue11 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
               byte recoveredValue12 = recoveredValue11[1];
               int recoveredValue13 = (recoveredValue12 & 255);
               if (!(recoveredValue13 != 255)) {
                  com.spire.presentation.packages.sprszca recoveredValue14 = com.spire.presentation.packages.sprszca.spr_u233B__u215C_();
                  ((com.spire.presentation.packages.spridja)(this)).spr_u2021_ = recoveredValue14;
                  return (int)(2);
               }
               
               break joinrecoveredValue9;
            }
            }
            byte[] recoveredValue16 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
            byte recoveredValue17 = recoveredValue16[0];
            int recoveredValue18 = (recoveredValue17 & 255);
            joinrecoveredValue19: {
      if (recoveredValue18 != 255) {
               
               break joinrecoveredValue19;
            } else {
               byte[] recoveredValue21 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
               byte recoveredValue22 = recoveredValue21[1];
               int recoveredValue23 = (recoveredValue22 & 255);
               if (recoveredValue23 != 254) {
                  
                  break joinrecoveredValue19;
               } else {
                  if (!(arg0 >= 4)) {
                     com.spire.presentation.packages.sprszca recoveredValue25 = com.spire.presentation.packages.sprszca.spr_u2542__u00A9_();
                     ((com.spire.presentation.packages.spridja)(this)).spr_u2021_ = recoveredValue25;
                     return (int)(2);
                  }
                  
                  break joinrecoveredValue19;
               }
            }
            }
            if (!(arg0 >= 3)) {
               return (int)(0);
            }
            byte[] recoveredValue27 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
            byte recoveredValue28 = recoveredValue27[0];
            int recoveredValue29 = (recoveredValue28 & 255);
            joinrecoveredValue30: {
      if (recoveredValue29 != 239) {
               
               break joinrecoveredValue30;
            } else {
               byte[] recoveredValue32 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
               byte recoveredValue33 = recoveredValue32[1];
               int recoveredValue34 = (recoveredValue33 & 255);
               if (recoveredValue34 != 187) {
                  
                  break joinrecoveredValue30;
               } else {
                  byte[] recoveredValue36 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                  byte recoveredValue37 = recoveredValue36[2];
                  int recoveredValue38 = (recoveredValue37 & 255);
                  if (!(recoveredValue38 != 191)) {
                     com.spire.presentation.packages.sprszca recoveredValue39 = com.spire.presentation.packages.sprszca.spr_u2517__u2536_();
                     ((com.spire.presentation.packages.spridja)(this)).spr_u2021_ = recoveredValue39;
                     return (int)(3);
                  }
                  
                  break joinrecoveredValue30;
               }
            }
            }
            if (!(arg0 >= 4)) {
               byte[] recoveredValue41 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
               byte recoveredValue42 = recoveredValue41[0];
               int recoveredValue43 = (recoveredValue42 & 255);
               if (recoveredValue43 != 255) {
                  return (int)(0);
               } else {
                  byte[] recoveredValue44 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                  byte recoveredValue45 = recoveredValue44[1];
                  int recoveredValue46 = (recoveredValue45 & 255);
                  if (recoveredValue46 != 254) {
                     return (int)(0);
                  } else {
                     byte[] recoveredValue47 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                     byte recoveredValue48 = recoveredValue47[2];
                     if (!(recoveredValue48 == 0)) {
                        com.spire.presentation.packages.sprszca recoveredValue49 = com.spire.presentation.packages.sprszca.spr_u2542__u00A9_();
                        ((com.spire.presentation.packages.spridja)(this)).spr_u2021_ = recoveredValue49;
                        return (int)(2);
                     }
                     return (int)(0);
                  }
               }
            }
            byte[] recoveredValue50 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
            byte recoveredValue51 = recoveredValue50[0];
            joinrecoveredValue52: {
      if (recoveredValue51 != 0) {
               
               break joinrecoveredValue52;
            } else {
               byte[] recoveredValue54 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
               byte recoveredValue55 = recoveredValue54[1];
               if (recoveredValue55 != 0) {
                  
                  break joinrecoveredValue52;
               } else {
                  byte[] recoveredValue57 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                  byte recoveredValue58 = recoveredValue57[2];
                  int recoveredValue59 = (recoveredValue58 & 255);
                  if (recoveredValue59 != 254) {
                     
                     break joinrecoveredValue52;
                  } else {
                     byte[] recoveredValue61 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                     byte recoveredValue62 = recoveredValue61[3];
                     int recoveredValue63 = (recoveredValue62 & 255);
                     if (!(recoveredValue63 != 255)) {
                        com.spire.presentation.packages.sprszca recoveredValue64 = com.spire.presentation.packages.sprszca.spr_u2557__u215C_();
                        ((com.spire.presentation.packages.spridja)(this)).spr_u2021_ = recoveredValue64;
                        return (int)(4);
                     }
                     
                     break joinrecoveredValue52;
                  }
               }
            }
            }
            byte[] recoveredValue66 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
            byte recoveredValue67 = recoveredValue66[0];
            int recoveredValue68 = (recoveredValue67 & 255);
            if (recoveredValue68 != 255) {
               
               break joinrecoveredValue4;
            } else {
               byte[] recoveredValue70 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
               byte recoveredValue71 = recoveredValue70[1];
               int recoveredValue72 = (recoveredValue71 & 255);
               if (!(recoveredValue72 != 254)) {
                  byte[] recoveredValue73 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                  byte recoveredValue74 = recoveredValue73[2];
                  joinrecoveredValue75: {
            if (recoveredValue74 != 0) {
                     
                     break joinrecoveredValue75;
                  } else {
                     byte[] recoveredValue77 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                     byte recoveredValue78 = recoveredValue77[3];
                     if (!(recoveredValue78 != 0)) {
                        com.spire.presentation.packages.sprszca recoveredValue79 = com.spire.presentation.packages.sprszca.spr_u2031__u215C_();
                        ((com.spire.presentation.packages.spridja)(this)).spr_u2021_ = recoveredValue79;
                        return (int)(4);
                     }
                     
                     break joinrecoveredValue75;
                  }
                  }
                  com.spire.presentation.packages.sprszca recoveredValue81 = com.spire.presentation.packages.sprszca.spr_u2542__u00A9_();
                  ((com.spire.presentation.packages.spridja)(this)).spr_u2021_ = recoveredValue81;
                  return (int)(2);
               }
               
               break joinrecoveredValue4;
            }
         }
         }
         return (int)(0);
      } else {
         com.spire.presentation.packages.sprszca recoveredValue83 = ((com.spire.presentation.packages.spridja)(this)).spr_u2021_;
         byte[] recoveredValue84 = ((com.spire.presentation.packages.sprszca)(recoveredValue83)).spr_u2529__u215B_();
         byte[] recoveredValue85 = recoveredValue84;
         int recoveredValue86 = recoveredValue84.length;
         int recoveredValue87 = recoveredValue86;
         if (arg0 < recoveredValue87) {
            int recoveredValue88 = ((com.spire.presentation.packages.spridja)(this)).spr_u2020_;
            int recoveredValue89 = (recoveredValue88 & 1);
            joinrecoveredValue90: {
      if (recoveredValue89 != 1) {
               
               break joinrecoveredValue90;
            } else {
               if (!(arg0 >= 2)) {
                  return (int)(0);
               }
               byte[] recoveredValue92 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
               byte recoveredValue93 = recoveredValue92[0];
               int recoveredValue94 = (recoveredValue93 & 255);
               joinrecoveredValue95: {
         if (recoveredValue94 != 254) {
                  
                  break joinrecoveredValue95;
               } else {
                  byte[] recoveredValue97 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                  byte recoveredValue98 = recoveredValue97[1];
                  int recoveredValue99 = (recoveredValue98 & 255);
                  if (!(recoveredValue99 != 255)) {
                     com.spire.presentation.packages.sprszca recoveredValue100 = com.spire.presentation.packages.sprszca.spr_u233B__u215C_();
                     ((com.spire.presentation.packages.spridja)(this)).spr_u2021_ = recoveredValue100;
                     return (int)(2);
                  }
                  
                  break joinrecoveredValue95;
               }
               }
               byte[] recoveredValue102 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
               byte recoveredValue103 = recoveredValue102[0];
               int recoveredValue104 = (recoveredValue103 & 255);
               joinrecoveredValue105: {
         if (recoveredValue104 != 255) {
                  
                  break joinrecoveredValue105;
               } else {
                  byte[] recoveredValue107 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                  byte recoveredValue108 = recoveredValue107[1];
                  int recoveredValue109 = (recoveredValue108 & 255);
                  if (recoveredValue109 != 254) {
                     
                     break joinrecoveredValue105;
                  } else {
                     if (!(arg0 >= 4)) {
                        com.spire.presentation.packages.sprszca recoveredValue111 = com.spire.presentation.packages.sprszca.spr_u2542__u00A9_();
                        ((com.spire.presentation.packages.spridja)(this)).spr_u2021_ = recoveredValue111;
                        return (int)(2);
                     }
                     
                     break joinrecoveredValue105;
                  }
               }
               }
               if (!(arg0 >= 3)) {
                  return (int)(0);
               }
               byte[] recoveredValue113 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
               byte recoveredValue114 = recoveredValue113[0];
               int recoveredValue115 = (recoveredValue114 & 255);
               joinrecoveredValue116: {
         if (recoveredValue115 != 239) {
                  
                  break joinrecoveredValue116;
               } else {
                  byte[] recoveredValue118 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                  byte recoveredValue119 = recoveredValue118[1];
                  int recoveredValue120 = (recoveredValue119 & 255);
                  if (recoveredValue120 != 187) {
                     
                     break joinrecoveredValue116;
                  } else {
                     byte[] recoveredValue122 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                     byte recoveredValue123 = recoveredValue122[2];
                     int recoveredValue124 = (recoveredValue123 & 255);
                     if (!(recoveredValue124 != 191)) {
                        com.spire.presentation.packages.sprszca recoveredValue125 = com.spire.presentation.packages.sprszca.spr_u2517__u2536_();
                        ((com.spire.presentation.packages.spridja)(this)).spr_u2021_ = recoveredValue125;
                        return (int)(3);
                     }
                     
                     break joinrecoveredValue116;
                  }
               }
               }
               if (!(arg0 >= 4)) {
                  byte[] recoveredValue127 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                  byte recoveredValue128 = recoveredValue127[0];
                  int recoveredValue129 = (recoveredValue128 & 255);
                  if (recoveredValue129 != 255) {
                     return (int)(0);
                  } else {
                     byte[] recoveredValue130 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                     byte recoveredValue131 = recoveredValue130[1];
                     int recoveredValue132 = (recoveredValue131 & 255);
                     if (recoveredValue132 != 254) {
                        return (int)(0);
                     } else {
                        byte[] recoveredValue133 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                        byte recoveredValue134 = recoveredValue133[2];
                        if (!(recoveredValue134 == 0)) {
                           com.spire.presentation.packages.sprszca recoveredValue135 = com.spire.presentation.packages.sprszca.spr_u2542__u00A9_();
                           ((com.spire.presentation.packages.spridja)(this)).spr_u2021_ = recoveredValue135;
                           return (int)(2);
                        }
                        return (int)(0);
                     }
                  }
               }
               byte[] recoveredValue136 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
               byte recoveredValue137 = recoveredValue136[0];
               joinrecoveredValue138: {
         if (recoveredValue137 != 0) {
                  
                  break joinrecoveredValue138;
               } else {
                  byte[] recoveredValue140 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                  byte recoveredValue141 = recoveredValue140[1];
                  if (recoveredValue141 != 0) {
                     
                     break joinrecoveredValue138;
                  } else {
                     byte[] recoveredValue143 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                     byte recoveredValue144 = recoveredValue143[2];
                     int recoveredValue145 = (recoveredValue144 & 255);
                     if (recoveredValue145 != 254) {
                        
                        break joinrecoveredValue138;
                     } else {
                        byte[] recoveredValue147 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                        byte recoveredValue148 = recoveredValue147[3];
                        int recoveredValue149 = (recoveredValue148 & 255);
                        if (!(recoveredValue149 != 255)) {
                           com.spire.presentation.packages.sprszca recoveredValue150 = com.spire.presentation.packages.sprszca.spr_u2557__u215C_();
                           ((com.spire.presentation.packages.spridja)(this)).spr_u2021_ = recoveredValue150;
                           return (int)(4);
                        }
                        
                        break joinrecoveredValue138;
                     }
                  }
               }
               }
               byte[] recoveredValue152 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
               byte recoveredValue153 = recoveredValue152[0];
               int recoveredValue154 = (recoveredValue153 & 255);
               if (recoveredValue154 != 255) {
                  
                  break joinrecoveredValue90;
               } else {
                  byte[] recoveredValue156 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                  byte recoveredValue157 = recoveredValue156[1];
                  int recoveredValue158 = (recoveredValue157 & 255);
                  if (!(recoveredValue158 != 254)) {
                     byte[] recoveredValue159 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                     byte recoveredValue160 = recoveredValue159[2];
                     joinrecoveredValue161: {
               if (recoveredValue160 != 0) {
                        
                        break joinrecoveredValue161;
                     } else {
                        byte[] recoveredValue163 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                        byte recoveredValue164 = recoveredValue163[3];
                        if (!(recoveredValue164 != 0)) {
                           com.spire.presentation.packages.sprszca recoveredValue165 = com.spire.presentation.packages.sprszca.spr_u2031__u215C_();
                           ((com.spire.presentation.packages.spridja)(this)).spr_u2021_ = recoveredValue165;
                           return (int)(4);
                        }
                        
                        break joinrecoveredValue161;
                     }
                     }
                     com.spire.presentation.packages.sprszca recoveredValue167 = com.spire.presentation.packages.sprszca.spr_u2542__u00A9_();
                     ((com.spire.presentation.packages.spridja)(this)).spr_u2021_ = recoveredValue167;
                     return (int)(2);
                  }
                  
                  break joinrecoveredValue90;
               }
            }
            }
            return (int)(0);
         } else {
            int recoveredValue169 = 0;
            int recoveredValue170 = (int)(recoveredValue169);
            int recoveredValue171 = (int)(0);
            looprecoveredValue172: while (true) {
               if (recoveredValue171 >= recoveredValue87) {
                  if (!(recoveredValue170 != recoveredValue87)) {
                     return (int)(recoveredValue170);
                  }
                  int recoveredValue173 = ((com.spire.presentation.packages.spridja)(this)).spr_u2020_;
                  int recoveredValue174 = (recoveredValue173 & 1);
                  joinrecoveredValue175: {
            if (recoveredValue174 != 1) {
                     
                     break joinrecoveredValue175;
                  } else {
                     if (!(arg0 >= 2)) {
                        return (int)(0);
                     }
                     byte[] recoveredValue177 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                     byte recoveredValue178 = recoveredValue177[0];
                     int recoveredValue179 = (recoveredValue178 & 255);
                     joinrecoveredValue180: {
               if (recoveredValue179 != 254) {
                        
                        break joinrecoveredValue180;
                     } else {
                        byte[] recoveredValue182 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                        byte recoveredValue183 = recoveredValue182[1];
                        int recoveredValue184 = (recoveredValue183 & 255);
                        if (!(recoveredValue184 != 255)) {
                           com.spire.presentation.packages.sprszca recoveredValue185 = com.spire.presentation.packages.sprszca.spr_u233B__u215C_();
                           ((com.spire.presentation.packages.spridja)(this)).spr_u2021_ = recoveredValue185;
                           return (int)(2);
                        }
                        
                        break joinrecoveredValue180;
                     }
                     }
                     byte[] recoveredValue187 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                     byte recoveredValue188 = recoveredValue187[0];
                     int recoveredValue189 = (recoveredValue188 & 255);
                     joinrecoveredValue190: {
               if (recoveredValue189 != 255) {
                        
                        break joinrecoveredValue190;
                     } else {
                        byte[] recoveredValue192 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                        byte recoveredValue193 = recoveredValue192[1];
                        int recoveredValue194 = (recoveredValue193 & 255);
                        if (recoveredValue194 != 254) {
                           
                           break joinrecoveredValue190;
                        } else {
                           if (!(arg0 >= 4)) {
                              com.spire.presentation.packages.sprszca recoveredValue196 = com.spire.presentation.packages.sprszca.spr_u2542__u00A9_();
                              ((com.spire.presentation.packages.spridja)(this)).spr_u2021_ = recoveredValue196;
                              return (int)(2);
                           }
                           
                           break joinrecoveredValue190;
                        }
                     }
                     }
                     if (!(arg0 >= 3)) {
                        return (int)(0);
                     }
                     byte[] recoveredValue198 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                     byte recoveredValue199 = recoveredValue198[0];
                     int recoveredValue200 = (recoveredValue199 & 255);
                     joinrecoveredValue201: {
               if (recoveredValue200 != 239) {
                        
                        break joinrecoveredValue201;
                     } else {
                        byte[] recoveredValue203 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                        byte recoveredValue204 = recoveredValue203[1];
                        int recoveredValue205 = (recoveredValue204 & 255);
                        if (recoveredValue205 != 187) {
                           
                           break joinrecoveredValue201;
                        } else {
                           byte[] recoveredValue207 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                           byte recoveredValue208 = recoveredValue207[2];
                           int recoveredValue209 = (recoveredValue208 & 255);
                           if (!(recoveredValue209 != 191)) {
                              com.spire.presentation.packages.sprszca recoveredValue210 = com.spire.presentation.packages.sprszca.spr_u2517__u2536_();
                              ((com.spire.presentation.packages.spridja)(this)).spr_u2021_ = recoveredValue210;
                              return (int)(3);
                           }
                           
                           break joinrecoveredValue201;
                        }
                     }
                     }
                     if (!(arg0 >= 4)) {
                        byte[] recoveredValue212 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                        byte recoveredValue213 = recoveredValue212[0];
                        int recoveredValue214 = (recoveredValue213 & 255);
                        if (recoveredValue214 != 255) {
                           return (int)(0);
                        } else {
                           byte[] recoveredValue215 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                           byte recoveredValue216 = recoveredValue215[1];
                           int recoveredValue217 = (recoveredValue216 & 255);
                           if (recoveredValue217 != 254) {
                              return (int)(0);
                           } else {
                              byte[] recoveredValue218 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                              byte recoveredValue219 = recoveredValue218[2];
                              if (!(recoveredValue219 == 0)) {
                                 com.spire.presentation.packages.sprszca recoveredValue220 = com.spire.presentation.packages.sprszca.spr_u2542__u00A9_();
                                 ((com.spire.presentation.packages.spridja)(this)).spr_u2021_ = recoveredValue220;
                                 return (int)(2);
                              }
                              return (int)(0);
                           }
                        }
                     }
                     byte[] recoveredValue221 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                     byte recoveredValue222 = recoveredValue221[0];
                     joinrecoveredValue223: {
               if (recoveredValue222 != 0) {
                        
                        break joinrecoveredValue223;
                     } else {
                        byte[] recoveredValue225 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                        byte recoveredValue226 = recoveredValue225[1];
                        if (recoveredValue226 != 0) {
                           
                           break joinrecoveredValue223;
                        } else {
                           byte[] recoveredValue228 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                           byte recoveredValue229 = recoveredValue228[2];
                           int recoveredValue230 = (recoveredValue229 & 255);
                           if (recoveredValue230 != 254) {
                              
                              break joinrecoveredValue223;
                           } else {
                              byte[] recoveredValue232 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                              byte recoveredValue233 = recoveredValue232[3];
                              int recoveredValue234 = (recoveredValue233 & 255);
                              if (!(recoveredValue234 != 255)) {
                                 com.spire.presentation.packages.sprszca recoveredValue235 = com.spire.presentation.packages.sprszca.spr_u2557__u215C_();
                                 ((com.spire.presentation.packages.spridja)(this)).spr_u2021_ = recoveredValue235;
                                 return (int)(4);
                              }
                              
                              break joinrecoveredValue223;
                           }
                        }
                     }
                     }
                     byte[] recoveredValue237 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                     byte recoveredValue238 = recoveredValue237[0];
                     int recoveredValue239 = (recoveredValue238 & 255);
                     if (recoveredValue239 != 255) {
                        
                        break joinrecoveredValue175;
                     } else {
                        byte[] recoveredValue241 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                        byte recoveredValue242 = recoveredValue241[1];
                        int recoveredValue243 = (recoveredValue242 & 255);
                        if (!(recoveredValue243 != 254)) {
                           byte[] recoveredValue244 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                           byte recoveredValue245 = recoveredValue244[2];
                           joinrecoveredValue246: {
                     if (recoveredValue245 != 0) {
                              
                              break joinrecoveredValue246;
                           } else {
                              byte[] recoveredValue248 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                              byte recoveredValue249 = recoveredValue248[3];
                              if (!(recoveredValue249 != 0)) {
                                 com.spire.presentation.packages.sprszca recoveredValue250 = com.spire.presentation.packages.sprszca.spr_u2031__u215C_();
                                 ((com.spire.presentation.packages.spridja)(this)).spr_u2021_ = recoveredValue250;
                                 return (int)(4);
                              }
                              
                              break joinrecoveredValue246;
                           }
                           }
                           com.spire.presentation.packages.sprszca recoveredValue252 = com.spire.presentation.packages.sprszca.spr_u2542__u00A9_();
                           ((com.spire.presentation.packages.spridja)(this)).spr_u2021_ = recoveredValue252;
                           return (int)(2);
                        }
                        
                        break joinrecoveredValue175;
                     }
                  }
                  }
                  return (int)(0);
               } else {
                  byte[] recoveredValue254 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                  byte recoveredValue255 = recoveredValue254[recoveredValue170];
                  byte recoveredValue256 = recoveredValue85[recoveredValue170];
                  if (recoveredValue255 == recoveredValue256) {
                     int recoveredValue257 = recoveredValue170 + (1);
                     int recoveredValue258 = (int)(recoveredValue257);
                     int recoveredValue259 = (int)(recoveredValue257);
                     recoveredValue170 = recoveredValue258;
                     recoveredValue171 = recoveredValue259;
                     continue looprecoveredValue172;
                  } else {
                     if (!(recoveredValue170 != recoveredValue87)) {
                        return (int)(recoveredValue170);
                     }
                     int recoveredValue260 = ((com.spire.presentation.packages.spridja)(this)).spr_u2020_;
                     int recoveredValue261 = (recoveredValue260 & 1);
                     joinrecoveredValue262: {
               if (recoveredValue261 != 1) {
                        
                        break joinrecoveredValue262;
                     } else {
                        if (!(arg0 >= 2)) {
                           return (int)(0);
                        }
                        byte[] recoveredValue264 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                        byte recoveredValue265 = recoveredValue264[0];
                        int recoveredValue266 = (recoveredValue265 & 255);
                        joinrecoveredValue267: {
                  if (recoveredValue266 != 254) {
                           
                           break joinrecoveredValue267;
                        } else {
                           byte[] recoveredValue269 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                           byte recoveredValue270 = recoveredValue269[1];
                           int recoveredValue271 = (recoveredValue270 & 255);
                           if (!(recoveredValue271 != 255)) {
                              com.spire.presentation.packages.sprszca recoveredValue272 = com.spire.presentation.packages.sprszca.spr_u233B__u215C_();
                              ((com.spire.presentation.packages.spridja)(this)).spr_u2021_ = recoveredValue272;
                              return (int)(2);
                           }
                           
                           break joinrecoveredValue267;
                        }
                        }
                        byte[] recoveredValue274 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                        byte recoveredValue275 = recoveredValue274[0];
                        int recoveredValue276 = (recoveredValue275 & 255);
                        joinrecoveredValue277: {
                  if (recoveredValue276 != 255) {
                           
                           break joinrecoveredValue277;
                        } else {
                           byte[] recoveredValue279 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                           byte recoveredValue280 = recoveredValue279[1];
                           int recoveredValue281 = (recoveredValue280 & 255);
                           if (recoveredValue281 != 254) {
                              
                              break joinrecoveredValue277;
                           } else {
                              if (!(arg0 >= 4)) {
                                 com.spire.presentation.packages.sprszca recoveredValue283 = com.spire.presentation.packages.sprszca.spr_u2542__u00A9_();
                                 ((com.spire.presentation.packages.spridja)(this)).spr_u2021_ = recoveredValue283;
                                 return (int)(2);
                              }
                              
                              break joinrecoveredValue277;
                           }
                        }
                        }
                        if (!(arg0 >= 3)) {
                           return (int)(0);
                        }
                        byte[] recoveredValue285 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                        byte recoveredValue286 = recoveredValue285[0];
                        int recoveredValue287 = (recoveredValue286 & 255);
                        joinrecoveredValue288: {
                  if (recoveredValue287 != 239) {
                           
                           break joinrecoveredValue288;
                        } else {
                           byte[] recoveredValue290 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                           byte recoveredValue291 = recoveredValue290[1];
                           int recoveredValue292 = (recoveredValue291 & 255);
                           if (recoveredValue292 != 187) {
                              
                              break joinrecoveredValue288;
                           } else {
                              byte[] recoveredValue294 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                              byte recoveredValue295 = recoveredValue294[2];
                              int recoveredValue296 = (recoveredValue295 & 255);
                              if (!(recoveredValue296 != 191)) {
                                 com.spire.presentation.packages.sprszca recoveredValue297 = com.spire.presentation.packages.sprszca.spr_u2517__u2536_();
                                 ((com.spire.presentation.packages.spridja)(this)).spr_u2021_ = recoveredValue297;
                                 return (int)(3);
                              }
                              
                              break joinrecoveredValue288;
                           }
                        }
                        }
                        if (!(arg0 >= 4)) {
                           byte[] recoveredValue299 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                           byte recoveredValue300 = recoveredValue299[0];
                           int recoveredValue301 = (recoveredValue300 & 255);
                           if (recoveredValue301 != 255) {
                              return (int)(0);
                           } else {
                              byte[] recoveredValue302 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                              byte recoveredValue303 = recoveredValue302[1];
                              int recoveredValue304 = (recoveredValue303 & 255);
                              if (recoveredValue304 != 254) {
                                 return (int)(0);
                              } else {
                                 byte[] recoveredValue305 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                                 byte recoveredValue306 = recoveredValue305[2];
                                 if (!(recoveredValue306 == 0)) {
                                    com.spire.presentation.packages.sprszca recoveredValue307 = com.spire.presentation.packages.sprszca.spr_u2542__u00A9_();
                                    ((com.spire.presentation.packages.spridja)(this)).spr_u2021_ = recoveredValue307;
                                    return (int)(2);
                                 }
                                 return (int)(0);
                              }
                           }
                        }
                        byte[] recoveredValue308 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                        byte recoveredValue309 = recoveredValue308[0];
                        joinrecoveredValue310: {
                  if (recoveredValue309 != 0) {
                           
                           break joinrecoveredValue310;
                        } else {
                           byte[] recoveredValue312 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                           byte recoveredValue313 = recoveredValue312[1];
                           if (recoveredValue313 != 0) {
                              
                              break joinrecoveredValue310;
                           } else {
                              byte[] recoveredValue315 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                              byte recoveredValue316 = recoveredValue315[2];
                              int recoveredValue317 = (recoveredValue316 & 255);
                              if (recoveredValue317 != 254) {
                                 
                                 break joinrecoveredValue310;
                              } else {
                                 byte[] recoveredValue319 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                                 byte recoveredValue320 = recoveredValue319[3];
                                 int recoveredValue321 = (recoveredValue320 & 255);
                                 if (!(recoveredValue321 != 255)) {
                                    com.spire.presentation.packages.sprszca recoveredValue322 = com.spire.presentation.packages.sprszca.spr_u2557__u215C_();
                                    ((com.spire.presentation.packages.spridja)(this)).spr_u2021_ = recoveredValue322;
                                    return (int)(4);
                                 }
                                 
                                 break joinrecoveredValue310;
                              }
                           }
                        }
                        }
                        byte[] recoveredValue324 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                        byte recoveredValue325 = recoveredValue324[0];
                        int recoveredValue326 = (recoveredValue325 & 255);
                        if (recoveredValue326 != 255) {
                           
                           break joinrecoveredValue262;
                        } else {
                           byte[] recoveredValue328 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                           byte recoveredValue329 = recoveredValue328[1];
                           int recoveredValue330 = (recoveredValue329 & 255);
                           if (!(recoveredValue330 != 254)) {
                              byte[] recoveredValue331 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                              byte recoveredValue332 = recoveredValue331[2];
                              joinrecoveredValue333: {
                        if (recoveredValue332 != 0) {
                                 
                                 break joinrecoveredValue333;
                              } else {
                                 byte[] recoveredValue335 = ((com.spire.presentation.packages.spridja)(this)).spr_u2046_;
                                 byte recoveredValue336 = recoveredValue335[3];
                                 if (!(recoveredValue336 != 0)) {
                                    com.spire.presentation.packages.sprszca recoveredValue337 = com.spire.presentation.packages.sprszca.spr_u2031__u215C_();
                                    ((com.spire.presentation.packages.spridja)(this)).spr_u2021_ = recoveredValue337;
                                    return (int)(4);
                                 }
                                 
                                 break joinrecoveredValue333;
                              }
                              }
                              com.spire.presentation.packages.sprszca recoveredValue339 = com.spire.presentation.packages.sprszca.spr_u2542__u00A9_();
                              ((com.spire.presentation.packages.spridja)(this)).spr_u2021_ = recoveredValue339;
                              return (int)(2);
                           }
                           
                           break joinrecoveredValue262;
                        }
                     }
                     }
                     return (int)(0);
                  }
               }
            }
         }
      }
   }
}
