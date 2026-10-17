package com.spire.presentation.packages;


import com.spire.presentation.packages.spraya;
import com.spire.presentation.packages.sprcwq;
import com.spire.presentation.packages.sprdce;
import com.spire.presentation.packages.spreyd;
import com.spire.presentation.packages.sprfra;
import com.spire.presentation.packages.sprftd;
import com.spire.presentation.packages.sprjnb;
import com.spire.presentation.packages.sprldha;
import com.spire.presentation.packages.sprlza;
import com.spire.presentation.packages.sprmke;
import com.spire.presentation.packages.sprmud;
import com.spire.presentation.packages.sprna;
import com.spire.presentation.packages.sprz;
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

public class sprhza extends spraya {
   private Object spr_u2020_;
   private char[] spr_u2026_;
   private SecureRandom spr_u203C_;
   private Provider spr_u201D_;
   private String spr_u2031_;

   public sprhza(Object object, sprna sprna) throws IOException {
      super(spr_u2594__u2042_/* $VF was: spr▔⁂ */(object), sprna);
   }

   public sprhza(Object object) throws IOException {
      super(spr_u2594__u2042_/* $VF was: spr▔⁂ */(object));
   }

   private static /* synthetic */ Object spr_u2594__u2042_(Object arg0) throws IOException {
        if (arg0 instanceof X509Certificate) {
            try {
                return new spreyd((X509Certificate)arg0);
            }
            catch (CertificateEncodingException certificateEncodingException) {
                throw new IllegalArgumentException(new StringBuilder().insert(0, sprldha.spr_u2156__u201C_((String)" d\rk\fqC`\rf\fa\u0006%\fg\t`\u0000qY%")).append(certificateEncodingException.toString()).toString());
            }
        }
        if (arg0 instanceof X509CRL) {
            try {
                return new sprmud((X509CRL)arg0);
            }
            catch (CRLException cRLException) {
                throw new IllegalArgumentException(new StringBuilder().insert(0, sprcwq.spr_u2156__u201C_((String)"?=\u00122\u0013(\\9\u0012?\u00138\u0019|\u0013>\u00169\u001f(F|")).append(cRLException.toString()).toString());
            }
        }
        if (arg0 instanceof KeyPair) {
            return sprhza.spr_u2594__u2042_(((KeyPair)arg0).getPrivate());
        }
        if (arg0 instanceof PrivateKey) {
            return sprmke.spr_u2531__u201C_((Object)((Key)arg0).getEncoded());
        }
        if (arg0 instanceof PublicKey) {
            return sprdce.spr_u2531__u201C_((Object)((PublicKey)arg0).getEncoded());
        }
        if (arg0 instanceof sprz) {
            return new sprftd((sprz)((sprfra)arg0));
        }
        if (arg0 instanceof sprjnb) {
            return new sprlza(((sprjnb)((Object)arg0)).spr_u2018_());
        }
        return arg0;
    }
}
