package com.spire.presentation.packages;

import java.math.BigInteger;
import java.util.Enumeration;

public class sprxqa extends sprkra {
   public sprxue spr_u203C_ = null;
   public sprooe spr_u201D_;
   public spryee spr_u2031_ = null;

   public sprxqa(byte[] abyte, spryee spryee, BigInteger biginteger) {
      this.spr_u201D_ = null;
      this.spr_u203C_ = abyte != null ? new sprlqe(abyte) : null;
      this.spr_u2031_ = spryee;
      this.spr_u201D_ = biginteger != null ? new sprooe(biginteger) : null;
   }

   public sprxqa(sprbne sprbne) {
      this.spr_u201D_ = null;
      Enumeration enumeration = sprbne.spr_u2532__u222B_/* $VF was: spr┲∫ */();

      while (enumeration.hasMoreElements()) {
         spryte spryte;
         switch ((spryte = sprhse.spr_u2531__u201C_/* $VF was: spr┱“ */(enumeration.nextElement())).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */()) {
            case 0:

               this.spr_u203C_ = sprxue.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, false);
               break;
            case 1:
               this.spr_u2031_ = spryee.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, false);
               break;
            case 2:
               this.spr_u201D_ = sprooe.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, false);
               break;
            default:
               throw new IllegalArgumentException(spretc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nu\u000f|\u0004x\u000f9\u0017x\u0004"));
         }
      }
   }

   public static sprxqa spr_u2521__u201C_/* $VF was: spr┡“ */(sprszd sprszd) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszd.spr_u2585__u21AE_/* $VF was: spr▅↮ */(sprtie.spr_uFE3B_));
   }

   public spryee spr_u3020__u2019_/* $VF was: spr〠’ */() {
      return this.spr_u2031_;
   }

   public sprxqa(spryee spryee, BigInteger biginteger) {
      this((byte[])null, spryee, biginteger);
   }

   @Override
   public String toString() {
      return new StringBuilder()
         .insert(0, sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019G,Z7@1F!y=K\u0011V=\\,[>[=@b\u0012\u0013W!{\u001c\u001a"))
         .append(this.spr_u203C_.spr_u222D__u21C6_/* $VF was: spr∭⇆ */())
         .append(")")
         .toString();
   }

   /** @deprecated */
   public sprxqa(sprdce sprdce) {
      this.spr_u201D_ = null;
      sprlid sprlidx;
      sprlid sprlidx__local66_14 = sprlidx = new sprlid();
      byte[] abyte2 = new byte[sprlidx__local66_14.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte = abyte2;
      byte[] abyte1 = sprdce.spr_u2153__u21A0_/* $VF was: spr⅓↠ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */();
      sprlidx__local66_14.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      sprlidx__local66_14.spr_u257E_/* $VF was: spr╾ */(abyte, 0);
      this.spr_u203C_ = new sprlqe(abyte);
   }

   public byte[] spr_u2589__u201C_/* $VF was: spr▉“ */() {
      return this.spr_u203C_ != null ? this.spr_u203C_.spr_u222D__u21C6_/* $VF was: spr∭⇆ */() : null;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      if (this.spr_u203C_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(false, 0, this.spr_u203C_));
      }

      if (this.spr_u2031_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(false, 1, this.spr_u2031_));
      }

      if (this.spr_u201D_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(false, 2, this.spr_u201D_));
      }

      return new sprpse(sprlre);
   }

   public static sprxqa spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   public static sprxqa spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprxqa) {
         return (sprxqa)object;
      } else {
         return object != null ? new sprxqa(sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   /** @deprecated */
   public sprxqa(sprdce sprdce, spryee spryee, BigInteger biginteger) {
      this.spr_u201D_ = null;
      sprlid sprlidx;
      sprlid sprlidx__local114_14 = sprlidx = new sprlid();
      byte[] abyte2 = new byte[sprlidx__local114_14.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte = abyte2;
      byte[] abyte1 = sprdce.spr_u2153__u21A0_/* $VF was: spr⅓↠ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */();
      sprlidx__local114_14.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      sprlidx__local114_14.spr_u257E_/* $VF was: spr╾ */(abyte, 0);
      this.spr_u203C_ = new sprlqe(abyte);
      this.spr_u2031_ = spryee.spr_u2531__u201C_/* $VF was: spr┱“ */(spryee.spr_u201C_/* $VF was: spr“ */());
      this.spr_u201D_ = new sprooe(biginteger);
   }

   public BigInteger spr_u2122__u2019_/* $VF was: spr™’ */() {
      return this.spr_u201D_ != null ? this.spr_u201D_.spr_u2540_/* $VF was: spr╀ */() : null;
   }

   public sprxqa(byte[] abyte) {
      this(abyte, null, null);
   }
}
