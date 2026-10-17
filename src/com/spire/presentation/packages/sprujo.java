package com.spire.presentation.packages;

import java.io.InputStream;

public class sprujo implements sprxt {
   private byte[] spr_u00A9_;
   private sprszca spr_u2019_;
   private char[] spr_u00B6_;
   private spreen spr_u201C_;
   private byte[] spr_u2018_;
   private static final boolean spr_u2020_ = false;
   private static final boolean spr_u203C_ = false;
   private sprndda spr_u2026_;
   private boolean spr_u201D_;
   private static final int spr_u2031_ = 128;

   public short spr_u2592__u2503_/* $VF was: spr▒┃ */() {
      this.spr_u2536__u2514_/* $VF was: spr┶└ */(2);
      return (short)(this.spr_u00A9_[0] & 0xFF | (this.spr_u00A9_[1] & 255) << 8);
   }

   public long spr_u00AC__u2518_/* $VF was: spr¬┘ */() {
      return this.spr_u232C__u2503_/* $VF was: spr⌬┃ */() & 4294967295L;
   }

   public char[] spr_u2159__u2513_/* $VF was: spr⅙┓ */(int i, sprszca sprszca) {
      if (!spr_u203C_ && sprszca == null) {
         throw new AssertionError();
      }

      sprszca sprszcax = this.spr_u2019_;
      this.spr_u2019_ = sprszca;
      char[] achar = this.spr_u25A7__u2514_/* $VF was: spr▧└ */(i);
      this.spr_u2019_ = sprszcax;
      return achar;
   }

   private int spr_u2023__u2514_/* $VF was: spr‣└ */(char[] output, int offset, int count, int[] consumed) {
      int written = 0;
      consumed[0] = 0;
      while (written < count) {
         this.spr_u2536__u2514_/* $VF was: spr┶└ */(written + 1);
         int value = this.spr_u201C_.spr_u2501__u00A9_/* $VF was: spr━© */();
         if (value == -1) return written;
         this.spr_u00A9_[written++] = (byte)value;
         consumed[0]++;
         int chars = this.spr_u2019_.spr_u2157__u215B_/* $VF was: spr⅗⅛ */(this.spr_u00A9_, 0, written, output, offset + written - 1);
         if (chars > 0) return written;
      }
      return written;
   }

   @Override
   public void dispose() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
   }

   public double spr_u252D__u2514_/* $VF was: spr┭└ */() {
      return Double.longBitsToDouble(this.spr_u2019__u2518_/* $VF was: spr’┘ */());
   }

   public char[] spr_u25A7__u2514_/* $VF was: spr▧└ */(int i) {
      if (i < 0) {
         throw new sprawja(sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("[DMEL\u000bQX\u0018G]XK\u000bLCYE\u0018\u001b"));
      } else if (i == 0) {
         char[] achar2 = new char[0];
         boolean flag = true;
         return achar2;
      } else {
         char[] achar3 = new char[i];
         boolean flag1 = true;
         char[] achar = achar3;
         int j;
         int i1;
         if ((j = this.spr_u2532__u2514_/* $VF was: spr┲└ */(achar, 0, i)) == 0) {
            throw new sprmdja();
         } else if (j != achar.length) {
            achar3 = new char[j];
            flag1 = true;
            char[] achar1 = achar3;
            sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(achar), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(achar1), 0, j);
            return achar1;
         } else {
            return achar;
         }
      }
   }

   public int spr_u2532__u2514_/* $VF was: spr┲└ */(char[] achar, int i, int j) {
      if (this.spr_u201C_ == null) {
         if (this.spr_u201D_) {
            throw new sprofia(
               sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016\u001d:\u0015&\r\u0006\u00115\u00101\u0006"),
               sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("hYEVDL\u000bJNYO\u0018MJDU\u000bY\u000b[GWX]O\u0018iQEYYAy]J\\NJ\u0005")
            );
         } else {
            throw new sprwdda(sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("' \u00061\u00159T=\u0007t\u001d:\u00025\u0018=\u0010"));
         }
      } else {
         if (achar == null) {
            throw new sprkyja(sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z^^M]Y\u0018BK\u000bV^TG"));
         }

         if (i < 0) {
            throw new sprawja(sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\u001a0\u0011,T=\u0007t\u00181\u0007'T \u001c5\u001atD"));
         }

         if (j < 0) {
            throw new sprawja(sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("[DMEL\u000bQX\u0018G]XK\u000bLCYE\u0018\u001b"));
         }

         if (achar.length - i < j) {
            throw new sprquha(sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016!\u00122\u0011&T=\u0007t\u0000;\u001bt\u00079\u00158\u0018"));
         }

         int k = 0;
         int[] aint1 = new int[1];
         boolean flag = true;
         aint1[0] = k;
         int[] aint = aint1;
         int l = this.spr_u2023__u2514_/* $VF was: spr‣└ */(achar, i, j, aint);
         k = aint1[0];
         return l;
      }
   }

   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      if (i && this.spr_u201C_ != null) {
         this.spr_u201C_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      }

      this.spr_u201D_ = true;
      this.spr_u00A9_ = null;
      this.spr_u2019_ = null;
      this.spr_u201C_ = null;
      this.spr_u00B6_ = null;
   }

   public void spr_u2583__u2514_/* $VF was: spr▃└ */(InputStream inputstream) {
      this.spr_u201C_ = spreen.spr_u2591__u2501_/* $VF was: spr░━ */(inputstream);
   }

   public void spr_u2536__u2514_/* $VF was: spr┶└ */(int i) {
      if (i > this.spr_u00A9_.length) {
         throw new sprawja(sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("V^UiA_]X"));
      }

      if (this.spr_u201D_) {
         throw new sprofia(
            sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016\u001d:\u0015&\r\u0006\u00115\u00101\u0006"),
            sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("hYEVDL\u000bJNYO\u0018MJDU\u000bY\u000b[GWX]O\u0018iQEYYAy]J\\NJ\u0005")
         );
      }

      if (this.spr_u201C_ == null) {
         throw new sprwdda(sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("' \u00061\u00159T=\u0007t\u001d:\u00025\u0018=\u0010"));
      }

      int j;
      int l = j = 0;

      while (l < i) {
         int k;
         if ((k = this.spr_u201C_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(this.spr_u00A9_, j, i - j)) == 0) {
            throw new sprmdja();
         }

         l = j += k;
      }
   }

   public int spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) {
      if (this.spr_u201C_ == null) {
         if (this.spr_u201D_) {
            throw new sprofia(
               sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("zBVJJRjNYO]Y"),
               sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("75\u001a:\u001b T&\u00115\u0010t\u0012&\u001b9T5T7\u0018;\u00071\u0010t6=\u001a5\u0006-&1\u00150\u0011&Z")
            );
         } else {
            throw new sprwdda(sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("xLY]JU\u000bQX\u0018BV]YGQO"));
         }
      } else if (abyte == null) {
         throw new sprkyja(sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\u00012\u00121\u0006t\u001d'T:\u00018\u0018"));
      } else if (i < 0) {
         throw new sprawja(sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("QE\\N@\u000bQX\u0018G]XK\u000bLCYE\u0018\u001b"));
      } else if (j < 0) {
         throw new sprawja(sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\u001b!\u001a T=\u0007t\u00181\u0007'T \u001c5\u001atD"));
      } else if (abyte.length - i < j) {
         throw new sprquha(sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("IMM^NJ\u000bQX\u0018_WD\u0018XUJTG"));
      } else {
         return this.spr_u201C_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, i, j);
      }
   }

   public byte spr_u2501__u00A9_/* $VF was: spr━© */() {
      this.spr_u2536__u2514_/* $VF was: spr┶└ */(1);
      return this.spr_u00A9_[0];
   }

   public long spr_u2514__u2514_/* $VF was: spr└└ */() {
      this.spr_u2536__u2514_/* $VF was: spr┶└ */(8);
      long i = this.spr_u00A9_[0] & 0xFF | (this.spr_u00A9_[1] & 255) << 8 | (this.spr_u00A9_[2] & 255) << 16 | (this.spr_u00A9_[3] & 255) << 24;
      return ((this.spr_u00A9_[4] & 0xFF | (this.spr_u00A9_[5] & 255) << 8 | (this.spr_u00A9_[6] & 255) << 16 | (this.spr_u00A9_[7] & 255) << 24) & 4294967295L) << 32
         | i & 4294967295L;
   }

   public int spr_u00A7_/* $VF was: spr§ */() {
      if (this.spr_u00B6_ == null) {
         char[] achar = new char[128];
         boolean flag = true;
         this.spr_u00B6_ = achar;
      }

      return this.spr_u2532__u2514_/* $VF was: spr┲└ */(this.spr_u00B6_, 0, 1) == 0 ? -1 : this.spr_u00B6_[0];
   }

   public byte[] spr_u2046__u2514_/* $VF was: spr⁆└ */(int i) {
      if (this.spr_u201C_ == null) {
         if (this.spr_u201D_) {
            throw new sprofia(
               sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016\u001d:\u0015&\r\u0006\u00115\u00101\u0006"),
               sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("hYEVDL\u000bJNYO\u0018MJDU\u000bY\u000b[GWX]O\u0018iQEYYAy]J\\NJ\u0005")
            );
         } else {
            throw new sprwdda(sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("' \u00061\u00159T=\u0007t\u001d:\u00025\u0018=\u0010"));
         }
      } else {
         if (i < 0) {
            throw new sprawja(sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("[DMEL\u000bQX\u0018G]XK\u000bLCYE\u0018\u001b"));
         }

         byte[] abyte2 = new byte[i];
         boolean flag = true;
         byte[] abyte = abyte2;
         int j;
         int i1;
         int l = j = 0;

         while (true) {
            if (l >= i) {
               i1 = j;
               break;
            }

            int k;
            if ((k = this.spr_u201C_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, j, i - j)) == 0) {
               i1 = j;
               break;
            }

            l = j += k;
         }

         if (i1 != i) {
            abyte2 = new byte[j];
            flag = true;
            byte[] abyte1 = abyte2;
            sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), 0, j);
            return abyte1;
         } else {
            return abyte;
         }
      }
   }

   public boolean spr_u253D__u2514_/* $VF was: spr┽└ */() {
      return this.spr_u2501__u00A9_/* $VF was: spr━© */() != 0;
   }

   public String spr_u251F__u2446_/* $VF was: spr┟⑆ */() {
      int i;
      if ((i = this.spr_u257D__u2514_/* $VF was: spr╽└ */()) < 0) {
         throw new sprwdda(
            sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d\u001a\"\u00158\u001d0T6\u001d:\u0015&\rt\u0012=\u00181T|\u0007 \u0006=\u001a3T8\u0011:ThTd]")
         );
      }

      if (i == 0) {
         return sprraia.spr_u201D_;
      }

      if (this.spr_u2018_ == null) {
         char[] achar = new char[this.spr_u2019_.spr_u21A1__u215B_/* $VF was: spr↡⅛ */(128)];
         boolean flag1 = true;
         this.spr_u00B6_ = achar;
         byte[] abyte = new byte[128];
         boolean flag = true;
         this.spr_u2018_ = abyte;
      }

      sprghha sprghha = null;

      do {
         int j = Math.min(128, i);
         int k;
         if ((k = this.spr_u201C_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(this.spr_u2018_, 0, j)) == 0) {
            throw new sprmdja();
         }

         int l = this.spr_u2026_.spr_u2157__u215B_/* $VF was: spr⅗⅛ */(this.spr_u2018_, 0, k, this.spr_u00B6_, 0);
         if (sprghha == null && j == i) {
            return sprraia.spr_u3027__u21C6__uFEFF__u2014_/* $VF was: spr〧⇆﻿— */(this.spr_u00B6_, 0, l);
         }

         if (sprghha == null) {
            sprghha = new sprghha(i);
         }

         sprghha.spr_u254B__u21C7__uFEFF__u2014_/* $VF was: spr╋⇇﻿— */(this.spr_u00B6_, 0, l);
         i -= j;
      } while (i > 0);

      return sprghha.toString();
   }

   public byte spr_u253B__u2514_/* $VF was: spr┻└ */() {
      this.spr_u2536__u2514_/* $VF was: spr┶└ */(1);
      return this.spr_u00A9_[0];
   }

   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
      this.spr_u201D_ = true;
   }

   public int spr_u201C__u2514_/* $VF was: spr“└ */() {
      this.spr_u2536__u2514_/* $VF was: spr┶└ */(2);
      return this.spr_u00A9_[0] & 0xFF | (this.spr_u00A9_[1] & 0xFF) << 8;
   }

   public int spr_u257D__u2514_/* $VF was: spr╽└ */() {
      int i = 0;
      byte b0 = 0;
      int j;
      int k = j = 0;

      while (true) {
         if (k >= 5) {
            k = j;
            break;
         }

         byte b1 = this.spr_u2501__u00A9_/* $VF was: spr━© */();
         int l = b1 & 255 & 127;
         byte b2 = b0;
         b0 += 7;
         i |= l << b2;
         if ((b1 & 255 & 128) == 0) {
            k = j;
            break;
         }

         k = ++j;
      }

      if (k < 5) {
         return i;
      } else {
         throw new sprrpha(
            sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "lDW\u000bUJVR\u0018IA_]X\u0018BV\u000bOCY_\u0018XPDMG\\\u000bPJNN\u0018I]NV\u000bY\u000b\u000f\u000bZBL\u000b]E[D\\N\\\u000bqEL\u0018\n\u0005"
            )
         );
      }
   }

   public char spr_u257E__u2514_/* $VF was: spr╾└ */() {
      char[] achar = this.spr_u25A7__u2514_/* $VF was: spr▧└ */(1);
      if (!spr_u203C_ && achar.length != 1) {
         throw new AssertionError();
      } else {
         return achar[0];
      }
   }

   public sprujo(spreen spreen, sprszca sprszca) {
      if (spreen == null || sprszca == null) {
         throw new sprkyja(
            sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u001d\u001a$\u0001 T;\u0006t1:\u0017;\u0010=\u001a3T=\u0007t\u0015t\u001a!\u00188T&\u00112\u0011&\u0011:\u00171Z"
            )
         );
      }

      if (!spreen.spr_u251D__u2502_/* $VF was: spr┝│ */()) {
         throw new sprquha(sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fPN\u0018XLY]JU\u000b\\D]XV\fL\u000bK^H[WYL\u000bJNYOQE_\u0005"));
      }

      this.spr_u201C_ = spreen;
      this.spr_u2019_ = sprszca;
      this.spr_u2026_ = sprszca.spr_u25A9__u215B_/* $VF was: spr▩⅛ */();
      byte[] abyte = new byte[Math.max(16, sprszca.spr_u21A1__u215B_/* $VF was: spr↡⅛ */(1))];
      boolean flag = true;
      this.spr_u00A9_ = abyte;
   }

   public float spr_u2591__u2514_/* $VF was: spr░└ */() {
      return Float.intBitsToFloat(this.spr_u232C__u2503_/* $VF was: spr⌬┃ */());
   }

   public sprxrja spr_u2031__u2514_/* $VF was: spr‱└ */() {
      this.spr_u2536__u2514_/* $VF was: spr┶└ */(16);
      int i = this.spr_u00A9_[0] & 255 | (this.spr_u00A9_[1] & 255) << 8 | (this.spr_u00A9_[2] & 255) << 16 | (this.spr_u00A9_[3] & 255) << 24;
      int j = this.spr_u00A9_[4] & 255 | (this.spr_u00A9_[5] & 255) << 8 | (this.spr_u00A9_[6] & 255) << 16 | (this.spr_u00A9_[7] & 255) << 24;
      int k = this.spr_u00A9_[8] & 255 | (this.spr_u00A9_[9] & 255) << 8 | (this.spr_u00A9_[10] & 255) << 16 | (this.spr_u00A9_[11] & 255) << 24;
      int l = this.spr_u00A9_[12] & 255 | (this.spr_u00A9_[13] & 255) << 8 | (this.spr_u00A9_[14] & 255) << 16 | (this.spr_u00A9_[15] & 255) << 24;
      int[] aint1 = new int[4];
      boolean flag = true;
      aint1[0] = i;
      aint1[1] = j;
      aint1[2] = k;
      aint1[3] = l;
      int[] aint = aint1;
      return new sprxrja(aint);
   }

   public int spr_u2247__u2514_/* $VF was: spr≇└ */() {
      if (this.spr_u201C_ == null) {
         if (this.spr_u201D_) {
            throw new sprofia(
               sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016\u001d:\u0015&\r\u0006\u00115\u00101\u0006"),
               sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("hYEVDL\u000bJNYO\u0018MJDU\u000bY\u000b[GWX]O\u0018iQEYYAy]J\\NJ\u0005")
            );
         } else {
            throw new sprwdda(sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("' \u00061\u00159T=\u0007t\u001d:\u00025\u0018=\u0010"));
         }
      } else {
         if (!this.spr_u201C_.spr_u2046__u2502_/* $VF was: spr⁆│ */()) {
            return -1;
         }

         char[] achar = new char[1];
         boolean flag = true;
         int i = 0;
         int[] aint1 = new int[1];
         flag = true;
         aint1[0] = i;
         int[] aint = aint1;
         int j = this.spr_u2023__u2514_/* $VF was: spr‣└ */(achar, 0, 1, aint);
         i = aint1[0];
         this.spr_u201C_.spr_u25CF__u2501_/* $VF was: spr●━ */(this.spr_u201C_.spr_u25A6_/* $VF was: spr▦ */() - i);
         return j == 0 ? -1 : achar[0];
      }
   }

   public int spr_u232C__u2503_/* $VF was: spr⌬┃ */() {
      this.spr_u2536__u2514_/* $VF was: spr┶└ */(4);
      return this.spr_u00A9_[0] & 0xFF | (this.spr_u00A9_[1] & 0xFF) << 8 | (this.spr_u00A9_[2] & 0xFF) << 16 | (this.spr_u00A9_[3] & 0xFF) << 24;
   }

   public long spr_u2019__u2518_/* $VF was: spr’┘ */() {
      long i = this.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
      return this.spr_u00AC__u2518_/* $VF was: spr¬┘ */() << 32 | i;
   }

   public sprujo(spreen spreen) {
      this(spreen, sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */());
   }

   public spreen spr_u251A__u250B_/* $VF was: spr┚┋ */() {
      return this.spr_u201C_;
   }
}
