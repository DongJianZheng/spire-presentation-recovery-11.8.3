package com.spire.presentation.packages;


import com.spire.presentation.packages.sprawja;
import com.spire.presentation.packages.sprbqa;
import com.spire.presentation.packages.spreen;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprkgka;
import com.spire.presentation.packages.sprkua;
import com.spire.presentation.packages.sprkyja;
import com.spire.presentation.packages.sprljda;
import com.spire.presentation.packages.sprmja;
import com.spire.presentation.packages.sprmmia;
import com.spire.presentation.packages.sprofia;
import com.spire.presentation.packages.sprowia;
import com.spire.presentation.packages.sprquha;
import com.spire.presentation.packages.sprrgga;
import com.spire.presentation.packages.sprrsq;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprywa;
public class sprgyia extends spreen {
   private long spr_u201C_;
   private spreen spr_u2018_;
   private boolean spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public int spr_u2590__u2502_/* $VF was: spr▐│ */(sprmja sprmja) {
      if (this.spr_u2026_) {
         throw new sprofia(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprgyia.class).toString());
      }

      if (sprmja == null) {
         throw new sprkyja(sprywa.spr_u2156__u201C_/* $VF was: spr⅖“ */(":d\"y8H)r(b7c"));
      }

      if (spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(sprmja, sprowia.class)) {
         sprowia sprowia = (sprowia)sprmja;
         if (!sprmja.spr_u253D__u2018_/* $VF was: spr┽‘ */()) {
            sprmja.spr_u254B__u2019_/* $VF was: spr╋’ */().spr_u2446__u21C7__uFEFF__u2014_/* $VF was: spr⑆⇇﻿— */();
         }

         return sprowia.spr_u2031_;
      } else {
         int i = this.spr_u2018_.spr_u2590__u2502_/* $VF was: spr▐│ */(sprmja);
         if (this.spr_u201C_ > 0L && i > 0) {
            this.spr_u201C_ -= i;
         }

         return i;
      }
   }

   @Override
   public long spr_u2509__u2502_/* $VF was: spr┉│ */(long i, int j) {
      throw new sprmmia();
   }

   @Override
   public long spr_u2031__u2013_/* $VF was: spr‱– */() {
      throw new sprmmia();
   }

   @Override
   public int spr_u2586__u00AC_/* $VF was: spr▆¬ */(@sprbqa @sprkua byte[] abyte, int i, int j) {
      if (this.spr_u2026_) {
         throw new sprofia(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprgyia.class).toString());
      }

      int k;
      if ((k = this.spr_u224B__u2326__uFEFF__u2014_/* $VF was: spr≋⌦﻿— */(abyte, i, j)) == -1) {
         return 0;
      }

      if (k > 0) {
         return k;
      }

      if ((k = this.spr_u2018_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, i, j)) > 0 && this.spr_u201C_ > 0L) {
         this.spr_u201C_ -= k;
      }

      return k;
   }

   @Override
   public void spr_u215C__u2501_/* $VF was: spr⅜━ */(long i) {
      throw new sprmmia();
   }

   @Override
   public boolean spr_u251D__u2502_/* $VF was: spr┝│ */() {
      return true;
   }

   @Override
   public void spr_u2526__u2502_/* $VF was: spr┦│ */(sprmja sprmja) {
      throw new sprmmia();
   }

   @Override
   public void spr_u215F__u00A9_/* $VF was: spr⅟© */(byte[] abyte, int i, int j) {
      throw new sprmmia();
   }

   @Override
   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      this.spr_u2026_ = true;
   }

   @Override
   public void spr_u25CF__u2501_/* $VF was: spr●━ */(long i) {
      throw new sprmmia();
   }

   public sprgyia(spreen spreen, byte[] abyte, int i, int j, long k) {
      this.spr_u2018_ = spreen;
      this.spr_u2031_ = abyte;
      this.spr_u203C_ = i;
      this.spr_u201D_ = j;
      this.spr_u201C_ = k;
   }

   public sprgyia(spreen spreen, byte[] abyte, int i, int j) {
      this(spreen, abyte, i, j, -1L);
   }

   @Override
   public boolean spr_u201D__u2502_/* $VF was: spr”│ */() {
      return false;
   }

   @Override
   public sprmja spr_u2582__u2502_/* $VF was: spr▂│ */(byte[] abyte, int i, int j, sprljda sprljda, Object object) {
      if (this.spr_u2026_) {
         throw new sprofia(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprgyia.class).toString());
      }

      int k;
      if ((k = this.spr_u224B__u2326__uFEFF__u2014_/* $VF was: spr≋⌦﻿— */(abyte, i, j)) <= 0 && k != -1) {
         if (this.spr_u201C_ >= 0L && j > this.spr_u201C_) {
            j = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprrgga.spr_u25A6__u2042__uFEFF__u2014_/* $VF was: spr▦⁂﻿— */(2147483647L, this.spr_u201C_), 11);
         }

         return this.spr_u2018_.spr_u2582__u2502_/* $VF was: spr▂│ */(abyte, i, j, sprljda, object);
      } else {
         sprowia sprowiax;
         sprowia sprowiax__local132_18 = sprowiax = new sprowia();
         sprowiax__local132_18.spr_u2019_ = abyte;
         sprowiax__local132_18.spr_u201D_ = i;
         sprowiax__local132_18.spr_u00B6_ = j;
         sprowiax__local132_18.spr_u2020_ = sprljda;
         sprowiax__local132_18.spr_u00A9_ = object;
         sprowiax__local132_18.spr_u2031_ = sprrgga.spr_u2042__u2022_/* $VF was: spr⁂• */(0, k);
         sprowiax__local132_18.spr_u21A0__u222B_/* $VF was: spr↠∫ */();
         return sprowiax__local132_18;
      }
   }

   @Override
   public void spr_u222D__u00AE_/* $VF was: spr∭® */() {
   }

   @Override
   public boolean spr_u2046__u2502_/* $VF was: spr⁆│ */() {
      return false;
   }

   @Override
   public long spr_u25A6_/* $VF was: spr▦ */() {
      throw new sprmmia();
   }

   @Override
   public sprmja spr_u2592__u2501_/* $VF was: spr▒━ */(byte[] abyte, int i, int j, sprljda sprljda, Object object) {
      throw new sprmmia();
   }

   private /* synthetic */ int spr_u224B__u2326__uFEFF__u2014_(byte[] arg0, int arg1, int arg2) {
        if (arg0 == null) {
            throw new sprkyja(sprrsq.spr_u2156__u201C_((String)"v\"r1q%"));
        }
        if (arg1 < 0) {
            throw new sprawja("offset", sprywa.spr_u2156__u201C_((String)"+{'"));
        }
        if (arg2 < 0) {
            throw new sprawja("count", sprrsq.spr_u2156__u201C_((String)"k4g"));
        }
        int n = arg0.length;
        if (arg1 > n) {
            throw new sprquha(sprywa.spr_u2156__u201C_((String)"s>d/~5v/~4y{x=q(r/72d{u>n4y?7:e)v\"7(~!r"));
        }
        if (arg1 > n - arg2) {
            throw new sprquha(sprrsq.spr_u2156__u201C_((String)"F2u3}9swc8a;pw{!q%f\"zwv\"r1q%"));
        }
        if (this.spr_u201C_ == 0L) {
            return -1;
        }
        if (this.spr_u201D_ == 0) {
            return 0;
        }
        sprgyia sprgyia2 = this;
        int n2 = sprrgga.spr_u2023__u2042__uFEFF__u2014_((int)sprgyia2.spr_u201D_, (int)arg2);
        if (sprgyia2.spr_u201C_ > 0L) {
            n2 = spresca.spr_u232E__u2158_((Object)sprrgga.spr_u25A6__u2042__uFEFF__u2014_((long)n2, (long)this.spr_u201C_), (int)11);
        }
        sprgyia sprgyia3 = this;
        if (sprgyia3.spr_u203C_ > sprgyia3.spr_u2031_.length - n2) {
            n2 = sprrgga.spr_u2023__u2042__uFEFF__u2014_((int)n2, (int)(this.spr_u2031_.length - this.spr_u203C_));
        }
        if (n2 == 0) {
            return 0;
        }
        sprgyia sprgyia4 = this;
        sprgyia sprgyia5 = this;
        sprkgka.spr_u2594__u2447__uFEFF__u2014_((sprvvja)sprvvja.spr_u2243__u2158_((Object)sprgyia4.spr_u2031_), (int)sprgyia5.spr_u203C_, (sprvvja)sprvvja.spr_u2243__u2158_((Object)arg0), (int)arg1, (int)n2);
        sprgyia4.spr_u203C_ += n2;
        sprgyia5.spr_u201D_ -= n2;
        if (sprgyia4.spr_u201C_ > 0L) {
            this.spr_u201C_ -= (long)n2;
        }
        return n2;
    }
}
