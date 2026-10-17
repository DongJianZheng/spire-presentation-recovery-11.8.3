package com.spire.presentation.packages;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;

public final class sprhyp {
   public static final sprhyp spr_u201D_ = new sproyp().spr_u2535__u2013_/* $VF was: spr┵– */();
   private final Map<String, Set<sprvrp>> spr_u2031_;

   public Set<sprvrp> spr_u2592__u2533_/* $VF was: spr▒┳ */(String s) {
      Set set = this.spr_u2031_.get(s);
      Set set1 = null;
      int i = s.indexOf(46);
      int j = s.lastIndexOf(46);
      if (i != j) {
         set1 = this.spr_u2031_.get(new StringBuilder().insert(0, sprvei.spr_u2156__u201C_/* $VF was: spr⅖“ */("y(")).append(s.substring(i + 1)).toString());
      }

      if (set == null && set1 == null) {
         return null;
      } else if (set != null && set1 != null) {
         LinkedHashSet linkedhashset;
         (linkedhashset = new LinkedHashSet()).addAll(set);
         linkedhashset.addAll(set1);
         return linkedhashset;
      } else {
         return set != null ? set : set1;
      }
   }

   public void spr_u2020__u2533_/* $VF was: spr†┳ */(String s, List<Certificate> list) throws SSLPeerUnverifiedException {
      Set set;
      if ((set = this.spr_u2592__u2533_/* $VF was: spr▒┳ */(s)) != null) {
         int i = 0;
         int j = list.size();

         for (int i1 = i; i1 < j; i1 = ++i) {
            X509Certificate x509certificate = (X509Certificate)list.get(i);
            if (set.contains(spr_u257C__u2534_/* $VF was: spr╼┴ */(x509certificate))) {
               return;
            }
         }

         StringBuilder stringbuilder = new StringBuilder()
            .insert(
               0,
               sprrbz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "+\t\u001a\u0018\u0001\n\u0001\u000f\t\u0018\rL\u0018\u0005\u0006\u0002\u0001\u0002\u000fL\u000e\r\u0001\u0000\u001d\u001e\rM"
               )
            )
            .append(sprvei.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y&sV6c!&0c!r:`:e2r6&0n2o=<"));
         j = 0;
         int k = list.size();

         for (int l = j; l < k; l = j) {
            X509Certificate x509certificate1 = (X509Certificate)list.get(j);
            StringBuilder stringbuilder1 = stringbuilder.append(sprrbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("fHLHL"))
               .append(spr_u2026__u2533_/* $VF was: spr…┳ */(x509certificate1))
               .append(": ");
            j++;
            stringbuilder1.append(x509certificate1.getSubjectDN().getName());
         }

         stringbuilder.append(sprvei.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fs&\u0003o=h6bse6t'o5o0g'c &5i!&")).append(s).append(":");
         Iterator iterator = set.iterator();
         Iterator iterator1 = iterator;

         while (iterator1.hasNext()) {
            sprvrp sprvrp = (sprvrp)iterator.next();
            iterator1 = iterator;
            stringbuilder.append(sprrbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("bLHLH\u001f\u0000\rYC")).append(sprvrp.spr_u257F__u2536_/* $VF was: spr╿┶ */());
         }

         throw new SSLPeerUnverifiedException(stringbuilder.toString());
      }
   }

   /** @deprecated */
   public void spr_u2579__u2533_/* $VF was: spr╹┳ */(String s, Certificate... acertificate) throws SSLPeerUnverifiedException {
      this.spr_u2020__u2533_/* $VF was: spr†┳ */(s, Arrays.asList(acertificate));
   }

   public static String spr_u2026__u2533_/* $VF was: spr…┳ */(Certificate certificate) {
      if (!(certificate instanceof X509Certificate)) {
         throw new IllegalArgumentException(sprvei.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010c!r:`:e2r6&#o=h:h4&!c\"s:t6us^f6j&0c!r:`:e2r6u"));
      } else {
         return new StringBuilder()
            .insert(0, sprrbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f\u0000\rYC"))
            .append(spr_u257C__u2534_/* $VF was: spr╼┴ */((X509Certificate)certificate).spr_u257F__u2536_/* $VF was: spr╿┶ */())
            .toString();
      }
   }

   private static sprvrp spr_u257C__u2534_(X509Certificate arg0) {
      return sprtpp.spr_u2525__u2535_(sprvrp.spr_u2022__u2536_(arg0.getPublicKey().getEncoded()));
   }

   private sprhyp(com.spire.presentation.packages.sproyp arg0) {
      super();
      java.util.Map recoveredValue0 = com.spire.presentation.packages.sproyp.spr_u2153__u2534_((com.spire.presentation.packages.sproyp)(arg0));
      java.util.Map recoveredValue1 = com.spire.presentation.packages.sprtpp.spr_u06E9__u2535_((java.util.Map)(recoveredValue0));
      this.spr_u2031_ = recoveredValue1;
   }

   public sprhyp(com.spire.presentation.packages.sproyp arg0, com.spire.presentation.packages.sprxgq arg1) {
      this((com.spire.presentation.packages.sproyp)(arg0));
   }
}
