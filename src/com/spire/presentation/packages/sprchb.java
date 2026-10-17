package com.spire.presentation.packages;

import java.security.cert.CertificateEncodingException;

import java.io.IOException;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;

public class sprchb extends sprrcb {
   public sprchb(PrivateKey privatekey) {
      super(sprmke.spr_u2531__u201C_/* $VF was: spr┱“ */(privatekey.getEncoded()));
   }

   public sprchb(PrivateKey privatekey, sproa sproa) {
      super(sprmke.spr_u2531__u201C_/* $VF was: spr┱“ */(privatekey.getEncoded()), sproa);
   }

   public sprchb(X509Certificate x509certificate) throws IOException {
      super(spr_u2512__u203B_/* $VF was: spr┒※ */(x509certificate));
   }


    private static  sprcge spr_u2512__u203B_(X509Certificate arg0) throws IOException {
        try {
            return sprcge.spr_u2531__u201C_(arg0.getEncoded());
        }
        catch (CertificateEncodingException certificateEncodingException) {
            throw new sprpcb(new StringBuilder().insert(0, sprlhca.spr_u2156__u201C_("<\u00031\f0\u0016\u007f\u00071\u00010\u0006:B<\u0007-\u00166\u00046\u0001>\u0016:X\u007f")).append(certificateEncodingException.getMessage()).toString(), certificateEncodingException);
        }
    }
}
