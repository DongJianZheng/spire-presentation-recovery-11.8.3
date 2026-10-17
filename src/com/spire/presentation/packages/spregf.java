package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;

public class spregf {
   private sprbxm spr_u2026_;
   private static final sprcog spr_u203C_ = new sprcog();
   private sprgem spr_u201D_ = new sprgem();
   private sprlem spr_u2031_;

   /** @deprecated */
   public void spr_u2527__u201D_/* $VF was: spr┧” */(String s) {
      this.spr_u2031_ = new sprlem(s);
   }

   /** @deprecated */
   public void spr_u257E__u222C_/* $VF was: spr╾∬ */(String s, boolean i, sprco sprco) throws IOException {
      this.spr_u258A__u2019_/* $VF was: spr▊’ */(s, (boolean)i, sprco.spr_u201C_/* $VF was: spr“ */().spr_u2018_/* $VF was: spr‘ */());
   }

   public void spr_u25D1__u201D_/* $VF was: spr◑” */(boolean i) {
      this.spr_u2026_ = sprbxm.spr_u25A0__u21C6_/* $VF was: spr■⇆ */((boolean)i);
   }

   public sprfbf spr_u253E__u222E_/* $VF was: spr┾∮ */(sprlem sprlem, byte[] abyte, BigInteger biginteger) {
      return this.spr_u2538__u222E_/* $VF was: spr┸∮ */(spr_u203C_.spr_u21A0__u2013_/* $VF was: spr↠– */(sprlem), abyte, biginteger);
   }

   public sprfbf spr_u2592__u222D_/* $VF was: spr▒∭ */(sprddm sprddm, byte[] abyte) {
      return this.spr_u2538__u222E_/* $VF was: spr┸∮ */(sprddm, abyte, null);
   }

   public sprfbf spr_u258C__u222E_/* $VF was: spr▌∮ */(sprlem sprlem, byte[] abyte) {
      return this.spr_u2592__u222D_/* $VF was: spr▒∭ */(spr_u203C_.spr_u21A0__u2013_/* $VF was: spr↠– */(sprlem), abyte);
   }

   /** @deprecated */
   public void spr_u258A__u2019_/* $VF was: spr▊’ */(String s, boolean i, byte[] abyte) {
      this.spr_u201D_.spr_u215E__u222C_/* $VF was: spr⅞∬ */(new sprlem(s), (boolean)i, abyte);
   }

   /** @deprecated */
   public sprfbf spr_u252B__u201D_/* $VF was: spr┫” */(String s, byte[] abyte, BigInteger biginteger) {
      if (s == null) {
         throw new IllegalArgumentException(sprxwg.spr_u2156__u201C_/* $VF was: spr⅖“ */("Vq8zqy}ml>yr\u007fqjwlvu>kn}}qxq{|"));
      }

      sprlem sprlem = new sprlem(s);
      sprddm sprddm = spr_u203C_.spr_u21A0__u2013_/* $VF was: spr↠– */(sprlem);
      sprahm sprahm = new sprahm(sprddm, abyte);
      sprhgm sprhgm = null;
      if (!this.spr_u201D_.spr_u250A__u2013_/* $VF was: spr┊– */()) {
         sprhgm = this.spr_u201D_.spr_u2023_/* $VF was: spr‣ */();
      }

      return biginteger != null
         ? new sprfbf(new sprdem(sprahm, this.spr_u2031_, new sprktm(biginteger), this.spr_u2026_, sprhgm))
         : new sprfbf(new sprdem(sprahm, this.spr_u2031_, null, this.spr_u2026_, sprhgm));
   }

   public sprfbf spr_u2538__u222E_/* $VF was: spr┸∮ */(sprddm sprddm, byte[] abyte, BigInteger biginteger) {
      if (sprddm == null) {
         throw new IllegalArgumentException(
            sprttc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f#\u000f/\u001b>H+\u0004-\u00078\u0001>\u0000'H$\u0007>H9\u0018/\u000b#\u000e#\r.")
         );
      }

      sprahm sprahm = new sprahm(sprddm, abyte);
      sprhgm sprhgm = null;
      if (!this.spr_u201D_.spr_u250A__u2013_/* $VF was: spr┊– */()) {
         sprhgm = this.spr_u201D_.spr_u2023_/* $VF was: spr‣ */();
      }

      return biginteger != null
         ? new sprfbf(new sprdem(sprahm, this.spr_u2031_, new sprktm(biginteger), this.spr_u2026_, sprhgm))
         : new sprfbf(new sprdem(sprahm, this.spr_u2031_, null, this.spr_u2026_, sprhgm));
   }

   public void spr_u215E__u222C_/* $VF was: spr⅞∬ */(sprlem sprlem, boolean i, byte[] abyte) {
      this.spr_u201D_.spr_u215E__u222C_/* $VF was: spr⅞∬ */(sprlem, (boolean)i, abyte);
   }

   public void spr_u21C6__u222C_/* $VF was: spr⇆∬ */(sprlem sprlem, boolean i, sprco sprco) throws spriye {
      sprkye.spr_u2589__u222D_/* $VF was: spr▉∭ */(this.spr_u201D_, sprlem, (boolean)i, sprco);
   }

   /** @deprecated */
   public sprfbf spr_u322B__u20E1__u201D_/* $VF was: spr㈫⃡” */(String s, byte[] abyte) {
      return this.spr_u252B__u201D_/* $VF was: spr┫” */(s, abyte, null);
   }

   public void spr_u25CF__u222D_/* $VF was: spr●∭ */(sprlem sprlem) {
      this.spr_u2031_ = sprlem;
   }
}
