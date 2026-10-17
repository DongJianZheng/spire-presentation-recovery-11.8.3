package com.spire.presentation.packages;

import java.math.BigInteger;
import java.util.Enumeration;

public class sprzne extends sprqqe {
   public sproug spr_u203C_ = null;
   public spraem spr_u201D_ = null;
   public sprktm spr_u2031_ = null;

   /** @deprecated */
   public sprzne(sprvhm sprvhm, spraem spraem, BigInteger biginteger) {
      sprwil sprwilx;
      sprwil sprwilx__local14_14 = sprwilx = new sprwil();
      byte[] abyte2 = new byte[sprwilx__local14_14.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte = abyte2;
      byte[] abyte1 = sprvhm.spr_u2153__u21A0_/* $VF was: spr⅓↠ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */();
      sprwilx__local14_14.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      sprwilx__local14_14.spr_u257E_/* $VF was: spr╾ */(abyte, 0);
      this.spr_u203C_ = new sprfvg(abyte);
      this.spr_u201D_ = spraem;
      this.spr_u2031_ = biginteger != null ? new sprktm(biginteger) : null;
   }

   public spraem spr_u3020__u2019_/* $VF was: spr〠’ */() {
      return this.spr_u201D_;
   }

   public sprzne(sprszm sprszm) {
      Enumeration enumeration = sprszm.spr_u2532__u222B_/* $VF was: spr┲∫ */();

      while (enumeration.hasMoreElements()) {
         sprnvm sprnvm;
         switch ((sprnvm = com.spire.presentation.packages.sprnvm.spr_u2531__u201C_/* $VF was: spr┱“ */(enumeration.nextElement())).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */()) {
            case 0:

               this.spr_u203C_ = sproug.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, false);
               break;
            case 1:
               this.spr_u201D_ = spraem.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, false);
               break;
            case 2:
               this.spr_u2031_ = sprktm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, false);
               break;
            default:
               throw new IllegalArgumentException(sprpgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("T~QwZsQ2IsZ"));
         }
      }
   }

   public sprzne(byte[] abyte) {
      this(abyte, null, null);
   }

   public static sprzne spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }

   public sprzne(byte[] abyte, spraem spraem, BigInteger biginteger) {
      this.spr_u203C_ = abyte != null ? new sprfvg(sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte)) : null;
      this.spr_u201D_ = spraem;
      this.spr_u2031_ = biginteger != null ? new sprktm(biginteger) : null;
   }

   public sprzne(spraem spraem, BigInteger biginteger) {
      this((byte[])null, spraem, biginteger);
   }

   /** @deprecated */
   public sprzne(sprvhm sprvhm) {
      this(sprvhm, null, null);
   }

   @Override
   public String toString() {
      String s = this.spr_u203C_ != null ? sprfqe.spr_u252A__u201D_/* $VF was: spr┪” */(this.spr_u203C_.spr_u222D__u21C6_/* $VF was: spr∭⇆ */()) : "null";
      return new StringBuilder().insert(0, sprzgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("jM_PDJBLRsNAb\\NV_QMQNJ\u0011\u0018`]Rqo\u0010")).append(s).append(")").toString();
   }

   public static sprzne spr_u2122__u222C_/* $VF was: spr™∬ */(sprhgm sprhgm) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprhgm.spr_u2440__u2501_/* $VF was: spr⑀━ */(sprhgm, sprrdm.spr_u203B_));
   }

   public static sprzne spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprzne) {
         return (sprzne)object;
      } else {
         return object != null ? new sprzne(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public byte[] spr_u2589__u201C_/* $VF was: spr▉“ */() {
      return this.spr_u203C_ != null ? this.spr_u203C_.spr_u222D__u21C6_/* $VF was: spr∭⇆ */() : null;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(3);
      if (this.spr_u203C_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(false, 0, this.spr_u203C_));
      }

      if (this.spr_u201D_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(false, 1, this.spr_u201D_));
      }

      if (this.spr_u2031_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(false, 2, this.spr_u2031_));
      }

      return new sprcen(sprrvm);
   }

   public BigInteger spr_u2122__u2019_/* $VF was: spr™’ */() {
      return this.spr_u2031_ != null ? this.spr_u2031_.spr_u2540_/* $VF was: spr╀ */() : null;
   }
}
