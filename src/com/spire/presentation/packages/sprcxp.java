package com.spire.presentation.packages;


import com.spire.presentation.packages.sprgaa;
import com.spire.presentation.packages.sprtiha;
import com.spire.presentation.packages.sprvub;
import java.security.GeneralSecurityException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

public final class sprcxp {
   private final sprgaa spr_u201D_;
   private static final int spr_u2031_ = 9;

   public List<Certificate> spr_u2339__u2536_/* $VF was: spr⌹┶ */(List<Certificate> list) throws SSLPeerUnverifiedException {
      ArrayDeque arraydeque = new ArrayDeque(list);
      ArrayList arraylist;
      (arraylist = new ArrayList()).add(arraydeque.removeFirst());
      boolean flag = false;
      int i = 0;

      for (int j = i; j < 9; j = ++i) {
         X509Certificate x509certificate = (X509Certificate)arraylist.get(arraylist.size() - 1);
         X509Certificate x509certificate1;
         if ((x509certificate1 = this.spr_u201D_.spr_u25A5__u00AE_/* $VF was: spr▥® */(x509certificate)) == null) {
            Iterator iterator = arraydeque.iterator();

            X509Certificate x509certificate2;
            do {
               if (!iterator.hasNext()) {
                  if (flag) {
                     return arraylist;
                  }

                  throw new SSLPeerUnverifiedException(
                     new StringBuilder()
                        .insert(0, sprtiha.spr_u2156__u201C_/* $VF was: spr⅖“ */("rg]jQb\u0014r[&RoZb\u0014g\u0014rFsGrQb\u0014eQt@&@nUr\u0014u]aZcP&"))
                        .append(x509certificate)
                        .toString()
                  );
               }

               x509certificate2 = (X509Certificate)iterator.next();
            } while (!this.spr_u25A5__u2536_/* $VF was: spr▥┶ */(x509certificate, x509certificate2));

            iterator.remove();
            arraylist.add(x509certificate2);
         } else {
            if (arraylist.size() > 1 || !x509certificate.equals(x509certificate1)) {
               arraylist.add(x509certificate1);
            }

            if (this.spr_u25A5__u2536_/* $VF was: spr▥┶ */(x509certificate1, x509certificate1)) {
               return arraylist;
            }

            flag = true;
         }
      }

      throw new SSLPeerUnverifiedException(
         new StringBuilder()
            .insert(0, sprvub.spr_u2156__u201C_/* $VF was: spr⅖“ */("(4\u0019%\u00027\u00022\n%\u000eq\b9\n8\u0005q\u001f>\u0004q\u0007>\u00056Qq"))
            .append(arraylist)
            .toString()
      );
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3 ^ 1;
      int k1 = 2 ^ 5;
      int l1 = (2 ^ 5) << 3 ^ 5;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public sprcxp(sprgaa sprgaa) {
      this.spr_u201D_ = sprgaa;
   }

   private /* synthetic */ boolean spr_u25A5__u2536_(X509Certificate arg0, X509Certificate arg1) {
        if (!((Object)arg0.getIssuerDN()).equals(arg1.getSubjectDN())) {
            return false;
        }
        try {
            arg0.verify(arg1.getPublicKey());
            return true;
        }
        catch (GeneralSecurityException generalSecurityException) {
            return false;
        }
    }
}
