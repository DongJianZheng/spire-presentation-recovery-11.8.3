package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprald {
   public SecureRandom spr_u2021_;
   public BigInteger spr_u2022_;
   public BigInteger spr_u00AE_;
   public BigInteger spr_u00A9_;
   public BigInteger spr_u2019_;
   public BigInteger spr_u00B6_;
   public sprlc spr_u201C_;
   public BigInteger spr_u2018_;
   public BigInteger spr_u2020_;
   public BigInteger spr_u2026_;
   public BigInteger spr_u203C_;
   public BigInteger spr_u201D_;
   public BigInteger spr_u2031_;

   public BigInteger spr_u2580__u06E9_/* $VF was: spr▀۩ */() {
      return sprjnd.spr_u2595__u06E9_/* $VF was: spr▕۩ */(this.spr_u201C_, this.spr_u2022_, this.spr_u2019_, this.spr_u2021_);
   }

   public BigInteger spr_u2517__u06E9_/* $VF was: spr┗۩ */() throws sprvmd {
      if (this.spr_u203C_ != null && this.spr_u2020_ != null && this.spr_u2026_ != null) {
         this.spr_u201D_ = sprjnd.spr_u2158__u06E9_/* $VF was: spr⅘۩ */(this.spr_u201C_, this.spr_u2022_, this.spr_u203C_);
         return this.spr_u201D_;
      } else {
         throw new sprvmd(
            sprjaaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "(\"\u0011 \u0012<\b-\r*A;\u000eo\u0002 \f?\u0014;\u0004o**\u0018uA<\u000e\"\u0004o\u0005.\u0015.A.\u0013*A\"\b<\u0012&\u000f(A)\u0013 \fo\u0015'\u0004o\u0011=\u00049\b \u0014<A \u0011*\u0013.\u0015&\u000e!\u0012oI\u001cM\u0002Pc,}H"
            )
         );
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 2 ^ 5;
      int l1 = 3 << 3 ^ 3 ^ 5;
      int i2 = 5 << 3 ^ 2 ^ 5;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public BigInteger spr_u2446__u21A1_/* $VF was: spr⑆↡ */(BigInteger biginteger) throws sprvmd {
      this.spr_u00AE_ = sprjnd.spr_u2019__u06E9_/* $VF was: spr’۩ */(this.spr_u2022_, biginteger);
      this.spr_u2018_ = sprjnd.spr_u2528__u06E9_/* $VF was: spr┨۩ */(this.spr_u201C_, this.spr_u2022_, this.spr_u00B6_, this.spr_u00AE_);
      this.spr_u203C_ = this.spr_u215A__u06E9_/* $VF was: spr⅚۩ */();
      return this.spr_u203C_;
   }

   public BigInteger spr_u25CD__u06E9_/* $VF was: spr◍۩ */(byte[] abyte, byte[] abyte1, byte[] abyte2) {
      this.spr_u2031_ = sprjnd.spr_u233B__u21A1_/* $VF was: spr⌻↡ */(this.spr_u201C_, this.spr_u2022_, abyte, abyte1, abyte2);
      this.spr_u00A9_ = this.spr_u2580__u06E9_/* $VF was: spr▀۩ */();
      this.spr_u00B6_ = this.spr_u2019_.modPow(this.spr_u00A9_, this.spr_u2022_);
      return this.spr_u00B6_;
   }

   public void spr_u2022__u06E9_/* $VF was: spr•۩ */(BigInteger biginteger, BigInteger biginteger1, sprlc sprlc, SecureRandom securerandom) {
      this.spr_u2022_ = biginteger;
      this.spr_u2019_ = biginteger1;
      this.spr_u201C_ = sprlc;
      this.spr_u2021_ = securerandom;
   }

   public boolean spr_u251E__u06E9_/* $VF was: spr┞۩ */(BigInteger biginteger) throws sprvmd {
      if (this.spr_u00B6_ != null && this.spr_u2020_ != null && this.spr_u203C_ != null) {
         if (sprjnd.spr_u25A5__u06E9_/* $VF was: spr▥۩ */(this.spr_u201C_, this.spr_u2022_, this.spr_u00B6_, this.spr_u2020_, this.spr_u203C_).equals(biginteger)) {
            this.spr_u2026_ = biginteger;
            return true;
         } else {
            return false;
         }
      } else {
         throw new sprvmd(
            sprytf.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "C\u000bz\ty\u0015c\u0004f\u0003*\u0012eFi\tg\u0016\u007f\u0012oFk\bnF|\u0003x\u000fl\u001f*+8\\*\u0015e\u000boFn\u0007~\u0007*\u0007x\u0003*\u000bc\u0015y\u000fd\u0001*\u0000x\tgF~\u000eoFz\u0014o\u0010c\t\u007f\u0015*\tz\u0003x\u0007~\u000fe\byF\"'&+;JYO"
            )
         );
      }
   }

   public BigInteger spr_u222C__u06E9_/* $VF was: spr∬۩ */() throws sprvmd {
      if (this.spr_u00B6_ != null && this.spr_u00AE_ != null && this.spr_u203C_ != null) {
         this.spr_u2020_ = sprjnd.spr_u251B__u21A1_/* $VF was: spr┛↡ */(this.spr_u201C_, this.spr_u2022_, this.spr_u00B6_, this.spr_u00AE_, this.spr_u203C_);
         return this.spr_u2020_;
      } else {
         throw new sprvmd(
            sprjaaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0006\f?\u000e<\u0012&\u0003#\u0004o\u0015 A,\u000e\"\u0011:\u0015*A\u0002PuA<\u000e\"\u0004o\u0005.\u0015.A.\u0013*A\"\b<\u0012&\u000f(A)\u0013 \fo\u0015'\u0004o\u0011=\u00049\b \u0014<A \u0011*\u0013.\u0015&\u000e!\u0012oI\u000eM\rM\u001cH"
            )
         );
      }
   }

   private java.math.BigInteger spr_u215A__u06E9_() {
      com.spire.presentation.packages.sprlc recoveredValue0 = this.spr_u201C_;
      java.math.BigInteger recoveredValue1 = this.spr_u2022_;
      java.math.BigInteger recoveredValue2 = this.spr_u2019_;
      java.math.BigInteger recoveredValue3 = com.spire.presentation.packages.sprjnd.spr_u2447__u06E9_((com.spire.presentation.packages.sprlc)(recoveredValue0), (java.math.BigInteger)(recoveredValue1), (java.math.BigInteger)(recoveredValue2));
      java.math.BigInteger recoveredValue4 = recoveredValue3;
      java.math.BigInteger recoveredValue5 = this.spr_u2018_;
      java.math.BigInteger recoveredValue6 = this.spr_u2031_;
      java.math.BigInteger recoveredValue7 = ((java.math.BigInteger)(recoveredValue5)).multiply((java.math.BigInteger)(recoveredValue6));
      java.math.BigInteger recoveredValue8 = this.spr_u00A9_;
      java.math.BigInteger recoveredValue9 = ((java.math.BigInteger)(recoveredValue7)).add((java.math.BigInteger)(recoveredValue8));
      java.math.BigInteger recoveredValue10 = recoveredValue9;
      java.math.BigInteger recoveredValue11 = this.spr_u2019_;
      java.math.BigInteger recoveredValue12 = this.spr_u2031_;
      java.math.BigInteger recoveredValue13 = this.spr_u2022_;
      java.math.BigInteger recoveredValue14 = ((java.math.BigInteger)(recoveredValue11)).modPow((java.math.BigInteger)(recoveredValue12), (java.math.BigInteger)(recoveredValue13));
      java.math.BigInteger recoveredValue15 = ((java.math.BigInteger)(recoveredValue14)).multiply((java.math.BigInteger)(recoveredValue4));
      java.math.BigInteger recoveredValue16 = this.spr_u2022_;
      java.math.BigInteger recoveredValue17 = ((java.math.BigInteger)(recoveredValue15)).mod((java.math.BigInteger)(recoveredValue16));
      java.math.BigInteger recoveredValue18 = recoveredValue17;
      java.math.BigInteger recoveredValue19 = this.spr_u00AE_;
      java.math.BigInteger recoveredValue20 = ((java.math.BigInteger)(recoveredValue19)).subtract((java.math.BigInteger)(recoveredValue18));
      java.math.BigInteger recoveredValue21 = this.spr_u2022_;
      java.math.BigInteger recoveredValue22 = ((java.math.BigInteger)(recoveredValue20)).mod((java.math.BigInteger)(recoveredValue21));
      java.math.BigInteger recoveredValue23 = this.spr_u2022_;
      java.math.BigInteger recoveredValue24 = ((java.math.BigInteger)(recoveredValue22)).modPow((java.math.BigInteger)(recoveredValue10), (java.math.BigInteger)(recoveredValue23));
      return recoveredValue24;
   }
}
