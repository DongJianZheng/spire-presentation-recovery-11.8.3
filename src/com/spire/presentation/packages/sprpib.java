package com.spire.presentation.packages;

import java.math.BigInteger;
import java.util.Hashtable;

public abstract class sprpib {
   public int spr_u00A7_ = 0;
   public static final int spr_u2046_ = 4;
   public static final int spr_u2122_ = 3;
   public sprcb spr_u2021_ = null;
   public static final int spr_u2022_ = 1;
   public static final int spr_u00AE_ = 5;
   public static final int spr_u00A9_ = 6;
   public static final int spr_u2019_ = 0;
   public sprwtb spr_u00B6_;
   public spreb spr_u201C_ = null;
   public static final int spr_u2018_ = 2;
   public sprwtb spr_u2020_;
   public BigInteger spr_u2026_;
   public BigInteger spr_u203C_;
   public sprbb spr_u201D_;
   public static final int spr_u2031_ = 7;

   public sprpib(sprbb sprbb) {
      this.spr_u201D_ = sprbb;
   }

   public abstract sprrlb spr_u250D__u203C_/* $VF was: spr┍‼ */(int i, BigInteger biginteger);

   /** @deprecated */
   public sprrlb spr_u2545__u203C_/* $VF was: spr╅‼ */(BigInteger biginteger, BigInteger biginteger1, boolean i) {
      return this.spr_u2547__u203C_/* $VF was: spr╇‼ */(this.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(biginteger), this.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(biginteger1), (boolean)i);
   }

   public void spr_u2121__u203C_/* $VF was: spr℡‼ */(sprrlb sprrlb) {
      if (null == sprrlb || this != sprrlb.spr_u00AC__u203C_/* $VF was: spr¬‼ */()) {
         throw new IllegalArgumentException(
            sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\r3\u00142\t{]1\b/\t|\u001f9]2\u00122P2\b0\u0011|\u001c2\u0019|\u00122](\u00155\u000e|\u001e)\u000f*\u0018")
         );
      }
   }

   public abstract sprrlb spr_u252D__u203C_/* $VF was: spr┭‼ */();

   public BigInteger spr_u252D__u2013_/* $VF was: spr┭– */() {
      return this.spr_u2026_;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprtb spr_u2550__u203C_/* $VF was: spr═‼ */(sprrlb sprrlb, String s) {
      this.spr_u2121__u203C_/* $VF was: spr℡‼ */(sprrlb);
      sprrlb sprrlbx = sprrlb;
      synchronized (sprrlb) {
         Hashtable hashtable = sprrlb.spr_u201C_;
         sprtb sprtb;
         sprrlb sprrlbxx;
         if (sprrlb.spr_u201C_ == null) {
            sprtb = null;
            sprrlbxx = sprrlbx;
         } else {
            sprtb = (sprtb)hashtable.get(s);
            sprrlbxx = sprrlbx;
         }

         // $VF: monitorexit
         return sprtb;
      }
   }

   public sprwtb spr_u2026__u00A9_/* $VF was: spr…© */() {
      return this.spr_u00B6_;
   }

   public abstract sprwtb spr_u2158__u2042_/* $VF was: spr⅘⁂ */(BigInteger biginteger);

   public sprbb spr_u2580__u2020_/* $VF was: spr▀† */() {
      return this.spr_u201D_;
   }

   public sprcb spr_u257D__u203B_/* $VF was: spr╽※ */() {
      return this.spr_u2021_;
   }

   public synchronized spreb spr_u25CF__u203C_/* $VF was: spr●‼ */() {
      if (this.spr_u201C_ == null) {
         this.spr_u201C_ = this.spr_u251D__u203C_/* $VF was: spr┝‼ */();
      }

      return this.spr_u201C_;
   }

   public sprrlb spr_u2103__u203B_/* $VF was: spr℃※ */(BigInteger biginteger, BigInteger biginteger1) {
      sprrlb sprrlb;
      if (!(sprrlb = this.spr_u2595__u203B_/* $VF was: spr▕※ */(biginteger, biginteger1)).spr_u2046__u2026_/* $VF was: spr⁆… */()) {
         throw new IllegalArgumentException(spratc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\u000f*\u00000\b8A,\u000e5\u000f(A?\u000e3\u00138\b2\u0000(\u0004/"));
      } else {
         return sprrlb;
      }
   }

   @Override
   public boolean equals(Object object) {
      return this == object || object instanceof sprpib && this.spr_u3181__u203C_/* $VF was: sprㆁ‼ */((sprpib)object);
   }

   @Override
   public int hashCode() {
      return this.spr_u2580__u2020_/* $VF was: spr▀† */().hashCode()
         ^ spriwa.spr_u00AE__u2021_/* $VF was: spr®‡ */(this.spr_u2026__u00A9_/* $VF was: spr…© */().spr_u2158__u203C_/* $VF was: spr⅘‼ */().hashCode(), 8)
         ^ spriwa.spr_u00AE__u2021_/* $VF was: spr®‡ */(this.spr_u2512__u00AC_/* $VF was: spr┒¬ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */().hashCode(), 16);
   }

   public boolean spr_u244A__u203C_/* $VF was: spr⑊‼ */(int i) {
      return i == 0;
   }

   public abstract int spr_u2588_/* $VF was: spr█ */();

   public sprrlb spr_u2595__u203B_/* $VF was: spr▕※ */(BigInteger biginteger, BigInteger biginteger1) {
      return this.spr_u2545__u203C_/* $VF was: spr╅‼ */(biginteger, biginteger1, false);
   }

   public spreb spr_u251D__u203C_/* $VF was: spr┝‼ */() {
      return this.spr_u2021_ instanceof sprdb ? new sprgpb(this, (sprdb)this.spr_u2021_) : new spralb();
   }

   public void spr_u222B__u203C_/* $VF was: spr∫‼ */(sprrlb[] asprrlb) {
      this.spr_u258A__u203C_/* $VF was: spr▊‼ */(asprrlb);
      if (this.spr_u257C__u203C_/* $VF was: spr╼‼ */() != 0) {
         sprwtb[] asprwtb1 = new sprwtb[asprrlb.length];
         boolean flag = true;
         sprwtb[] asprwtb = asprwtb1;
         int[] aint1 = new int[asprrlb.length];
         flag = true;
         int[] aint = aint1;
         int i = 0;

         int j;
         for (int l = j = 0; l < asprrlb.length; l = ++j) {
            sprrlb sprrlbx = asprrlb[j];
            if (null != sprrlbx && !sprrlbx.spr_u2019__u203C_/* $VF was: spr’‼ */()) {
               int l1 = i;
               int k1 = i;
               sprwtb sprwtb = sprrlbx.spr_u2533__u203C_/* $VF was: spr┳‼ */(0);
               i++;
               asprwtb[l1] = sprwtb;
               aint[k1] = j;
            }
         }

         if (i != 0) {
            sprunb.spr_u21C7__u2030_/* $VF was: spr⇇‰ */(asprwtb, 0, i);

            for (int i1 = j = 0; i1 < i; i1 = j) {
               int k;
               int j1 = k = aint[j];
               sprrlb sprrlb = asprrlb[k].spr_u254B__u203C_/* $VF was: spr╋‼ */(asprwtb[j]);
               j++;
               asprrlb[j1] = sprrlb;
            }
         }
      }
   }

   public boolean spr_u3181__u203C_/* $VF was: sprㆁ‼ */(sprpib sprpib) {
      return this == sprpib
         || null != sprpib
            && this.spr_u2580__u2020_/* $VF was: spr▀† */().equals(sprpib.spr_u2580__u2020_/* $VF was: spr▀† */())
            && this.spr_u2026__u00A9_/* $VF was: spr…© */().spr_u2158__u203C_/* $VF was: spr⅘‼ */().equals(sprpib.spr_u2026__u00A9_/* $VF was: spr…© */().spr_u2158__u203C_/* $VF was: spr⅘‼ */())
            && this.spr_u2512__u00AC_/* $VF was: spr┒¬ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */().equals(sprpib.spr_u2512__u00AC_/* $VF was: spr┒¬ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */());
   }

   public sprrlb spr_u2528__u203C_/* $VF was: spr┨‼ */(sprrlb sprrlb) {
      if (this == sprrlb.spr_u00AC__u203C_/* $VF was: spr¬‼ */()) {
         return sprrlb;
      }

      if (sprrlb.spr_uFE3C__u203C_/* $VF was: spr︼‼ */()) {
         return this.spr_u252D__u203C_/* $VF was: spr┭‼ */();
      }

      sprrlb = sprrlb.spr_u253D__u203C_/* $VF was: spr┽‼ */();
      return this.spr_u215B__u203B_/* $VF was: spr⅛※ */(
         sprrlb.spr_u2018__u2030_/* $VF was: spr‘‰ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(), sprrlb.spr_u253C__u203C_/* $VF was: spr┼‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */(), sprrlb.spr_u2018_
      );
   }

   public abstract sprrlb spr_u2046__u203C_/* $VF was: spr⁆‼ */(sprwtb sprwtb, sprwtb sprwtb2, sprwtb[] asprwtb, boolean flag);

   public void spr_u258A__u203C_/* $VF was: spr▊‼ */(sprrlb[] asprrlb) {
      if (asprrlb == null) {
         throw new IllegalArgumentException(sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z,\u00125\u0013(\u000e{]?\u001c2\u00133\t|\u001f9]2\b0\u0011"));
      }

      int i;
      for (int j = i = 0; j < asprrlb.length; j = ++i) {
         sprrlb sprrlb = asprrlb[i];
         if (null != sprrlb && this != sprrlb.spr_u00AC__u203C_/* $VF was: spr¬‼ */()) {
            throw new IllegalArgumentException(
               spratc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "F,\u000e5\u000f(\u0012{A9\u000f(\u00135\u0004/A1\u0014/\u0015|\u00039A2\u00140\r|\u000e.A3\u000f|\u00154\b/A?\u0014.\u00179"
               )
            );
         }
      }
   }

   public abstract sprpib spr_u232C__u203C_/* $VF was: spr⌬‼ */();

   /** @deprecated */
   public sprrlb spr_u215B__u203B_/* $VF was: spr⅛※ */(BigInteger biginteger, BigInteger biginteger1, boolean i) {
      sprrlb sprrlb;
      if (!(sprrlb = this.spr_u2545__u203C_/* $VF was: spr╅‼ */(biginteger, biginteger1, (boolean)i)).spr_u2046__u2026_/* $VF was: spr⁆… */()) {
         throw new IllegalArgumentException(sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("42\u000b=\u00115\u0019|\r3\u00142\t|\u001e3\u0012.\u00195\u0013=\t9\u000e"));
      } else {
         return sprrlb;
      }
   }

   public sprsib spr_u2042__u203C_/* $VF was: spr⁂‼ */() {
      return new sprsib(this, this.spr_u00A7_, this.spr_u2021_, this.spr_u201C_);
   }

   public void spr_u257E__u203B_/* $VF was: spr╾※ */(sprrlb sprrlb, String s, sprtb sprtb) {
      this.spr_u2121__u203C_/* $VF was: spr℡‼ */(sprrlb);
      synchronized (sprrlb) {
         Hashtable hashtable = sprrlb.spr_u201C_;
         if (null == hashtable) {
            sprrlb.spr_u201C_ = hashtable = new Hashtable(4);
         }

         hashtable.put(s, sprtb);
      }
   }

   public BigInteger spr_u322D__u20DF__u203C_/* $VF was: spr㈭⃟‼ */() {
      return this.spr_u203C_;
   }

   public sprwtb spr_u2512__u00AC_/* $VF was: spr┒¬ */() {
      return this.spr_u2020_;
   }

   public sprrlb spr_u322B__u20E1__u203C_/* $VF was: spr㈫⃡‼ */(byte[] abyte) {
      sprrlb sprrlb = null;
      int i = (this.spr_u2588_/* $VF was: spr█ */() + 7) / 8;
      byte b0;
      byte b1;
      switch (b0 = abyte[0]) {
         case 0:

            if (abyte.length != 1) {
               throw new IllegalArgumentException(
                  spratc.spr_u2156__u201C_/* $VF was: spr⅖“ */("(2\u00023\u0013.\u0004?\u0015|\r9\u000f;\u00154A:\u000e.A5\u000f:\b2\b(\u0018|\u00042\u00023\u00055\u000f;")
               );
            }

            sprrlb = this.spr_u252D__u203C_/* $VF was: spr┭‼ */();
            b1 = b0;
            break;
         case 1:
         case 5:
         default:
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, spratc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\u000f*\u00000\b8A,\u000e5\u000f(A9\u000f?\u000e8\b2\u0006|Q$"))
                  .append(Integer.toString(b0, 16))
                  .toString()
            );
         case 2:
         case 3:
            if (abyte.length != i + 1) {
               throw new IllegalArgumentException(
                  sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0015\u0013?\u0012.\u000f9\u001e(]0\u00182\u001a(\u0015|\u001b3\u000f|\u001e3\u0010,\u000f9\u000e/\u00188]9\u0013?\u00128\u00142\u001a"
                  )
               );
            }

            int j = b0 & 1;
            BigInteger biginteger4 = sprvpa.spr_u250B__u2021_/* $VF was: spr┋‡ */(abyte, 1, i);
            if (!(sprrlb = this.spr_u250D__u203C_/* $VF was: spr┍‼ */(j, biginteger4)).spr_u2581__u203B_/* $VF was: spr▁※ */()) {
               throw new IllegalArgumentException(spratc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\u000f*\u00000\b8A,\u000e5\u000f("));
            }

            b1 = b0;
            break;
         case 4:
            if (abyte.length != 2 * i + 1) {
               throw new IllegalArgumentException(
                  sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0015\u0013?\u0012.\u000f9\u001e(]0\u00182\u001a(\u0015|\u001b3\u000f|\b2\u001e3\u0010,\u000f9\u000e/\u00188]9\u0013?\u00128\u00142\u001a"
                  )
               );
            }

            BigInteger biginteger2 = sprvpa.spr_u250B__u2021_/* $VF was: spr┋‡ */(abyte, 1, i);
            BigInteger biginteger3 = sprvpa.spr_u250B__u2021_/* $VF was: spr┋‡ */(abyte, 1 + i, i);
            sprrlb = this.spr_u2103__u203B_/* $VF was: spr℃※ */(biginteger2, biginteger3);
            b1 = b0;
            break;
         case 6:
         case 7:
            if (abyte.length != 2 * i + 1) {
               throw new IllegalArgumentException(
                  spratc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "(2\u00023\u0013.\u0004?\u0015|\r9\u000f;\u00154A:\u000e.A4\u0018>\u00135\u0005|\u00042\u00023\u00055\u000f;"
                  )
               );
            }

            BigInteger biginteger = sprvpa.spr_u250B__u2021_/* $VF was: spr┋‡ */(abyte, 1, i);
            BigInteger biginteger1;
            if ((biginteger1 = sprvpa.spr_u250B__u2021_/* $VF was: spr┋‡ */(abyte, 1 + i, i)).testBit(0) != (b0 == 7)) {
               throw new IllegalArgumentException(
                  sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0015\u0013?\u00122\u000e5\u000e(\u00182\t|$|\u001e3\u0012.\u00195\u0013=\t9]5\u0013|\u0015%\u001f.\u00148]9\u0013?\u00128\u00142\u001a"
                  )
               );
            }

            sprrlb = this.spr_u2103__u203B_/* $VF was: spr℃※ */(biginteger, biginteger1);
            b1 = b0;
      }

      if (b1 != 0 && sprrlb.spr_uFE3C__u203C_/* $VF was: spr︼‼ */()) {
         throw new IllegalArgumentException(sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("42\u000b=\u00115\u0019|\u00142\u001b5\u00135\t%]9\u0013?\u00128\u00142\u001a"));
      } else {
         return sprrlb;
      }
   }

   public int spr_u257C__u203C_/* $VF was: spr╼‼ */() {
      return this.spr_u00A7_;
   }

   public static int[] spr_u2580__u203B_/* $VF was: spr▀※ */() {
      int[] aint = new int[8];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 5;
      aint[6] = 6;
      aint[7] = 7;
      return aint;
   }

   public abstract sprrlb spr_u2547__u203C_/* $VF was: spr╇‼ */(sprwtb sprwtb, sprwtb sprwtb2, boolean flag);
}
