package com.spire.presentation.packages;

import java.security.cert.PKIXParameters;
import java.security.cert.X509CRL;
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.security.cert.CertStore;
import java.security.cert.CertStoreException;

public abstract class sprgkg {
   public static Set spr_u322B__u20E1__u2328_/* $VF was: spr㈫⃡⌨ */(sprwng sprwng, PKIXParameters pkixparameters) throws sprglg {
      return spr_u251A__u2327_/* $VF was: spr┚⌧ */(new sprwck(sprwng).spr_u2535__u2013_/* $VF was: spr┵– */(), pkixparameters);
   }

   public static Set spr_u251A__u2327_/* $VF was: spr┚⌧ */(sprlxj sprlxj, PKIXParameters pkixparameters) throws sprglg {
      HashSet hashset = new HashSet();

      try {
         spr_u215F__u2327_/* $VF was: spr⅟⌧ */(hashset, sprlxj, pkixparameters.getCertStores());
         return hashset;
      } catch (sprglg sprglg) {
         throw new sprglg(sprctl.spr_u2156__u201C_/* $VF was: spr⅖“ */("K/m2~#g8`wa5z6g9g9iwm8c'b2z2.\u0014\\\u001b}y"), sprglg);
      }
   }

   public static Set spr_u2247__u2326_/* $VF was: spr≇⌦ */(sprlxj sprlxj, Date date, List list, List list1) throws sprglg {
      HashSet hashset = new HashSet();

      try {
         spr_u215F__u2327_/* $VF was: spr⅟⌧ */(hashset, sprlxj, list1);
         spr_u215F__u2327_/* $VF was: spr⅟⌧ */(hashset, sprlxj, list);
      } catch (sprglg sprglg) {
         throw new sprglg(sprixl.spr_u2156__u201C_/* $VF was: spr⅖“ */("~7X*K;R UoT-O.R!R!\\oX V?W*O*\u001b\fi\u0003Ha"), sprglg);
      }

      HashSet hashset1 = new HashSet();
      Iterator iterator = hashset.iterator();

      while (iterator.hasNext()) {
         X509CRL x509crl;
         Date date1;
         if ((date1 = (x509crl = (X509CRL)iterator.next()).getNextUpdate()) == null || date1.after(date)) {
            X509Certificate x509certificate = sprlxj.spr_u215B__u2440_/* $VF was: spr⅛⑀ */();
            if (null == x509certificate || x509crl.getThisUpdate().before(x509certificate.getNotAfter())) {
               hashset1.add(x509crl);
            }
         }
      }

      return hashset1;
   }

   private static void spr_u215F__u2327_(HashSet arg0, sprlxj arg1, List arg2) throws sprglg {
      sprglg var3 = null;
      boolean var4 = false;
      Iterator var5 = arg2.iterator();

      while(var5.hasNext()) {
         Object var6;
         if ((var6 = var5.next()) instanceof sprug) {
            sprug var7 = (sprug)var6;

            try {
               arg0.addAll(var7.spr_u2159_(arg1));
               var4 = true;
            } catch (sprine var9) {
               var3 = new sprglg(sprctl.spr_u2156__u201C_("\u0012v4k'z>a9.$k6|4f>`0.>`wVy;g7wM\u0005Bw}#a%ky"), var9);
            }
         } else {
            CertStore var11 = (CertStore)var6;

            try {
               arg0.addAll(sprlxj.spr_u00A7__u2440_(arg1, var11));
               var4 = true;
            } catch (CertStoreException var10) {
               var3 = new sprglg(sprixl.spr_u2156__u201C_("\nC,^?O&T!\u001b<^.I,S&U(\u001b&Uoca\u000e\u007f\u0002ox\u001dwoH;T=^a"), var10);
            }
         }
      }

      if (!var4 && var3 != null) {
         throw var3;
      }
   }
}
