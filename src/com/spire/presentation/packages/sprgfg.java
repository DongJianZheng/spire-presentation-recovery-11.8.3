package com.spire.presentation.packages;


import com.spire.presentation.packages.sprawg;
import com.spire.presentation.packages.sprcom;
import com.spire.presentation.packages.sprfgg;
import com.spire.presentation.packages.sprfjn;
import com.spire.presentation.packages.sprhhb;
import com.spire.presentation.packages.sprirg;
import com.spire.presentation.packages.sprtpl;
import com.spire.presentation.packages.sprukg;
import com.spire.presentation.packages.spryul;
import java.io.FileNotFoundException;
import java.io.Reader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;

public class sprgfg {
   private spryul spr_u201D_;
   private sprukg spr_u2031_ = new sprukg();

   public sprfgg spr_u3180__u2326_/* $VF was: sprㆀ⌦ */(File file1, File file2) throws IOException, CertificateException {
      this.spr_u2326__u232B_/* $VF was: spr⌦⌫ */(file1);
      this.spr_u2326__u232B_/* $VF was: spr⌦⌫ */(file2);
      FileInputStream fileinputstream = new FileInputStream(file1);
      FileInputStream fileinputstream1 = new FileInputStream(file2);
      sprfgg sprfgg = this.spr_u257B__u2326_/* $VF was: spr╻⌦ */(fileinputstream, fileinputstream1);
      fileinputstream.close();
      fileinputstream1.close();
      return sprfgg;
   }

   public sprgfg spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = this.spr_u2031_.spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(provider);
      this.spr_u201D_ = this.spr_u201D_.spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(provider);
      return this;
   }

   public com.spire.presentation.packages.sprfgg spr_u257B__u2326_(java.io.InputStream arg0, java.io.InputStream arg1) throws java.io.IOException, java.security.cert.CertificateException {
      com.spire.presentation.packages.sprawg recoveredValue3 = new com.spire.presentation.packages.sprawg((java.io.Reader)((new java.io.InputStreamReader((java.io.InputStream)(arg0)))));
      java.lang.Object recoveredValue4 = ((com.spire.presentation.packages.sprawg)(recoveredValue3)).spr_u2500__uFEFF__u2014_();
      java.lang.Object recoveredValue5 = recoveredValue4;
      boolean recoveredValue6 = ((java.lang.Object)(recoveredValue4) instanceof com.spire.presentation.packages.sprirg);
      if ((recoveredValue6 ? 1 : 0) == 0) {
         boolean recoveredValue7 = ((java.lang.Object)(recoveredValue5) instanceof com.spire.presentation.packages.sprcom);
         if ((recoveredValue7 ? 1 : 0) == 0) {
            java.io.IOException recoveredValue11 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprhhb.spr_u2156__u201C_((java.lang.String)(("CvD}UwQv_kS|\u0016hDq@yB}\u0016sSa\u0016~_tS"))))));
            throw recoveredValue11;
         } else {
            com.spire.presentation.packages.sprukg recoveredValue12 = ((com.spire.presentation.packages.sprgfg)(this)).spr_u2031_;
            com.spire.presentation.packages.sprcom recoveredValue13 = (com.spire.presentation.packages.sprcom)((java.lang.Object)(recoveredValue5));
            java.security.PrivateKey recoveredValue14 = ((com.spire.presentation.packages.sprukg)(recoveredValue12)).spr_u2590__u222F_((com.spire.presentation.packages.sprcom)(recoveredValue13));
            java.security.PrivateKey recoveredValue15 = recoveredValue14;
            com.spire.presentation.packages.sprawg recoveredValue19 = new com.spire.presentation.packages.sprawg((java.io.Reader)((new java.io.InputStreamReader((java.io.InputStream)(arg1)))));
            com.spire.presentation.packages.sprawg recoveredValue20 = recoveredValue19;
            java.util.ArrayList recoveredValue22 = new java.util.ArrayList();
            java.util.ArrayList recoveredValue23 = recoveredValue22;
            com.spire.presentation.packages.sprawg recoveredValue24 = (com.spire.presentation.packages.sprawg)(recoveredValue20);
            looprecoveredValue25: while (true) {
               java.lang.Object recoveredValue26 = ((com.spire.presentation.packages.sprawg)(recoveredValue24)).spr_u2500__uFEFF__u2014_();
               java.lang.Object recoveredValue27 = recoveredValue26;
               if (recoveredValue26 == null) {
                  com.spire.presentation.packages.sprfgg recoveredValue34 = new com.spire.presentation.packages.sprfgg((java.security.PrivateKey)(recoveredValue15), (java.security.cert.X509Certificate[])(((java.security.cert.X509Certificate[])((java.lang.Object)(((java.security.cert.X509Certificate[])((java.lang.Object)((((java.util.List)(recoveredValue23)).toArray((java.lang.Object[])((new java.security.cert.X509Certificate[(((java.util.List)(recoveredValue23)).size())]))))))))))));
                  return (com.spire.presentation.packages.sprfgg)(recoveredValue34);
               } else {
                  com.spire.presentation.packages.spryul recoveredValue35 = ((com.spire.presentation.packages.sprgfg)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprtpl recoveredValue36 = (com.spire.presentation.packages.sprtpl)((java.lang.Object)(recoveredValue27));
                  java.security.cert.X509Certificate recoveredValue37 = ((com.spire.presentation.packages.spryul)(recoveredValue35)).spr_u2503__u2500_((com.spire.presentation.packages.sprtpl)(recoveredValue36));
                  boolean recoveredValue38 = ((java.util.List)(recoveredValue23)).add((java.lang.Object)(recoveredValue37));
                  com.spire.presentation.packages.sprawg recoveredValue39 = (com.spire.presentation.packages.sprawg)(recoveredValue20);
                  recoveredValue24 = recoveredValue39;
                  continue looprecoveredValue25;
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprirg recoveredValue40 = (com.spire.presentation.packages.sprirg)((java.lang.Object)(recoveredValue5));
         com.spire.presentation.packages.sprirg recoveredValue41 = recoveredValue40;
         com.spire.presentation.packages.sprukg recoveredValue42 = ((com.spire.presentation.packages.sprgfg)(this)).spr_u2031_;
         com.spire.presentation.packages.sprcom recoveredValue43 = ((com.spire.presentation.packages.sprirg)(recoveredValue41)).spr_u2508__u203B_();
         java.security.PrivateKey recoveredValue44 = ((com.spire.presentation.packages.sprukg)(recoveredValue42)).spr_u2590__u222F_((com.spire.presentation.packages.sprcom)(recoveredValue43));
         java.security.PrivateKey recoveredValue45 = recoveredValue44;
         com.spire.presentation.packages.sprawg recoveredValue49 = new com.spire.presentation.packages.sprawg((java.io.Reader)((new java.io.InputStreamReader((java.io.InputStream)(arg1)))));
         com.spire.presentation.packages.sprawg recoveredValue50 = recoveredValue49;
         java.util.ArrayList recoveredValue52 = new java.util.ArrayList();
         java.util.ArrayList recoveredValue53 = recoveredValue52;
         com.spire.presentation.packages.sprawg recoveredValue54 = (com.spire.presentation.packages.sprawg)(recoveredValue50);
         looprecoveredValue55: while (true) {
            java.lang.Object recoveredValue56 = ((com.spire.presentation.packages.sprawg)(recoveredValue54)).spr_u2500__uFEFF__u2014_();
            java.lang.Object recoveredValue57 = recoveredValue56;
            if (recoveredValue56 == null) {
               com.spire.presentation.packages.sprfgg recoveredValue64 = new com.spire.presentation.packages.sprfgg((java.security.PrivateKey)(recoveredValue45), (java.security.cert.X509Certificate[])(((java.security.cert.X509Certificate[])((java.lang.Object)(((java.security.cert.X509Certificate[])((java.lang.Object)((((java.util.List)(recoveredValue53)).toArray((java.lang.Object[])((new java.security.cert.X509Certificate[(((java.util.List)(recoveredValue53)).size())]))))))))))));
               return (com.spire.presentation.packages.sprfgg)(recoveredValue64);
            } else {
               com.spire.presentation.packages.spryul recoveredValue65 = ((com.spire.presentation.packages.sprgfg)(this)).spr_u201D_;
               com.spire.presentation.packages.sprtpl recoveredValue66 = (com.spire.presentation.packages.sprtpl)((java.lang.Object)(recoveredValue57));
               java.security.cert.X509Certificate recoveredValue67 = ((com.spire.presentation.packages.spryul)(recoveredValue65)).spr_u2503__u2500_((com.spire.presentation.packages.sprtpl)(recoveredValue66));
               boolean recoveredValue68 = ((java.util.List)(recoveredValue53)).add((java.lang.Object)(recoveredValue67));
               com.spire.presentation.packages.sprawg recoveredValue69 = (com.spire.presentation.packages.sprawg)(recoveredValue50);
               recoveredValue54 = recoveredValue69;
               continue looprecoveredValue55;
            }
         }
      }
   }

   public sprgfg() {
      this.spr_u201D_ = new spryul();
   }

   public sprgfg spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = this.spr_u2031_.spr_u253B__u2042_/* $VF was: spr┻⁂ */(s);
      this.spr_u201D_ = this.spr_u201D_.spr_u253B__u2042_/* $VF was: spr┻⁂ */(s);
      return this;
   }

   private /* synthetic */ void spr_u2326__u232B_(File arg0) throws IOException {
        if (!arg0.canRead()) {
            if (arg0.exists()) {
                throw new IOException(new StringBuilder().insert(0, sprfjn.spr_u2156__u201C_((String)"$(\u0010$\u001d#Q2\u001ef\u001e6\u0014(Q \u0018*\u0014f")).append(arg0.getPath()).append(sprhhb.spr_u2156__u201C_((String)"\u0016~Yj\u0016jSyRqX\u007f\u0018")).toString());
            }
            throw new FileNotFoundException(new StringBuilder().insert(0, sprfjn.spr_u2156__u201C_((String)"\u0013\u001f'\u0013*\u0014f\u0005)Q)\u0001#\u001ff")).append(arg0.getPath()).append(sprhhb.spr_u2156__u201C_((String)"\"\u0016qB8RwSk\u0016vYl\u0016}NqEl\u0018")).toString());
        }
    }
}
