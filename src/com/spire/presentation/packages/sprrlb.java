package com.spire.presentation.packages;

import java.math.BigInteger;
import java.util.Hashtable;

public abstract class sprrlb {
   public Hashtable spr_u201C_ ;
   public boolean spr_u2018_;
   public sprwtb[] spr_u2020_;
   public static sprwtb[] spr_u2026_;
   public sprwtb spr_u203C_;
   public sprpib spr_u201D_;
   public sprwtb spr_u2031_;

   public boolean spr_uFE3C__u203C_/* $VF was: spr︼‼ */() {
      return this.spr_u203C_ == null || this.spr_u2031_ == null || this.spr_u2020_.length > 0 && this.spr_u2020_[0].spr_u21AE_/* $VF was: spr↮ */();
   }

   @Override
   public int hashCode() {
      sprpib sprpib = this.spr_u00AC__u203C_/* $VF was: spr¬‼ */();
      int i = null == sprpib ? 0 : ~sprpib.hashCode();
      if (!this.spr_uFE3C__u203C_/* $VF was: spr︼‼ */()) {
         sprrlb sprrlb = this.spr_u253D__u203C_/* $VF was: spr┽‼ */();
         int j;
         i = (j = i ^ sprrlb.spr_u2018__u2030_/* $VF was: spr‘‰ */().hashCode() * 17) ^ sprrlb.spr_u253C__u203C_/* $VF was: spr┼‼ */().hashCode() * 257;
      }

      return i;
   }

   @Override
   public String toString() {
      if (this.spr_uFE3C__u203C_/* $VF was: spr︼‼ */()) {
         return sprizda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tL\u0006");
      }

      StringBuffer stringbuffer;
      (stringbuffer = new StringBuffer()).append('(');
      stringbuffer.append(this.spr_u258B__u203B_/* $VF was: spr▋※ */());
      stringbuffer.append(',');
      stringbuffer.append(this.spr_u2524__u203C_/* $VF was: spr┤‼ */());
      int i = 0;

      for (int j = i; j < this.spr_u2020_.length; j = i) {
         stringbuffer.append(',');
         stringbuffer.append(this.spr_u2020_[i++]);
      }

      stringbuffer.append(')');
      return stringbuffer.toString();
   }

   public final sprwtb spr_u2524__u203C_/* $VF was: spr┤‼ */() {
      return this.spr_u2031_;
   }

   public sprwtb[] spr_u2589__u203C_/* $VF was: spr▉‼ */() {
      int i;
      if ((i = this.spr_u2020_.length) == 0) {
         return this.spr_u2020_;
      }

      sprwtb[] asprwtb1 = new sprwtb[i];
      boolean flag = true;
      sprwtb[] asprwtb = asprwtb1;
      System.arraycopy(this.spr_u2020_, 0, asprwtb, 0, i);
      return asprwtb;
   }

   public abstract boolean spr_u00AE__u203C_/* $VF was: spr®‼ */();

   public boolean spr_u2019__u203C_/* $VF was: spr’‼ */() {
      int i;
      return (i = this.spr_u2120__u203B_/* $VF was: spr℠※ */()) == 0 || i == 5 || this.spr_uFE3C__u203C_/* $VF was: spr︼‼ */() || this.spr_u2020_[0].spr_u224C_/* $VF was: spr≌ */();
   }

      public com.spire.presentation.packages.sprrlb spr_u322E__u20DE__u203B_(com.spire.presentation.packages.sprwtb arg0, com.spire.presentation.packages.sprwtb arg1) {
      com.spire.presentation.packages.sprpib recoveredValue0 = ((com.spire.presentation.packages.sprrlb)(this)).spr_u00AC__u203C_();
      com.spire.presentation.packages.sprwtb recoveredValue1 = ((com.spire.presentation.packages.sprrlb)(this)).spr_u258B__u203B_();
      com.spire.presentation.packages.sprwtb recoveredValue2 = ((com.spire.presentation.packages.sprwtb)(recoveredValue1)).spr_u258D__u203B_((com.spire.presentation.packages.sprwtb)(arg0));
      com.spire.presentation.packages.sprwtb recoveredValue3 = ((com.spire.presentation.packages.sprrlb)(this)).spr_u2524__u203C_();
      com.spire.presentation.packages.sprwtb recoveredValue4 = ((com.spire.presentation.packages.sprwtb)(recoveredValue3)).spr_u258D__u203B_((com.spire.presentation.packages.sprwtb)(arg1));
      boolean recoveredValue5 = ((com.spire.presentation.packages.sprrlb)(this)).spr_u2018_;
      com.spire.presentation.packages.sprrlb recoveredValue6 = ((com.spire.presentation.packages.sprpib)(recoveredValue0)).spr_u2547__u203C_((com.spire.presentation.packages.sprwtb)(recoveredValue2), (com.spire.presentation.packages.sprwtb)(recoveredValue4), (boolean)(recoveredValue5));
      return (com.spire.presentation.packages.sprrlb)(recoveredValue6);
   }


   public static sprwtb[] spr_u2583__u203C_/* $VF was: spr▃‼ */(sprpib sprpib) {
      int i = null == sprpib ? 0 : sprpib.spr_u257C__u203C_/* $VF was: spr╼‼ */();
      switch (i) {
         case 0:
         case 5:

            return spr_u2026_;
         default:
            sprwtb sprwtb = sprpib.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(sprpb.spr_u2020_);
            switch (i) {
               case 1:
               case 2:
               case 6:

                  sprwtb[] asprwtb1 = new sprwtb[1];
                  boolean flag1 = true;
                  asprwtb1[0] = sprwtb;
                  return asprwtb1;
               case 3:
                  sprwtb[] asprwtb = new sprwtb[3];
                  boolean flag = true;
                  asprwtb[0] = sprwtb;
                  asprwtb[1] = sprwtb;
                  asprwtb[2] = sprwtb;
                  return asprwtb;
               case 4:
                  sprwtb[] asprwtb2 = new sprwtb[2];
                  boolean flag2 = true;
                  asprwtb2[0] = sprwtb;
                  asprwtb2[1] = sprpib.spr_u2026__u00A9_/* $VF was: spr…© */();
                  return asprwtb2;
               case 5:
               default:
                  throw new IllegalArgumentException(sprvzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("[mEmAt@#MlAqJj@bZf\u000epWpZfC"));
            }
      }
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else {
         return !(object instanceof sprrlb) ? false : this.spr_u322C__u20DD__u203C_/* $VF was: spr㈬⃝‼ */((sprrlb)object);
      }
   }

      public sprrlb(com.spire.presentation.packages.sprpib arg0, com.spire.presentation.packages.sprwtb arg1, com.spire.presentation.packages.sprwtb arg2, com.spire.presentation.packages.sprwtb[] arg3) {
      super();
      this.spr_u201C_ = null;
      this.spr_u201D_ = arg0;
      this.spr_u203C_ = arg1;
      this.spr_u2031_ = arg2;
      this.spr_u2020_ = arg3;
      return;
   }


   public void spr_u224B__u203C_/* $VF was: spr≋‼ */() {
      if (!this.spr_u2019__u203C_/* $VF was: spr’‼ */()) {
         throw new IllegalStateException(sprizda.spr_u2156__u201C_/* $VF was: spr⅖“ */("r/k.v`l/v`k.\".m2o!n`d/p-"));
      }
   }

   /** @deprecated */
   public sprwtb spr_u3181_() {
      return this.spr_u253D__u203C_/* $VF was: spr┽‼ */().spr_u253C__u203C_/* $VF was: spr┼‼ */();
   }

   public sprwtb spr_u2533__u203C_/* $VF was: spr┳‼ */(int i) {
      return i >= 0 && i < this.spr_u2020_.length ? this.spr_u2020_[i] : null;
   }

   public sprrlb spr_u2529__u203C_/* $VF was: spr┩‼ */(sprwtb sprwtb) {
      return this.spr_uFE3C__u203C_/* $VF was: spr︼‼ */()
         ? this
         : this.spr_u00AC__u203C_/* $VF was: spr¬‼ */()
            .spr_u2046__u203C_/* $VF was: spr⁆‼ */(
               this.spr_u258B__u203B_/* $VF was: spr▋※ */().spr_u258D__u203B_/* $VF was: spr▍※ */(sprwtb),
               this.spr_u2524__u203C_/* $VF was: spr┤‼ */(),
               this.spr_u3004__u203C_/* $VF was: spr〄‼ */(),
               this.spr_u2018_
            );
   }

   public sprrlb spr_u3180__u203C_/* $VF was: sprㆀ‼ */(BigInteger biginteger) {
      return this.spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u25CF__u203C_/* $VF was: spr●‼ */().spr_u253C_/* $VF was: spr┼ */(this, biginteger);
   }

   public sprwtb spr_u25A8__u203B_/* $VF was: spr▨※ */() {
      this.spr_u224B__u203C_/* $VF was: spr≋‼ */();
      return this.spr_u2018__u2030_/* $VF was: spr‘‰ */();
   }

   public sprrlb spr_u2557__u203C_/* $VF was: spr╗‼ */() {
      return this.spr_u2122__u203C_/* $VF was: spr™‼ */(this);
   }

   public final sprwtb spr_u258B__u203B_/* $VF was: spr▋※ */() {
      return this.spr_u203C_;
   }

   public abstract sprrlb spr_u2586__u203B_/* $VF was: spr▆※ */();

   public boolean spr_u2581__u203B_/* $VF was: spr▁※ */() {
      BigInteger biginteger;
      return (biginteger = this.spr_u201D_.spr_u322D__u20DF__u203C_/* $VF was: spr㈭⃟‼ */()) == null
         || biginteger.equals(sprpb.spr_u2020_)
         || !sprunb.spr_u250B__u2030_/* $VF was: spr┋‰ */(this, biginteger).spr_uFE3C__u203C_/* $VF was: spr︼‼ */();
   }

   public sprrlb spr_u2541__u203C_/* $VF was: spr╁‼ */(sprwtb sprwtb) {
      return this.spr_uFE3C__u203C_/* $VF was: spr︼‼ */()
         ? this
         : this.spr_u00AC__u203C_/* $VF was: spr¬‼ */()
            .spr_u2046__u203C_/* $VF was: spr⁆‼ */(
               this.spr_u258B__u203B_/* $VF was: spr▋※ */(),
               this.spr_u2524__u203C_/* $VF was: spr┤‼ */().spr_u258D__u203B_/* $VF was: spr▍※ */(sprwtb),
               this.spr_u3004__u203C_/* $VF was: spr〄‼ */(),
               this.spr_u2018_
            );
   }

   public int spr_u2120__u203B_/* $VF was: spr℠※ */() {
      return null == this.spr_u201D_ ? 0 : this.spr_u201D_.spr_u257C__u203C_/* $VF was: spr╼‼ */();
   }

   public abstract boolean spr_u2507__u203C_/* $VF was: spr┇‼ */();

   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      return this.spr_u2593__u203B_/* $VF was: spr▓※ */(this.spr_u2018_);
   }

   public sprrlb spr_u2122__u203C_/* $VF was: spr™‼ */(sprrlb sprrlb) {
      return this.spr_u2586__u203B_/* $VF was: spr▆※ */().spr_u2500__u203C_/* $VF was: spr─‼ */(sprrlb);
   }

   public sprrlb spr_u25D1__u203B_/* $VF was: spr◑※ */(int i) {
      if (i < 0) {
         throw new IllegalArgumentException(sprvzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("$K$\u000e`Om@lZ#Lf\u000emKdOwGuK"));
      }

      sprrlb sprrlb = this;

      while (--i >= 0) {
         sprrlb = sprrlb.spr_u2586__u203B_/* $VF was: spr▆※ */();
      }

      return sprrlb;
   }

   public sprwtb spr_u253C__u203C_/* $VF was: spr┼‼ */() {
      return this.spr_u2031_;
   }

   public final sprwtb[] spr_u3004__u203C_/* $VF was: spr〄‼ */() {
      return this.spr_u2020_;
   }

   public sprwtb spr_u2578__u203C_/* $VF was: spr╸‼ */() {
      this.spr_u224B__u203C_/* $VF was: spr≋‼ */();
      return this.spr_u253C__u203C_/* $VF was: spr┼‼ */();
   }

   public boolean spr_u2046__u2026_/* $VF was: spr⁆… */() {
      if (this.spr_uFE3C__u203C_/* $VF was: spr︼‼ */()) {
         return true;
      }

      if (this.spr_u00AC__u203C_/* $VF was: spr¬‼ */() != null) {
         if (!this.spr_u2507__u203C_/* $VF was: spr┇‼ */()) {
            return false;
         }

         if (!this.spr_u2581__u203B_/* $VF was: spr▁※ */()) {
            return false;
         }
      }

      return true;
   }

   public abstract sprrlb spr_u2500__u203C_/* $VF was: spr─‼ */(sprrlb sprrlb);

   public abstract sprrlb spr_u250E__u203C_/* $VF was: spr┎‼ */(sprrlb sprrlb);

   public byte[] spr_u2593__u203B_/* $VF was: spr▓※ */(boolean i) {
      if (this.spr_uFE3C__u203C_/* $VF was: spr︼‼ */()) {
         byte[] abyte5 = new byte[1];
         boolean flag1 = true;
         return abyte5;
      } else {
         sprrlb sprrlb;
         byte[] abyte = (sprrlb = this.spr_u253D__u203C_/* $VF was: spr┽‼ */()).spr_u2018__u2030_/* $VF was: spr‘‰ */().spr_u2018_/* $VF was: spr‘ */();
         if (i) {
            byte[] abyte4 = new byte[abyte.length + 1];
            boolean flag = true;
            byte[] abyte3 = abyte4;
            abyte4[0] = (byte)(sprrlb.spr_u00AE__u203C_/* $VF was: spr®‼ */() ? 3 : 2);
            System.arraycopy(abyte, 0, abyte3, 1, abyte.length);
            return abyte3;
         } else {
            byte[] abyte1 = sprrlb.spr_u253C__u203C_/* $VF was: spr┼‼ */().spr_u2018_/* $VF was: spr‘ */();
            byte[] abyte6 = new byte[abyte.length + abyte1.length + 1];
            boolean flag2 = true;
            byte[] abyte2 = abyte6;
            abyte2[0] = 4;
            System.arraycopy(abyte, 0, abyte2, 1, abyte.length);
            System.arraycopy(abyte1, 0, abyte2, abyte.length + 1, abyte1.length);
            return abyte2;
         }
      }
   }

   public sprwtb spr_u2018__u2030_/* $VF was: spr‘‰ */() {
      return this.spr_u203C_;
   }

   static {
      sprwtb[] asprwtb = new sprwtb[0];
      boolean flag = true;
      spr_u2026_ = asprwtb;
   }

   public sprpib spr_u00AC__u203C_/* $VF was: spr¬‼ */() {
      return this.spr_u201D_;
   }

      public sprrlb(com.spire.presentation.packages.sprpib arg0, com.spire.presentation.packages.sprwtb arg1, com.spire.presentation.packages.sprwtb arg2) {
      com.spire.presentation.packages.sprwtb[] recoveredValue0 = com.spire.presentation.packages.sprrlb.spr_u2583__u203C_((com.spire.presentation.packages.sprpib)(arg0));
      this((com.spire.presentation.packages.sprpib)(arg0), (com.spire.presentation.packages.sprwtb)(arg1), (com.spire.presentation.packages.sprwtb)(arg2), (com.spire.presentation.packages.sprwtb[])(recoveredValue0));
      return;
   }


   public abstract sprrlb spr_u00AE__u2030_/* $VF was: spr®‰ */();

   public final sprrlb spr_u2511__u203C_/* $VF was: spr┑‼ */() {
      return this.spr_u253D__u203C_/* $VF was: spr┽‼ */().spr_u2121__u203B_/* $VF was: spr℡※ */();
   }

   public abstract sprrlb spr_u2121__u203B_/* $VF was: spr℡※ */();

   public boolean spr_u2517__u203C_/* $VF was: spr┗‼ */() {
      return this.spr_u2018_;
   }

   public sprrlb spr_u254B__u203C_/* $VF was: spr╋‼ */(sprwtb sprwtb) {
      switch (this.spr_u2120__u203B_/* $VF was: spr℠※ */()) {
         case 1:
         case 6:

            return this.spr_u322E__u20DE__u203B_/* $VF was: spr㈮⃞※ */(sprwtb, sprwtb);
         case 2:
         case 3:
         case 4:
            sprwtb sprwtbx;
            sprwtb sprwtbxx = (sprwtbx = sprwtb.spr_u2584__u2021_/* $VF was: spr▄‡ */()).spr_u258D__u203B_/* $VF was: spr▍※ */(sprwtb);
            return this.spr_u322E__u20DE__u203B_/* $VF was: spr㈮⃞※ */(sprwtbx, sprwtbxx);
         case 5:
         default:
            throw new IllegalStateException(sprizda.spr_u2156__u201C_/* $VF was: spr⅖“ */("l/v`c`r2m*g#v)t%\"#m/p$k.c4g`q9q4g-"));
      }
   }

   /** @deprecated */
   public sprwtb spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() {
      return this.spr_u253D__u203C_/* $VF was: spr┽‼ */().spr_u2018__u2030_/* $VF was: spr‘‰ */();
   }

   public sprrlb spr_u253D__u203C_/* $VF was: spr┽‼ */() {
      if (this.spr_uFE3C__u203C_/* $VF was: spr︼‼ */()) {
         return this;
      }

      switch (this.spr_u2120__u203B_/* $VF was: spr℠※ */()) {
         case 0:
         case 5:

            return this;
         default:
            sprwtb sprwtb;
            return (sprwtb = this.spr_u2533__u203C_/* $VF was: spr┳‼ */(0)).spr_u224C_/* $VF was: spr≌ */()
               ? this
               : this.spr_u254B__u203C_/* $VF was: spr╋‼ */(sprwtb.spr_u233A_/* $VF was: spr⌺ */());
      }
   }

   public boolean spr_u322C__u20DD__u203C_/* $VF was: spr㈬⃝‼ */(sprrlb sprrlb) {
      if (null == sprrlb) {
         return false;
      }

      sprpib sprpibx = this.spr_u00AC__u203C_/* $VF was: spr¬‼ */();
      sprpib sprpibx__local372_14 = sprrlb.spr_u00AC__u203C_/* $VF was: spr¬‼ */();
      boolean flag = null == sprpibx__local372_14;
      boolean flag1 = null == sprpibx__local372_14;
      boolean flag2 = this.spr_uFE3C__u203C_/* $VF was: spr︼‼ */();
      boolean flag3 = sprrlb.spr_uFE3C__u203C_/* $VF was: spr︼‼ */();
      if (!flag2 && !flag3) {
         sprrlb sprrlbx = this;
         sprrlb sprrlbxx = sprrlb;
         sprrlb sprrlbxxx;
         if (flag && flag1) {
            sprrlbxxx = sprrlbx;
         } else if (flag) {
            sprrlbxx = sprrlbxx.spr_u253D__u203C_/* $VF was: spr┽‼ */();
            sprrlbxxx = sprrlbx;
         } else if (flag1) {
            sprrlbxxx = sprrlbx = sprrlbx.spr_u253D__u203C_/* $VF was: spr┽‼ */();
         } else {
            if (!sprpibx__local372_14.spr_u3181__u203C_/* $VF was: sprㆁ‼ */(sprpibx__local372_14)) {
               return false;
            }

            sprrlb[] asprrlb1 = new sprrlb[2];
            boolean flag4 = true;
            asprrlb1[0] = this;
            asprrlb1[1] = sprpibx__local372_14.spr_u2528__u203C_/* $VF was: spr┨‼ */(sprrlbxx);
            sprrlb[] asprrlb = asprrlb1;
            sprpibx__local372_14.spr_u222B__u203C_/* $VF was: spr∫‼ */(asprrlb);
            sprrlbx = asprrlb[0];
            sprrlbxx = asprrlb[1];
            sprrlbxxx = sprrlbx;
         }

         return sprrlbxxx.spr_u2018__u2030_/* $VF was: spr‘‰ */().equals(sprrlbxx.spr_u2018__u2030_/* $VF was: spr‘‰ */())
            && sprrlbx.spr_u253C__u203C_/* $VF was: spr┼‼ */().equals(sprrlbxx.spr_u253C__u203C_/* $VF was: spr┼‼ */());
      } else {
         return flag2 && flag3 && (flag || flag1 || sprpibx__local372_14.spr_u3181__u203C_/* $VF was: sprㆁ‼ */(sprpibx__local372_14));
      }
   }
}
