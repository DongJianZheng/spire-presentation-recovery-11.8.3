package com.spire.presentation.packages;


import com.spire.presentation.packages.sprawja;
import com.spire.presentation.packages.sprbqa;
import com.spire.presentation.packages.sprdin;
import com.spire.presentation.packages.spreen;
import com.spire.presentation.packages.sprghha;
import com.spire.presentation.packages.spriez;
import com.spire.presentation.packages.sprkua;
import com.spire.presentation.packages.sprkyja;
import com.spire.presentation.packages.sprmbka;
import com.spire.presentation.packages.sprndda;
import com.spire.presentation.packages.sprofia;
import com.spire.presentation.packages.sprquha;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprszca;
public class sprboga extends spriez {
   private static final int spr_u2122_ = 128;
   private int spr_u2021_;
   private boolean spr_u2022_;
   private char[] spr_u00AE_;
   private static final int spr_u00A9_ = 1024;
   private sprndda spr_u2019_;
   private spreen spr_u00B6_;
   private sprszca spr_u201C_;
   private sprghha spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_;
   private byte[] spr_u203C_;
   private boolean spr_u201D_;
   private static final int spr_u2031_ = 4096;

   @Override
   public String spr_u232C__u2590_/* $VF was: spr⌬▐ */() {
      if (this.spr_u00B6_ == null) {
         throw new sprofia(
            sprdin.spr_u2156__u201C_/* $VF was: spr⅖“ */("g(F9U1f9U8Q."),
            sprmbka.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "_\u0002r\rs\u0017<\u0011y\u0002xCz\u0011s\u000e<\u0002<\u0000p\fo\u0006xCO\u0017n\u0006}\u000eN\u0006}\u0007y\u0011"
            )
         );
      }

      sprghha sprghha = new sprghha();
      int i;
      char[] achar1 = new char[i = this.spr_u00AE_.length];
      boolean flag = true;
      char[] achar = achar1;
      sprboga sprboga = this;

      int j;
      while ((j = sprboga.spr_u2532__u2514_/* $VF was: spr┲└ */(achar, 0, i)) != 0) {
         sprboga = this;
         sprghha.spr_u254B__u21C7__uFEFF__u2014_/* $VF was: spr╋⇇﻿— */(achar, 0, j);
      }

      return sprghha.toString();
   }

   @Override
   public void spr_u257A__u2502_(boolean arg0) {
      if ((arg0 ? 1 : 0) == 0) {
         this.spr_u203C_ = null;
         this.spr_u00AE_ = null;
         this.spr_u201C_ = null;
         this.spr_u2019_ = null;
         this.spr_u00B6_ = null;
         super.spr_u257A__u2502_((boolean)(arg0));
         return;
      } else {
         com.spire.presentation.packages.spreen recoveredValue0 = this.spr_u00B6_;
         if (recoveredValue0 == null) {
            this.spr_u203C_ = null;
            this.spr_u00AE_ = null;
            this.spr_u201C_ = null;
            this.spr_u2019_ = null;
            this.spr_u00B6_ = null;
            super.spr_u257A__u2502_((boolean)(arg0));
            return;
         } else {
            com.spire.presentation.packages.spreen recoveredValue1 = this.spr_u00B6_;
            ((com.spire.presentation.packages.spreen)(recoveredValue1)).spr_u222C__uFEFF__u2014_();
            this.spr_u203C_ = null;
            this.spr_u00AE_ = null;
            this.spr_u201C_ = null;
            this.spr_u2019_ = null;
            this.spr_u00B6_ = null;
            super.spr_u257A__u2502_((boolean)(arg0));
            return;
         }
      }
   }

   @Override
   public int spr_u2532__u2514_/* $VF was: spr┲└ */(@sprbqa @sprkua char[] achar, int i, int j) {
      if (this.spr_u00B6_ == null) {
         throw new sprofia(
            sprdin.spr_u2156__u201C_/* $VF was: spr⅖“ */("g(F9U1f9U8Q."),
            sprmbka.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "_\u0002r\rs\u0017<\u0011y\u0002xCz\u0011s\u000e<\u0002<\u0000p\fo\u0006xCO\u0017n\u0006}\u000eN\u0006}\u0007y\u0011"
            )
         );
      } else if (achar == null) {
         throw new sprkyja(sprdin.spr_u2156__u201C_/* $VF was: spr⅖“ */("8Q/@\u0003V)R:Q."));
      } else if (i < 0) {
         throw new sprawja("index", sprmbka.spr_u2156__u201C_/* $VF was: spr⅖“ */("_<S"));
      } else if (j < 0) {
         throw new sprawja("count", sprdin.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\u0014l"));
      } else if (i > achar.length - j) {
         throw new sprquha(sprmbka.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\rx\u0006dC7C\u007f\fi\rhC\"Cx\u0006o\u0017C\u0001i\u0005z\u0006nMP\u0006r\u0004h\u000b"));
      } else {
         byte b0 = 0;
         if (this.spr_u2021_ < this.spr_u2026_ || this.spr_u2326__u2019_/* $VF was: spr⌦’ */() != 0) {
            int k = Math.min(this.spr_u2026_ - this.spr_u2021_, j);
            System.arraycopy(this.spr_u00AE_, this.spr_u2021_, achar, i, k);
            this.spr_u2021_ += k;
            i += k;
            j -= k;
            int l;
            return l = b0 + k;
         } else {
            return b0 > 0 ? b0 : 0;
         }
      }
   }

   public sprboga(spreen spreen, sprszca sprszca) {
      short short1 = 1024;
      this.spr_u00B6_ = spreen;
      byte[] abyte = new byte[short1];
      boolean flag1 = true;
      this.spr_u203C_ = abyte;
      this.spr_u2020_ = short1;
      this.spr_u201C_ = sprszca;
      this.spr_u2019_ = sprszca.spr_u25A9__u215B_/* $VF was: spr▩⅛ */();
      char[] achar = new char[sprszca.spr_u2503__u2018_/* $VF was: spr┃‘ */(short1)];
      boolean flag = true;
      this.spr_u00AE_ = achar;
      this.spr_u2026_ = 0;
      this.spr_u2021_ = 0;
   }

   @Override
   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
   }

   public sprszca spr_u2122__u00AE_/* $VF was: spr™® */() {
      return this.spr_u201C_;
   }

   @Override
   public int spr_u2579__u2506_/* $VF was: spr╹┆ */() {
      if (this.spr_u00B6_ == null) {
         throw new sprofia(
            sprdin.spr_u2156__u201C_/* $VF was: spr⅖“ */("g(F9U1f9U8Q."),
            sprmbka.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "_\u0002r\rs\u0017<\u0011y\u0002xCz\u0011s\u000e<\u0002<\u0000p\fo\u0006xCO\u0017n\u0006}\u000eN\u0006}\u0007y\u0011"
            )
         );
      } else {
         return this.spr_u2021_ < this.spr_u2026_ || !this.spr_u201D_ && this.spr_u2326__u2019_/* $VF was: spr⌦’ */() != 0 ? this.spr_u00AE_[this.spr_u2021_] : -1;
      }
   }

   @Override
   public int spr_u00A7_/* $VF was: spr§ */() {
      if (this.spr_u00B6_ == null) {
         throw new sprofia(
            sprdin.spr_u2156__u201C_/* $VF was: spr⅖“ */("g(F9U1f9U8Q."),
            sprmbka.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "_\u0002r\rs\u0017<\u0011y\u0002xCz\u0011s\u000e<\u0002<\u0000p\fo\u0006xCO\u0017n\u0006}\u000eN\u0006}\u0007y\u0011"
            )
         );
      } else {
         return this.spr_u2021_ >= this.spr_u2026_ && this.spr_u2326__u2019_/* $VF was: spr⌦’ */() == 0 ? -1 : this.spr_u00AE_[this.spr_u2021_++];
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public String spr_u3004__u233A_/* $VF was: spr〄⌺ */() {
      if (this.spr_u00B6_ == null) {
         throw new sprofia(
            sprdin.spr_u2156__u201C_/* $VF was: spr⅖“ */("g(F9U1f9U8Q."),
            sprmbka.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "_\u0002r\rs\u0017<\u0011y\u0002xCz\u0011s\u000e<\u0002<\u0000p\fo\u0006xCO\u0017n\u0006}\u000eN\u0006}\u0007y\u0011"
            )
         );
      }

      if (this.spr_u2021_ >= this.spr_u2026_ && this.spr_u2326__u2019_/* $VF was: spr⌦’ */() == 0) {
         return null;
      }

      int i = this.spr_u2021_;
      int j;
      if ((j = this.spr_u2019__u2022__uFEFF__u2014_/* $VF was: spr’•﻿— */()) < this.spr_u2026_ && j >= i) {
         return sprraia.spr_u3027__u21C6__uFEFF__u2014_/* $VF was: spr〧⇆﻿— */(this.spr_u00AE_, i, j - i);
      }

      sprboga sprboga;
      if (this.spr_u2018_ == null) {
         this.spr_u2018_ = new sprghha();
         sprboga = this;
      } else {
         this.spr_u2018_.spr_u215B__u2505_/* $VF was: spr⅛┅ */(0);
         sprboga = this;
      }

      while (true) {
         if (sprboga.spr_u2022_) {
            this.spr_u2026_--;
         }

         this.spr_u2018_.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprraia.spr_u3027__u21C6__uFEFF__u2014_/* $VF was: spr〧⇆﻿— */(this.spr_u00AE_, i, this.spr_u2026_ - i));
         if (this.spr_u2326__u2019_/* $VF was: spr⌦’ */() == 0) {
            if (this.spr_u2018_.spr_u232D__u2507_/* $VF was: spr⌭┇ */() > 32768) {
               sprghha sprghha = this.spr_u2018_;
               this.spr_u2018_ = null;
               return sprghha.spr_u2579__u21C7__uFEFF__u2014_/* $VF was: spr╹⇇﻿— */(0, sprghha.spr_u2031__u2013_/* $VF was: spr‱– */());
            }

            return this.spr_u2018_.spr_u2579__u21C7__uFEFF__u2014_/* $VF was: spr╹⇇﻿— */(0, this.spr_u2018_.spr_u2031__u2013_/* $VF was: spr‱– */());
         }

         i = this.spr_u2021_;
         if ((j = this.spr_u2019__u2022__uFEFF__u2014_/* $VF was: spr’•﻿— */()) < this.spr_u2026_ && j >= i) {
            this.spr_u2018_.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprraia.spr_u3027__u21C6__uFEFF__u2014_/* $VF was: spr〧⇆﻿— */(this.spr_u00AE_, i, j - i));
            if (this.spr_u2018_.spr_u232D__u2507_/* $VF was: spr⌭┇ */() > 32768) {
               sprghha sprghhax = this.spr_u2018_;
               this.spr_u2018_ = null;
               return sprghhax.spr_u2579__u21C7__uFEFF__u2014_/* $VF was: spr╹⇇﻿— */(0, sprghhax.spr_u2031__u2013_/* $VF was: spr‱– */());
            }

            return this.spr_u2018_.spr_u2579__u21C7__uFEFF__u2014_/* $VF was: spr╹⇇﻿— */(0, this.spr_u2018_.spr_u2031__u2013_/* $VF was: spr‱– */());
         }

         sprboga = this;
      }
   }

   public void spr_uFE3C__u2022__uFEFF__u2014_/* $VF was: spr︼•﻿— */() {
      this.spr_u2021_ = this.spr_u2026_ = 0;
      this.spr_u201D_ = false;
      this.spr_u2019_.spr_u2504_/* $VF was: spr┄ */();
   }

   private int spr_u2326__u2019_() {
      this.spr_u2021_ = 0;
      int var1 = 0;
      this.spr_u2026_ = 0;
      byte var2 = 0;

      while((var1 = this.spr_u00B6_.spr_u2586__u00AC_(this.spr_u203C_, 0, this.spr_u2020_)) != 0) {
         this.spr_u201D_ = var1 < this.spr_u2020_;
         this.spr_u2026_ += this.spr_u2019_.spr_u2157__u215B_(this.spr_u203C_, var2, var1, this.spr_u00AE_, 0);
         var2 = 0;
         if (this.spr_u2026_ != 0) {
            return this.spr_u2026_;
         }
      }

      return 0;
   }

   private /* synthetic */ int spr_u2019__u2022__uFEFF__u2014_() {
        char c = '\u0000';
        sprboga sprboga2 = this;
        while (sprboga2.spr_u2021_ < this.spr_u2026_) {
            sprboga sprboga3 = this;
            c = sprboga3.spr_u00AE_[sprboga3.spr_u2021_];
            if (c == '\n') {
                int n;
                sprboga sprboga4 = this;
                ++sprboga4.spr_u2021_;
                int n2 = n = sprboga4.spr_u2022_ ? this.spr_u2021_ - 2 : this.spr_u2021_ - 1;
                if (n < 0) {
                    n = 0;
                }
                this.spr_u2022_ = false;
                return n;
            }
            if (this.spr_u2022_) {
                this.spr_u2022_ = false;
                return this.spr_u2021_ - 1;
            }
            this.spr_u2022_ = c == '\r';
            sprboga sprboga5 = this;
            sprboga2 = sprboga5;
            ++sprboga5.spr_u2021_;
        }
        return -1;
    }
}
