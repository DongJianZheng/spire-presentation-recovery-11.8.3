package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPublicKey;
import java.security.spec.DSAParameterSpec;
import java.security.spec.DSAPublicKeySpec;

public class sprnkb implements DSAPublicKey {
   private static final long spr_u203C_ = 1752452449903495175L;
   private DSAParams spr_u201D_;
   private BigInteger spr_u2031_;

   public sprnkb(BigInteger biginteger, DSAParameterSpec dsaparameterspec) {
      this.spr_u2031_ = biginteger;
      this.spr_u201D_ = dsaparameterspec;
   }

   public sprnkb(sprdce sprdce) {
      sprooe sprooe;
      try {
         sprooe = (sprooe)sprdce.spr_u2156__u21A0_/* $VF was: spr⅖↠ */();
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(
            sprwzj.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0007\u001a\u0018\u0015\u0002\u001d\nT\u0007\u001a\b\u001bN\u0007\u001a\u0006\u001b\u0017\u001a\u0001\u001c\u0011N\u001d\u0000T*'/T\u001e\u0001\f\u0018\u0007\u0017N\u001f\u000b\r"
            )
         );
      }

      this.spr_u2031_ = sprooe.spr_u2540_/* $VF was: spr╀ */();
      if (this.spr_u257F__u2030_/* $VF was: spr╿‰ */(sprdce.spr_u250F_/* $VF was: spr┏ */().spr_u25D1_/* $VF was: spr◑ */())) {
         sprzde sprzde = com.spire.presentation.packages.sprzde.spr_u2531__u201C_/* $VF was: spr┱“ */(sprdce.spr_u250F_/* $VF was: spr┏ */().spr_u25D1_/* $VF was: spr◑ */());
         this.spr_u201D_ = new DSAParameterSpec(sprzde.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprzde.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), sprzde.spr_u2584__u2020_/* $VF was: spr▄† */());
      }
   }

   @Override
   public BigInteger getY() {
      return this.spr_u2031_;
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = System.getProperty(sprdkea.spr_u2156__u201C_/* $VF was: spr⅖“ */("}a\u007fm?{txpzp|~z"));
      stringbuffer.append(sprwzj.spr_u2156__u201C_/* $VF was: spr⅖“ */("*'/T>\u0001\f\u0018\u0007\u0017N?\u000b\r")).append(s);
      stringbuffer.append(sprdkea.spr_u2156__u201C_/* $VF was: spr⅖“ */("(1(1(1(1(1(1q+(")).append(this.getY().toString(16)).append(s);
      return stringbuffer.toString();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = 4 << 3 ^ 3 ^ 5;
      int k1 = (3 ^ 5) << 4 ^ 2 << 2 ^ 1;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      i1 = k;
      byte b0 = 4;

      while (i1 >= 0) {
         int j1 = i;
         int l = s.charAt(i);
         i--;
         achar[j1] = (char)(l ^ b0);
         if (i < 0) {
            break;
         }

         l = i--;
         achar[l] = (char)(s.charAt(l) ^ j);
         i1 = i;
      }

      return new String(achar);
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof DSAPublicKey)) {
         return false;
      }

      DSAPublicKey dsapublickey = (DSAPublicKey)object;
      return this.getY().equals(dsapublickey.getY())
         && this.getParams().getG().equals(dsapublickey.getParams().getG())
         && this.getParams().getP().equals(dsapublickey.getParams().getP())
         && this.getParams().getQ().equals(dsapublickey.getParams().getQ());
   }

   public sprnkb(DSAPublicKey dsapublickey) {
      this.spr_u2031_ = dsapublickey.getY();
      this.spr_u201D_ = dsapublickey.getParams();
   }

   public sprnkb(DSAPublicKeySpec dsapublickeyspec) {
      this.spr_u2031_ = dsapublickeyspec.getY();
      this.spr_u201D_ = new DSAParameterSpec(dsapublickeyspec.getP(), dsapublickeyspec.getQ(), dsapublickeyspec.getG());
   }

   public sprnkb(spruld spruld) {
      this.spr_u2031_ = spruld.spr_u3181_();
      this.spr_u201D_ = new DSAParameterSpec(
         spruld.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */(),
         spruld.spr_u25D1_/* $VF was: spr◑ */().spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(),
         spruld.spr_u25D1_/* $VF was: spr◑ */().spr_u2584__u2020_/* $VF was: spr▄† */()
      );
   }

   @Override
   public String getFormat() {
      return sprwzj.spr_u2156__u201C_/* $VF was: spr⅖“ */(",@A^M");
   }

   @Override
   public DSAParams getParams() {
      return this.spr_u201D_;
   }

   @Override
   public byte[] getEncoded() {
      try {
         return this.spr_u201D_ == null
            ? new sprdce(new sprije(sprtk.spr_u2327_), new sprooe(this.spr_u2031_)).spr_u2339__u201C_/* $VF was: spr⌹“ */("DER")
            : new sprdce(new sprije(sprtk.spr_u2327_, new sprzde(this.spr_u201D_.getP(), this.spr_u201D_.getQ(), this.spr_u201D_.getG())), new sprooe(this.spr_u2031_))
               .spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         return null;
      }
   }

   @Override
   public String getAlgorithm() {
      return "DSA";
   }

   @Override
   public int hashCode() {
      return this.getY().hashCode() ^ this.getParams().getG().hashCode() ^ this.getParams().getP().hashCode() ^ this.getParams().getQ().hashCode();
   }

   private boolean spr_u257F__u2030_(com.spire.presentation.packages.spra arg0) {
      if (arg0 == null) {
         return ((0 & 1) != 0);
      } else {
         com.spire.presentation.packages.sprume recoveredValue0 = com.spire.presentation.packages.sprume.spr_u201D_;
         boolean recoveredValue1 = ((com.spire.presentation.packages.sprume)(recoveredValue0)).equals((java.lang.Object)(arg0));
         if ((recoveredValue1 ? 1 : 0) != 0) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }
}
