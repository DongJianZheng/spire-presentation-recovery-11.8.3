package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;

public class sprdta {
   private sprnpe spr_u203C_;
   private sprtzd spr_u201D_;
   private spryae spr_u2031_ = new spryae();

   public void spr_u2154__u201C_/* $VF was: spr⅔“ */(sprtzd sprtzd, boolean i, byte[] abyte) {
      this.spr_u2031_.spr_u2154__u201C_/* $VF was: spr⅔“ */(sprtzd, (boolean)i, abyte);
   }

   public void spr_u25D1__u201D_/* $VF was: spr◑” */(boolean i) {
      this.spr_u203C_ = sprnpe.spr_u25A0__u21C6_/* $VF was: spr■⇆ */((boolean)i);
   }

   public void spr_u258B__u201C_/* $VF was: spr▋“ */(sprtzd sprtzd, boolean i, spra spra) throws spraqa {
      sprpua.spr_u252E__u201D_/* $VF was: spr┮” */(this.spr_u2031_, sprtzd, (boolean)i, spra);
   }

   /** @deprecated */
   public sprnua spr_u252B__u201D_/* $VF was: spr┫” */(String s, byte[] abyte, BigInteger biginteger) {
      if (s == null) {
         throw new IllegalArgumentException(sprwlb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007SiX [,O=\u001c(P.S;U=T$\u001c:L,_ Z Y-"));
      }

      sprtzd sprtzd = new sprtzd(s);
      sprije sprije = new sprije(sprtzd, sprume.spr_u201D_);
      spride spride = new spride(sprije, abyte);
      sprszd sprszd = null;
      if (!this.spr_u2031_.spr_u250A__u2013_/* $VF was: spr┊– */()) {
         sprszd = this.spr_u2031_.spr_u2023_/* $VF was: spr‣ */();
      }

      return biginteger != null
         ? new sprnua(new sprhie(spride, this.spr_u201D_, new sprooe(biginteger), this.spr_u203C_, sprszd))
         : new sprnua(new sprhie(spride, this.spr_u201D_, null, this.spr_u203C_, sprszd));
   }

   /** @deprecated */
   public void spr_u2527__u201D_/* $VF was: spr┧” */(String s) {
      this.spr_u201D_ = new sprtzd(s);
   }

   public void spr_u2120__u201D_/* $VF was: spr℠” */(sprtzd sprtzd) {
      this.spr_u201D_ = sprtzd;
   }

   /** @deprecated */
   public sprnua spr_u322B__u20E1__u201D_/* $VF was: spr㈫⃡” */(String s, byte[] abyte) {
      return this.spr_u252B__u201D_/* $VF was: spr┫” */(s, abyte, null);
   }

   /** @deprecated */
   public void spr_u258A__u2019_/* $VF was: spr▊’ */(String s, boolean i, byte[] abyte) {
      this.spr_u2031_.spr_u2154__u201C_/* $VF was: spr⅔“ */(new sprtzd(s), (boolean)i, abyte);
   }

   /** @deprecated */
   public void spr_u2476__u201C_/* $VF was: spr⑶“ */(String s, boolean i, spra spra) throws IOException {
      this.spr_u258A__u2019_/* $VF was: spr▊’ */(s, (boolean)i, spra.spr_u201C_/* $VF was: spr“ */().spr_u2018_/* $VF was: spr‘ */());
   }

   public sprnua spr_u2018__u2021_/* $VF was: spr‘‡ */(sprtzd sprtzd, byte[] abyte) {
      return this.spr_u322B__u20E1__u201D_/* $VF was: spr㈫⃡” */(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */(), abyte);
   }

   public sprnua spr_u258D__u201D_/* $VF was: spr▍” */(sprtzd sprtzd, byte[] abyte, BigInteger biginteger) {
      return this.spr_u252B__u201D_/* $VF was: spr┫” */(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */(), abyte, biginteger);
   }
}
