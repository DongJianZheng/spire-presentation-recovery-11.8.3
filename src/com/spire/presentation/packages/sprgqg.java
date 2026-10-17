package com.spire.presentation.packages;


import com.spire.presentation.packages.spralg;
import com.spire.presentation.packages.sprbwl;
import com.spire.presentation.packages.sprcom;
import com.spire.presentation.packages.sprdcka;
import com.spire.presentation.packages.sprgh;
import com.spire.presentation.packages.sprowl;
import com.spire.presentation.packages.sprutf;
import com.spire.presentation.packages.sprvhm;
import java.security.Key;
import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.CRLException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509CRL;
import java.security.cert.X509Certificate;
import java.io.IOException;
import java.security.Provider;
import java.security.SecureRandom;

public class sprgqg extends spralg {
   private String spr_u2020_;
   private char[] spr_u2026_;
   private Provider spr_u203C_;
   private Object spr_u201D_;
   private SecureRandom spr_u2031_;

   public sprgqg(Object object) throws IOException {
      super(spr_u2594__u2042_/* $VF was: spr▔⁂ */(object));
   }

   public sprgqg(Object object, sprgh sprgh) throws IOException {
      super(spr_u2594__u2042_/* $VF was: spr▔⁂ */(object), sprgh);
   }

   private static /* synthetic */ Object spr_u2594__u2042_(Object arg0) throws IOException {
        if (arg0 instanceof X509Certificate) {
            try {
                return new sprowl((X509Certificate)arg0);
            }
            catch (CertificateEncodingException certificateEncodingException) {
                throw new IllegalArgumentException(new StringBuilder().insert(0, sprdcka.spr_u2156__u201C_((String)"e(H'I=\u0006,H*I-CiI+L,E=\u001ci")).append(certificateEncodingException.toString()).toString());
            }
        }
        if (arg0 instanceof X509CRL) {
            try {
                return new sprbwl((X509CRL)arg0);
            }
            catch (CRLException cRLException) {
                throw new IllegalArgumentException(new StringBuilder().insert(0, sprutf.spr_u2156__u201C_((String)"#:\u000e5\u000f/@>\u000e8\u000f?\u0005{\u000f9\n>\u0003/Z{")).append(cRLException.toString()).toString());
            }
        }
        if (arg0 instanceof KeyPair) {
            return sprgqg.spr_u2594__u2042_(((KeyPair)arg0).getPrivate());
        }
        if (arg0 instanceof PrivateKey) {
            return sprcom.spr_u2531__u201C_((Object)((Key)arg0).getEncoded());
        }
        if (arg0 instanceof PublicKey) {
            return sprvhm.spr_u2531__u201C_((Object)((PublicKey)arg0).getEncoded());
        }
        return arg0;
    }
}
