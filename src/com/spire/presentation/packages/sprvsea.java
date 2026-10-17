package com.spire.presentation.packages;

public class sprvsea extends spropea {
   public static final int spr_u2026_ = 4096;
   private final spreen spr_u203C_;
   private final long spr_u201D_;
   private final boolean spr_u2031_;

   public byte[] spr_u252E__u2122__uFEFF__u2014_/* $VF was: spr┮™﻿— */(long i, long j) {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      if (i < this.spr_u2031__u2013_/* $VF was: spr‱– */() && i >= 0L) {
         if (j > this.spr_u2031__u2013_/* $VF was: spr‱– */()) {
            throw new sprawja(
               sprsvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u001f\u0001\u0003\u0006%\u001a\u0013\u001b\u0012"),
               sprftfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\6m~{*z;i3(:g;{~f1|~k1f*i7f~{1(3i0q~j'|;{p")
            );
         }

         if (j + i > this.spr_u2031__u2013_/* $VF was: spr‱– */() && j > 0L) {
            throw new sprquha(
               sprsvh.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "'\u0003\u0014\u0002\u001c\b\u0012F\u0006\tU\u000b\u0014\b\fF\u0017\u001f\u0001\u0003\u0006F\u0002\u000f\u0019\nU\u0005\u0014\u0013\u0006\u0003U\u0016\u0014\u0015\u0006\u000f\u001b\u0001U\u0012\u001d\u0003U\u0015\u0001\u0014\u0010\u0007\u0018F\u0010\b\u0011H"
               )
            );
         }

         long i1;
         if (this.spr_u203C_.spr_u2046__u2502_/* $VF was: spr⁆│ */()) {
            i1 = j;
            this.spr_u25CF__u2501_/* $VF was: spr●━ */(i);
         } else {
            if (this.spr_u25A6_/* $VF was: spr▦ */() != i) {
               throw new IllegalStateException(
                  sprftfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001di0f1|~{;m5(*g~|6m~l;{7z;l~x1{7|7g0&~\\6m~{*z;i3(:g;{~f1|~{+x.g,|~{;m5a0op")
               );
            }

            i1 = j;
         }

         byte[] abyte2 = new byte[(int)i1];
         boolean flag = true;
         byte[] abyte = abyte2;
         long k = 0L;
         byte[] abyte3 = new byte[4096];
         flag = true;
         byte[] abyte1 = abyte3;
         i1 = j;

         while (i1 > 0L) {
            int l = (int)sprrgga.spr_u25A6__u2042__uFEFF__u2014_/* $VF was: spr▦⁂﻿— */(abyte1.length, j);
            if (this.spr_u203C_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte1, 0, l) != l) {
               String[] astring = new String[3];
               boolean flag1 = true;
               astring[0] = sprsvh.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "6\t\u0005\u001fU\t\u0005\u0003\u0007\u0007\u0001\u000f\u001a\bU\u0005\u0014\b\u001b\t\u0001F\u0016\t\u0018\u0016\u0019\u0003\u0001\u0003[F6\u0007\u001b\b\u001a\u0012U\u0014\u0010\u0007\u0011F"
               );
               astring[1] = sprmija.spr_u2243_/* $VF was: spr≃ */(l);
               astring[2] = sprftfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("~j'|;{p");
               throw new IllegalStateException(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
            }

            sprvvja.spr_u2501__u2449__uFEFF__u2014_/* $VF was: spr━⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), 0L, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), k, l);
            k += l;
            i1 = j -= l;
         }

         return abyte;
      } else {
         throw new sprawja("position", sprftfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\6m~{*i,|7f9(.g-a*a1f~a-(1}*(1n~{*z;i3(<g+f:{p"));
      }
   }

   public sprvsea(spreen spreen, boolean i) {
      if (spreen == null) {
         throw new sprkyja("stream");
      }

      this.spr_u203C_ = spreen;
      this.spr_u2031_ = (boolean)i;
      this.spr_u201D_ = this.spr_u203C_.spr_u25A6_/* $VF was: spr▦ */();
   }

   public void spr_u00AE__u2503_/* $VF was: spr®┃ */(byte i) {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      this.spr_u203C_.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)i);
   }

   public static spreen spr_u2523__u2122__uFEFF__u2014_/* $VF was: spr┣™﻿— */(sprvsea sprvsea) {
      spreen spreen = null;
      if (sprvsea != null) {
         spreen = sprvsea.spr_u203C_;
      }

      return spreen;
   }

   public void spr_uFE34__u00AC_/* $VF was: spr︴¬ */(spreen spreen) {
      this.spr_u2247__u00A7__uFEFF__u2014_/* $VF was: spr≇§﻿— */(spreen, 4096, this.spr_u2031__u2013_/* $VF was: spr‱– */());
   }

   public void spr_u2503__u2122__uFEFF__u2014_/* $VF was: spr┃™﻿— */(sprvsea sprvsea) {
      this.spr_u322E__u20DE__u2122__uFEFF__u2014_/* $VF was: spr㈮⃞™﻿— */(sprvsea, this.spr_u2031__u2013_/* $VF was: spr‱– */() - this.spr_u25A6_/* $VF was: spr▦ */());
   }

   public void spr_u257D__u2122__uFEFF__u2014_/* $VF was: spr╽™﻿— */() {
   }

   public void spr_u2046__u00A7__uFEFF__u2014_/* $VF was: spr⁆§﻿— */(String s, int i, long j) {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      if (s == null) {
         throw new sprkyja(sprsvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013\u000f\u0019\u0003%\u0007\u0001\u000e"));
      }

      this.spr_u203C_.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
      sprgfja sprgfja = sprbhja.spr_u252D__u215B_/* $VF was: spr┭⅛ */(s);

      try {
         this.spr_u2247__u00A7__uFEFF__u2014_/* $VF was: spr≇§﻿— */(sprgfja, i, j);
      } finally {
         if (sprgfja != null) {
            sprgfja.dispose();
         }
      }
   }

   public int spr_u2102__u00AC_/* $VF was: sprℂ¬ */(byte[] abyte) {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      if (abyte == null) {
         throw new sprkyja(sprftfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("<q*m-"));
      } else {
         return this.spr_u203C_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, abyte.length);
      }
   }

   public void spr_u2042__u00AC_/* $VF was: spr⁂¬ */(String s) {
      this.spr_u2046__u00A7__uFEFF__u2014_/* $VF was: spr⁆§﻿— */(s, 4096, this.spr_u2031__u2013_/* $VF was: spr‱– */());
   }

   public spreen spr_u25D1__u250D_/* $VF was: spr◑┍ */() {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      return this.spr_u203C_;
   }

   public boolean spr_u251D__u2502_/* $VF was: spr┝│ */() {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      return this.spr_u203C_.spr_u251D__u2502_/* $VF was: spr┝│ */();
   }

   public boolean spr_u2505__u2122__uFEFF__u2014_/* $VF was: spr┅™﻿— */() {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      return this.spr_u2031_;
   }

   public int spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      return this.spr_u203C_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, i, j);
   }

   public void spr_u2247__u00A7__uFEFF__u2014_/* $VF was: spr≇§﻿— */(spreen spreen, int i, long j) {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      if (spreen == null) {
         throw new sprkyja(sprsvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002\u0010\u0015\u0001\u000f\u001b\u0007\u0001\u000f\u001a\b&\u0012\u0007\u0003\u0014\u000b"));
      }

      if (spreen == this.spr_u203C_) {
         throw new IllegalStateException(sprftfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\ri(a0o~|1(*`;(-i3m~{*z;i3(7{~f1|~i2d1\u007f;lp"));
      }

      if (i <= 0) {
         throw new sprawja(
            sprsvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u0013\u0013\u0000\u0010\u0014&\u000f\u000f\u0003"),
            sprftfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\6m~j+n8m,(3}-|~j;(.g-a*a(mp")
         );
      }

      this.spr_u2102__u00AE__uFEFF__u2014_/* $VF was: sprℂ®﻿— */(spreen);
      byte[] abyte1 = new byte[(int)sprrgga.spr_u25A6__u2042__uFEFF__u2014_/* $VF was: spr▦⁂﻿— */(i, j)];
      boolean flag = true;
      byte[] abyte = abyte1;
      long l = j;

      int k;
      while (l > 0L && (k = this.spr_u203C_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, (int)sprrgga.spr_u25A6__u2042__uFEFF__u2014_/* $VF was: spr▦⁂﻿— */(abyte.length, j))) > 0) {
         spreen.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, k);
         l = j -= k;
      }
   }

   public void spr_u215E__u00AE__uFEFF__u2014_/* $VF was: spr⅞®﻿— */(long i) {
      if (this.spr_u25A6_/* $VF was: spr▦ */() < this.spr_u2031__u2013_/* $VF was: spr‱– */() && this.spr_u25A6_/* $VF was: spr▦ */() >= 0L) {
         if (i != 0L) {
            long j = this.spr_u2031__u2013_/* $VF was: spr‱– */();
            if (i > 0L) {
               this.spr_u215C__u2501_/* $VF was: spr⅜━ */(j + i);
            }

            if (this.spr_u25A6_/* $VF was: spr▦ */() + i < 0L) {
               throw new sprawja(
                  sprftfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("-`7n*"),
                  sprsvh.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "!\u000e\u0010F\u0017\u0007\u0016\r\u0002\u0007\u0007\u0002U\u0015\u001d\u000f\u0013\u0012U\u0005\u0014\u0013\u0006\u0003\u0006F\u0011\u0007\u0001\u0007U\u0012\u001aF\u0005\u0007\u0006\u0015U\u0015\u0001\u0014\u0010\u0007\u0018F\u0017\u0003\u0012\u000f\u001b\b\u001c\b\u0012HU%\u0014\b\u001b\t\u0001F\u0005\u0014\u001a\u0005\u0010\u0003\u0011H"
                  )
               );
            }

            byte[] abyte1 = new byte[4096];
            boolean flag = true;
            byte[] abyte = abyte1;
            long k = this.spr_u25A6_/* $VF was: spr▦ */();
            int l = (int)sprrgga.spr_u25A6__u2042__uFEFF__u2014_/* $VF was: spr▦⁂﻿— */(abyte1.length, j - k);
            long i1;
            int j1;
            if (i > 0L) {
               i1 = j - l;
               j1 = l;
            } else {
               i1 = k;
               j1 = l;
            }

            while (j1 > 0) {
               this.spr_u25CF__u2501_/* $VF was: spr●━ */(i1);
               if (this.spr_u203C_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, l) != l) {
                  throw new IllegalStateException(
                     sprftfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018z?e;\u007f1z5M&k;x*a1fd(\r`7n*(;z,g,(1k=},m:&~K?f0g*(.z1k;m:&~\\6m~l?|?(3i'(<m~k1z,}.|;lp")
                  );
               }

               this.spr_u25CF__u2501_/* $VF was: spr●━ */(i1 + i);
               this.spr_u203C_.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, l);
               if (i < 0L) {
                  i1 += l;
                  j1 = l = (int)sprrgga.spr_u25A6__u2042__uFEFF__u2014_/* $VF was: spr▦⁂﻿— */(abyte.length, j - i1);
               } else {
                  l = (int)sprrgga.spr_u25A6__u2042__uFEFF__u2014_/* $VF was: spr▦⁂﻿— */(abyte.length, i1 - k);
                  i1 -= l;
                  j1 = l;
               }
            }

            if (i < 0L) {
               this.spr_u215C__u2501_/* $VF was: spr⅜━ */(this.spr_u2031__u2013_/* $VF was: spr‱– */() + i);
            }
         }
      } else {
         throw new IllegalStateException(
            sprsvh.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               " \u0007\u0007\u0018\u0003\u0002\t\u0007\r0\u001e\u0016\u0003\u0005\u0012\u001c\t\u001b\\U%\u0014\b\u001b\t\u0001F\u0005\u0003\u0007\u0000\u001a\u0014\u0018F\u0006\u000e\u001c\u0000\u0001F\u0014\u0015U\u0016\u001a\u0015\u001c\u0012\u001c\t\u001bF\u001c\u0015U\t\u0000\u0012U\t\u0013F\u0006\u0012\u0007\u0003\u0014\u000bU\u0004\u001a\u0013\u001b\u0002\u0006H"
            )
         );
      }
   }

   public void spr_u222F__u2122__uFEFF__u2014_/* $VF was: spr∯™﻿— */() {
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u2031__u00A7__uFEFF__u2014_() {
      tryExitrecoveredValue0: {
try {
         this.spr_u2582__u2122__uFEFF__u2014_();
         
         break tryExitrecoveredValue0;
      } catch (java.lang.Throwable recoveredValue2) {
         super.spr_u2031__u00A7__uFEFF__u2014_();
         throw recoveredValue2;
      }
      }
      super.spr_u2031__u00A7__uFEFF__u2014_();
      return;
   }

   public sprvsea(spreen spreen) {
      this(spreen, false);
   }

   public void spr_u215F__u00A9_/* $VF was: spr⅟© */(byte[] abyte, int i, int j) {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      this.spr_u203C_.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, i, j);
   }

   public void spr_u215C__u2501_/* $VF was: spr⅜━ */(long i) {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      this.spr_u203C_.spr_u215C__u2501_/* $VF was: spr⅜━ */(i + this.spr_u201D_);
   }

   public void spr_u25A1__u00A9_/* $VF was: spr□© */(byte[] abyte) {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      if (abyte == null) {
         throw new sprkyja(sprsvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004\f\u0012\u0010\u0015"));
      }

      this.spr_u203C_.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, abyte.length);
   }

   public long spr_u2509__u2502_/* $VF was: spr┉│ */(long i, int j) {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      sprvsea sprvsea;
      if (j == 0) {
         sprvsea = this;
         this.spr_u203C_.spr_u2509__u2502_/* $VF was: spr┉│ */(i + this.spr_u201D_, j);
      } else {
         sprvsea = this;
         this.spr_u203C_.spr_u2509__u2502_/* $VF was: spr┉│ */(i, j);
      }

      return sprvsea.spr_u25A6_/* $VF was: spr▦ */();
   }

   public boolean spr_u2046__u2502_/* $VF was: spr⁆│ */() {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      return this.spr_u203C_.spr_u2046__u2502_/* $VF was: spr⁆│ */();
   }

   public void spr_u25A8__u251A_/* $VF was: spr▨┚ */(String s, int i) {
      this.spr_u2046__u00A7__uFEFF__u2014_/* $VF was: spr⁆§﻿— */(s, i, this.spr_u2031__u2013_/* $VF was: spr‱– */());
   }

   public int spr_u2501__u00A9_/* $VF was: spr━© */() {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      return this.spr_u203C_.spr_u2501__u00A9_/* $VF was: spr━© */();
   }

   public long spr_u25A6_/* $VF was: spr▦ */() {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      return this.spr_u203C_.spr_u25A6_/* $VF was: spr▦ */() - this.spr_u201D_;
   }

   public void spr_u2155__u00AE__uFEFF__u2014_/* $VF was: spr⅕®﻿— */() {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      this.spr_u203C_.spr_u2509__u2502_/* $VF was: spr┉│ */(this.spr_u201D_, 0);
   }

   public boolean spr_u201D__u2502_/* $VF was: spr”│ */() {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      return this.spr_u203C_.spr_u201D__u2502_/* $VF was: spr”│ */();
   }

   public void spr_u2550__u251A_/* $VF was: spr═┚ */(spreen spreen, int i) {
      this.spr_u2247__u00A7__uFEFF__u2014_/* $VF was: spr≇§﻿— */(spreen, i, this.spr_u2031__u2013_/* $VF was: spr‱– */());
   }

   public void spr_u25CF__u2501_/* $VF was: spr●━ */(long i) {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      this.spr_u203C_.spr_u25CF__u2501_/* $VF was: spr●━ */(i + this.spr_u201D_);
   }

   public void spr_u222D__u00AE_/* $VF was: spr∭® */() {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      this.spr_u203C_.spr_u222D__u00AE_/* $VF was: spr∭® */();
   }

   public void spr_u2102__u00AE__uFEFF__u2014_/* $VF was: sprℂ®﻿— */(spreen spreen) {
   }

   public byte[] spr_u2512__u2328_/* $VF was: spr┒⌨ */() {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      return this.spr_u252E__u2122__uFEFF__u2014_/* $VF was: spr┮™﻿— */(0L, this.spr_u2031__u2013_/* $VF was: spr‱– */());
   }

   public void spr_u322E__u20DE__u2122__uFEFF__u2014_/* $VF was: spr㈮⃞™﻿— */(sprvsea sprvsea, long i) {
      sprpdja sprpdja = new sprpdja(this.spr_u2512__u2328_/* $VF was: spr┒⌨ */());

      try {
         byte[] abyte1 = new byte[4096];
         boolean flag = true;
         byte[] abyte = abyte1;

         while (i > 0L) {
            int j = (int)sprrgga.spr_u25A6__u2042__uFEFF__u2014_/* $VF was: spr▦⁂﻿— */(abyte.length, i);
            if (sprpdja.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, j) != j) {
               String[] astring = new String[3];
               boolean flag1 = true;
               astring[0] = sprftfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("K1x'(1x;z?|7g0(=i0f1|~k1e.d;|;&~K?f0g*(,m?l~");
               astring[1] = sprmija.spr_u2243_/* $VF was: spr≃ */(j);
               astring[2] = sprsvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\u0017\u001f\u0001\u0003\u0006H");
               throw new IllegalStateException(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
            }

            i -= j;
            sprvsea.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, j);
         }
      } finally {
         if (sprpdja != null) {
            sprpdja.dispose();
         }
      }
   }

   public long spr_u2031__u2013_/* $VF was: spr‱– */() {
      this.spr_u2529__u2122__uFEFF__u2014_/* $VF was: spr┩™﻿— */();
      return this.spr_u203C_.spr_u2031__u2013_/* $VF was: spr‱– */() - this.spr_u201D_;
   }

   private void spr_u2582__u2122__uFEFF__u2014_() {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprvsea)(this)).spr_u2031_;
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         ((com.spire.presentation.packages.sprvsea)(this)).spr_u222F__u2122__uFEFF__u2014_();
         tryExitrecoveredValue1: {
   try {
            com.spire.presentation.packages.spreen recoveredValue2 = ((com.spire.presentation.packages.sprvsea)(this)).spr_u203C_;
            ((com.spire.presentation.packages.spreen)(recoveredValue2)).dispose();
            
            break tryExitrecoveredValue1;
         } catch (java.lang.Throwable recoveredValue4) {
            ((com.spire.presentation.packages.sprvsea)(this)).spr_u257D__u2122__uFEFF__u2014_();
            throw recoveredValue4;
         }
         }
         ((com.spire.presentation.packages.sprvsea)(this)).spr_u257D__u2122__uFEFF__u2014_();
         return;
      }
      return;
   }
}
