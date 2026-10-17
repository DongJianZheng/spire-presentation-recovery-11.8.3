package com.spire.presentation.packages;

public final class sprsfja extends spreen {
   private int spr_u2018_;
   private byte[] spr_u2020_;
   private boolean spr_u2026_;
   private int spr_u203C_;
   private boolean spr_u201D_ = false;
   private spreen spr_u2031_;

   @Override
   public boolean spr_u251D__u2502_/* $VF was: spr┝│ */() {
      return this.spr_u2031_.spr_u251D__u2502_/* $VF was: spr┝│ */();
   }

   @Override
   public long spr_u2031__u2013_/* $VF was: spr‱– */() {
      this.spr_u222D__u00AE_/* $VF was: spr∭® */();
      return this.spr_u2031_.spr_u2031__u2013_/* $VF was: spr‱– */();
   }

   @Override
   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      if (!this.spr_u201D_) {
         if (this.spr_u2020_ != null) {
            this.spr_u222D__u00AE_/* $VF was: spr∭® */();
         }

         this.spr_u2031_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         this.spr_u2020_ = null;
         this.spr_u201D_ = true;
      }
   }

   public sprsfja(spreen spreen, int i) {
      if (spreen == null) {
         throw new sprkyja("stream");
      }

      if (i <= 0) {
         throw new sprawja(sprfjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("W[SHP\\fGOK"), sprtcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("j*v'"));
      }

      if (!spreen.spr_u251D__u2502_/* $VF was: spr┝│ */() && !spreen.spr_u201D__u2502_/* $VF was: spr”│ */()) {
         throw new sprofia(sprfjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("vO[@ZZ\u0015OVMP]F\u000eT\u000eVBZ]PJ\u0015}A\\POX\u0000"));
      }

      this.spr_u2031_ = spreen;
      byte[] abyte = new byte[i];
      boolean flag = true;
      this.spr_u2020_ = abyte;
   }

   @Override
   public boolean spr_u2046__u2502_/* $VF was: spr⁆│ */() {
      return this.spr_u2031_.spr_u2046__u2502_/* $VF was: spr⁆│ */();
   }

   @Override
   public void spr_u00AE__u2503_/* $VF was: spr®┃ */(byte i) {
      this.spr_u2153__u2326__uFEFF__u2014_/* $VF was: spr⅓⌦﻿— */();
      if (!this.spr_u2031_.spr_u201D__u2502_/* $VF was: spr”│ */()) {
         throw new sprmmia(sprtcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015v8y9cv`$~\"rvc97%c$r7z"));
      }

      sprsfja sprsfja;
      if (this.spr_u2026_) {
         sprsfja = this;
         this.spr_u222D__u00AE_/* $VF was: spr∭® */();
         this.spr_u2026_ = false;
      } else {
         if (this.spr_u203C_ >= this.spr_u2020_.length - 1) {
            this.spr_u222D__u00AE_/* $VF was: spr∭® */();
         }

         sprsfja = this;
      }

      sprsfja.spr_u2020_[this.spr_u203C_++] = (byte)i;
   }

   public sprsfja(spreen spreen) {
      this(spreen, 4096);
   }

   @Override
   public void spr_u25CF__u2501_/* $VF was: spr●━ */(long i) {
      if (i < this.spr_u25A6_/* $VF was: spr▦ */() && this.spr_u25A6_/* $VF was: spr▦ */() - i <= this.spr_u203C_ && this.spr_u2026_) {
         this.spr_u203C_ = this.spr_u203C_ - (int)(this.spr_u25A6_/* $VF was: spr▦ */() - i);
      } else if (i > this.spr_u25A6_/* $VF was: spr▦ */() && i - this.spr_u25A6_/* $VF was: spr▦ */() < this.spr_u2018_ - this.spr_u203C_ && this.spr_u2026_) {
         this.spr_u203C_ = this.spr_u203C_ + (int)(i - this.spr_u25A6_/* $VF was: spr▦ */());
      } else {
         this.spr_u222D__u00AE_/* $VF was: spr∭® */();
         this.spr_u2031_.spr_u25CF__u2501_/* $VF was: spr●━ */(i);
      }
   }

   @Override
   public int spr_u2501__u00A9_/* $VF was: spr━© */() {
      this.spr_u2153__u2326__uFEFF__u2014_/* $VF was: spr⅓⌦﻿— */();
      if (!this.spr_u2031_.spr_u251D__u2502_/* $VF was: spr┝│ */()) {
         throw new sprmmia(sprfjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("mT@[AA\u000eGKTJ\u0015HGAX\u000eFZGKTC"));
      }

      if (!this.spr_u2026_) {
         this.spr_u222D__u00AE_/* $VF was: spr∭® */();
         this.spr_u2026_ = true;
      }

      if (1 <= this.spr_u2018_ - this.spr_u203C_) {
         return this.spr_u2020_[this.spr_u203C_++] & 0xFF;
      }

      if (this.spr_u203C_ >= this.spr_u2018_) {
         this.spr_u203C_ = 0;
         this.spr_u2018_ = 0;
      }

      this.spr_u2018_ = this.spr_u2031_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(this.spr_u2020_, 0, this.spr_u2020_.length);
      return 1 <= this.spr_u2018_ ? this.spr_u2020_[this.spr_u203C_++] & 0xFF : -1;
   }

   @Override
   public void spr_u222D__u00AE_/* $VF was: spr∭® */() {
      sprsfja sprsfja;
      label16: {
         this.spr_u2153__u2326__uFEFF__u2014_/* $VF was: spr⅓⌦﻿— */();
         if (this.spr_u2026_) {
            if (this.spr_u2046__u2502_/* $VF was: spr⁆│ */()) {
               sprsfja = this;
               this.spr_u2031_.spr_u25CF__u2501_/* $VF was: spr●━ */(this.spr_u25A6_/* $VF was: spr▦ */());
               break label16;
            }
         } else if (this.spr_u203C_ > 0) {
            this.spr_u2031_.spr_u215F__u00A9_/* $VF was: spr⅟© */(this.spr_u2020_, 0, this.spr_u203C_);
         }

         sprsfja = this;
      }

      sprsfja.spr_u2018_ = 0;
      this.spr_u203C_ = 0;
   }

   @Override
   public long spr_u2509__u2502_/* $VF was: spr┉│ */(long i, int j) {
      this.spr_u2153__u2326__uFEFF__u2014_/* $VF was: spr⅓⌦﻿— */();
      if (!this.spr_u2046__u2502_/* $VF was: spr⁆│ */()) {
         throw new sprmmia(sprtcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018x87%r3|7u:rvd\"e3v;9"));
      }

      this.spr_u222D__u00AE_/* $VF was: spr∭® */();
      return this.spr_u2031_.spr_u2509__u2502_/* $VF was: spr┉│ */(i, j);
   }

   @Override
   public boolean spr_u201D__u2502_/* $VF was: spr”│ */() {
      return this.spr_u2031_.spr_u201D__u2502_/* $VF was: spr”│ */();
   }

   @Override
   public void spr_u215F__u00A9_/* $VF was: spr⅟© */(byte[] abyte, int i, int j) {
      if (abyte == null) {
         throw new sprkyja("array");
      }

      this.spr_u2153__u2326__uFEFF__u2014_/* $VF was: spr⅓⌦﻿— */();
      if (!this.spr_u2031_.spr_u201D__u2502_/* $VF was: spr”│ */()) {
         throw new sprmmia(sprfjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("vO[@ZZ\u0015YGGAK\u0015ZZ\u000eFZGKTC"));
      }

      if (i < 0) {
         throw new sprawja("offset", sprtcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("+v'"));
      }

      if (j < 0) {
         throw new sprawja("count", sprfjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\u0015\u001e"));
      }

      if (abyte.length - i < j) {
         throw new sprquha(sprtcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("v$e7nx[3y1c>7{79q0d3cv+vt9b8c"));
      }

      if (this.spr_u2026_) {
         this.spr_u222D__u00AE_/* $VF was: spr∭® */();
         this.spr_u2026_ = false;
      }

      if (this.spr_u203C_ >= this.spr_u2020_.length - j) {
         this.spr_u222D__u00AE_/* $VF was: spr∭® */();
         this.spr_u2031_.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, i, j);
      } else {
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2020_), this.spr_u203C_, j);
         this.spr_u203C_ += j;
      }
   }

   @Override
   public void spr_u215C__u2501_/* $VF was: spr⅜━ */(long i) {
      this.spr_u2153__u2326__uFEFF__u2014_/* $VF was: spr⅓⌦﻿— */();
      if (i < 0L) {
         throw new sprawja(sprfjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("COY[P\u000eX[FZ\u0015LP\u000eEAFGAGCK"));
      }

      if (!this.spr_u2031_.spr_u201D__u2502_/* $VF was: spr”│ */() && !this.spr_u2031_.spr_u2046__u2502_/* $VF was: spr⁆│ */()) {
         throw new sprmmia(sprtcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("c>rvd\"e3v;75v8y9cvd3r=78x$7!e?c39"));
      }

      if (this.spr_u2031_ != null && (this.spr_u2031_.spr_u251D__u2502_/* $VF was: spr┝│ */() || this.spr_u2031_.spr_u201D__u2502_/* $VF was: spr”│ */())) {
         this.spr_u2031_.spr_u215C__u2501_/* $VF was: spr⅜━ */(i);
         if (this.spr_u25A6_/* $VF was: spr▦ */() > i) {
            this.spr_u25CF__u2501_/* $VF was: spr●━ */(i);
         }
      } else {
         throw new sprwdda(sprfjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("AFP\u000eFZGKTC\u0015GF\u000e[AA\u000eZ^P@"));
      }
   }

   @Override
   public int spr_u2586__u00AC_/* $VF was: spr▆¬ */(@sprbqa @sprkua byte[] abyte, int i, int j) {
      if (abyte == null) {
         throw new sprkyja("array");
      }

      this.spr_u2153__u2326__uFEFF__u2014_/* $VF was: spr⅓⌦﻿— */();
      if (!this.spr_u2031_.spr_u251D__u2502_/* $VF was: spr┝│ */()) {
         throw new sprmmia(sprtcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("T7y8x\"7$r7svq$x;7%c$r7z"));
      }

      if (i < 0) {
         throw new sprawja("offset", sprfjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\u0015\u001e"));
      }

      if (j < 0) {
         throw new sprawja("count", sprtcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("+v'"));
      }

      if (abyte.length - i < j) {
         throw new sprquha(sprfjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("OG\\TW\u001bbP@RZ]\u000e\u0018\u000eZHS]PZ\u0015\u0012\u0015MZ[[Z"));
      }

      if (!this.spr_u2026_) {
         this.spr_u222D__u00AE_/* $VF was: spr∭® */();
         this.spr_u2026_ = true;
      }

      if (j <= this.spr_u2018_ - this.spr_u203C_) {
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2020_), this.spr_u203C_, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i, j);
         this.spr_u203C_ += j;
         if (this.spr_u203C_ == this.spr_u2018_) {
            this.spr_u203C_ = 0;
            this.spr_u2018_ = 0;
         }

         return j;
      } else {
         int k = this.spr_u2018_ - this.spr_u203C_;
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2020_), this.spr_u203C_, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i, k);
         this.spr_u203C_ = 0;
         this.spr_u2018_ = 0;
         i += k;
         if ((j = j - k) >= this.spr_u2020_.length) {
            return k + this.spr_u2031_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, i, j);
         } else {
            this.spr_u2018_ = this.spr_u2031_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(this.spr_u2020_, 0, this.spr_u2020_.length);
            if (j < this.spr_u2018_) {
               sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2020_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i, j);
               this.spr_u203C_ = j;
               int l;
               return l = k + j;
            } else {
               sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2020_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i, this.spr_u2018_);
               k += this.spr_u2018_;
               this.spr_u2018_ = 0;
               return k;
            }
         }
      }
   }

   @Override
   public long spr_u25A6_/* $VF was: spr▦ */() {
      this.spr_u2153__u2326__uFEFF__u2014_/* $VF was: spr⅓⌦﻿— */();
      return this.spr_u2031_.spr_u25A6_/* $VF was: spr▦ */() - this.spr_u2018_ + this.spr_u203C_;
   }

   private void spr_u2153__u2326__uFEFF__u2014_() {
      if (this.spr_u201D_) {
         throw new sprofia(sprfjo.spr_u2156__u201C_("w[SHP\\PJfZGKTC"), sprtcz.spr_u2156__u201C_("\u0005c$r7zv~%75{9d3s"));
      }
   }
}
