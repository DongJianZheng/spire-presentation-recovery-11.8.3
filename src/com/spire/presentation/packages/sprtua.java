package com.spire.presentation.packages;


import com.spire.presentation.packages.sprchk;
import com.spire.presentation.packages.sprfje;
import com.spire.presentation.packages.spriwa;
import com.spire.presentation.packages.sprlqe;
import com.spire.presentation.packages.sprmee;
import com.spire.presentation.packages.sprpse;
import com.spire.presentation.packages.sprtzd;
import com.spire.presentation.packages.spruhe;
import com.spire.presentation.packages.sprvva;
import com.spire.presentation.packages.sprx;
import com.spire.presentation.packages.sprxue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.io.IOException;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.Collection;

public class sprtua {
   public static Collection spr_u25A2__u2019_/* $VF was: spr▢’ */(X509Certificate x509certificate) throws CertificateParsingException {
      return spr_u2030__u201C_/* $VF was: spr‰“ */(x509certificate.getExtensionValue(sprfje.spr_u00A9_.spr_u2539__u2018_/* $VF was: spr┹‘ */()));
   }

   public static Collection spr_u2242__u201C_/* $VF was: spr≂“ */(X509Certificate x509certificate) throws CertificateParsingException {
      return spr_u2030__u201C_/* $VF was: spr‰“ */(x509certificate.getExtensionValue(sprfje.spr_u201D_.spr_u2539__u2018_/* $VF was: spr┹‘ */()));
   }

   public static sprvva spr_u2243__u201C_/* $VF was: spr≃“ */(byte[] abyte) throws IOException {
      return sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */(((sprxue)sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte)).spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 1;
      int k1 = (3 ^ 5) << 4 ^ 5;
      int l1 = (3 ^ 5) << 3 ^ 5;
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

   private static /* synthetic */ Collection spr_u2030__u201C_(byte[] arg0) throws CertificateParsingException {
        if (arg0 == null) {
            return Collections.EMPTY_LIST;
        }
        try {
            Enumeration enumeration;
            ArrayList arrayList = new ArrayList();
            Enumeration enumeration2 = enumeration = sprpse.spr_u2531__u201C_((Object)sprtua.spr_u2243__u201C_(arg0)).spr_u2532__u222B_();
            while (true) {
                ArrayList arrayList2;
                if (!enumeration2.hasMoreElements()) {
                    return Collections.unmodifiableCollection(arrayList);
                }
                sprmee sprmee2 = sprmee.spr_u2531__u201C_(enumeration.nextElement());
                ArrayList<Object> arrayList3 = new ArrayList<Object>();
                sprmee sprmee3 = sprmee2;
                arrayList3.add(spriwa.spr_u2449__u201D_((int)sprmee3.spr_u2502__uFEFF__u2014_()));
                switch (sprmee3.spr_u2502__uFEFF__u2014_()) {
                    case 0: 
                    case 3: 
                    case 5: {
                        arrayList3.add(sprmee2.spr_u232D__uFEFF__u2014_().spr_u201C_());
                        arrayList2 = arrayList;
                        break;
                    }
                    case 4: {
                        arrayList3.add(spruhe.spr_u2531__u201C_((Object)sprmee2.spr_u232D__uFEFF__u2014_()).toString());
                        arrayList2 = arrayList;
                        break;
                    }
                    case 1: 
                    case 2: 
                    case 6: {
                        arrayList3.add(((sprx)sprmee2.spr_u232D__uFEFF__u2014_()).spr_u2327_());
                        arrayList2 = arrayList;
                        break;
                    }
                    case 8: {
                        arrayList3.add(sprtzd.spr_u2531__u201C_((Object)sprmee2.spr_u232D__uFEFF__u2014_()).spr_u2539__u2018_());
                        arrayList2 = arrayList;
                        break;
                    }
                    case 7: {
                        arrayList3.add(sprlqe.spr_u2531__u201C_((Object)sprmee2.spr_u232D__uFEFF__u2014_()).spr_u222D__u21C6_());
                        arrayList2 = arrayList;
                        break;
                    }
                    default: {
                        throw new IOException(new StringBuilder().insert(0, sprchk.spr_u2156__u201C_((String)"$}\u0002<\u0012}\u0001<\bi\u000b~\u0003n\\<")).append(sprmee2.spr_u2502__uFEFF__u2014_()).toString());
                    }
                }
                arrayList2.add(arrayList3);
                enumeration2 = enumeration;
            }
        }
        catch (Exception exception) {
            throw new CertificateParsingException(exception.getMessage());
        }
    }
}
