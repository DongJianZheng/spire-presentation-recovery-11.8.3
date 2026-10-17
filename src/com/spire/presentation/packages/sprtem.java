package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;

public abstract class sprtem extends sprklk implements sprar {
   public BigInteger spr_u201D_;
   public sprlem spr_u2031_;

   public static byte[] spr_u2556__u2476_/* $VF was: spr╖⑶ */(sprmam sprmam) throws IOException {
      int i;
      if ((i = sprmam.read()) < 0) {
         throw new IOException(sprmzn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018b\bt\u001di\u000ex\bhMi\u0003h@c\u000b!\u001ex\u001fi\fa"));
      }

      if (i == 0 || i == 255) {
         throw new IOException(sprrfi.spr_u2156__u201C_/* $VF was: spr⅖“ */("t`f``p2pjaw{a|}{a5|zf5kpf5{xbywxw{fpv"));
      }

      if (i > 127) {
         throw new IOException(sprmzn.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\u0003\u007f\u0018|\u001dc\u001fx\bhMC$H"));
      }

      byte[] abyte1 = new byte[i + 2];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprmam.spr_u2026__u2500_/* $VF was: spr…─ */(abyte, 2, abyte.length - 2);
      abyte[0] = 6;
      abyte[1] = (byte)i;
      return abyte;
   }

   public BigInteger spr_u250C__u232D_/* $VF was: spr┌⌭ */() {
      return this.spr_u201D_;
   }

   @Override
   public String spr_u2440__u00AC_/* $VF was: spr⑀¬ */() {
      return sprrfi.spr_u2156__u201C_/* $VF was: spr⅖“ */("BRB");
   }

   public sprtem(sprlem sprlem, spreuh spreuh) {
      this.spr_u201D_ = new BigInteger(1, spreuh.spr_u2593__u203B_/* $VF was: spr▓※ */(false));
      this.spr_u2031_ = sprlem;
   }

   public sprtem(sprmam sprmam) throws IOException {
      this.spr_u2031_ = sprlem.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(spr_u2556__u2476_/* $VF was: spr╖⑶ */(sprmam)));
      this.spr_u201D_ = new sprghm(sprmam).spr_u2540_/* $VF was: spr╀ */();
   }

   public sprtem(sprlem sprlem, BigInteger biginteger) {
      this.spr_u201D_ = biginteger;
      this.spr_u2031_ = sprlem;
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      try {
         return super.spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         return null;
      }
   }

   @Override
   public void spr_u2504__u2013_/* $VF was: spr┄– */(sprjah sprjah) throws IOException {
      byte[] abyte = this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */();
      sprjah.write(abyte, 1, abyte.length - 1);
      sprghm sprghm = new sprghm(this.spr_u201D_);
      sprjah.spr_u2154__u232B_/* $VF was: spr⅔⌫ */(sprghm);
   }

   public sprlem spr_u3027__u2476_/* $VF was: spr〧⑶ */() {
      return this.spr_u2031_;
   }
}
