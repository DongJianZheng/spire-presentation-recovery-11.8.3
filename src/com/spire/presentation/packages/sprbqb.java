package com.spire.presentation.packages;

import java.security.cert.CertStore;
import java.security.cert.CertStoreException;
import java.util.Collection;
import java.util.List;

import java.security.cert.PKIXParameters;
import java.security.cert.X509CRL;
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class sprbqb {
   public Set spr_u2524__u2031_/* $VF was: spr┤‱ */(sprgva sprgva, sprlsa sprlsa, Date date) throws sprakb {
      HashSet hashset = new HashSet();

      try {
         hashset.addAll(this.spr_u2022__u2031_/* $VF was: spr•‱ */(sprgva, sprlsa.spr_u250C__u2021_/* $VF was: spr┌‡ */()));
         hashset.addAll(this.spr_u2022__u2031_/* $VF was: spr•‱ */(sprgva, sprlsa.spr_u25A5__u201D_/* $VF was: spr▥” */()));
         hashset.addAll(this.spr_u2022__u2031_/* $VF was: spr•‱ */(sprgva, sprlsa.getCertStores()));
      } catch (sprakb sprakb) {
         throw new sprakb(sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */("D2b/q>h%ojn(u+h$h$fjb%l:m/u/!\tS\u0006rd"), sprakb);
      }

      HashSet hashset1 = new HashSet();
      Date date1 = date;
      if (sprlsa.getDate() != null) {
         date1 = sprlsa.getDate();
      }

      Iterator iterator = hashset.iterator();

      while (iterator.hasNext()) {
         X509CRL x509crl;
         if ((x509crl = (X509CRL)iterator.next()).getNextUpdate().after(date1)) {
            X509Certificate x509certificate;
            if ((x509certificate = sprgva.getCertificateChecking()) != null) {
               if (x509crl.getThisUpdate().before(x509certificate.getNotAfter())) {
                  hashset1.add(x509crl);
               }
            } else {
               hashset1.add(x509crl);
            }
         }
      }

      return hashset1;
   }

   public Set spr_u251A__u2030_/* $VF was: spr┚‰ */(sprgva sprgva, PKIXParameters pkixparameters) throws sprakb {
      HashSet hashset = new HashSet();

      try {
         hashset.addAll(this.spr_u2022__u2031_/* $VF was: spr•‱ */(sprgva, pkixparameters.getCertStores()));
         return hashset;
      } catch (sprakb sprakb) {
         throw new sprakb(spraqe.spr_u2156__u201C_/* $VF was: spr⅖“ */("LPjMy\\`Gg\bfJ}I`F`Fn\bjGdXeM}M)k[dz\u0006"), sprakb);
      }
   }

   private final Collection spr_u2022__u2031_(sprgva arg0, List arg1) throws sprakb {
      HashSet var3 = new HashSet();
      Iterator var4 = arg1.iterator();
      sprakb var5 = null;
      boolean var6 = false;

      while(var4.hasNext()) {
         Object var7;
         if ((var7 = var4.next()) instanceof sprmoa) {
            sprmoa var8 = (sprmoa)var7;

            try {
               var3.addAll(var8.spr_u2019_(arg0));
               var6 = true;
            } catch (sprzwa var10) {
               var5 = new sprakb(sprxcja.spr_u2156__u201C_("\u000fy)d:u#n$!9d+s)i#o-!#ojYd4z8jB\u0018Mjr>n8dd"), var10);
            }
         } else {
            CertStore var12 = (CertStore)var7;

            try {
               var3.addAll(var12.getCRLs(arg0));
               var6 = true;
            } catch (CertStoreException var11) {
               var5 = new sprakb(spraqe.spr_u2156__u201C_("mqKlX}AfF)[lI{KaAgO)Ag\bQ\u0006<\u00180\bJzE\bz\\fZl\u0006"), var11);
            }
         }
      }

      if (!var6 && var5 != null) {
         throw var5;
      } else {
         return var3;
      }
   }
}
