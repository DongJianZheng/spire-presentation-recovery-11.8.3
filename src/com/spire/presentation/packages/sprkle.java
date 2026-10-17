package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbd;
import com.spire.presentation.packages.sprbve;
import com.spire.presentation.packages.sprfle;
import com.spire.presentation.packages.sprgbf;
import com.spire.presentation.packages.sprhgm;
import com.spire.presentation.packages.sprhhf;
import com.spire.presentation.packages.sprkim;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprnne;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprrdm;
import com.spire.presentation.packages.sprrzm;
import com.spire.presentation.packages.sprszm;
import com.spire.presentation.packages.spryffa;
import java.util.Enumeration;
import java.util.HashSet;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Set;

/** @deprecated */
public class sprkle implements sprbd {
   private Date spr_u203C_;
   private sprkim spr_u201D_;
   private Date spr_u2031_;

   public sprkle(sprkim sprkim) throws IOException {
      this.spr_u201D_ = sprkim;

      try {
         this.spr_u203C_ = sprkim.spr_u251C__u21C7_/* $VF was: spr├⇇ */().spr_u251C__u21C6_/* $VF was: spr├⇆ */().spr_u252B__u21C7_/* $VF was: spr┫⇇ */().spr_u2557__u2031_/* $VF was: spr╗‱ */();
         this.spr_u2031_ = sprkim.spr_u251C__u21C7_/* $VF was: spr├⇇ */().spr_u251C__u21C6_/* $VF was: spr├⇆ */().spr_u2517__u21C7_/* $VF was: spr┗⇇ */().spr_u2557__u2031_/* $VF was: spr╗‱ */();
      } catch (ParseException parseexception) {
         throw new IOException(sprhhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("(t7{-s%:%{5{ai5h4y5o3\u007fas/:\"\u007f3n(|(y n$;"));
      }
   }

   @Override
   public boolean hasUnsupportedCriticalExtension() {
      Set set;
      return (set = this.getCriticalExtensionOIDs()) != null && !set.isEmpty();
   }

   @Override
   public BigInteger spr_u00AC_/* $VF was: spr¬ */() {
      return this.spr_u201D_.spr_u251C__u21C7_/* $VF was: spr├⇇ */().spr_u00AC_/* $VF was: spr¬ */().spr_u2540_/* $VF was: spr╀ */();
   }

   @Override
   public final void spr_uFE3C_/* $VF was: spr︼ */(PublicKey publickey, String s) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
      Signature signature = null;
      if (!this.spr_u201D_.spr_u2518__u203B_/* $VF was: spr┘※ */().equals(this.spr_u201D_.spr_u251C__u21C7_/* $VF was: spr├⇇ */().spr_u2046_/* $VF was: spr⁆ */())) {
         throw new CertificateException(
            spryffa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ".\u007f\u001ax\u001cb\bd\u00186\u001cz\u001ay\u000f\u007f\t~\u00106\u0014x]u\u0018d\t\u007f\u001b\u007f\u001ew\ts]\u007f\u0013p\u00126\u0013y\t6\u000ew\u0010s]w\u000e6\u0012c\ts\u000f6\u001es\u000fb\u0014p\u0014u\u001cb\u0018"
            )
         );
      }

      (signature = Signature.getInstance(this.spr_u201D_.spr_u2518__u203B_/* $VF was: spr┘※ */().spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */(), s)).initVerify(publickey);

      try {
         signature.update(this.spr_u201D_.spr_u251C__u21C7_/* $VF was: spr├⇇ */().spr_u2018_/* $VF was: spr‘ */());
      } catch (IOException ioexception) {
         throw new SignatureException(sprhhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004b\"\u007f1n(u/:$t\"u%s/}ay$h5s's\"{5\u007fas/|.:.x+\u007f\"n"));
      }

      if (!signature.verify(this.spr_u2046_/* $VF was: spr⁆ */())) {
         throw new InvalidKeyException(
            spryffa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "F\bt\u0011\u007f\u001e6\u0016s\u00046\rd\u0018e\u0018x\ts\u00196\u0013y\t6\u001by\u000f6\u001es\u000fb\u0014p\u0014u\u001cb\u00186\u000e\u007f\u001ax\u001cb\bd\u0018"
            )
         );
      }
   }

   @Override
   public byte[] spr_u2046_/* $VF was: spr⁆ */() {
      return this.spr_u201D_.spr_u2535__u21C7_/* $VF was: spr┵⇇ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
   }

   @Override
   public sprnne spr_u00AE_/* $VF was: spr® */() {
      return new sprnne((sprszm)this.spr_u201D_.spr_u251C__u21C7_/* $VF was: spr├⇇ */().spr_u00AE_/* $VF was: spr® */().spr_u201C_/* $VF was: spr“ */());
   }

   @Override
   public void spr_uFE3B_/* $VF was: spr︻ */(Date date) throws CertificateExpiredException, CertificateNotYetValidException {
      if (date.after(this.spr_u00A9_/* $VF was: spr© */())) {
         throw new CertificateExpiredException(
            new StringBuilder()
               .insert(0, sprhhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("y$h5s's\"{5\u007fa\u007f9j(h$~au/:"))
               .append(this.spr_u00A9_/* $VF was: spr© */())
               .toString()
         );
      }

      if (date.before(this.spr_u2020_/* $VF was: spr† */())) {
         throw new CertificateNotYetValidException(
            new StringBuilder()
               .insert(0, spryffa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001es\u000fb\u0014p\u0014u\u001cb\u00186\u0013y\t6\u000bw\u0011\u007f\u00196\t\u007f\u0011z]"))
               .append(this.spr_u2020_/* $VF was: spr† */())
               .toString()
         );
      }
   }

   @Override
   public Date spr_u00A9_/* $VF was: spr© */() {
      return this.spr_u203C_;
   }

   @Override
   public sprbve spr_u2022_/* $VF was: spr• */() {
      return new sprbve(this.spr_u201D_.spr_u251C__u21C7_/* $VF was: spr├⇇ */().spr_u2022_/* $VF was: spr• */());
   }

   @Override
   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u201D_.spr_u251C__u21C7_/* $VF was: spr├⇇ */().spr_u201D_/* $VF was: spr” */().spr_u2122__u232E_/* $VF was: spr™⌮ */() + 1;
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return this.spr_u201D_.spr_u2018_/* $VF was: spr‘ */();
   }

   @Override
   public Date spr_u2020_/* $VF was: spr† */() {
      return this.spr_u2031_;
   }

   @Override
   public Set getCriticalExtensionOIDs() {
      return this.spr_u253D__u201C_/* $VF was: spr┽“ */(true);
   }

   @Override
   public byte[] getExtensionValue(String s) {
      sprhgm sprhgm;
      sprrdm sprrdm;
      if ((sprhgm = this.spr_u201D_.spr_u251C__u21C7_/* $VF was: spr├⇇ */().spr_u25A1__u201D_/* $VF was: spr□” */()) != null
         && (sprrdm = sprhgm.spr_u2550__u222D_/* $VF was: spr═∭ */(new sprlem(s))) != null) {
         try {
            return sprrdm.spr_u2512__u21AE_/* $VF was: spr┒↮ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
         } catch (Exception exception) {
            throw new RuntimeException(
               new StringBuilder()
                  .insert(0, spryffa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018d\u000fy\u000f6\u0018x\u001ey\u0019\u007f\u0013q]"))
                  .append(exception.toString())
                  .toString()
            );
         }
      } else {
         return null;
      }
   }

   public sprkle(InputStream inputstream) throws IOException {
      this(spr_u2159__u2019_/* $VF was: spr⅙’ */(inputstream));
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (!(object instanceof sprbd)) {
         return false;
      }

      sprbd sprbd = (sprbd)object;

      try {
         byte[] abyte = this.spr_u2018_/* $VF was: spr‘ */();
         byte[] abyte1 = sprbd.spr_u2018_/* $VF was: spr‘ */();
         return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(abyte, abyte1);
      } catch (IOException ioexception) {
         return false;
      }
   }

   public sprkle(byte[] abyte) throws IOException {
      this(new ByteArrayInputStream(abyte));
   }

   @Override
   public boolean[] spr_u203B_/* $VF was: spr※ */() {
      sprgbf sprgbf;
      if ((sprgbf = this.spr_u201D_.spr_u251C__u21C7_/* $VF was: spr├⇇ */().spr_u203B_/* $VF was: spr※ */()) != null) {
         byte[] abyte;
         boolean[] aboolean1 = new boolean[(abyte = sprgbf.spr_u00A7__u00AC_/* $VF was: spr§¬ */()).length * 8 - sprgbf.spr_u258C__uFEFF__u2014_/* $VF was: spr▌﻿— */()];
         boolean flag = true;
         boolean[] aboolean = aboolean1;

         int i;
         for (int j = i = 0; j != aboolean.length; j = ++i) {
            aboolean[i] = (abyte[i / 8] & 128 >>> i % 8) != 0;
         }

         return aboolean;
      } else {
         return null;
      }
   }

   @Override
   public void spr_u2122_/* $VF was: spr™ */() throws CertificateExpiredException, CertificateNotYetValidException {
      this.spr_uFE3B_/* $VF was: spr︻ */(new Date());
   }

   @Override
   public int hashCode() {
      try {
         return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2018_/* $VF was: spr‘ */());
      } catch (IOException ioexception) {
         return 0;
      }
   }

   @Override
   public sprfle[] spr_u2042_/* $VF was: spr⁂ */() {
      sprszm sprszm;
      sprfle[] asprfle1 = new sprfle[(sprszm = this.spr_u201D_.spr_u251C__u21C7_/* $VF was: spr├⇇ */().spr_u2042_/* $VF was: spr⁂ */()).spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprfle[] asprfle = asprfle1;

      int i;
      for (int j = i = 0; j != sprszm.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
         int k = i;
         sprfle sprfle = new sprfle(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprfle[k] = sprfle;
      }

      return asprfle;
   }

   @Override
   public sprfle[] spr_u00B6_/* $VF was: spr¶ */(String s) {
      sprszm sprszm = this.spr_u201D_.spr_u251C__u21C7_/* $VF was: spr├⇇ */().spr_u2042_/* $VF was: spr⁂ */();
      ArrayList arraylist = new ArrayList();

      int i;
      for (int j = i = 0; j != sprszm.spr_u2339_/* $VF was: spr⌹ */(); j = ++i) {
         sprfle sprfle;
         if ((sprfle = new sprfle(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(i))).spr_u203C__u201C_/* $VF was: spr‼“ */().equals(s)) {
            arraylist.add(sprfle);
         }
      }

      if (arraylist.size() == 0) {
         return null;
      }

      sprfle[] asprfle = new sprfle[arraylist.size()];
      boolean flag = true;
      return (com.spire.presentation.packages.sprfle[])arraylist.toArray(asprfle);
   }

   @Override
   public Set getNonCriticalExtensionOIDs() {
      return this.spr_u253D__u201C_/* $VF was: spr┽“ */(false);
   }

   private /* synthetic */ Set spr_u253D__u201C_(boolean arg0) {
        sprhgm sprhgm2 = this.spr_u201D_.spr_u251C__u21C7_().spr_u25A1__u201D_();
        if (sprhgm2 != null) {
            HashSet<String> hashSet = new HashSet<String>();
            Enumeration enumeration = sprhgm2.spr_u201C__u21C7_();
            while (enumeration.hasMoreElements()) {
                sprlem sprlem2 = (sprlem)enumeration.nextElement();
                if (sprhgm2.spr_u2550__u222D_(sprlem2).spr_u2013__u21C7_() != arg0) continue;
                hashSet.add(sprlem2.spr_u2539__u2018_());
            }
            return hashSet;
        }
        return null;
    }

   private static com.spire.presentation.packages.sprkim spr_u2159__u2019_(java.io.InputStream arg0) throws java.io.IOException {
      try {
         com.spire.presentation.packages.sprrzm recoveredValue1 = new com.spire.presentation.packages.sprrzm((java.io.InputStream)(arg0));
         com.spire.presentation.packages.sprxgf recoveredValue2 = ((com.spire.presentation.packages.sprrzm)(recoveredValue1)).spr_u2500__uFEFF__u2014_();
         com.spire.presentation.packages.sprkim recoveredValue3 = com.spire.presentation.packages.sprkim.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
         return (com.spire.presentation.packages.sprkim)(recoveredValue3);
      } catch (java.io.IOException recoveredValue4) {
         throw recoveredValue4;
      } catch (java.lang.Exception recoveredValue5) {
         java.io.IOException recoveredValue15 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhhf.spr_u2156__u201C_((java.lang.String)(("$b\"\u007f1n(u/:%\u007f\"u%s/}ay$h5s's\"{5\u007fai5h4y5o3\u007f{:"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue5)).toString())))))).toString())));
         throw recoveredValue15;
      }
   }
}
