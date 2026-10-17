package com.spire.presentation.packages;

public class sprdkba {
   private float spr_u00AE_;
   private static spralq spr_u00A9_ = new spralq();
   private float spr_u2019_;
   private int spr_u00B6_;
   private String spr_u201C_ = "";
   private static sprvjja spr_u2018_ = sprvjja.spr_u252C__u232D__uFEFF__u2014_/* $VF was: spr┬⌭﻿— */();
   public float spr_u2020_;
   private float spr_u2026_;
   private sprklja spr_u203C_;
   private sprfzo spr_u201D_;
   private static spralq spr_u2031_ = new spralq();

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201C_;
   }

   public float spr_u252F__u00AC_/* $VF was: spr┯¬ */() {
      return this.spr_u2026_;
   }

   public static sprvjja spr_u254B__u2519_/* $VF was: spr╋┙ */() {
      return spr_u2018_;
   }

   public float spr_u258F__u00AC_/* $VF was: spr▏¬ */() {
      return this.spr_u2019_;
   }

   public void spr_u2243__u2513_/* $VF was: spr≃┓ */(int i) {
      this.spr_u00B6_ = i;
   }

   public boolean spr_u2540__u2527_/* $VF was: spr╀┧ */() {
      return (this.spr_u2156__u00AE_/* $VF was: spr⅖® */() & 8) != 0;
   }

   public sprfzo spr_u2157__u2515_/* $VF was: spr⅗┕ */() {
      return this.spr_u201D_;
   }

   public sprdkba(String s, float f, int i) {
      this.spr_u00B6_ = i;
      this.spr_u2020_ = f;

      sprdkba sprdkba;
      label19: {
         try {
            this.spr_u201D_ = sprigp.spr_u232C__u2527_/* $VF was: spr⌬┧ */().spr_u2018__u251F_/* $VF was: spr‘┟ */(s, i, s);
         } catch (Exception exception) {
            sprdkba = this;
            exception.printStackTrace();
            break label19;
         }

         sprdkba = this;
      }

      sprdkba.spr_u201C_ = s;
      if (this.spr_u201D_.spr_u215A__u251D_/* $VF was: spr⅚┝ */(this.spr_u201D_.spr_u224C__u2524_/* $VF was: spr≌┤ */(), f) < Float.MIN_VALUE) {
         this.spr_u00AE_ = this.spr_u201D_.spr_u2557__u251C_/* $VF was: spr╗├ */(f);
         this.spr_u2026_ = this.spr_u00AE_ * 0.618F;
         this.spr_u2019_ = this.spr_u00AE_ * 0.382F;
      } else {
         this.spr_u00AE_ = this.spr_u201D_.spr_u2557__u251C_/* $VF was: spr╗├ */(f);
         this.spr_u2026_ = this.spr_u201D_.spr_u215A__u251D_/* $VF was: spr⅚┝ */(this.spr_u201D_.spr_u252F__u00AC_/* $VF was: spr┯¬ */(), f);
         this.spr_u2019_ = this.spr_u201D_.spr_u215A__u251D_/* $VF was: spr⅚┝ */(this.spr_u201D_.spr_u258F__u00AC_/* $VF was: spr▏¬ */(), f);
      }
   }

   public sprklja spr_uFE3C__u322D__u20DF_/* $VF was: spr︼㈭⃟ */() {
      sprdkba sprdkba;
      label58: {
         label57:
         if (this.spr_u203C_ == null) {
            try {
               this.spr_u203C_ = new sprklja(this.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), (int)this.spr_u2020_, (this.spr_u2156__u00AE_/* $VF was: spr⅖® */() & 11) + "");
            } catch (Exception exception3) {
               break label57;
            }

            sprdkba = this;
            break label58;
         }

         sprdkba = this;
      }

      label51: {
         label50:
         if (sprdkba.spr_u203C_ == null) {
            try {
               this.spr_u203C_ = new sprklja(this.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), (int)this.spr_u2020_, "0");
            } catch (Exception exception2) {
               break label50;
            }

            sprdkba = this;
            break label51;
         }

         sprdkba = this;
      }

      label44: {
         label43:
         if (sprdkba.spr_u203C_ == null) {
            try {
               this.spr_u203C_ = new sprklja(this.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), (int)this.spr_u2020_, "1");
            } catch (Exception exception1) {
               break label43;
            }

            sprdkba = this;
            break label44;
         }

         sprdkba = this;
      }

      if (sprdkba.spr_u203C_ == null) {
         try {
            this.spr_u203C_ = new sprklja(this.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), (int)this.spr_u2020_, sprncs.spr_u2156__u201C_/* $VF was: spr⅖“ */("e"));
         } catch (Exception exception) {
            this.spr_u203C_ = new sprklja("Arial", (int)this.spr_u2020_, this.spr_u2156__u00AE_/* $VF was: spr⅖® */() + "");
            return this.spr_u203C_;
         }

         return this.spr_u203C_;
      } else {
         return this.spr_u203C_;
      }
   }

   public sprhhp spr_u2440__u322D__u20DF_/* $VF was: spr⑀㈭⃟ */() {
      return new sprhhp((int)this.spr_u2020_, this.spr_u00B6_, this.spr_u2157__u2515_/* $VF was: spr⅗┕ */());
   }

   public int spr_u2156__u00AE_/* $VF was: spr⅖® */() {
      return this.spr_u00B6_;
   }

   public static sprphja spr_u258E__u322D__u20DF_/* $VF was: spr▎㈭⃟ */(String s, sprdkba sprdkba) {
      float a = sprdkba.spr_u2157__u2515_/* $VF was: spr⅗┕ */().spr_u215A__u251D_/* $VF was: spr⅚┝ */(sprdkba.spr_u2157__u2515_/* $VF was: spr⅗┕ */().spr_u224C__u2524_/* $VF was: spr≌┤ */(), sprdkba.spr_u2020_);
      float f1 = sprdkba.spr_u2157__u2515_/* $VF was: spr⅗┕ */().spr_u253D__u00A9_/* $VF was: spr┽© */(s, sprdkba.spr_u2020_);
      return new sprphja(f1, a);
   }

   public boolean spr_u253D__u251C_/* $VF was: spr┽├ */() {
      return (this.spr_u2156__u00AE_/* $VF was: spr⅖® */() & 2) != 0;
   }

   public boolean spr_u2528__u2524_/* $VF was: spr┨┤ */() {
      return (this.spr_u2156__u00AE_/* $VF was: spr⅖® */() & 1) != 0;
   }

   public static sprdkba spr_u3004__u322E__u20DE_/* $VF was: spr〄㈮⃞ */(String s, float f, boolean i, boolean j) {
      int k = 0;
      if (i) {
         k |= 1;
      }

      if (j) {
         k |= 2;
      }

      return spr_u2023__u322D__u20DF_/* $VF was: spr‣㈭⃟ */(s, f, k);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static sprdkba spr_u2023__u322D__u20DF_/* $VF was: spr‣㈭⃟ */(String s, float f, int i) {
      spralq a = spr_u00A9_;
      synchronized (spr_u00A9_) {
         String ax;
         spralq spralqx;
         if ((ax = (String)spr_u00A9_.get(new StringBuilder().insert(0, s).append(i).toString())) != null && ax.length() != 0) {
            s = ax;
            spralqx = a;
         } else {
            sprfzo sprfzo = null;

            try {
               sprfzo = sprigp.spr_u232C__u2527_/* $VF was: spr⌬┧ */().spr_u253C__u251F_/* $VF was: spr┼┟ */(s, i);
            } catch (Exception exception) {
               exception.printStackTrace();
            }

            spr_u00A9_.put(new StringBuilder().insert(0, s).append(i).toString(), sprfzo.spr_u2543__u250E_/* $VF was: spr╃┎ */());
            s = sprfzo.spr_u2543__u250E_/* $VF was: spr╃┎ */();
            spralqx = a;
         }

         // $VF: monitorexit
      }

      int j = spr_u258F__u322E__u20DE_/* $VF was: spr▏㈮⃞ */(s, f, i);
      synchronized (spr_u2031_) {
         sprdkba sprdkba;
         if ((sprdkba = (sprdkba)spr_u2031_.get(j)) == null) {
            sprdkba = new sprdkba(s, f, i);
            spr_u2031_.put(j, sprdkba);
         }

         return sprdkba;
      }
   }

   public float spr_u252F__u2013_/* $VF was: spr┯– */() {
      return this.spr_u2020_;
   }

   public boolean spr_u2242__u00A9_/* $VF was: spr≂© */() {
      return (this.spr_u2156__u00AE_/* $VF was: spr⅖® */() & 4) != 0;
   }

   static {
      spr_u2018_.spr_u25CF__u232D__uFEFF__u2014_/* $VF was: spr●⌭﻿— */(spr_u2018_.spr_u25D0__u2514_/* $VF was: spr◐└ */() | 2048);
   }

   public float spr_u2542__u00AC_/* $VF was: spr╂¬ */() {
      return this.spr_u00AE_;
   }

   public static sprphja spr_u253C__u2122_/* $VF was: spr┼™ */(String s, sprhhp sprhhp) throws Exception {
      sprfzo a = sprhhp.spr_u251E__u2510_/* $VF was: spr┞┐ */();
      float ax = a.spr_u2557__u251C_/* $VF was: spr╗├ */(sprhhp.spr_u00AC__u2519_/* $VF was: spr¬┙ */());
      float f1 = a.spr_u253D__u00A9_/* $VF was: spr┽© */(s, sprhhp.spr_u00AC__u2519_/* $VF was: spr¬┙ */());
      return new sprphja(f1, ax);
   }


    private static  int spr_u258F__u322E__u20DE_(String name, float sizeInPoints, int style) {
        return name.hashCode() ^ Float.floatToIntBits(sizeInPoints) ^ style;
    }
}
