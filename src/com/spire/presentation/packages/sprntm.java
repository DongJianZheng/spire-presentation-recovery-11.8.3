package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbho;
import com.spire.presentation.packages.sprcen;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprfnm;
import com.spire.presentation.packages.sprfvg;
import com.spire.presentation.packages.sprgom;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprnvm;
import com.spire.presentation.packages.sproug;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprrvm;
import com.spire.presentation.packages.sprszm;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.sprycn;
import com.spire.presentation.packages.sprzyfa;
import java.math.BigInteger;
import java.util.Enumeration;

public class sprntm extends sprfnm {
   private BigInteger spr_u00A7_;
   private static final int spr_u2046_ = 1;
   private int spr_u2122_;
   private static final int spr_u2021_ = 4;
   private static final int spr_u2022_ = 16;
   private BigInteger spr_u00AE_;
   private byte[] spr_u00A9_;
   private sprlem spr_u2019_;
   private BigInteger spr_u00B6_;
   private static final int spr_u201C_ = 64;
   private BigInteger spr_u2018_;
   private static final int spr_u2020_ = 8;
   private static final int spr_u2026_ = 2;
   private byte[] spr_u203C_;
   private static final int spr_u201D_ = 32;
   private BigInteger spr_u2031_;

   public BigInteger spr_u250C__u21C7_/* $VF was: spr┌⇇ */() {
      return (this.spr_u2122_ & 64) != 0 ? this.spr_u00AE_ : null;
   }

   public BigInteger spr_u322B__u20E1__u21C7_/* $VF was: spr㈫⃡⇇ */() {
      return (this.spr_u2122_ & 2) != 0 ? this.spr_u2018_ : null;
   }

   public BigInteger spr_u2539__u21C6_/* $VF was: spr┹⇆ */() {
      return (this.spr_u2122_ & 4) != 0 ? this.spr_u00B6_ : null;
   }

   public BigInteger spr_u2510__u21C6_/* $VF was: spr┐⇆ */() {
      return (this.spr_u2122_ & 16) != 0 ? this.spr_u2031_ : null;
   }

   public byte[] spr_u2555__u21C7_/* $VF was: spr╕⇇ */() {
      return (this.spr_u2122_ & 8) != 0 ? sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u203C_) : null;
   }

   public sprntm(
      sprlem sprlem, BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, byte[] abyte, BigInteger biginteger3, byte[] abyte1, int i
   ) {
      this.spr_u2019_ = sprlem;
      this.spr_u25A1__u21C7_/* $VF was: spr□⇇ */(biginteger);
      this.spr_u253D__u21C6_/* $VF was: spr┽⇆ */(biginteger1);
      this.spr_u2527__u21C7_/* $VF was: spr┧⇇ */(biginteger2);
      this.spr_u25A5__u2500_/* $VF was: spr▥─ */(new sprfvg(abyte));
      this.spr_u2535__u21C6_/* $VF was: spr┵⇆ */(biginteger3);
      this.spr_u2534__u2501_/* $VF was: spr┴━ */(new sprfvg(abyte1));
      this.spr_u2522__u21C6_/* $VF was: spr┢⇆ */(BigInteger.valueOf(i));
   }

   public sprrvm spr_u2503__u2501_/* $VF was: spr┃━ */(sprlem sprlem, boolean i) {
      sprrvm sprrvm = new sprrvm(8);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprlem);
      if (!i) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprgom(1, this.spr_u25A4__u21C7_/* $VF was: spr▤⇇ */()));
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprgom(2, this.spr_u322B__u20E1__u21C7_/* $VF was: spr㈫⃡⇇ */()));
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprgom(3, this.spr_u2539__u21C6_/* $VF was: spr┹⇆ */()));
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(false, 4, new sprfvg(this.spr_u2555__u21C7_/* $VF was: spr╕⇇ */())));
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprgom(5, this.spr_u2510__u21C6_/* $VF was: spr┐⇆ */()));
      }

      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(false, 6, new sprfvg(this.spr_u2022__u21C6_/* $VF was: spr•⇆ */())));
      if (!i) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprgom(7, this.spr_u250C__u21C7_/* $VF was: spr┌⇇ */()));
      }

      return sprrvm;
   }

   public boolean spr_u2120__u21C7_/* $VF was: spr℠⇇ */() {
      return this.spr_u00A7_ != null;
   }

   public sprntm(sprszm sprszm) throws IllegalArgumentException {
      Enumeration enumeration;
      this.spr_u2019_ = sprlem.spr_u2531__u201C_/* $VF was: spr┱“ */((enumeration = sprszm.spr_u2532__u222B_/* $VF was: spr┲∫ */()).nextElement());
      this.spr_u2122_ = 0;

      while (enumeration.hasMoreElements()) {
         Object object;
         if (!((object = enumeration.nextElement()) instanceof sprnvm)) {
            throw new IllegalArgumentException(sprbho.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016Q(Q,H-\u001f\f])Z Kcv'Z-K*Y*Z1\u001e"));
         }

         sprnvm sprnvm;
         switch ((sprnvm = (sprnvm)object).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */()) {
            case 1:

               this.spr_u25A1__u21C7_/* $VF was: spr□⇇ */(sprgom.spr_u2531__u201C_/* $VF was: spr┱“ */(sprnvm).spr_u2540_/* $VF was: spr╀ */());
               break;
            case 2:
               this.spr_u253D__u21C6_/* $VF was: spr┽⇆ */(sprgom.spr_u2531__u201C_/* $VF was: spr┱“ */(sprnvm).spr_u2540_/* $VF was: spr╀ */());
               break;
            case 3:
               this.spr_u2527__u21C7_/* $VF was: spr┧⇇ */(sprgom.spr_u2531__u201C_/* $VF was: spr┱“ */(sprnvm).spr_u2540_/* $VF was: spr╀ */());
               break;
            case 4:
               this.spr_u25A5__u2500_/* $VF was: spr▥─ */(sproug.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, false));
               break;
            case 5:
               this.spr_u2535__u21C6_/* $VF was: spr┵⇆ */(sprgom.spr_u2531__u201C_/* $VF was: spr┱“ */(sprnvm).spr_u2540_/* $VF was: spr╀ */());
               break;
            case 6:
               this.spr_u2534__u2501_/* $VF was: spr┴━ */(sproug.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, false));
               break;
            case 7:
               this.spr_u2522__u21C6_/* $VF was: spr┢⇆ */(sprgom.spr_u2531__u201C_/* $VF was: spr┱“ */(sprnvm).spr_u2540_/* $VF was: spr╀ */());
               break;
            default:
               this.spr_u2122_ = 0;
               throw new IllegalArgumentException(
                  sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(">1\u00001\u0004(\u0005\u007f$=\u0001:\b+K\u0016\u000f:\u0005+\u00029\u0002:\u0019~")
               );
         }
      }

      if (this.spr_u2122_ != 32 && this.spr_u2122_ != 127) {
         throw new IllegalArgumentException(
            sprzyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u001e\u00073K0\u001b+\u00020\u0005,K2\u001e,\u001f\u007f\t:K:\u0002+\u0003:\u0019\u007f\u001b-\u000e,\u000e1\u001f\u007f\u0004-K>\t,\u000e1\u001f~"
            )
         );
      }
   }

   public BigInteger spr_u25A4__u21C7_/* $VF was: spr▤⇇ */() {
      return (this.spr_u2122_ & 1) != 0 ? this.spr_u00A7_ : null;
   }

   @Override
   public sprlem spr_u2511__u21C6_/* $VF was: spr┑⇆ */() {
      return this.spr_u2019_;
   }

   public sprntm(sprlem sprlem, byte[] abyte) throws IllegalArgumentException {
      this.spr_u2019_ = sprlem;
      this.spr_u2534__u2501_/* $VF was: spr┴━ */(new sprfvg(abyte));
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprcen(this.spr_u2503__u2501_/* $VF was: spr┃━ */(this.spr_u2019_, !this.spr_u2120__u21C7_/* $VF was: spr℠⇇ */()));
   }

   public byte[] spr_u2022__u21C6_/* $VF was: spr•⇆ */() {
      return (this.spr_u2122_ & 32) != 0 ? sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u00A9_) : null;
   }

   private void spr_u2534__u2501_(sproug arg0) throws IllegalArgumentException {
      if ((this.spr_u2122_ & 32) == 0) {
         this.spr_u2122_ |= 32;
         this.spr_u00A9_ = arg0.spr_u222D__u21C6_();
      } else {
         throw new IllegalArgumentException(sprbho.spr_u2156__u201C_("\u0013J!S*\\co,V-Kcfc^/M&^'FcL&K"));
      }
   }

   private /* synthetic */ void spr_u25A1__u21C7_(BigInteger arg0) {
        if ((this.spr_u2122_ & 1) == 0) {
            this.spr_u2122_ |= 1;
            this.spr_u00A7_ = arg0;
            return;
        }
        throw new IllegalArgumentException(sprzyfa.spr_u2156__u201C_((String)"\u000f\u00196\u0006:K\u0012\u0004;\u001e3\u001e,K\u000fK>\u0007-\u000e>\u000f&K,\u000e+"));
    }

   private /* synthetic */ void spr_u253D__u21C6_(BigInteger arg0) throws IllegalArgumentException {
        if ((this.spr_u2122_ & 2) == 0) {
            this.spr_u2122_ |= 2;
            this.spr_u2018_ = arg0;
            return;
        }
        throw new IllegalArgumentException(sprbho.spr_u2156__u201C_((String)"\u0005V1L7\u001f\u0000P&Yc~c^/M&^'FcL&K"));
    }

   private /* synthetic */ void spr_u2527__u21C7_(BigInteger arg0) throws IllegalArgumentException {
        if ((this.spr_u2122_ & 4) == 0) {
            this.spr_u2122_ |= 4;
            this.spr_u00B6_ = arg0;
            return;
        }
        throw new IllegalArgumentException(sprzyfa.spr_u2156__u201C_((String)"\f\u000e<\u00041\u000f\u007f(0\u000e9K\u001dK>\u0007-\u000e>\u000f&K,\u000e+"));
    }

   private /* synthetic */ void spr_u25A5__u2500_(sproug arg0) throws IllegalArgumentException {
        if ((this.spr_u2122_ & 8) == 0) {
            this.spr_u2122_ |= 8;
            this.spr_u203C_ = arg0.spr_u222D__u21C6_();
            return;
        }
        throw new IllegalArgumentException(sprbho.spr_u2156__u201C_((String)"\u0001^0Zco,V-Kcxc^/M&^'FcL&K"));
    }

   private /* synthetic */ void spr_u2535__u21C6_(BigInteger arg0) throws IllegalArgumentException {
        if ((this.spr_u2122_ & 0x10) == 0) {
            this.spr_u2122_ |= 0x10;
            this.spr_u2031_ = arg0;
            return;
        }
        throw new IllegalArgumentException(sprbho.spr_u2156__u201C_((String)"p1[&McP%\u001f!^0ZcO,V-Kcmc^/M&^'FcL&K"));
    }

   private /* synthetic */ void spr_u2522__u21C6_(BigInteger arg0) throws IllegalArgumentException {
        if ((this.spr_u2122_ & 0x40) == 0) {
            this.spr_u2122_ |= 0x40;
            this.spr_u00AE_ = arg0;
            return;
        }
        throw new IllegalArgumentException(sprzyfa.spr_u2156__u201C_((String)"(0\r>\b+\u0004-K\u0019K>\u0007-\u000e>\u000f&K,\u000e+"));
    }
}
