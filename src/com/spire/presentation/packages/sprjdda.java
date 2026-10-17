package com.spire.presentation.packages;

public class sprjdda {
   private sprokd spr_u203C_;
   private sprxdd spr_u201D_;
   private boolean spr_u2031_ = false;

   public void spr_u2504_/* $VF was: spr┄ */() {
      if (!this.spr_u2031_) {
         this.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
      } else {
         this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
      }
   }

   public int spr_u2507_/* $VF was: spr┇ */() {
      if (!this.spr_u2031_) {
         throw new IllegalStateException();
      } else {
         return this.spr_u203C_.spr_u2507_/* $VF was: spr┇ */();
      }
   }

   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      if (!this.spr_u2031_) {
         return this.spr_u201D_.spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(i);
      } else {
         throw new IllegalStateException();
      }
   }

   public sprh spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      if (!this.spr_u2031_) {
         throw new IllegalStateException();
      } else {
         return this.spr_u203C_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */();
      }
   }

   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws sprjkd, IllegalStateException, sprpjd {
      if (!this.spr_u2031_) {
         return this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte, i);
      } else {
         throw new IllegalStateException();
      }
   }

   public int spr_u2501__u21A0_/* $VF was: spr━↠ */() {
      if (!this.spr_u2031_) {
         throw new IllegalStateException();
      } else {
         return this.spr_u203C_.spr_u2501__u21A0_/* $VF was: spr━↠ */();
      }
   }

   public byte[] spr_u2019__u21A0_/* $VF was: spr’↠ */(byte i) {
      if (!this.spr_u2031_) {
         int j;
         byte[] abyte2;
         if ((j = this.spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(1)) > 0) {
            abyte2 = new byte[j];
            boolean flag1 = true;
         } else {
            abyte2 = null;
         }

         byte[] abyte = abyte2;
         int k = this.spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */((byte)i, abyte, 0);
         if (j > 0 && k < j) {
            abyte2 = new byte[k];
            boolean flag = true;
            byte[] abyte1 = abyte2;
            System.arraycopy(abyte, 0, abyte1, 0, k);
            abyte = abyte1;
         }

         return abyte;
      } else {
         this.spr_u203C_.spr_u2019__u21A0_/* $VF was: spr’↠ */((byte)i);
         return null;
      }
   }

   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      if (!this.spr_u2031_) {
         this.spr_u201D_.spr_u2510_/* $VF was: spr┐ */((boolean)i, sprt);
      } else {
         this.spr_u203C_.spr_u2510_/* $VF was: spr┐ */((boolean)i, sprt);
      }
   }

   public byte[] spr_u2520__u21A1_/* $VF was: spr┠↡ */(byte[] abyte, int i, int j) {
      if (!this.spr_u2031_) {
         if (abyte == null) {
            throw new sprkyja(sprunfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rZ\u0014A\u0010"));
         }

         if (j < 1) {
            return null;
         }

         int k;
         byte[] abyte3;
         if ((k = this.spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(j)) > 0) {
            abyte3 = new byte[k];
            boolean flag1 = true;
         } else {
            abyte3 = null;
         }

         byte[] abyte1 = abyte3;
         int l = this.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, abyte1, 0);
         if (k > 0 && l < k) {
            abyte3 = new byte[l];
            boolean flag = true;
            byte[] abyte2 = abyte3;
            System.arraycopy(abyte1, 0, abyte2, 0, l);
            abyte1 = abyte2;
         }

         return abyte1;
      } else {
         this.spr_u203C_.spr_u2520__u21A1_/* $VF was: spr┠↡ */(abyte, i, j);
         return null;
      }
   }

   public byte[] spr_u2543__u2013_/* $VF was: spr╃– */(byte[] abyte, int i, int j) throws sprpjd {
      if (!this.spr_u2031_) {
         if (abyte == null) {
            throw new sprkyja(sprsso.spr_u2156__u201C_/* $VF was: spr⅖“ */("W.N5J"));
         }

         int k = this.spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(j);
         byte[] abyte3 = new byte[0];
         boolean flag = true;
         byte[] abyte1 = abyte3;
         if (k > 0) {
            abyte3 = new byte[k];
            flag = true;
            abyte1 = abyte3;
            int l = j > 0 ? this.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, abyte1, 0) : 0;
            if ((l = l + this.spr_u257E_/* $VF was: spr╾ */(abyte1, l)) < abyte1.length) {
               abyte3 = new byte[l];
               flag = true;
               byte[] abyte2 = abyte3;
               System.arraycopy(abyte1, 0, abyte2, 0, l);
               abyte1 = abyte2;
            }
         } else {
            this.spr_u2504_/* $VF was: spr┄ */();
         }

         return abyte1;
      } else {
         this.spr_u2520__u21A1_/* $VF was: spr┠↡ */(abyte, i, j);
         return this.spr_u253F__u2046_/* $VF was: spr┿⁆ */();
      }
   }

   public sprjdda(Object object) {
      if (object instanceof sprxdd) {
         this.spr_u201D_ = (sprxdd)object;
      } else if (object instanceof sprokd) {
         this.spr_u203C_ = (sprokd)object;
         this.spr_u2031_ = true;
      } else {
         throw new IllegalArgumentException();
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 3 ^ 5;
      int k1 = 2 << 3;
      int l1 = (2 ^ 5) << 4 ^ 3;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprjkd, IllegalStateException {
      if (!this.spr_u2031_) {
         return this.spr_u201D_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, abyte1, k);
      } else {
         throw new IllegalStateException();
      }
   }

   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) throws sprjkd, IllegalStateException {
      if (!this.spr_u2031_) {
         return this.spr_u201D_.spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */((byte)i, abyte, j);
      } else {
         throw new IllegalStateException();
      }
   }

   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      if (!this.spr_u2031_) {
         return this.spr_u201D_.spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(i);
      } else {
         throw new IllegalStateException();
      }
   }

   public int spr_u257C_/* $VF was: spr╼ */() {
      if (!this.spr_u2031_) {
         return this.spr_u201D_.spr_u257C_/* $VF was: spr╼ */();
      } else {
         throw new IllegalStateException();
      }
   }

   public int spr_u2502_/* $VF was: spr│ */() {
      if (!this.spr_u2031_) {
         throw new IllegalStateException();
      } else {
         return this.spr_u203C_.spr_u2502_/* $VF was: spr│ */();
      }
   }

   public byte[] spr_u253F__u2046_/* $VF was: spr┿⁆ */() {
      if (!this.spr_u2031_) {
         byte[] abyte2 = new byte[0];
         boolean flag = true;
         byte[] abyte = abyte2;
         int i;
         if ((i = this.spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(0)) > 0) {
            abyte2 = new byte[i];
            flag = true;
            abyte = abyte2;
            int j = 0;

            try {
               j = this.spr_u257E_/* $VF was: spr╾ */(abyte, 0);
            } catch (sprpjd sprpjdx) {
               throw new sprlcia(sprpjdx.getMessage());
            }

            if (j < abyte.length) {
               abyte2 = new byte[j];
               flag = true;
               byte[] abyte1 = abyte2;
               System.arraycopy(abyte, 0, abyte1, 0, j);
               abyte = abyte1;
            }
         } else {
            this.spr_u2504_/* $VF was: spr┄ */();
         }

         return abyte;
      } else {
         try {
            return this.spr_u203C_.spr_u253F__u2046_/* $VF was: spr┿⁆ */();
         } catch (sprpjd sprpjd) {
            throw new sprlcia(sprpjd.getMessage());
         }
      }
   }
}
