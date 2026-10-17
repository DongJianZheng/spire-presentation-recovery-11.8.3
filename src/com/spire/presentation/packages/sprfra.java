package com.spire.presentation.packages;


import com.spire.presentation.packages.spraua;
import com.spire.presentation.packages.sprawa;
import com.spire.presentation.packages.sprbne;
import com.spire.presentation.packages.sprgle;
import com.spire.presentation.packages.sprmra;
import com.spire.presentation.packages.sprnek;
import com.spire.presentation.packages.sprnfe;
import com.spire.presentation.packages.sprrva;
import com.spire.presentation.packages.sprszd;
import com.spire.presentation.packages.sprtie;
import com.spire.presentation.packages.sprtzd;
import com.spire.presentation.packages.sprylaa;
import com.spire.presentation.packages.sprz;
import com.spire.presentation.packages.sprzra;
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
public class sprfra implements sprz {
   private Date spr_u203C_;
   private Date spr_u201D_;
   private sprnfe spr_u2031_;

   @Override
   public Set getNonCriticalExtensionOIDs() {
      return this.spr_u253D__u201C_/* $VF was: spr┽“ */(false);
   }

   @Override
   public byte[] spr_u2046_/* $VF was: spr⁆ */() {
      return this.spr_u2031_.spr_u2535__u21C7_/* $VF was: spr┵⇇ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */();
   }

   @Override
   public sprawa[] spr_u2042_/* $VF was: spr⁂ */() {
      sprbne sprbne;
      sprawa[] asprawa1 = new sprawa[(sprbne = this.spr_u2031_.spr_u251C__u21C7_/* $VF was: spr├⇇ */().spr_u2042_/* $VF was: spr⁂ */()).spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprawa[] asprawa = asprawa1;

      int i;
      for (int j = i = 0; j != sprbne.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
         int k = i;
         sprawa sprawa = new sprawa(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprawa[k] = sprawa;
      }

      return asprawa;
   }

   @Override
   public Date spr_u00A9_/* $VF was: spr© */() {
      return this.spr_u203C_;
   }

   public sprfra(InputStream inputstream) throws IOException {
      this(spr_u2159__u2019_/* $VF was: spr⅙’ */(inputstream));
   }

   public sprfra(byte[] abyte) throws IOException {
      this(new ByteArrayInputStream(abyte));
   }

   @Override
   public final void spr_uFE3C_/* $VF was: spr︼ */(PublicKey publickey, String s) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
      Signature signature = null;
      if (!this.spr_u2031_.spr_u2518__u203B_/* $VF was: spr┘※ */().equals(this.spr_u2031_.spr_u251C__u21C7_/* $VF was: spr├⇇ */().spr_u2046_/* $VF was: spr⁆ */())) {
         throw new CertificateException(
            sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "(n\u001ci\u001as\u000eu\u001e'\u001ak\u001ch\tn\u000fo\u0016'\u0012i[d\u001eu\u000fn\u001dn\u0018f\u000fb[n\u0015a\u0014'\u0015h\u000f'\bf\u0016b[f\b'\u0014r\u000fb\t'\u0018b\ts\u0012a\u0012d\u001as\u001e"
            )
         );
      }

      (signature = Signature.getInstance(this.spr_u2031_.spr_u2518__u203B_/* $VF was: spr┘※ */().spr_u2517__u21C6_/* $VF was: spr┗⇆ */().spr_u2539__u2018_/* $VF was: spr┹‘ */(), s))
         .initVerify(publickey);

      try {
         signature.update(this.spr_u2031_.spr_u251C__u21C7_/* $VF was: spr├⇇ */().spr_u2018_/* $VF was: spr‘ */());
      } catch (IOException ioexception) {
         throw new SignatureException(sprylaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("NJhW{Fb]e\u0012n\\h]o[eU+Qn@\u007f[m[hS\u007fW+[eTd\u0012dPaWhF"));
      }

      if (!signature.verify(this.spr_u2046_/* $VF was: spr⁆ */())) {
         throw new InvalidKeyException(
            sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "W\u000ee\u0017n\u0018'\u0010b\u0002'\u000bu\u001et\u001ei\u000fb\u001f'\u0015h\u000f'\u001dh\t'\u0018b\ts\u0012a\u0012d\u001as\u001e'\bn\u001ci\u001as\u000eu\u001e"
            )
         );
      }
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (!(object instanceof sprz)) {
         return false;
      }

      sprz sprz = (sprz)object;

      try {
         byte[] abyte = this.spr_u2018_/* $VF was: spr‘ */();
         byte[] abyte1 = sprz.spr_u2018_/* $VF was: spr‘ */();
         return sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(abyte, abyte1);
      } catch (IOException ioexception) {
         return false;
      }
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */();
   }

   @Override
   public sprrva spr_u00AE_/* $VF was: spr® */() {
      return new sprrva((sprbne)this.spr_u2031_.spr_u251C__u21C7_/* $VF was: spr├⇇ */().spr_u00AE_/* $VF was: spr® */().spr_u222E__u201C_/* $VF was: spr∮“ */());
   }

   @Override
   public boolean hasUnsupportedCriticalExtension() {
      Set set;
      return (set = this.getCriticalExtensionOIDs()) != null && !set.isEmpty();
   }

   @Override
   public int hashCode() {
      try {
         return sprzra.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2018_/* $VF was: spr‘ */());
      } catch (IOException ioexception) {
         return 0;
      }
   }

   @Override
   public Set getCriticalExtensionOIDs() {
      return this.spr_u253D__u201C_/* $VF was: spr┽“ */(true);
   }

   @Override
   public Date spr_u2020_/* $VF was: spr† */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_uFE3B_/* $VF was: spr︻ */(Date date) throws CertificateExpiredException, CertificateNotYetValidException {
      if (date.after(this.spr_u00A9_/* $VF was: spr© */())) {
         throw new CertificateExpiredException(
            new StringBuilder()
               .insert(0, sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018b\ts\u0012a\u0012d\u001as\u001e'\u001e\u007f\u000bn\tb\u001f'\u0014i["))
               .append(this.spr_u00A9_/* $VF was: spr© */())
               .toString()
         );
      }

      if (date.before(this.spr_u2020_/* $VF was: spr† */())) {
         throw new CertificateNotYetValidException(
            new StringBuilder()
               .insert(0, sprylaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Qn@\u007f[m[hS\u007fW+\\dF+Dj^bV+Fb^g\u0012"))
               .append(this.spr_u2020_/* $VF was: spr† */())
               .toString()
         );
      }
   }

   @Override
   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2031_.spr_u251C__u21C7_/* $VF was: spr├⇇ */().spr_u201D_/* $VF was: spr” */().spr_u2540_/* $VF was: spr╀ */().intValue() + 1;
   }

   @Override
   public spraua spr_u2022_/* $VF was: spr• */() {
      return new spraua(this.spr_u2031_.spr_u251C__u21C7_/* $VF was: spr├⇇ */().spr_u2022_/* $VF was: spr• */());
   }

   @Override
   public byte[] getExtensionValue(String s) {
      sprszd sprszd;
      sprtie sprtie;
      if ((sprszd = this.spr_u2031_.spr_u251C__u21C7_/* $VF was: spr├⇇ */().spr_u25A1__u201D_/* $VF was: spr□” */()) != null
         && (sprtie = sprszd.spr_u2530__u201D_/* $VF was: spr┰” */(new sprtzd(s))) != null) {
         try {
            return sprtie.spr_u2512__u21AE_/* $VF was: spr┒↮ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
         } catch (Exception exception) {
            throw new RuntimeException(
               new StringBuilder()
                  .insert(0, sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eu\th\t'\u001ei\u0018h\u001fn\u0015`["))
                  .append(exception.toString())
                  .toString()
            );
         }
      } else {
         return null;
      }
   }

   @Override
   public boolean[] spr_u203B_/* $VF was: spr※ */() {
      sprmra sprmra;
      if ((sprmra = this.spr_u2031_.spr_u251C__u21C7_/* $VF was: spr├⇇ */().spr_u203B_/* $VF was: spr※ */()) != null) {
         byte[] abyte;
         boolean[] aboolean1 = new boolean[(abyte = sprmra.spr_u00A7__u00AC_/* $VF was: spr§¬ */()).length * 8 - sprmra.spr_u258C__uFEFF__u2014_/* $VF was: spr▌﻿— */()];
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

   public sprfra(sprnfe sprnfe) throws IOException {
      this.spr_u2031_ = sprnfe;

      try {
         this.spr_u203C_ = sprnfe.spr_u251C__u21C7_/* $VF was: spr├⇇ */().spr_u251C__u21C6_/* $VF was: spr├⇆ */().spr_u252B__u21C7_/* $VF was: spr┫⇇ */().spr_u2557__u2031_/* $VF was: spr╗‱ */();
         this.spr_u201D_ = sprnfe.spr_u251C__u21C7_/* $VF was: spr├⇇ */().spr_u251C__u21C6_/* $VF was: spr├⇆ */().spr_u2517__u21C7_/* $VF was: spr┗⇇ */().spr_u2557__u2031_/* $VF was: spr╗‱ */();
      } catch (ParseException parseexception) {
         throw new IOException(sprylaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\\}Sg[o\u0012oS\u007fS+A\u007f@~Q\u007fGyW+[e\u0012hWyFbTbQjFn\u0013"));
      }
   }

   @Override
   public sprawa[] spr_u00B6_/* $VF was: spr¶ */(String s) {
      sprbne sprbne = this.spr_u2031_.spr_u251C__u21C7_/* $VF was: spr├⇇ */().spr_u2042_/* $VF was: spr⁂ */();
      ArrayList arraylist = new ArrayList();

      int i;
      for (int j = i = 0; j != sprbne.spr_u2339_/* $VF was: spr⌹ */(); j = ++i) {
         sprawa sprawa;
         if ((sprawa = new sprawa(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(i))).spr_u203C__u201C_/* $VF was: spr‼“ */().equals(s)) {
            arraylist.add(sprawa);
         }
      }

      if (arraylist.size() == 0) {
         return null;
      }

      sprawa[] asprawa = new sprawa[arraylist.size()];
      boolean flag = true;
      return (com.spire.presentation.packages.sprawa[])arraylist.toArray(asprawa);
   }

   @Override
   public BigInteger spr_u00AC_/* $VF was: spr¬ */() {
      return this.spr_u2031_.spr_u251C__u21C7_/* $VF was: spr├⇇ */().spr_u00AC_/* $VF was: spr¬ */().spr_u2540_/* $VF was: spr╀ */();
   }

   private /* synthetic */ Set spr_u253D__u201C_(boolean arg0) {
        sprszd sprszd2 = this.spr_u2031_.spr_u251C__u21C7_().spr_u25A1__u201D_();
        if (sprszd2 != null) {
            HashSet<String> hashSet = new HashSet<String>();
            Enumeration enumeration = sprszd2.spr_u201C__u21C7_();
            while (enumeration.hasMoreElements()) {
                sprtzd sprtzd2 = (sprtzd)enumeration.nextElement();
                if (sprszd2.spr_u2530__u201D_(sprtzd2).spr_u2013__u21C7_() != arg0) continue;
                hashSet.add(sprtzd2.spr_u2539__u2018_());
            }
            return hashSet;
        }
        return null;
    }


    private static  sprnfe spr_u2159__u2019_(InputStream arg0) throws IOException {
        try {
            return sprnfe.spr_u2531__u201C_(new sprgle(arg0).spr_u2500__uFEFF__u2014_());
        }
        catch (IOException iOException) {
            throw iOException;
        }
        catch (Exception exception) {
            throw new IOException(new StringBuilder().insert(0, sprylaa.spr_u2156__u201C_("nJhW{Fb]e\u0012oWh]o[eU+Qn@\u007f[m[hS\u007fW+A\u007f@~Q\u007fGyW1\u0012")).append(exception.toString()).toString());
        }
    }
}
