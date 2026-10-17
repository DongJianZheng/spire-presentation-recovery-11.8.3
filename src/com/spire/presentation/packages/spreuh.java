package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Hashtable;

public abstract class spreuh {
   public static final sprlsh[] spr_u2018_;
   public sprgxh spr_u2020_;
   public sprlsh[] spr_u2026_;
   public Hashtable spr_u203C_ ;
   public sprlsh spr_u201D_;
   public sprlsh spr_u2031_;

   @Override
   public int hashCode() {
      sprgxh sprgxh = this.spr_u00AC__u203C_/* $VF was: spr¬‼ */();
      int i = null == sprgxh ? 0 : ~sprgxh.hashCode();
      if (!this.spr_uFE3C__u203C_/* $VF was: spr︼‼ */()) {
         spreuh spreuh = this.spr_u253D__u203C_/* $VF was: spr┽‼ */();
         int j;
         i = (j = i ^ spreuh.spr_u2018__u2030_/* $VF was: spr‘‰ */().hashCode() * 17) ^ spreuh.spr_u253C__u203C_/* $VF was: spr┼‼ */().hashCode() * 257;
      }

      return i;
   }

   public final spreuh spr_u2511__u203C_/* $VF was: spr┑‼ */() {
      return this.spr_u253D__u203C_/* $VF was: spr┽‼ */().spr_u2121__u203B_/* $VF was: spr℡※ */();
   }

   @Override
   public String toString() {
      if (this.spr_uFE3C__u203C_/* $VF was: spr︼‼ */()) {
         return sprsmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\u00055");
      }

      StringBuffer stringbuffer;
      (stringbuffer = new StringBuffer()).append('(');
      stringbuffer.append(this.spr_u258B__u203B_/* $VF was: spr▋※ */());
      stringbuffer.append(',');
      stringbuffer.append(this.spr_u2524__u203C_/* $VF was: spr┤‼ */());
      int i = 0;

      for (int j = i; j < this.spr_u2026_.length; j = i) {
         stringbuffer.append(',');
         stringbuffer.append(this.spr_u2026_[i++]);
      }

      stringbuffer.append(')');
      return stringbuffer.toString();
   }

   public spreuh spr_u2507__u233C_/* $VF was: spr┇⌼ */(sprlsh sprlsh) {
      return this.spr_uFE3C__u203C_/* $VF was: spr︼‼ */()
         ? this
         : this.spr_u00AC__u203C_/* $VF was: spr¬‼ */()
            .spr_u2509__u233B_/* $VF was: spr┉⌻ */(
               this.spr_u258B__u203B_/* $VF was: spr▋※ */().spr_u244A__u233C_/* $VF was: spr⑊⌼ */(sprlsh),
               this.spr_u2524__u203C_/* $VF was: spr┤‼ */().spr_u00AE__u2030_/* $VF was: spr®‰ */(),
               this.spr_u3004__u203C_/* $VF was: spr〄‼ */()
            );
   }

   public sprgxh spr_u00AC__u203C_/* $VF was: spr¬‼ */() {
      return this.spr_u2020_;
   }

   public sprlsh spr_u253C__u203C_/* $VF was: spr┼‼ */() {
      return this.spr_u2031_;
   }

   public abstract spreuh spr_u2586__u203B_/* $VF was: spr▆※ */();

   public boolean spr_uFE3C__u203C_/* $VF was: spr︼‼ */() {
      return this.spr_u201D_ == null || this.spr_u2031_ == null || this.spr_u2026_.length > 0 && this.spr_u2026_[0].spr_u21AE_/* $VF was: spr↮ */();
   }

   public spreuh spr_u2514__u233C_/* $VF was: spr└⌼ */(spreuh spreuh) {
      return this.spr_u2586__u203B_/* $VF was: spr▆※ */().spr_u201C__u233C_/* $VF was: spr“⌼ */(spreuh);
   }

   public boolean spr_u2538__u233B_/* $VF was: spr┸⌻ */(boolean i, boolean j) {
      return this.spr_uFE3C__u203C_/* $VF was: spr︼‼ */()
         ? true
         : !((sprath)this.spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u250B__u233C_/* $VF was: spr┋⌼ */(this, "bc_validity", new sprnqh(this, (boolean)i, (boolean)j)))
            .spr_u224B__u233B_/* $VF was: spr≋⌻ */();
   }

   public byte[] spr_u2593__u203B_/* $VF was: spr▓※ */(boolean i) {
      if (this.spr_uFE3C__u203C_/* $VF was: spr︼‼ */()) {
         byte[] abyte5 = new byte[1];
         boolean flag1 = true;
         return abyte5;
      } else {
         spreuh spreuh;
         byte[] abyte = (spreuh = this.spr_u253D__u203C_/* $VF was: spr┽‼ */()).spr_u2018__u2030_/* $VF was: spr‘‰ */().spr_u2018_/* $VF was: spr‘ */();
         if (i) {
            byte[] abyte4 = new byte[abyte.length + 1];
            boolean flag = true;
            byte[] abyte3 = abyte4;
            abyte4[0] = (byte)(spreuh.spr_u00AE__u203C_/* $VF was: spr®‼ */() ? 3 : 2);
            System.arraycopy(abyte, 0, abyte3, 1, abyte.length);
            return abyte3;
         } else {
            byte[] abyte1 = spreuh.spr_u253C__u203C_/* $VF was: spr┼‼ */().spr_u2018_/* $VF was: spr‘ */();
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

   public spreuh spr_u25D1__u203B_/* $VF was: spr◑※ */(int i) {
      if (i < 0) {
         throw new IllegalArgumentException(sprboj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fo\u000f*KkFdG~\bhM*FoOk\\c^o"));
      }

      spreuh spreuh = this;

      while (--i >= 0) {
         spreuh = spreuh.spr_u2586__u203B_/* $VF was: spr▆※ */();
      }

      return spreuh;
   }

   public boolean spr_u2593__u233B_/* $VF was: spr▓⌻ */() {
      return this.spr_u2538__u233B_/* $VF was: spr┸⌻ */(false, false);
   }

   public spreuh spr_u2527__u233B_/* $VF was: spr┧⌻ */(sprlsh sprlsh) {
      return this.spr_uFE3C__u203C_/* $VF was: spr︼‼ */()
         ? this
         : this.spr_u00AC__u203C_/* $VF was: spr¬‼ */()
            .spr_u2509__u233B_/* $VF was: spr┉⌻ */(
               this.spr_u258B__u203B_/* $VF was: spr▋※ */().spr_u244A__u233C_/* $VF was: spr⑊⌼ */(sprlsh), this.spr_u2524__u203C_/* $VF was: spr┤‼ */(), this.spr_u3004__u203C_/* $VF was: spr〄‼ */()
            );
   }

   public sprlsh spr_u2578__u203C_/* $VF was: spr╸‼ */() {
      this.spr_u224B__u203C_/* $VF was: spr≋‼ */();
      return this.spr_u253C__u203C_/* $VF was: spr┼‼ */();
   }

   public abstract boolean spr_u00AE__u203C_/* $VF was: spr®‼ */();

   public final sprlsh spr_u2524__u203C_/* $VF was: spr┤‼ */() {
      return this.spr_u2031_;
   }

   public boolean spr_u2046__u2026_/* $VF was: spr⁆… */() {
      return this.spr_u2538__u233B_/* $VF was: spr┸⌻ */(false, true);
   }

   public sprlsh spr_u2533__u203C_/* $VF was: spr┳‼ */(int i) {
      return i >= 0 && i < this.spr_u2026_.length ? this.spr_u2026_[i] : null;
   }

   public boolean spr_u251D__u233B_/* $VF was: spr┝⌻ */() {
      BigInteger biginteger;
      return sprck.spr_u2031_.equals(this.spr_u2020_.spr_u322D__u20DF__u203C_/* $VF was: spr㈭⃟‼ */())
         ? true
         : (biginteger = this.spr_u2020_.spr_u252D__u2013_/* $VF was: spr┭– */()) == null || sprmvh.spr_u2584__u233B_/* $VF was: spr▄⌻ */(this, biginteger).spr_uFE3C__u203C_/* $VF was: spr︼‼ */();
   }

   public abstract spreuh spr_u2121__u203B_/* $VF was: spr℡※ */();

   public boolean spr_u2019__u203C_/* $VF was: spr’‼ */() {
      int i;
      return (i = this.spr_u2120__u203B_/* $VF was: spr℠※ */()) == 0 || i == 5 || this.spr_uFE3C__u203C_/* $VF was: spr︼‼ */() || this.spr_u2026_[0].spr_u224C_/* $VF was: spr≌ */();
   }

      public com.spire.presentation.packages.spreuh spr_u215F__u233B_(com.spire.presentation.packages.sprlsh arg0, com.spire.presentation.packages.sprlsh arg1) {
      com.spire.presentation.packages.sprgxh recoveredValue0 = ((com.spire.presentation.packages.spreuh)(this)).spr_u00AC__u203C_();
      com.spire.presentation.packages.sprlsh recoveredValue1 = ((com.spire.presentation.packages.spreuh)(this)).spr_u258B__u203B_();
      com.spire.presentation.packages.sprlsh recoveredValue2 = ((com.spire.presentation.packages.sprlsh)(recoveredValue1)).spr_u244A__u233C_((com.spire.presentation.packages.sprlsh)(arg0));
      com.spire.presentation.packages.sprlsh recoveredValue3 = ((com.spire.presentation.packages.spreuh)(this)).spr_u2524__u203C_();
      com.spire.presentation.packages.sprlsh recoveredValue4 = ((com.spire.presentation.packages.sprlsh)(recoveredValue3)).spr_u244A__u233C_((com.spire.presentation.packages.sprlsh)(arg1));
      com.spire.presentation.packages.spreuh recoveredValue5 = ((com.spire.presentation.packages.sprgxh)(recoveredValue0)).spr_u253B__u233B_((com.spire.presentation.packages.sprlsh)(recoveredValue2), (com.spire.presentation.packages.sprlsh)(recoveredValue4));
      return (com.spire.presentation.packages.spreuh)(recoveredValue5);
   }


   public spreuh spr_u2502__u233C_/* $VF was: spr│⌼ */(sprlsh sprlsh) {
      return this.spr_uFE3C__u203C_/* $VF was: spr︼‼ */()
         ? this
         : this.spr_u00AC__u203C_/* $VF was: spr¬‼ */()
            .spr_u2509__u233B_/* $VF was: spr┉⌻ */(
               this.spr_u258B__u203B_/* $VF was: spr▋※ */().spr_u00AE__u2030_/* $VF was: spr®‰ */(),
               this.spr_u2524__u203C_/* $VF was: spr┤‼ */().spr_u244A__u233C_/* $VF was: spr⑊⌼ */(sprlsh),
               this.spr_u3004__u203C_/* $VF was: spr〄‼ */()
            );
   }

   public spreuh spr_u253D__u203C_/* $VF was: spr┽‼ */() {
      if (this.spr_uFE3C__u203C_/* $VF was: spr︼‼ */()) {
         return this;
      }

      switch (this.spr_u2120__u203B_/* $VF was: spr℠※ */()) {
         case 0:
         case 5:

            return this;
         default:
            sprlsh sprlshx;
            if ((sprlshx = this.spr_u2533__u203C_/* $VF was: spr┳‼ */(0)).spr_u224C_/* $VF was: spr≌ */()) {
               return this;
            } else if (null == this.spr_u2020_) {
               throw new IllegalStateException(
                  sprsmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "7.\u0007*\u0010#\u0016/S;\u001c\"\u001d?\u0000k\u001e>\u0000?S)\u0016k\u001a%S*\u0015-\u001a%\u0016k\u0010$\u001c9\u0017\"\u001d*\u0007.\u0000"
                  )
               );
            } else {
               SecureRandom securerandom = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
               sprlsh sprlshx__local218_23 = this.spr_u2020_.spr_u2505__u233C_/* $VF was: spr┅⌼ */(securerandom);
               return this.spr_u253D__u233C_/* $VF was: spr┽⌼ */(sprlshx__local218_23.spr_u244A__u233C_/* $VF was: spr⑊⌼ */(sprlshx__local218_23).spr_u233A_/* $VF was: spr⌺ */().spr_u244A__u233C_/* $VF was: spr⑊⌼ */(sprlshx__local218_23));
            }
      }
   }

   public spreuh spr_u3180__u203C_/* $VF was: sprㆀ‼ */(BigInteger biginteger) {
      return this.spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u25CF__u203C_/* $VF was: spr●‼ */().spr_u2545__u2013_/* $VF was: spr╅– */(this, biginteger);
   }

   public sprlsh spr_u25A8__u203B_/* $VF was: spr▨※ */() {
      this.spr_u224B__u203C_/* $VF was: spr≋‼ */();
      return this.spr_u2018__u2030_/* $VF was: spr‘‰ */();
   }

   public sprlsh spr_u2018__u2030_/* $VF was: spr‘‰ */() {
      return this.spr_u201D_;
   }

   public abstract spreuh spr_u201C__u233C_/* $VF was: spr“⌼ */(spreuh spreuh);

   public spreuh spr_u253D__u233C_/* $VF was: spr┽⌼ */(sprlsh sprlsh) {
      switch (this.spr_u2120__u203B_/* $VF was: spr℠※ */()) {
         case 1:
         case 6:

            return this.spr_u215F__u233B_/* $VF was: spr⅟⌻ */(sprlsh, sprlsh);
         case 2:
         case 3:
         case 4:
            sprlsh sprlshx;
            sprlsh sprlshxx = (sprlshx = sprlsh.spr_u2584__u2021_/* $VF was: spr▄‡ */()).spr_u244A__u233C_/* $VF was: spr⑊⌼ */(sprlsh);
            return this.spr_u215F__u233B_/* $VF was: spr⅟⌻ */(sprlshx, sprlshxx);
         case 5:
         default:
            throw new IllegalStateException(sprboj.spr_u2156__u201C_/* $VF was: spr⅖“ */("Fe\\*I*XxG`Mi\\c^o\biGeZnAdI~M*[s[~Mg"));
      }
   }

   public boolean spr_u250A__u233B_/* $VF was: spr┊⌻ */(spreuh spreuh) {
      if (null == spreuh) {
         return false;
      }

      sprgxh sprgxhx = this.spr_u00AC__u203C_/* $VF was: spr¬‼ */();
      sprgxh sprgxhx__local263_14 = spreuh.spr_u00AC__u203C_/* $VF was: spr¬‼ */();
      boolean flag = null == sprgxhx__local263_14;
      boolean flag1 = null == sprgxhx__local263_14;
      boolean flag2 = this.spr_uFE3C__u203C_/* $VF was: spr︼‼ */();
      boolean flag3 = spreuh.spr_uFE3C__u203C_/* $VF was: spr︼‼ */();
      if (!flag2 && !flag3) {
         spreuh spreuhx = this;
         spreuh spreuhxx = spreuh;
         spreuh spreuhxxx;
         if (flag && flag1) {
            spreuhxxx = spreuhx;
         } else if (flag) {
            spreuhxx = spreuhxx.spr_u253D__u203C_/* $VF was: spr┽‼ */();
            spreuhxxx = spreuhx;
         } else if (flag1) {
            spreuhxxx = spreuhx = spreuhx.spr_u253D__u203C_/* $VF was: spr┽‼ */();
         } else {
            if (!sprgxhx__local263_14.spr_u232C__u233C_/* $VF was: spr⌬⌼ */(sprgxhx__local263_14)) {
               return false;
            }

            spreuh[] aspreuh1 = new spreuh[2];
            boolean flag4 = true;
            aspreuh1[0] = this;
            aspreuh1[1] = sprgxhx__local263_14.spr_u2529__u233C_/* $VF was: spr┩⌼ */(spreuhxx);
            spreuh[] aspreuh = aspreuh1;
            sprgxhx__local263_14.spr_u2120__u233B_/* $VF was: spr℠⌻ */(aspreuh);
            spreuhx = aspreuh[0];
            spreuhxx = aspreuh[1];
            spreuhxxx = spreuhx;
         }

         return spreuhxxx.spr_u2018__u2030_/* $VF was: spr‘‰ */().equals(spreuhxx.spr_u2018__u2030_/* $VF was: spr‘‰ */())
            && spreuhx.spr_u253C__u203C_/* $VF was: spr┼‼ */().equals(spreuhxx.spr_u253C__u203C_/* $VF was: spr┼‼ */());
      } else {
         return flag2 && flag3 && (flag || flag1 || sprgxhx__local263_14.spr_u232C__u233C_/* $VF was: spr⌬⌼ */(sprgxhx__local263_14));
      }
   }

   public spreuh spr_u2557__u203C_/* $VF was: spr╗‼ */() {
      return this.spr_u2514__u233C_/* $VF was: spr└⌼ */(this);
   }

   public spreuh spr_u215C__u233B_/* $VF was: spr⅜⌻ */(sprlsh sprlsh) {
      return this.spr_uFE3C__u203C_/* $VF was: spr︼‼ */()
         ? this
         : this.spr_u00AC__u203C_/* $VF was: spr¬‼ */()
            .spr_u2509__u233B_/* $VF was: spr┉⌻ */(
               this.spr_u258B__u203B_/* $VF was: spr▋※ */(), this.spr_u2524__u203C_/* $VF was: spr┤‼ */().spr_u244A__u233C_/* $VF was: spr⑊⌼ */(sprlsh), this.spr_u3004__u203C_/* $VF was: spr〄‼ */()
            );
   }

   public final sprlsh spr_u258B__u203B_/* $VF was: spr▋※ */() {
      return this.spr_u201D_;
   }

   public void spr_u224B__u203C_/* $VF was: spr≋‼ */() {
      if (!this.spr_u2019__u203C_/* $VF was: spr’‼ */()) {
         throw new IllegalStateException(sprsmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(";\u001c\"\u001d?S%\u001c?S\"\u001dk\u001d$\u0001&\u0012'S-\u001c9\u001e"));
      }
   }

   static {
      sprlsh[] asprlsh = new sprlsh[0];
      boolean flag = true;
      spr_u2018_ = asprlsh;
   }

   public final sprlsh[] spr_u3004__u203C_/* $VF was: spr〄‼ */() {
      return this.spr_u2026_;
   }

   public abstract spreuh spr_u00AE__u2030_/* $VF was: spr®‰ */();

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else {
         return !(object instanceof spreuh) ? false : this.spr_u250A__u233B_/* $VF was: spr┊⌻ */((spreuh)object);
      }
   }

   public abstract spreuh spr_u2579__u233B_/* $VF was: spr╹⌻ */(spreuh spreuh);

   public abstract boolean spr_u2507__u203C_/* $VF was: spr┇‼ */();

   public int spr_u2120__u203B_/* $VF was: spr℠※ */() {
      return null == this.spr_u2020_ ? 0 : this.spr_u2020_.spr_u257C__u203C_/* $VF was: spr╼‼ */();
   }

      public spreuh(com.spire.presentation.packages.sprgxh arg0, com.spire.presentation.packages.sprlsh arg1, com.spire.presentation.packages.sprlsh arg2) {
      com.spire.presentation.packages.sprlsh[] recoveredValue0 = com.spire.presentation.packages.spreuh.spr_u2590__u233B_((com.spire.presentation.packages.sprgxh)(arg0));
      this((com.spire.presentation.packages.sprgxh)(arg0), (com.spire.presentation.packages.sprlsh)(arg1), (com.spire.presentation.packages.sprlsh)(arg2), (com.spire.presentation.packages.sprlsh[])(recoveredValue0));
      return;
   }


   public sprlsh[] spr_u2589__u203C_/* $VF was: spr▉‼ */() {
      int i;
      if ((i = this.spr_u2026_.length) == 0) {
         return spr_u2018_;
      }

      sprlsh[] asprlsh1 = new sprlsh[i];
      boolean flag = true;
      sprlsh[] asprlsh = asprlsh1;
      System.arraycopy(this.spr_u2026_, 0, asprlsh, 0, i);
      return asprlsh;
   }

      public spreuh(com.spire.presentation.packages.sprgxh arg0, com.spire.presentation.packages.sprlsh arg1, com.spire.presentation.packages.sprlsh arg2, com.spire.presentation.packages.sprlsh[] arg3) {
      super();
      this.spr_u203C_ = null;
      this.spr_u2020_ = arg0;
      this.spr_u201D_ = arg1;
      this.spr_u2031_ = arg2;
      this.spr_u2026_ = arg3;
      return;
   }


   public static sprlsh[] spr_u2590__u233B_/* $VF was: spr▐⌻ */(sprgxh sprgxh) {
      int i = null == sprgxh ? 0 : sprgxh.spr_u257C__u203C_/* $VF was: spr╼‼ */();
      switch (i) {
         case 0:
         case 5:

            return spr_u2018_;
         default:
            sprlsh sprlsh = sprgxh.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(sprck.spr_u2031_);
            switch (i) {
               case 1:
               case 2:
               case 6:

                  sprlsh[] asprlsh1 = new sprlsh[1];
                  boolean flag1 = true;
                  asprlsh1[0] = sprlsh;
                  return asprlsh1;
               case 3:
                  sprlsh[] asprlsh = new sprlsh[3];
                  boolean flag = true;
                  asprlsh[0] = sprlsh;
                  asprlsh[1] = sprlsh;
                  asprlsh[2] = sprlsh;
                  return asprlsh;
               case 4:
                  sprlsh[] asprlsh2 = new sprlsh[2];
                  boolean flag2 = true;
                  asprlsh2[0] = sprlsh;
                  asprlsh2[1] = sprgxh.spr_u2026__u00A9_/* $VF was: spr…© */();
                  return asprlsh2;
               case 5:
               default:
                  throw new IllegalArgumentException(sprboj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fFaFe_d\biGeZnAdI~M*[s[~Mg"));
            }
      }
   }
}
