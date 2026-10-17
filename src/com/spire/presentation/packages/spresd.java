package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbod;
import com.spire.presentation.packages.sprcyd;
import com.spire.presentation.packages.sprepd;
import com.spire.presentation.packages.spreqd;
import com.spire.presentation.packages.spreyd;
import com.spire.presentation.packages.sprfya;
import com.spire.presentation.packages.sprgod;
import com.spire.presentation.packages.sprkzd;
import com.spire.presentation.packages.sprn;
import com.spire.presentation.packages.sprqa;
import com.spire.presentation.packages.sprqqd;
import com.spire.presentation.packages.sprvte;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;

public class spresd {
   private sprn spr_u2026_;
   private spreqd spr_u203C_ = new spreqd(this, null);
   private sprn spr_u201D_;
   private boolean spr_u2031_;

   public spresd spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) throws sprfya {
      this.spr_u203C_ = new sprepd(this, provider);
      return this;
   }

   public spresd() throws sprfya {
   }

   public spresd spr_u2536__u21A1_/* $VF was: spr┶↡ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
      return this;
   }

   public spresd spr_u257E__u21A1_/* $VF was: spr╾↡ */(sprvte sprvte) {
      this.spr_u2026_ = new sprqqd(sprvte);
      return this;
   }

   public sprbod spr_u2589__u21A1_/* $VF was: spr▉↡ */(String s, PrivateKey privatekey, byte[] abyte) throws sprfya, CertificateEncodingException {
      sprqa sprqa = this.spr_u203C_.spr_u2554__u21A1_/* $VF was: spr╔↡ */(s, privatekey);
      return this.spr_u25A0__u21A0_/* $VF was: spr■↠ */().spr_u257D__u21A0_/* $VF was: spr╽↠ */(sprqa, abyte);
   }

   public spresd spr_u2523__u21A0_/* $VF was: spr┣↠ */(sprn sprn) {
      this.spr_u201D_ = sprn;
      return this;
   }

   public spresd spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) throws sprfya {
      this.spr_u203C_ = new sprgod(this, s);
      return this;
   }

   public spresd spr_u2513__u21A0_/* $VF was: spr┓↠ */(sprn sprn) {
      this.spr_u2026_ = sprn;
      return this;
   }

   public sprbod spr_u258B__u21A1_/* $VF was: spr▋↡ */(String s, PrivateKey privatekey, X509Certificate x509certificate) throws sprfya, CertificateEncodingException {
      sprqa sprqa = this.spr_u203C_.spr_u2554__u21A1_/* $VF was: spr╔↡ */(s, privatekey);
      return this.spr_u25A0__u21A0_/* $VF was: spr■↠ */().spr_uFE3C__u21A0_/* $VF was: spr︼↠ */(sprqa, new spreyd(x509certificate));
   }

   private /* synthetic */ sprkzd spr_u25A0__u21A0_() throws sprfya {
        sprkzd sprkzd2 = new sprkzd(this.spr_u203C_.spr_u2449__u21A0_());
        sprkzd sprkzd3 = sprkzd2.spr_u2536__u21A1_(this.spr_u2031_);
        sprkzd sprkzd4 = sprkzd2;
        sprkzd2.spr_u2513__u21A0_(this.spr_u2026_);
        sprkzd4.spr_u2523__u21A0_(this.spr_u201D_);
        return sprkzd4;
    }
}
