package com.spire.presentation.packages;


import com.spire.presentation.packages.sprchl;
import com.spire.presentation.packages.sprck;
import com.spire.presentation.packages.spreuh;
import com.spire.presentation.packages.sprggp;
import com.spire.presentation.packages.sprgpr;
import com.spire.presentation.packages.sprgxh;
import com.spire.presentation.packages.sprhdf;
import com.spire.presentation.packages.sprhfm;
import com.spire.presentation.packages.sprlsh;
import com.spire.presentation.packages.sprmvh;
import com.spire.presentation.packages.sprnhm;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.TreeSet;

public class sprcdh {
   private static final int spr_u2031_ = 16;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 3 ^ 2;
      int l1 = (2 ^ 5) << 3 ^ 1;
      int i2 = (3 ^ 5) << 3 ^ 3;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public static void main(String[] astring) {
      int i;
      if (astring.length > 0) {
         for (int j = i = 0; j < astring.length; j = i) {
            spr_u203B__u233A_/* $VF was: spr※⌺ */(astring[i++]);
         }
      } else {
         TreeSet treeset;
         (treeset = new TreeSet(spr_uFE34__u233A_/* $VF was: spr︴⌺ */(sprnhm.spr_u2542__u2019_/* $VF was: spr╂’ */())))
            .addAll(spr_uFE34__u233A_/* $VF was: spr︴⌺ */(sprchl.spr_u2542__u2019_/* $VF was: spr╂’ */()));
         Iterator iterator = treeset.iterator();

         for (Iterator iterator1 = iterator; iterator1.hasNext(); iterator1 = iterator) {
            spr_u203B__u233A_/* $VF was: spr※⌺ */((String)iterator.next());
         }
      }
   }

   public static void spr_u2593__u233A_/* $VF was: spr▓⌺ */(sprhfm sprhfm) {
      if (sprhfm == null) {
         throw new NullPointerException(sprggp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002Y"));
      }

      spr_u00B6__u233B_/* $VF was: spr¶⌻ */(sprhfm, sprgpr.spr_u2156__u201C_/* $VF was: spr⅖“ */("[Y)G)C0BY"));
   }

   private static /* synthetic */ void spr_u203B__u233A_(String arg0) {
        sprhfm sprhfm2 = sprchl.spr_u2507__u06E9_((String)arg0);
        if (sprhfm2 == null && (sprhfm2 = sprnhm.spr_u2507__u06E9_((String)arg0)) == null) {
            System.err.println(new StringBuilder().insert(0, sprgpr.spr_u2156__u201C_((String)"2b\fb\b{\t,\u0004y\u0015z\u00026G")).append(arg0).toString());
            return;
        }
        sprcdh.spr_u00B6__u233B_(sprhfm2, arg0);
    }

   private static /* synthetic */ ArrayList spr_uFE34__u233A_(Enumeration arg0) {
        ArrayList arrayList = new ArrayList();
        Enumeration enumeration = arg0;
        while (enumeration.hasMoreElements()) {
            Enumeration enumeration2 = arg0;
            enumeration = enumeration2;
            arrayList.add(enumeration2.nextElement());
        }
        return arrayList;
    }

   private static /* synthetic */ void spr_u00B6__u233B_(sprhfm arg0, String arg1) {
        sprgxh sprgxh2 = arg0.spr_u00AC__u203C_();
        if (sprmvh.spr_u2327__u233C_((sprgxh)sprgxh2)) {
            sprgxh sprgxh3 = sprgxh2;
            BigInteger bigInteger = sprgxh3.spr_u2580__u2020_().spr_u2518_();
            if (sprgxh3.spr_u2512__u00AC_().spr_u21AE_() && bigInteger.mod(sprck.spr_u203C_).equals(sprck.spr_u2031_)) {
                System.out.println(new StringBuilder().insert(0, sprggp.spr_u2156__u201C_((String)"#\u000f\u0012\f\u0005ZG")).append(arg1).append(sprgpr.spr_u2156__u201C_((String)"+Gd\u0006\u007fGmG+ @1,3u\u0017iGM@,\u0002b\u0003c\nc\u0015|\u000fe\u0014aG{\u000ex\u000f,\u0013d\u0002\u007f\u0002,\u0017m\u0015m\ni\u0013i\u0015\u007f]")).toString());
                sprcdh.spr_u2515__u233A_(arg0);
            }
            if (sprgxh2.spr_u2026__u00A9_().spr_u21AE_() && bigInteger.mod(sprck.spr_u2018_).equals(sprck.spr_u2031_)) {
                System.out.println(new StringBuilder().insert(0, sprggp.spr_u2156__u201C_((String)"#\u000f\u0012\f\u0005ZG")).append(arg1).append(sprgpr.spr_u2156__u201C_((String)"+Gd\u0006\u007fGmG+ @1,3u\u0017iGN@,\u0002b\u0003c\nc\u0015|\u000fe\u0014aG{\u000ex\u000f,\u0013d\u0002\u007f\u0002,\u0017m\u0015m\ni\u0013i\u0015\u007f]")).toString());
                sprcdh.spr_u2530__u233A_(arg0);
            }
        }
    }

   private static void spr_u2515__u233A_(com.spire.presentation.packages.sprhfm arg0) {
      java.math.BigInteger recoveredValue0 = ((com.spire.presentation.packages.sprhfm)(arg0)).spr_u2444__u00AC_();
      java.math.BigInteger recoveredValue1 = com.spire.presentation.packages.sprck.spr_u2031_;
      java.math.BigInteger recoveredValue2 = com.spire.presentation.packages.sprck.spr_u2020_;
      java.math.BigInteger recoveredValue3 = com.spire.presentation.packages.sprck.spr_u2031_;
      java.math.BigInteger[] recoveredValue4 = com.spire.presentation.packages.sprcdh.spr_u2031__u233A_((java.math.BigInteger)(recoveredValue0), (java.math.BigInteger)(recoveredValue1), (java.math.BigInteger)(recoveredValue2), (java.math.BigInteger)(recoveredValue3));
      java.math.BigInteger[] recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprgxh recoveredValue6 = ((com.spire.presentation.packages.sprhfm)(arg0)).spr_u00AC__u203C_();
      com.spire.presentation.packages.sprlsh[] recoveredValue7 = com.spire.presentation.packages.sprcdh.spr_u2446__u233A_((com.spire.presentation.packages.sprgxh)(recoveredValue6));
      com.spire.presentation.packages.sprlsh[] recoveredValue8 = recoveredValue7;
      java.math.BigInteger recoveredValue9 = recoveredValue5[0];
      com.spire.presentation.packages.sprcdh.spr_u2590__u233A_((com.spire.presentation.packages.sprhfm)(arg0), (java.math.BigInteger)(recoveredValue9), (com.spire.presentation.packages.sprlsh[])(recoveredValue8));
      java.io.PrintStream recoveredValue10 = java.lang.System.out;
      java.lang.String recoveredValue11 = "C5";
      java.lang.String recoveredValue12 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue11));
      ((java.io.PrintStream)(recoveredValue10)).println((java.lang.String)(recoveredValue12));
      java.math.BigInteger recoveredValue13 = recoveredValue5[1];
      com.spire.presentation.packages.sprcdh.spr_u2590__u233A_((com.spire.presentation.packages.sprhfm)(arg0), (java.math.BigInteger)(recoveredValue13), (com.spire.presentation.packages.sprlsh[])(recoveredValue8));
      return;
   }

   private static void spr_u2530__u233A_(com.spire.presentation.packages.sprhfm arg0) {
      java.math.BigInteger recoveredValue0 = ((com.spire.presentation.packages.sprhfm)(arg0)).spr_u2444__u00AC_();
      java.math.BigInteger recoveredValue1 = com.spire.presentation.packages.sprck.spr_u2031_;
      java.math.BigInteger recoveredValue2 = com.spire.presentation.packages.sprck.spr_u2031_;
      java.math.BigInteger recoveredValue3 = com.spire.presentation.packages.sprck.spr_u2031_;
      java.math.BigInteger[] recoveredValue4 = com.spire.presentation.packages.sprcdh.spr_u2031__u233A_((java.math.BigInteger)(recoveredValue0), (java.math.BigInteger)(recoveredValue1), (java.math.BigInteger)(recoveredValue2), (java.math.BigInteger)(recoveredValue3));
      java.math.BigInteger[] recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprgxh recoveredValue6 = ((com.spire.presentation.packages.sprhfm)(arg0)).spr_u00AC__u203C_();
      com.spire.presentation.packages.sprlsh[] recoveredValue7 = com.spire.presentation.packages.sprcdh.spr_u2531__u233A_((com.spire.presentation.packages.sprgxh)(recoveredValue6));
      com.spire.presentation.packages.sprlsh[] recoveredValue8 = recoveredValue7;
      java.math.BigInteger recoveredValue9 = recoveredValue5[0];
      com.spire.presentation.packages.sprcdh.spr_u203B__u233B_((com.spire.presentation.packages.sprhfm)(arg0), (java.math.BigInteger)(recoveredValue9), (com.spire.presentation.packages.sprlsh[])(recoveredValue8));
      java.io.PrintStream recoveredValue10 = java.lang.System.out;
      java.lang.String recoveredValue11 = "C5";
      java.lang.String recoveredValue12 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue11));
      ((java.io.PrintStream)(recoveredValue10)).println((java.lang.String)(recoveredValue12));
      java.math.BigInteger recoveredValue13 = recoveredValue5[1];
      com.spire.presentation.packages.sprcdh.spr_u203B__u233B_((com.spire.presentation.packages.sprhfm)(arg0), (java.math.BigInteger)(recoveredValue13), (com.spire.presentation.packages.sprlsh[])(recoveredValue8));
      return;
   }

   private static com.spire.presentation.packages.sprlsh[] spr_u2446__u233A_(com.spire.presentation.packages.sprgxh arg0) {
      java.math.BigInteger recoveredValue0 = com.spire.presentation.packages.sprck.spr_u2031_;
      com.spire.presentation.packages.sprlsh recoveredValue1 = ((com.spire.presentation.packages.sprgxh)(arg0)).spr_u2158__u2042_((java.math.BigInteger)(recoveredValue0));
      com.spire.presentation.packages.sprlsh recoveredValue2 = ((com.spire.presentation.packages.sprlsh)(recoveredValue1)).spr_u00AE__u2030_();
      com.spire.presentation.packages.sprlsh recoveredValue3 = ((com.spire.presentation.packages.sprlsh)(recoveredValue2)).spr_u2505__u203C_();
      com.spire.presentation.packages.sprlsh recoveredValue4 = recoveredValue3;
      if (!(recoveredValue3 != null)) {
         java.lang.IllegalStateException recoveredValue8 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(("9\u0001\u0016\u0003\u000f\f\u001b\u0014\u0013\u000f\u0014@\u0015\u0006Z\u000e\u0015\u000eW\u0014\b\t\f\t\u001b\fZ\u000f\b\u0004\u001f\u0012WTZ@\u001c\t\u001f\f\u001e@\u001f\f\u001f\r\u001f\u000e\u000e\u0013Z\u0006\u001b\t\u0016\u0005\u001e@\u000f\u000e\u001f\u0018\n\u0005\u0019\u0014\u001f\u0004\u0016\u0019"))))));
         throw recoveredValue8;
      }
      com.spire.presentation.packages.sprlsh[] recoveredValue9 = new com.spire.presentation.packages.sprlsh[2];
      ((java.lang.Object[])(recoveredValue9))[0] = recoveredValue4;
      com.spire.presentation.packages.sprlsh recoveredValue10 = ((com.spire.presentation.packages.sprlsh)(recoveredValue4)).spr_u00AE__u2030_();
      ((java.lang.Object[])(recoveredValue9))[1] = recoveredValue10;
      return (com.spire.presentation.packages.sprlsh[])(recoveredValue9);
   }

   private static void spr_u203B__u233B_(com.spire.presentation.packages.sprhfm arg0, java.math.BigInteger arg1, com.spire.presentation.packages.sprlsh[] arg2) {
      com.spire.presentation.packages.spreuh recoveredValue0 = ((com.spire.presentation.packages.sprhfm)(arg0)).spr_u2584__u2020_();
      com.spire.presentation.packages.spreuh recoveredValue1 = ((com.spire.presentation.packages.spreuh)(recoveredValue0)).spr_u253D__u203C_();
      com.spire.presentation.packages.spreuh recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.spreuh recoveredValue3 = ((com.spire.presentation.packages.spreuh)(recoveredValue1)).spr_u3180__u203C_((java.math.BigInteger)(arg1));
      com.spire.presentation.packages.spreuh recoveredValue4 = ((com.spire.presentation.packages.spreuh)(recoveredValue3)).spr_u253D__u203C_();
      com.spire.presentation.packages.spreuh recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprlsh recoveredValue6 = ((com.spire.presentation.packages.spreuh)(recoveredValue1)).spr_u253C__u203C_();
      com.spire.presentation.packages.sprlsh recoveredValue7 = ((com.spire.presentation.packages.spreuh)(recoveredValue5)).spr_u253C__u203C_();
      boolean recoveredValue8 = ((java.lang.Object)(recoveredValue6)).equals((java.lang.Object)(recoveredValue7));
      if (!((recoveredValue8 ? 1 : 0) != 0)) {
         java.lang.IllegalStateException recoveredValue12 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(("#i\u0015e\u0011m\u0013e\bbGc\u0001, @1,3u\u0017iGNG|\u0006~\u0006a\u0002x\u0002~\u0014,\u0001m\u000e`\u0002hGy\ti\u001f|\u0002o\u0013i\u0003`\u001e"))))));
         throw recoveredValue12;
      }
      com.spire.presentation.packages.sprlsh recoveredValue13 = arg2[0];
      com.spire.presentation.packages.sprlsh recoveredValue14 = recoveredValue13;
      com.spire.presentation.packages.sprlsh recoveredValue15 = ((com.spire.presentation.packages.spreuh)(recoveredValue2)).spr_u2018__u2030_();
      com.spire.presentation.packages.sprlsh recoveredValue16 = ((com.spire.presentation.packages.sprlsh)(recoveredValue15)).spr_u244A__u233C_((com.spire.presentation.packages.sprlsh)(recoveredValue14));
      com.spire.presentation.packages.sprlsh recoveredValue17 = ((com.spire.presentation.packages.spreuh)(recoveredValue5)).spr_u2018__u2030_();
      boolean recoveredValue18 = ((java.lang.Object)(recoveredValue16)).equals((java.lang.Object)(recoveredValue17));
      if ((recoveredValue18 ? 1 : 0) != 0) {
         java.lang.String recoveredValue19 = "7c\u000eb\u0013,\nm\u0017";
         java.lang.String recoveredValue20 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue19));
         java.lang.String recoveredValue21 = "\f\u001b\r\u0018\u0004\u001b@P@R\u0018V@\u0003IZ]ZH\u0018\u0005\u000e\u0001ZJZ\u0018V@\u0003I";
         java.lang.String recoveredValue22 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue21));
         com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue20), (java.lang.Object)(recoveredValue22));
         java.lang.String recoveredValue23 = "n\u0002x\u0006";
         java.lang.String recoveredValue24 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue23));
         java.math.BigInteger recoveredValue25 = ((com.spire.presentation.packages.sprlsh)(recoveredValue14)).spr_u2158__u203C_();
         java.lang.String recoveredValue26 = ((java.math.BigInteger)(recoveredValue25)).toString((int)(16));
         com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue24), (java.lang.Object)(recoveredValue26));
         java.lang.String recoveredValue27 = "\u0016\u0001\u0017\u0002\u001e\u0001";
         java.lang.String recoveredValue28 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue27));
         java.lang.String recoveredValue29 = ((java.math.BigInteger)(arg1)).toString((int)(16));
         com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue28), (java.lang.Object)(recoveredValue29));
         java.math.BigInteger recoveredValue30 = ((com.spire.presentation.packages.sprhfm)(arg0)).spr_u2444__u00AC_();
         com.spire.presentation.packages.sprcdh.spr_u322E__u20DE__u2339_((java.math.BigInteger)(recoveredValue30), (java.math.BigInteger)(arg1));
         return;
      } else {
         com.spire.presentation.packages.sprlsh recoveredValue31 = arg2[1];
         com.spire.presentation.packages.sprlsh recoveredValue32 = recoveredValue31;
         com.spire.presentation.packages.sprlsh recoveredValue33 = ((com.spire.presentation.packages.spreuh)(recoveredValue2)).spr_u2018__u2030_();
         com.spire.presentation.packages.sprlsh recoveredValue34 = ((com.spire.presentation.packages.sprlsh)(recoveredValue33)).spr_u244A__u233C_((com.spire.presentation.packages.sprlsh)(recoveredValue32));
         com.spire.presentation.packages.sprlsh recoveredValue35 = ((com.spire.presentation.packages.spreuh)(recoveredValue5)).spr_u2018__u2030_();
         boolean recoveredValue36 = ((java.lang.Object)(recoveredValue34)).equals((java.lang.Object)(recoveredValue35));
         if (!((recoveredValue36 ? 1 : 0) != 0)) {
            java.lang.IllegalStateException recoveredValue40 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(("$\u001f\u0012\u0013\u0016\u001b\u0014\u0013\u000f\u0014@\u0015\u0006Z'66Z4\u0003\u0010\u001f@8@\n\u0001\b\u0001\u0017\u0005\u000e\u0005\b\u0013Z\u0006\u001b\t\u0016\u0005\u001e@\u000f\u000e\u001f\u0018\n\u0005\u0019\u0014\u001f\u0004\u0016\u0019"))))));
            throw recoveredValue40;
         }
         java.lang.String recoveredValue41 = "7c\u000eb\u0013,\nm\u0017";
         java.lang.String recoveredValue42 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue41));
         java.lang.String recoveredValue43 = "\f\u001b\r\u0018\u0004\u001b@P@R\u0018V@\u0003IZ]ZH\u0018\u0005\u000e\u0001ZJZ\u0018V@\u0003I";
         java.lang.String recoveredValue44 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue43));
         com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue42), (java.lang.Object)(recoveredValue44));
         java.lang.String recoveredValue45 = "n\u0002x\u0006";
         java.lang.String recoveredValue46 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue45));
         java.math.BigInteger recoveredValue47 = ((com.spire.presentation.packages.sprlsh)(recoveredValue32)).spr_u2158__u203C_();
         java.lang.String recoveredValue48 = ((java.math.BigInteger)(recoveredValue47)).toString((int)(16));
         com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue46), (java.lang.Object)(recoveredValue48));
         java.lang.String recoveredValue49 = "\u0016\u0001\u0017\u0002\u001e\u0001";
         java.lang.String recoveredValue50 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue49));
         java.lang.String recoveredValue51 = ((java.math.BigInteger)(arg1)).toString((int)(16));
         com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue50), (java.lang.Object)(recoveredValue51));
         java.math.BigInteger recoveredValue52 = ((com.spire.presentation.packages.sprhfm)(arg0)).spr_u2444__u00AC_();
         com.spire.presentation.packages.sprcdh.spr_u322E__u20DE__u2339_((java.math.BigInteger)(recoveredValue52), (java.math.BigInteger)(arg1));
         return;
      }
   }

   private static java.math.BigInteger[] spr_u2031__u233A_(java.math.BigInteger arg0, java.math.BigInteger arg1, java.math.BigInteger arg2, java.math.BigInteger arg3) {
      java.math.BigInteger recoveredValue0 = ((java.math.BigInteger)(arg2)).multiply((java.math.BigInteger)(arg2));
      java.math.BigInteger recoveredValue1 = ((java.math.BigInteger)(arg1)).multiply((java.math.BigInteger)(arg3));
      java.math.BigInteger recoveredValue2 = ((java.math.BigInteger)(recoveredValue1)).shiftLeft((int)(2));
      java.math.BigInteger recoveredValue3 = ((java.math.BigInteger)(recoveredValue0)).subtract((java.math.BigInteger)(recoveredValue2));
      java.math.BigInteger recoveredValue4 = ((java.math.BigInteger)(recoveredValue3)).mod((java.math.BigInteger)(arg0));
      java.math.BigInteger recoveredValue5 = com.spire.presentation.packages.sprcdh.spr_u215B__u233A_((java.math.BigInteger)(recoveredValue4), (java.math.BigInteger)(arg0));
      java.math.BigInteger recoveredValue6 = recoveredValue5;
      if (!(recoveredValue5 != null)) {
         java.lang.IllegalStateException recoveredValue10 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(("_\b`\u0011e\tkG}\u0012m\u0003~\u0006x\u000eoGi\u0016y\u0006x\u000ec\t,\u0001m\u000e`\u0002hGy\ti\u001f|\u0002o\u0013i\u0003`\u001e"))))));
         throw recoveredValue10;
      }
      java.math.BigInteger recoveredValue11 = ((java.math.BigInteger)(arg1)).shiftLeft((int)(1));
      java.math.BigInteger recoveredValue12 = ((java.math.BigInteger)(recoveredValue11)).modInverse((java.math.BigInteger)(arg0));
      java.math.BigInteger recoveredValue13 = recoveredValue12;
      java.math.BigInteger recoveredValue14 = ((java.math.BigInteger)(recoveredValue6)).subtract((java.math.BigInteger)(arg2));
      java.math.BigInteger recoveredValue15 = ((java.math.BigInteger)(recoveredValue14)).multiply((java.math.BigInteger)(recoveredValue13));
      java.math.BigInteger recoveredValue16 = ((java.math.BigInteger)(recoveredValue15)).mod((java.math.BigInteger)(arg0));
      java.math.BigInteger recoveredValue17 = recoveredValue16;
      java.math.BigInteger recoveredValue18 = ((java.math.BigInteger)(recoveredValue6)).negate();
      java.math.BigInteger recoveredValue19 = ((java.math.BigInteger)(recoveredValue18)).subtract((java.math.BigInteger)(arg2));
      java.math.BigInteger recoveredValue20 = ((java.math.BigInteger)(recoveredValue19)).multiply((java.math.BigInteger)(recoveredValue13));
      java.math.BigInteger recoveredValue21 = ((java.math.BigInteger)(recoveredValue20)).mod((java.math.BigInteger)(arg0));
      java.math.BigInteger recoveredValue22 = recoveredValue21;
      java.math.BigInteger[] recoveredValue23 = new java.math.BigInteger[2];
      ((java.lang.Object[])(recoveredValue23))[0] = recoveredValue17;
      ((java.lang.Object[])(recoveredValue23))[1] = recoveredValue22;
      return (java.math.BigInteger[])(recoveredValue23);
   }

   private static void spr_u2590__u233A_(com.spire.presentation.packages.sprhfm arg0, java.math.BigInteger arg1, com.spire.presentation.packages.sprlsh[] arg2) {
      com.spire.presentation.packages.spreuh recoveredValue0 = ((com.spire.presentation.packages.sprhfm)(arg0)).spr_u2584__u2020_();
      com.spire.presentation.packages.spreuh recoveredValue1 = ((com.spire.presentation.packages.spreuh)(recoveredValue0)).spr_u253D__u203C_();
      com.spire.presentation.packages.spreuh recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.spreuh recoveredValue3 = ((com.spire.presentation.packages.spreuh)(recoveredValue1)).spr_u3180__u203C_((java.math.BigInteger)(arg1));
      com.spire.presentation.packages.spreuh recoveredValue4 = ((com.spire.presentation.packages.spreuh)(recoveredValue3)).spr_u253D__u203C_();
      com.spire.presentation.packages.spreuh recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprlsh recoveredValue6 = ((com.spire.presentation.packages.spreuh)(recoveredValue1)).spr_u2018__u2030_();
      com.spire.presentation.packages.sprlsh recoveredValue7 = ((com.spire.presentation.packages.sprlsh)(recoveredValue6)).spr_u00AE__u2030_();
      com.spire.presentation.packages.sprlsh recoveredValue8 = ((com.spire.presentation.packages.spreuh)(recoveredValue5)).spr_u2018__u2030_();
      boolean recoveredValue9 = ((java.lang.Object)(recoveredValue7)).equals((java.lang.Object)(recoveredValue8));
      if (!((recoveredValue9 ? 1 : 0) != 0)) {
         java.lang.IllegalStateException recoveredValue13 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(("$\u001f\u0012\u0013\u0016\u001b\u0014\u0013\u000f\u0014@\u0015\u0006Z'66Z4\u0003\u0010\u001f@;@\n\u0001\b\u0001\u0017\u0005\u000e\u0005\b\u0013Z\u0006\u001b\t\u0016\u0005\u001e@\u000f\u000e\u001f\u0018\n\u0005\u0019\u0014\u001f\u0004\u0016\u0019"))))));
         throw recoveredValue13;
      }
      com.spire.presentation.packages.sprlsh recoveredValue14 = arg2[0];
      com.spire.presentation.packages.sprlsh recoveredValue15 = recoveredValue14;
      com.spire.presentation.packages.sprlsh recoveredValue16 = ((com.spire.presentation.packages.spreuh)(recoveredValue2)).spr_u253C__u203C_();
      com.spire.presentation.packages.sprlsh recoveredValue17 = ((com.spire.presentation.packages.sprlsh)(recoveredValue16)).spr_u244A__u233C_((com.spire.presentation.packages.sprlsh)(recoveredValue15));
      com.spire.presentation.packages.sprlsh recoveredValue18 = ((com.spire.presentation.packages.spreuh)(recoveredValue5)).spr_u253C__u203C_();
      boolean recoveredValue19 = ((java.lang.Object)(recoveredValue17)).equals((java.lang.Object)(recoveredValue18));
      if ((recoveredValue19 ? 1 : 0) != 0) {
         java.lang.String recoveredValue20 = "0\u0015\t\u0014\u0014Z\r\u001b\u0010";
         java.lang.String recoveredValue21 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue20));
         java.lang.String recoveredValue22 = "\u000bm\nn\u0003mG&G$\u001f GuN,Z,O!\u001f GeG&GuN";
         java.lang.String recoveredValue23 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue22));
         com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue21), (java.lang.Object)(recoveredValue23));
         java.lang.String recoveredValue24 = "i";
         java.math.BigInteger recoveredValue25 = ((com.spire.presentation.packages.sprlsh)(recoveredValue15)).spr_u2158__u203C_();
         java.lang.String recoveredValue26 = ((java.math.BigInteger)(recoveredValue25)).toString((int)(16));
         com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue24), (java.lang.Object)(recoveredValue26));
         java.lang.String recoveredValue27 = "\u0016\u0001\u0017\u0002\u001e\u0001";
         java.lang.String recoveredValue28 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue27));
         java.lang.String recoveredValue29 = ((java.math.BigInteger)(arg1)).toString((int)(16));
         com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue28), (java.lang.Object)(recoveredValue29));
         java.math.BigInteger recoveredValue30 = ((com.spire.presentation.packages.sprhfm)(arg0)).spr_u2444__u00AC_();
         com.spire.presentation.packages.sprcdh.spr_u322E__u20DE__u2339_((java.math.BigInteger)(recoveredValue30), (java.math.BigInteger)(arg1));
         return;
      } else {
         com.spire.presentation.packages.sprlsh recoveredValue31 = arg2[1];
         com.spire.presentation.packages.sprlsh recoveredValue32 = recoveredValue31;
         com.spire.presentation.packages.sprlsh recoveredValue33 = ((com.spire.presentation.packages.spreuh)(recoveredValue2)).spr_u253C__u203C_();
         com.spire.presentation.packages.sprlsh recoveredValue34 = ((com.spire.presentation.packages.sprlsh)(recoveredValue33)).spr_u244A__u233C_((com.spire.presentation.packages.sprlsh)(recoveredValue32));
         com.spire.presentation.packages.sprlsh recoveredValue35 = ((com.spire.presentation.packages.spreuh)(recoveredValue5)).spr_u253C__u203C_();
         boolean recoveredValue36 = ((java.lang.Object)(recoveredValue34)).equals((java.lang.Object)(recoveredValue35));
         if (!((recoveredValue36 ? 1 : 0) != 0)) {
            java.lang.IllegalStateException recoveredValue40 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(("#i\u0015e\u0011m\u0013e\bbGc\u0001, @1,3u\u0017iGMG|\u0006~\u0006a\u0002x\u0002~\u0014,\u0001m\u000e`\u0002hGy\ti\u001f|\u0002o\u0013i\u0003`\u001e"))))));
            throw recoveredValue40;
         }
         java.lang.String recoveredValue41 = "0\u0015\t\u0014\u0014Z\r\u001b\u0010";
         java.lang.String recoveredValue42 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue41));
         java.lang.String recoveredValue43 = "\u000bm\nn\u0003mG&G$\u001f GuN,Z,O!\u001f GeG&GuN";
         java.lang.String recoveredValue44 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue43));
         com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue42), (java.lang.Object)(recoveredValue44));
         java.lang.String recoveredValue45 = "i";
         java.math.BigInteger recoveredValue46 = ((com.spire.presentation.packages.sprlsh)(recoveredValue32)).spr_u2158__u203C_();
         java.lang.String recoveredValue47 = ((java.math.BigInteger)(recoveredValue46)).toString((int)(16));
         com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue45), (java.lang.Object)(recoveredValue47));
         java.lang.String recoveredValue48 = "\u0016\u0001\u0017\u0002\u001e\u0001";
         java.lang.String recoveredValue49 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue48));
         java.lang.String recoveredValue50 = ((java.math.BigInteger)(arg1)).toString((int)(16));
         com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue49), (java.lang.Object)(recoveredValue50));
         java.math.BigInteger recoveredValue51 = ((com.spire.presentation.packages.sprhfm)(arg0)).spr_u2444__u00AC_();
         com.spire.presentation.packages.sprcdh.spr_u322E__u20DE__u2339_((java.math.BigInteger)(recoveredValue51), (java.math.BigInteger)(arg1));
         return;
      }
   }

   private static com.spire.presentation.packages.sprlsh[] spr_u2531__u233A_(com.spire.presentation.packages.sprgxh arg0) {
      com.spire.presentation.packages.sprjd recoveredValue0 = ((com.spire.presentation.packages.sprgxh)(arg0)).spr_u2580__u2020_();
      java.math.BigInteger recoveredValue1 = ((com.spire.presentation.packages.sprjd)(recoveredValue0)).spr_u2518_();
      java.math.BigInteger recoveredValue2 = recoveredValue1;
      java.math.BigInteger recoveredValue3 = com.spire.presentation.packages.sprck.spr_u2018_;
      java.math.BigInteger recoveredValue4 = ((java.math.BigInteger)(recoveredValue1)).divide((java.math.BigInteger)(recoveredValue3));
      java.math.BigInteger recoveredValue5 = recoveredValue4;
      java.security.SecureRandom recoveredValue7 = new java.security.SecureRandom();
      java.security.SecureRandom recoveredValue8 = recoveredValue7;
      looprecoveredValue9: while (true) {
         java.math.BigInteger recoveredValue10 = com.spire.presentation.packages.sprck.spr_u2026_;
         java.math.BigInteger recoveredValue11 = com.spire.presentation.packages.sprck.spr_u2026_;
         java.math.BigInteger recoveredValue12 = ((java.math.BigInteger)(recoveredValue2)).subtract((java.math.BigInteger)(recoveredValue11));
         java.math.BigInteger recoveredValue13 = com.spire.presentation.packages.sprhdf.spr_u2109__u201D_((java.math.BigInteger)(recoveredValue10), (java.math.BigInteger)(recoveredValue12), (java.security.SecureRandom)(recoveredValue8));
         java.math.BigInteger recoveredValue14 = recoveredValue13;
         java.math.BigInteger recoveredValue15 = ((java.math.BigInteger)(recoveredValue13)).modPow((java.math.BigInteger)(recoveredValue5), (java.math.BigInteger)(recoveredValue2));
         java.math.BigInteger recoveredValue16 = recoveredValue15;
         java.math.BigInteger recoveredValue17 = com.spire.presentation.packages.sprck.spr_u2031_;
         boolean recoveredValue18 = ((java.math.BigInteger)(recoveredValue15)).equals((java.lang.Object)(recoveredValue17));
         if ((recoveredValue18 ? 1 : 0) != 0) {
            continue looprecoveredValue9;
         } else {
            com.spire.presentation.packages.sprlsh recoveredValue19 = ((com.spire.presentation.packages.sprgxh)(arg0)).spr_u2158__u2042_((java.math.BigInteger)(recoveredValue16));
            com.spire.presentation.packages.sprlsh recoveredValue20 = recoveredValue19;
            com.spire.presentation.packages.sprlsh[] recoveredValue21 = new com.spire.presentation.packages.sprlsh[2];
            ((java.lang.Object[])(recoveredValue21))[0] = recoveredValue20;
            com.spire.presentation.packages.sprlsh recoveredValue22 = ((com.spire.presentation.packages.sprlsh)(recoveredValue20)).spr_u2584__u2021_();
            ((java.lang.Object[])(recoveredValue21))[1] = recoveredValue22;
            return (com.spire.presentation.packages.sprlsh[])(recoveredValue21);
         }
      }
   }

   private static void spr_u253B__u203C_(java.lang.String arg0, java.lang.Object arg1) {
      java.lang.StringBuffer recoveredValue2 = new java.lang.StringBuffer((java.lang.String)(("  ")));
      java.lang.StringBuffer recoveredValue3 = recoveredValue2;
      java.lang.StringBuffer recoveredValue4 = ((java.lang.StringBuffer)(recoveredValue2)).append((java.lang.String)(arg0));
      java.lang.StringBuffer recoveredValue5 = (java.lang.StringBuffer)(recoveredValue2);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = ((java.lang.StringBuffer)(recoveredValue5)).length();
         if (recoveredValue7 >= 20) {
            java.lang.String recoveredValue8 = ": ";
            java.lang.StringBuffer recoveredValue9 = ((java.lang.StringBuffer)(recoveredValue3)).append((java.lang.String)(recoveredValue8));
            java.lang.String recoveredValue10 = ((java.lang.Object)(arg1)).toString();
            java.lang.StringBuffer recoveredValue11 = ((java.lang.StringBuffer)(recoveredValue3)).append((java.lang.String)(recoveredValue10));
            java.io.PrintStream recoveredValue12 = java.lang.System.out;
            java.lang.String recoveredValue13 = ((java.lang.StringBuffer)(recoveredValue3)).toString();
            ((java.io.PrintStream)(recoveredValue12)).println((java.lang.String)(recoveredValue13));
            return;
         } else {
            java.lang.StringBuffer recoveredValue14 = ((java.lang.StringBuffer)(recoveredValue3)).append((char)((char)(32)));
            java.lang.StringBuffer recoveredValue15 = (java.lang.StringBuffer)(recoveredValue3);
            recoveredValue5 = recoveredValue15;
            continue looprecoveredValue6;
         }
      }
   }

   private static java.math.BigInteger spr_u215B__u233A_(java.math.BigInteger arg0, java.math.BigInteger arg1) {
      boolean recoveredValue0 = ((java.math.BigInteger)(arg1)).testBit((int)(0));
      if ((recoveredValue0 ? 1 : 0) != 0) {
         java.math.BigInteger recoveredValue1 = com.spire.presentation.packages.sprck.spr_u2031_;
         java.math.BigInteger recoveredValue2 = ((java.math.BigInteger)(arg1)).subtract((java.math.BigInteger)(recoveredValue1));
         java.math.BigInteger recoveredValue3 = ((java.math.BigInteger)(recoveredValue2)).shiftRight((int)(1));
         java.math.BigInteger recoveredValue4 = recoveredValue3;
         java.math.BigInteger recoveredValue5 = recoveredValue3;
         java.math.BigInteger recoveredValue6 = ((java.math.BigInteger)(arg0)).modPow((java.math.BigInteger)(recoveredValue5), (java.math.BigInteger)(arg1));
         java.math.BigInteger recoveredValue7 = com.spire.presentation.packages.sprck.spr_u2031_;
         boolean recoveredValue8 = ((java.math.BigInteger)(recoveredValue6)).equals((java.lang.Object)(recoveredValue7));
         if ((recoveredValue8 ? 1 : 0) != 0) {
            java.math.BigInteger recoveredValue9 = (java.math.BigInteger)(recoveredValue5);
            looprecoveredValue10: while (true) {
               boolean recoveredValue11 = ((java.math.BigInteger)(recoveredValue9)).testBit((int)(0));
               if ((recoveredValue11 ? 1 : 0) != 0) {
                  java.math.BigInteger recoveredValue12 = com.spire.presentation.packages.sprck.spr_u2031_;
                  java.math.BigInteger recoveredValue13 = ((java.math.BigInteger)(recoveredValue9)).add((java.math.BigInteger)(recoveredValue12));
                  java.math.BigInteger recoveredValue14 = ((java.math.BigInteger)(recoveredValue13)).shiftRight((int)(1));
                  java.math.BigInteger recoveredValue15 = recoveredValue14;
                  java.math.BigInteger recoveredValue16 = ((java.math.BigInteger)(arg0)).modPow((java.math.BigInteger)(recoveredValue15), (java.math.BigInteger)(arg1));
                  return (java.math.BigInteger)(recoveredValue16);
               } else {
                  java.math.BigInteger recoveredValue17 = ((java.math.BigInteger)(recoveredValue9)).shiftRight((int)(1));
                  java.math.BigInteger recoveredValue18 = recoveredValue17;
                  java.math.BigInteger recoveredValue19 = ((java.math.BigInteger)(arg0)).modPow((java.math.BigInteger)(recoveredValue18), (java.math.BigInteger)(arg1));
                  java.math.BigInteger recoveredValue20 = com.spire.presentation.packages.sprck.spr_u2031_;
                  boolean recoveredValue21 = ((java.math.BigInteger)(recoveredValue19)).equals((java.lang.Object)(recoveredValue20));
                  if ((recoveredValue21 ? 1 : 0) != 0) {
                     java.math.BigInteger recoveredValue22 = (java.math.BigInteger)(recoveredValue18);
                     recoveredValue9 = recoveredValue22;
                     continue looprecoveredValue10;
                  } else {
                     java.math.BigInteger recoveredValue23 = com.spire.presentation.packages.sprcdh.spr_u232E__u233A_((java.math.BigInteger)(arg0), (java.math.BigInteger)(recoveredValue18), (java.math.BigInteger)(arg1), (java.math.BigInteger)(recoveredValue4));
                     return (java.math.BigInteger)(recoveredValue23);
                  }
               }
            }
         } else {
            return (java.math.BigInteger)(null);
         }
      } else {
         java.lang.IllegalStateException recoveredValue25 = new java.lang.IllegalStateException();
         throw recoveredValue25;
      }
   }

   private static java.math.BigInteger spr_u232E__u233A_(java.math.BigInteger arg0, java.math.BigInteger arg1, java.math.BigInteger arg2, java.math.BigInteger arg3) {
      java.math.BigInteger recoveredValue0 = com.spire.presentation.packages.sprcdh.spr_u2102__u2339_((java.math.BigInteger)(arg2), (java.math.BigInteger)(arg3));
      java.math.BigInteger recoveredValue1 = recoveredValue0;
      java.math.BigInteger recoveredValue2 = arg3;
      java.math.BigInteger recoveredValue3 = arg3;
      java.math.BigInteger recoveredValue4 = (java.math.BigInteger)(arg1);
      java.math.BigInteger recoveredValue5 = (java.math.BigInteger)(recoveredValue2);
      looprecoveredValue6: while (true) {
         java.math.BigInteger recoveredValue7 = (java.math.BigInteger)(recoveredValue4);
         java.math.BigInteger recoveredValue8 = (java.math.BigInteger)(recoveredValue5);
         java.math.BigInteger recoveredValue9 = (java.math.BigInteger)(recoveredValue4);
         looprecoveredValue10: while (true) {
            boolean recoveredValue11 = ((java.math.BigInteger)(recoveredValue9)).testBit((int)(0));
            if ((recoveredValue11 ? 1 : 0) != 0) {
               java.math.BigInteger recoveredValue12 = com.spire.presentation.packages.sprck.spr_u2031_;
               java.math.BigInteger recoveredValue13 = ((java.math.BigInteger)(recoveredValue7)).subtract((java.math.BigInteger)(recoveredValue12));
               java.math.BigInteger recoveredValue14 = ((java.math.BigInteger)(recoveredValue13)).shiftRight((int)(1));
               java.math.BigInteger recoveredValue15 = recoveredValue14;
               java.math.BigInteger recoveredValue16 = ((java.math.BigInteger)(recoveredValue8)).shiftRight((int)(1));
               java.math.BigInteger recoveredValue17 = recoveredValue16;
               java.math.BigInteger recoveredValue18 = ((java.math.BigInteger)(arg0)).modInverse((java.math.BigInteger)(arg2));
               java.math.BigInteger recoveredValue19 = ((java.math.BigInteger)(recoveredValue18)).modPow((java.math.BigInteger)(recoveredValue15), (java.math.BigInteger)(arg2));
               java.math.BigInteger recoveredValue20 = recoveredValue19;
               java.math.BigInteger recoveredValue21 = ((java.math.BigInteger)(recoveredValue1)).modPow((java.math.BigInteger)(recoveredValue17), (java.math.BigInteger)(arg2));
               java.math.BigInteger recoveredValue22 = recoveredValue21;
               java.math.BigInteger recoveredValue23 = ((java.math.BigInteger)(recoveredValue20)).multiply((java.math.BigInteger)(recoveredValue22));
               java.math.BigInteger recoveredValue24 = ((java.math.BigInteger)(recoveredValue23)).mod((java.math.BigInteger)(arg2));
               return (java.math.BigInteger)(recoveredValue24);
            } else {
               java.math.BigInteger recoveredValue25 = ((java.math.BigInteger)(recoveredValue7)).shiftRight((int)(1));
               java.math.BigInteger recoveredValue26 = recoveredValue25;
               java.math.BigInteger recoveredValue27 = ((java.math.BigInteger)(recoveredValue8)).shiftRight((int)(1));
               java.math.BigInteger recoveredValue28 = recoveredValue27;
               java.math.BigInteger recoveredValue29 = ((java.math.BigInteger)(arg0)).modPow((java.math.BigInteger)(recoveredValue26), (java.math.BigInteger)(arg2));
               java.math.BigInteger recoveredValue30 = ((java.math.BigInteger)(recoveredValue1)).modPow((java.math.BigInteger)(recoveredValue28), (java.math.BigInteger)(arg2));
               boolean recoveredValue31 = ((java.math.BigInteger)(recoveredValue29)).equals((java.lang.Object)(recoveredValue30));
               if ((recoveredValue31 ? 1 : 0) != 0) {
                  java.math.BigInteger recoveredValue32 = (java.math.BigInteger)(recoveredValue26);
                  java.math.BigInteger recoveredValue33 = (java.math.BigInteger)(recoveredValue28);
                  recoveredValue4 = recoveredValue32;
                  recoveredValue5 = recoveredValue33;
                  continue looprecoveredValue6;
               } else {
                  java.math.BigInteger recoveredValue34 = ((java.math.BigInteger)(recoveredValue28)).add((java.math.BigInteger)(recoveredValue3));
                  java.math.BigInteger recoveredValue35 = recoveredValue34;
                  java.math.BigInteger recoveredValue36 = (java.math.BigInteger)(recoveredValue26);
                  java.math.BigInteger recoveredValue37 = (java.math.BigInteger)(recoveredValue35);
                  java.math.BigInteger recoveredValue38 = (java.math.BigInteger)(recoveredValue26);
                  recoveredValue7 = recoveredValue36;
                  recoveredValue8 = recoveredValue37;
                  recoveredValue9 = recoveredValue38;
                  continue looprecoveredValue10;
               }
            }
         }
      }
   }

   private static java.math.BigInteger spr_u2102__u2339_(java.math.BigInteger arg0, java.math.BigInteger arg1) {
      int recoveredValue0 = 2;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(2);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= 1000) {
            java.lang.IllegalStateException recoveredValue5 = new java.lang.IllegalStateException();
            throw recoveredValue5;
         } else {
            long recoveredValue6 = (long)(recoveredValue1);
            java.math.BigInteger recoveredValue7 = java.math.BigInteger.valueOf((long)(recoveredValue6));
            java.math.BigInteger recoveredValue8 = recoveredValue7;
            java.math.BigInteger recoveredValue9 = ((java.math.BigInteger)(recoveredValue7)).modPow((java.math.BigInteger)(arg1), (java.math.BigInteger)(arg0));
            java.math.BigInteger recoveredValue10 = com.spire.presentation.packages.sprck.spr_u2031_;
            boolean recoveredValue11 = ((java.math.BigInteger)(recoveredValue9)).equals((java.lang.Object)(recoveredValue10));
            if ((recoveredValue11 ? 1 : 0) != 0) {
               int recoveredValue12 = recoveredValue1 + (1);
               int recoveredValue13 = (int)(recoveredValue12);
               int recoveredValue14 = (int)(recoveredValue12);
               recoveredValue1 = recoveredValue13;
               recoveredValue2 = recoveredValue14;
               continue looprecoveredValue3;
            } else {
               return (java.math.BigInteger)(recoveredValue8);
            }
         }
      }
   }

   private static void spr_u322E__u20DE__u2339_(java.math.BigInteger arg0, java.math.BigInteger arg1) {
      java.lang.Object recoveredValue0 = null;
      java.lang.Object recoveredValue1 = null;
      java.math.BigInteger[] recoveredValue2 = com.spire.presentation.packages.sprcdh.spr_u3180__u203B_((java.math.BigInteger)(arg0), (java.math.BigInteger)(arg1));
      java.math.BigInteger[] recoveredValue3 = recoveredValue2;
      java.math.BigInteger[] recoveredValue4 = new java.math.BigInteger[2];
      java.math.BigInteger recoveredValue5 = recoveredValue3[2];
      ((java.lang.Object[])(recoveredValue4))[0] = recoveredValue5;
      java.math.BigInteger recoveredValue6 = recoveredValue3[3];
      java.math.BigInteger recoveredValue7 = ((java.math.BigInteger)(recoveredValue6)).negate();
      ((java.lang.Object[])(recoveredValue4))[1] = recoveredValue7;
      java.math.BigInteger[] recoveredValue8 = recoveredValue4;
      java.math.BigInteger[] recoveredValue9 = new java.math.BigInteger[2];
      java.math.BigInteger recoveredValue10 = recoveredValue3[0];
      ((java.lang.Object[])(recoveredValue9))[0] = recoveredValue10;
      java.math.BigInteger recoveredValue11 = recoveredValue3[1];
      java.math.BigInteger recoveredValue12 = ((java.math.BigInteger)(recoveredValue11)).negate();
      ((java.lang.Object[])(recoveredValue9))[1] = recoveredValue12;
      java.math.BigInteger[] recoveredValue13 = new java.math.BigInteger[2];
      java.math.BigInteger recoveredValue14 = recoveredValue3[4];
      ((java.lang.Object[])(recoveredValue13))[0] = recoveredValue14;
      java.math.BigInteger recoveredValue15 = recoveredValue3[5];
      java.math.BigInteger recoveredValue16 = ((java.math.BigInteger)(recoveredValue15)).negate();
      ((java.lang.Object[])(recoveredValue13))[1] = recoveredValue16;
      java.math.BigInteger[] recoveredValue17 = com.spire.presentation.packages.sprcdh.spr_u2476__u203C_((java.math.BigInteger[])(recoveredValue9), (java.math.BigInteger[])(recoveredValue13));
      java.math.BigInteger[] recoveredValue18 = recoveredValue17;
      boolean recoveredValue19 = com.spire.presentation.packages.sprcdh.spr_u215A__u203B_((java.math.BigInteger[])(recoveredValue17), (java.math.BigInteger)(arg0));
      if ((recoveredValue19 ? 1 : 0) != 0) {
         java.math.BigInteger recoveredValue20 = recoveredValue8[0];
         java.math.BigInteger recoveredValue21 = recoveredValue18[1];
         java.math.BigInteger recoveredValue22 = ((java.math.BigInteger)(recoveredValue20)).multiply((java.math.BigInteger)(recoveredValue21));
         java.math.BigInteger recoveredValue23 = recoveredValue8[1];
         java.math.BigInteger recoveredValue24 = recoveredValue18[0];
         java.math.BigInteger recoveredValue25 = ((java.math.BigInteger)(recoveredValue23)).multiply((java.math.BigInteger)(recoveredValue24));
         java.math.BigInteger recoveredValue26 = ((java.math.BigInteger)(recoveredValue22)).subtract((java.math.BigInteger)(recoveredValue25));
         java.math.BigInteger recoveredValue27 = recoveredValue26;
         int recoveredValue28 = ((java.math.BigInteger)(arg0)).bitLength();
         int recoveredValue29 = (recoveredValue28 + 16);
         int recoveredValue30 = ((java.math.BigInteger)(arg0)).bitLength();
         int recoveredValue31 = (recoveredValue30 & 7);
         int recoveredValue32 = (recoveredValue29 - recoveredValue31);
         int recoveredValue33 = recoveredValue32;
         java.math.BigInteger recoveredValue34 = recoveredValue18[1];
         java.math.BigInteger recoveredValue35 = ((java.math.BigInteger)(recoveredValue34)).shiftLeft((int)(recoveredValue33));
         java.math.BigInteger recoveredValue36 = com.spire.presentation.packages.sprcdh.spr_u2536__u203C_((java.math.BigInteger)(recoveredValue35), (java.math.BigInteger)(recoveredValue27));
         java.math.BigInteger recoveredValue37 = recoveredValue36;
         java.math.BigInteger recoveredValue38 = recoveredValue8[1];
         java.math.BigInteger recoveredValue39 = ((java.math.BigInteger)(recoveredValue38)).shiftLeft((int)(recoveredValue33));
         java.math.BigInteger recoveredValue40 = com.spire.presentation.packages.sprcdh.spr_u2536__u203C_((java.math.BigInteger)(recoveredValue39), (java.math.BigInteger)(recoveredValue27));
         java.math.BigInteger recoveredValue41 = ((java.math.BigInteger)(recoveredValue40)).negate();
         java.math.BigInteger recoveredValue42 = recoveredValue41;
         java.lang.String recoveredValue43 = "\fQ";
         java.lang.String recoveredValue44 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue43));
         java.lang.StringBuilder recoveredValue46 = new java.lang.StringBuilder();
         java.lang.String recoveredValue47 = "wG";
         java.lang.String recoveredValue48 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue47));
         java.lang.StringBuilder recoveredValue49 = ((java.lang.StringBuilder)(recoveredValue46)).insert((int)(0), (java.lang.String)(recoveredValue48));
         java.math.BigInteger recoveredValue50 = recoveredValue8[0];
         java.lang.String recoveredValue51 = ((java.math.BigInteger)(recoveredValue50)).toString((int)(16));
         java.lang.StringBuilder recoveredValue52 = ((java.lang.StringBuilder)(recoveredValue49)).append((java.lang.String)(recoveredValue51));
         java.lang.String recoveredValue53 = "V@";
         java.lang.String recoveredValue54 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue53));
         java.lang.StringBuilder recoveredValue55 = ((java.lang.StringBuilder)(recoveredValue52)).append((java.lang.String)(recoveredValue54));
         java.math.BigInteger recoveredValue56 = recoveredValue8[1];
         java.lang.String recoveredValue57 = ((java.math.BigInteger)(recoveredValue56)).toString((int)(16));
         java.lang.StringBuilder recoveredValue58 = ((java.lang.StringBuilder)(recoveredValue55)).append((java.lang.String)(recoveredValue57));
         java.lang.String recoveredValue59 = ",\u001a";
         java.lang.String recoveredValue60 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue59));
         java.lang.StringBuilder recoveredValue61 = ((java.lang.StringBuilder)(recoveredValue58)).append((java.lang.String)(recoveredValue60));
         java.lang.String recoveredValue62 = ((java.lang.StringBuilder)(recoveredValue61)).toString();
         com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue44), (java.lang.Object)(recoveredValue62));
         java.lang.String recoveredValue63 = "\fR";
         java.lang.String recoveredValue64 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue63));
         java.lang.StringBuilder recoveredValue66 = new java.lang.StringBuilder();
         java.lang.String recoveredValue67 = "wG";
         java.lang.String recoveredValue68 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue67));
         java.lang.StringBuilder recoveredValue69 = ((java.lang.StringBuilder)(recoveredValue66)).insert((int)(0), (java.lang.String)(recoveredValue68));
         java.math.BigInteger recoveredValue70 = recoveredValue18[0];
         java.lang.String recoveredValue71 = ((java.math.BigInteger)(recoveredValue70)).toString((int)(16));
         java.lang.StringBuilder recoveredValue72 = ((java.lang.StringBuilder)(recoveredValue69)).append((java.lang.String)(recoveredValue71));
         java.lang.String recoveredValue73 = "V@";
         java.lang.String recoveredValue74 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue73));
         java.lang.StringBuilder recoveredValue75 = ((java.lang.StringBuilder)(recoveredValue72)).append((java.lang.String)(recoveredValue74));
         java.math.BigInteger recoveredValue76 = recoveredValue18[1];
         java.lang.String recoveredValue77 = ((java.math.BigInteger)(recoveredValue76)).toString((int)(16));
         java.lang.StringBuilder recoveredValue78 = ((java.lang.StringBuilder)(recoveredValue75)).append((java.lang.String)(recoveredValue77));
         java.lang.String recoveredValue79 = ",\u001a";
         java.lang.String recoveredValue80 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue79));
         java.lang.StringBuilder recoveredValue81 = ((java.lang.StringBuilder)(recoveredValue78)).append((java.lang.String)(recoveredValue80));
         java.lang.String recoveredValue82 = ((java.lang.StringBuilder)(recoveredValue81)).toString();
         com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue64), (java.lang.Object)(recoveredValue82));
         java.lang.String recoveredValue83 = "d";
         java.lang.String recoveredValue84 = ((java.math.BigInteger)(recoveredValue27)).toString((int)(16));
         com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue83), (java.lang.Object)(recoveredValue84));
         java.lang.String recoveredValue85 = "R/*4S@\u001dQ";
         java.lang.String recoveredValue86 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue85));
         java.lang.String recoveredValue87 = ((java.math.BigInteger)(recoveredValue37)).toString((int)(16));
         com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue86), (java.lang.Object)(recoveredValue87));
         java.lang.String recoveredValue88 = "$(\\3%GkU";
         java.lang.String recoveredValue89 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue88));
         java.lang.String recoveredValue90 = ((java.math.BigInteger)(recoveredValue42)).toString((int)(16));
         com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue89), (java.lang.Object)(recoveredValue90));
         java.lang.String recoveredValue91 = "R/*4S@\u0018\t\u000e\u0013";
         java.lang.String recoveredValue92 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue91));
         java.lang.String recoveredValue93 = java.lang.Integer.toString((int)(recoveredValue33));
         com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue92), (java.lang.Object)(recoveredValue93));
         return;
      } else {
         java.math.BigInteger recoveredValue94 = recoveredValue8[0];
         java.math.BigInteger recoveredValue95 = recoveredValue8[1];
         boolean recoveredValue96 = com.spire.presentation.packages.sprcdh.spr_u25D1__u203C_((java.math.BigInteger)(recoveredValue94), (java.math.BigInteger)(recoveredValue95));
         if ((recoveredValue96 ? 1 : 0) == 0) {
            java.math.BigInteger recoveredValue97 = recoveredValue8[0];
            java.math.BigInteger recoveredValue98 = recoveredValue18[1];
            java.math.BigInteger recoveredValue99 = ((java.math.BigInteger)(recoveredValue97)).multiply((java.math.BigInteger)(recoveredValue98));
            java.math.BigInteger recoveredValue100 = recoveredValue8[1];
            java.math.BigInteger recoveredValue101 = recoveredValue18[0];
            java.math.BigInteger recoveredValue102 = ((java.math.BigInteger)(recoveredValue100)).multiply((java.math.BigInteger)(recoveredValue101));
            java.math.BigInteger recoveredValue103 = ((java.math.BigInteger)(recoveredValue99)).subtract((java.math.BigInteger)(recoveredValue102));
            java.math.BigInteger recoveredValue104 = recoveredValue103;
            int recoveredValue105 = ((java.math.BigInteger)(arg0)).bitLength();
            int recoveredValue106 = (recoveredValue105 + 16);
            int recoveredValue107 = ((java.math.BigInteger)(arg0)).bitLength();
            int recoveredValue108 = (recoveredValue107 & 7);
            int recoveredValue109 = (recoveredValue106 - recoveredValue108);
            int recoveredValue110 = recoveredValue109;
            java.math.BigInteger recoveredValue111 = recoveredValue18[1];
            java.math.BigInteger recoveredValue112 = ((java.math.BigInteger)(recoveredValue111)).shiftLeft((int)(recoveredValue110));
            java.math.BigInteger recoveredValue113 = com.spire.presentation.packages.sprcdh.spr_u2536__u203C_((java.math.BigInteger)(recoveredValue112), (java.math.BigInteger)(recoveredValue104));
            java.math.BigInteger recoveredValue114 = recoveredValue113;
            java.math.BigInteger recoveredValue115 = recoveredValue8[1];
            java.math.BigInteger recoveredValue116 = ((java.math.BigInteger)(recoveredValue115)).shiftLeft((int)(recoveredValue110));
            java.math.BigInteger recoveredValue117 = com.spire.presentation.packages.sprcdh.spr_u2536__u203C_((java.math.BigInteger)(recoveredValue116), (java.math.BigInteger)(recoveredValue104));
            java.math.BigInteger recoveredValue118 = ((java.math.BigInteger)(recoveredValue117)).negate();
            java.math.BigInteger recoveredValue119 = recoveredValue118;
            java.lang.String recoveredValue120 = "\fQ";
            java.lang.String recoveredValue121 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue120));
            java.lang.StringBuilder recoveredValue123 = new java.lang.StringBuilder();
            java.lang.String recoveredValue124 = "wG";
            java.lang.String recoveredValue125 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue124));
            java.lang.StringBuilder recoveredValue126 = ((java.lang.StringBuilder)(recoveredValue123)).insert((int)(0), (java.lang.String)(recoveredValue125));
            java.math.BigInteger recoveredValue127 = recoveredValue8[0];
            java.lang.String recoveredValue128 = ((java.math.BigInteger)(recoveredValue127)).toString((int)(16));
            java.lang.StringBuilder recoveredValue129 = ((java.lang.StringBuilder)(recoveredValue126)).append((java.lang.String)(recoveredValue128));
            java.lang.String recoveredValue130 = "V@";
            java.lang.String recoveredValue131 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue130));
            java.lang.StringBuilder recoveredValue132 = ((java.lang.StringBuilder)(recoveredValue129)).append((java.lang.String)(recoveredValue131));
            java.math.BigInteger recoveredValue133 = recoveredValue8[1];
            java.lang.String recoveredValue134 = ((java.math.BigInteger)(recoveredValue133)).toString((int)(16));
            java.lang.StringBuilder recoveredValue135 = ((java.lang.StringBuilder)(recoveredValue132)).append((java.lang.String)(recoveredValue134));
            java.lang.String recoveredValue136 = ",\u001a";
            java.lang.String recoveredValue137 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue136));
            java.lang.StringBuilder recoveredValue138 = ((java.lang.StringBuilder)(recoveredValue135)).append((java.lang.String)(recoveredValue137));
            java.lang.String recoveredValue139 = ((java.lang.StringBuilder)(recoveredValue138)).toString();
            com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue121), (java.lang.Object)(recoveredValue139));
            java.lang.String recoveredValue140 = "\fR";
            java.lang.String recoveredValue141 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue140));
            java.lang.StringBuilder recoveredValue143 = new java.lang.StringBuilder();
            java.lang.String recoveredValue144 = "wG";
            java.lang.String recoveredValue145 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue144));
            java.lang.StringBuilder recoveredValue146 = ((java.lang.StringBuilder)(recoveredValue143)).insert((int)(0), (java.lang.String)(recoveredValue145));
            java.math.BigInteger recoveredValue147 = recoveredValue18[0];
            java.lang.String recoveredValue148 = ((java.math.BigInteger)(recoveredValue147)).toString((int)(16));
            java.lang.StringBuilder recoveredValue149 = ((java.lang.StringBuilder)(recoveredValue146)).append((java.lang.String)(recoveredValue148));
            java.lang.String recoveredValue150 = "V@";
            java.lang.String recoveredValue151 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue150));
            java.lang.StringBuilder recoveredValue152 = ((java.lang.StringBuilder)(recoveredValue149)).append((java.lang.String)(recoveredValue151));
            java.math.BigInteger recoveredValue153 = recoveredValue18[1];
            java.lang.String recoveredValue154 = ((java.math.BigInteger)(recoveredValue153)).toString((int)(16));
            java.lang.StringBuilder recoveredValue155 = ((java.lang.StringBuilder)(recoveredValue152)).append((java.lang.String)(recoveredValue154));
            java.lang.String recoveredValue156 = ",\u001a";
            java.lang.String recoveredValue157 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue156));
            java.lang.StringBuilder recoveredValue158 = ((java.lang.StringBuilder)(recoveredValue155)).append((java.lang.String)(recoveredValue157));
            java.lang.String recoveredValue159 = ((java.lang.StringBuilder)(recoveredValue158)).toString();
            com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue141), (java.lang.Object)(recoveredValue159));
            java.lang.String recoveredValue160 = "d";
            java.lang.String recoveredValue161 = ((java.math.BigInteger)(recoveredValue104)).toString((int)(16));
            com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue160), (java.lang.Object)(recoveredValue161));
            java.lang.String recoveredValue162 = "R/*4S@\u001dQ";
            java.lang.String recoveredValue163 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue162));
            java.lang.String recoveredValue164 = ((java.math.BigInteger)(recoveredValue114)).toString((int)(16));
            com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue163), (java.lang.Object)(recoveredValue164));
            java.lang.String recoveredValue165 = "$(\\3%GkU";
            java.lang.String recoveredValue166 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue165));
            java.lang.String recoveredValue167 = ((java.math.BigInteger)(recoveredValue119)).toString((int)(16));
            com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue166), (java.lang.Object)(recoveredValue167));
            java.lang.String recoveredValue168 = "R/*4S@\u0018\t\u000e\u0013";
            java.lang.String recoveredValue169 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue168));
            java.lang.String recoveredValue170 = java.lang.Integer.toString((int)(recoveredValue110));
            com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue169), (java.lang.Object)(recoveredValue170));
            return;
         } else {
            java.math.BigInteger recoveredValue171 = recoveredValue8[0];
            java.math.BigInteger recoveredValue172 = recoveredValue171;
            java.math.BigInteger recoveredValue173 = recoveredValue8[1];
            java.math.BigInteger recoveredValue174 = recoveredValue173;
            java.math.BigInteger recoveredValue175 = ((java.math.BigInteger)(recoveredValue174)).multiply((java.math.BigInteger)(arg1));
            java.math.BigInteger recoveredValue176 = ((java.math.BigInteger)(recoveredValue172)).add((java.math.BigInteger)(recoveredValue175));
            java.math.BigInteger recoveredValue177 = ((java.math.BigInteger)(recoveredValue176)).divide((java.math.BigInteger)(arg0));
            java.math.BigInteger recoveredValue178 = recoveredValue177;
            java.math.BigInteger[] recoveredValue179 = new java.math.BigInteger[2];
            java.math.BigInteger recoveredValue180 = ((java.math.BigInteger)(recoveredValue178)).abs();
            ((java.lang.Object[])(recoveredValue179))[0] = recoveredValue180;
            java.math.BigInteger recoveredValue181 = ((java.math.BigInteger)(recoveredValue174)).abs();
            ((java.lang.Object[])(recoveredValue179))[1] = recoveredValue181;
            java.math.BigInteger[] recoveredValue182 = com.spire.presentation.packages.sprcdh.spr_u2122__u2030_((java.math.BigInteger[])(recoveredValue179));
            java.math.BigInteger[] recoveredValue183 = recoveredValue182;
            if (recoveredValue182 == null) {
               java.math.BigInteger recoveredValue184 = recoveredValue8[0];
               java.math.BigInteger recoveredValue185 = recoveredValue18[1];
               java.math.BigInteger recoveredValue186 = ((java.math.BigInteger)(recoveredValue184)).multiply((java.math.BigInteger)(recoveredValue185));
               java.math.BigInteger recoveredValue187 = recoveredValue8[1];
               java.math.BigInteger recoveredValue188 = recoveredValue18[0];
               java.math.BigInteger recoveredValue189 = ((java.math.BigInteger)(recoveredValue187)).multiply((java.math.BigInteger)(recoveredValue188));
               java.math.BigInteger recoveredValue190 = ((java.math.BigInteger)(recoveredValue186)).subtract((java.math.BigInteger)(recoveredValue189));
               java.math.BigInteger recoveredValue191 = recoveredValue190;
               int recoveredValue192 = ((java.math.BigInteger)(arg0)).bitLength();
               int recoveredValue193 = (recoveredValue192 + 16);
               int recoveredValue194 = ((java.math.BigInteger)(arg0)).bitLength();
               int recoveredValue195 = (recoveredValue194 & 7);
               int recoveredValue196 = (recoveredValue193 - recoveredValue195);
               int recoveredValue197 = recoveredValue196;
               java.math.BigInteger recoveredValue198 = recoveredValue18[1];
               java.math.BigInteger recoveredValue199 = ((java.math.BigInteger)(recoveredValue198)).shiftLeft((int)(recoveredValue197));
               java.math.BigInteger recoveredValue200 = com.spire.presentation.packages.sprcdh.spr_u2536__u203C_((java.math.BigInteger)(recoveredValue199), (java.math.BigInteger)(recoveredValue191));
               java.math.BigInteger recoveredValue201 = recoveredValue200;
               java.math.BigInteger recoveredValue202 = recoveredValue8[1];
               java.math.BigInteger recoveredValue203 = ((java.math.BigInteger)(recoveredValue202)).shiftLeft((int)(recoveredValue197));
               java.math.BigInteger recoveredValue204 = com.spire.presentation.packages.sprcdh.spr_u2536__u203C_((java.math.BigInteger)(recoveredValue203), (java.math.BigInteger)(recoveredValue191));
               java.math.BigInteger recoveredValue205 = ((java.math.BigInteger)(recoveredValue204)).negate();
               java.math.BigInteger recoveredValue206 = recoveredValue205;
               java.lang.String recoveredValue207 = "\fQ";
               java.lang.String recoveredValue208 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue207));
               java.lang.StringBuilder recoveredValue210 = new java.lang.StringBuilder();
               java.lang.String recoveredValue211 = "wG";
               java.lang.String recoveredValue212 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue211));
               java.lang.StringBuilder recoveredValue213 = ((java.lang.StringBuilder)(recoveredValue210)).insert((int)(0), (java.lang.String)(recoveredValue212));
               java.math.BigInteger recoveredValue214 = recoveredValue8[0];
               java.lang.String recoveredValue215 = ((java.math.BigInteger)(recoveredValue214)).toString((int)(16));
               java.lang.StringBuilder recoveredValue216 = ((java.lang.StringBuilder)(recoveredValue213)).append((java.lang.String)(recoveredValue215));
               java.lang.String recoveredValue217 = "V@";
               java.lang.String recoveredValue218 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue217));
               java.lang.StringBuilder recoveredValue219 = ((java.lang.StringBuilder)(recoveredValue216)).append((java.lang.String)(recoveredValue218));
               java.math.BigInteger recoveredValue220 = recoveredValue8[1];
               java.lang.String recoveredValue221 = ((java.math.BigInteger)(recoveredValue220)).toString((int)(16));
               java.lang.StringBuilder recoveredValue222 = ((java.lang.StringBuilder)(recoveredValue219)).append((java.lang.String)(recoveredValue221));
               java.lang.String recoveredValue223 = ",\u001a";
               java.lang.String recoveredValue224 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue223));
               java.lang.StringBuilder recoveredValue225 = ((java.lang.StringBuilder)(recoveredValue222)).append((java.lang.String)(recoveredValue224));
               java.lang.String recoveredValue226 = ((java.lang.StringBuilder)(recoveredValue225)).toString();
               com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue208), (java.lang.Object)(recoveredValue226));
               java.lang.String recoveredValue227 = "\fR";
               java.lang.String recoveredValue228 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue227));
               java.lang.StringBuilder recoveredValue230 = new java.lang.StringBuilder();
               java.lang.String recoveredValue231 = "wG";
               java.lang.String recoveredValue232 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue231));
               java.lang.StringBuilder recoveredValue233 = ((java.lang.StringBuilder)(recoveredValue230)).insert((int)(0), (java.lang.String)(recoveredValue232));
               java.math.BigInteger recoveredValue234 = recoveredValue18[0];
               java.lang.String recoveredValue235 = ((java.math.BigInteger)(recoveredValue234)).toString((int)(16));
               java.lang.StringBuilder recoveredValue236 = ((java.lang.StringBuilder)(recoveredValue233)).append((java.lang.String)(recoveredValue235));
               java.lang.String recoveredValue237 = "V@";
               java.lang.String recoveredValue238 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue237));
               java.lang.StringBuilder recoveredValue239 = ((java.lang.StringBuilder)(recoveredValue236)).append((java.lang.String)(recoveredValue238));
               java.math.BigInteger recoveredValue240 = recoveredValue18[1];
               java.lang.String recoveredValue241 = ((java.math.BigInteger)(recoveredValue240)).toString((int)(16));
               java.lang.StringBuilder recoveredValue242 = ((java.lang.StringBuilder)(recoveredValue239)).append((java.lang.String)(recoveredValue241));
               java.lang.String recoveredValue243 = ",\u001a";
               java.lang.String recoveredValue244 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue243));
               java.lang.StringBuilder recoveredValue245 = ((java.lang.StringBuilder)(recoveredValue242)).append((java.lang.String)(recoveredValue244));
               java.lang.String recoveredValue246 = ((java.lang.StringBuilder)(recoveredValue245)).toString();
               com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue228), (java.lang.Object)(recoveredValue246));
               java.lang.String recoveredValue247 = "d";
               java.lang.String recoveredValue248 = ((java.math.BigInteger)(recoveredValue191)).toString((int)(16));
               com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue247), (java.lang.Object)(recoveredValue248));
               java.lang.String recoveredValue249 = "R/*4S@\u001dQ";
               java.lang.String recoveredValue250 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue249));
               java.lang.String recoveredValue251 = ((java.math.BigInteger)(recoveredValue201)).toString((int)(16));
               com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue250), (java.lang.Object)(recoveredValue251));
               java.lang.String recoveredValue252 = "$(\\3%GkU";
               java.lang.String recoveredValue253 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue252));
               java.lang.String recoveredValue254 = ((java.math.BigInteger)(recoveredValue206)).toString((int)(16));
               com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue253), (java.lang.Object)(recoveredValue254));
               java.lang.String recoveredValue255 = "R/*4S@\u0018\t\u000e\u0013";
               java.lang.String recoveredValue256 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue255));
               java.lang.String recoveredValue257 = java.lang.Integer.toString((int)(recoveredValue197));
               com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue256), (java.lang.Object)(recoveredValue257));
               return;
            } else {
               java.math.BigInteger recoveredValue258 = recoveredValue183[0];
               java.math.BigInteger recoveredValue259 = recoveredValue258;
               java.math.BigInteger recoveredValue260 = recoveredValue183[1];
               java.math.BigInteger recoveredValue261 = recoveredValue260;
               int recoveredValue262 = ((java.math.BigInteger)(recoveredValue178)).signum();
               if (recoveredValue262 >= 0) {
                  int recoveredValue263 = ((java.math.BigInteger)(recoveredValue174)).signum();
                  if (recoveredValue263 <= 0) {
                     java.math.BigInteger recoveredValue264 = ((java.math.BigInteger)(recoveredValue178)).multiply((java.math.BigInteger)(recoveredValue259));
                     java.math.BigInteger recoveredValue265 = ((java.math.BigInteger)(recoveredValue174)).multiply((java.math.BigInteger)(recoveredValue261));
                     java.math.BigInteger recoveredValue266 = ((java.math.BigInteger)(recoveredValue264)).subtract((java.math.BigInteger)(recoveredValue265));
                     java.math.BigInteger recoveredValue267 = com.spire.presentation.packages.sprck.spr_u2031_;
                     boolean recoveredValue268 = ((java.math.BigInteger)(recoveredValue266)).equals((java.lang.Object)(recoveredValue267));
                     if (!((recoveredValue268 ? 1 : 0) != 0)) {
                        java.lang.IllegalStateException recoveredValue270 = new java.lang.IllegalStateException();
                        throw recoveredValue270;
                     }
                     java.math.BigInteger recoveredValue271 = ((java.math.BigInteger)(recoveredValue261)).multiply((java.math.BigInteger)(arg0));
                     java.math.BigInteger recoveredValue272 = ((java.math.BigInteger)(recoveredValue259)).multiply((java.math.BigInteger)(arg1));
                     java.math.BigInteger recoveredValue273 = ((java.math.BigInteger)(recoveredValue271)).subtract((java.math.BigInteger)(recoveredValue272));
                     java.math.BigInteger recoveredValue274 = recoveredValue273;
                     java.math.BigInteger recoveredValue275 = ((java.math.BigInteger)(recoveredValue259)).negate();
                     java.math.BigInteger recoveredValue276 = recoveredValue275;
                     java.math.BigInteger recoveredValue277 = ((java.math.BigInteger)(recoveredValue274)).negate();
                     java.math.BigInteger recoveredValue278 = recoveredValue277;
                     java.math.BigInteger recoveredValue279 = com.spire.presentation.packages.sprck.spr_u2031_;
                     java.math.BigInteger recoveredValue280 = ((java.math.BigInteger)(arg0)).subtract((java.math.BigInteger)(recoveredValue279));
                     java.math.BigInteger recoveredValue281 = com.spire.presentation.packages.sprcdh.spr_u322F__u20E0__u203C_((java.math.BigInteger)(recoveredValue280));
                     java.math.BigInteger recoveredValue282 = com.spire.presentation.packages.sprck.spr_u2031_;
                     java.math.BigInteger recoveredValue283 = ((java.math.BigInteger)(recoveredValue281)).add((java.math.BigInteger)(recoveredValue282));
                     java.math.BigInteger recoveredValue284 = recoveredValue283;
                     java.math.BigInteger[] recoveredValue285 = com.spire.presentation.packages.sprcdh.spr_uFE34__u203C_((java.math.BigInteger)(recoveredValue276), (java.math.BigInteger)(recoveredValue284), (java.math.BigInteger)(recoveredValue174));
                     java.math.BigInteger[] recoveredValue286 = recoveredValue285;
                     java.math.BigInteger[] recoveredValue287 = com.spire.presentation.packages.sprcdh.spr_uFE34__u203C_((java.math.BigInteger)(recoveredValue278), (java.math.BigInteger)(recoveredValue284), (java.math.BigInteger)(recoveredValue172));
                     java.math.BigInteger[] recoveredValue288 = recoveredValue287;
                     java.math.BigInteger[] recoveredValue289 = com.spire.presentation.packages.sprcdh.spr_u3020__u203B_((java.math.BigInteger[])(recoveredValue286), (java.math.BigInteger[])(recoveredValue288));
                     java.math.BigInteger[] recoveredValue290 = recoveredValue289;
                     if (recoveredValue289 == null) {
                        java.math.BigInteger recoveredValue291 = recoveredValue8[0];
                        java.math.BigInteger recoveredValue292 = recoveredValue18[1];
                        java.math.BigInteger recoveredValue293 = ((java.math.BigInteger)(recoveredValue291)).multiply((java.math.BigInteger)(recoveredValue292));
                        java.math.BigInteger recoveredValue294 = recoveredValue8[1];
                        java.math.BigInteger recoveredValue295 = recoveredValue18[0];
                        java.math.BigInteger recoveredValue296 = ((java.math.BigInteger)(recoveredValue294)).multiply((java.math.BigInteger)(recoveredValue295));
                        java.math.BigInteger recoveredValue297 = ((java.math.BigInteger)(recoveredValue293)).subtract((java.math.BigInteger)(recoveredValue296));
                        java.math.BigInteger recoveredValue298 = recoveredValue297;
                        int recoveredValue299 = ((java.math.BigInteger)(arg0)).bitLength();
                        int recoveredValue300 = (recoveredValue299 + 16);
                        int recoveredValue301 = ((java.math.BigInteger)(arg0)).bitLength();
                        int recoveredValue302 = (recoveredValue301 & 7);
                        int recoveredValue303 = (recoveredValue300 - recoveredValue302);
                        int recoveredValue304 = recoveredValue303;
                        java.math.BigInteger recoveredValue305 = recoveredValue18[1];
                        java.math.BigInteger recoveredValue306 = ((java.math.BigInteger)(recoveredValue305)).shiftLeft((int)(recoveredValue304));
                        java.math.BigInteger recoveredValue307 = com.spire.presentation.packages.sprcdh.spr_u2536__u203C_((java.math.BigInteger)(recoveredValue306), (java.math.BigInteger)(recoveredValue298));
                        java.math.BigInteger recoveredValue308 = recoveredValue307;
                        java.math.BigInteger recoveredValue309 = recoveredValue8[1];
                        java.math.BigInteger recoveredValue310 = ((java.math.BigInteger)(recoveredValue309)).shiftLeft((int)(recoveredValue304));
                        java.math.BigInteger recoveredValue311 = com.spire.presentation.packages.sprcdh.spr_u2536__u203C_((java.math.BigInteger)(recoveredValue310), (java.math.BigInteger)(recoveredValue298));
                        java.math.BigInteger recoveredValue312 = ((java.math.BigInteger)(recoveredValue311)).negate();
                        java.math.BigInteger recoveredValue313 = recoveredValue312;
                        java.lang.String recoveredValue314 = "\fQ";
                        java.lang.String recoveredValue315 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue314));
                        java.lang.StringBuilder recoveredValue317 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue318 = "wG";
                        java.lang.String recoveredValue319 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue318));
                        java.lang.StringBuilder recoveredValue320 = ((java.lang.StringBuilder)(recoveredValue317)).insert((int)(0), (java.lang.String)(recoveredValue319));
                        java.math.BigInteger recoveredValue321 = recoveredValue8[0];
                        java.lang.String recoveredValue322 = ((java.math.BigInteger)(recoveredValue321)).toString((int)(16));
                        java.lang.StringBuilder recoveredValue323 = ((java.lang.StringBuilder)(recoveredValue320)).append((java.lang.String)(recoveredValue322));
                        java.lang.String recoveredValue324 = "V@";
                        java.lang.String recoveredValue325 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue324));
                        java.lang.StringBuilder recoveredValue326 = ((java.lang.StringBuilder)(recoveredValue323)).append((java.lang.String)(recoveredValue325));
                        java.math.BigInteger recoveredValue327 = recoveredValue8[1];
                        java.lang.String recoveredValue328 = ((java.math.BigInteger)(recoveredValue327)).toString((int)(16));
                        java.lang.StringBuilder recoveredValue329 = ((java.lang.StringBuilder)(recoveredValue326)).append((java.lang.String)(recoveredValue328));
                        java.lang.String recoveredValue330 = ",\u001a";
                        java.lang.String recoveredValue331 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue330));
                        java.lang.StringBuilder recoveredValue332 = ((java.lang.StringBuilder)(recoveredValue329)).append((java.lang.String)(recoveredValue331));
                        java.lang.String recoveredValue333 = ((java.lang.StringBuilder)(recoveredValue332)).toString();
                        com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue315), (java.lang.Object)(recoveredValue333));
                        java.lang.String recoveredValue334 = "\fR";
                        java.lang.String recoveredValue335 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue334));
                        java.lang.StringBuilder recoveredValue337 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue338 = "wG";
                        java.lang.String recoveredValue339 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue338));
                        java.lang.StringBuilder recoveredValue340 = ((java.lang.StringBuilder)(recoveredValue337)).insert((int)(0), (java.lang.String)(recoveredValue339));
                        java.math.BigInteger recoveredValue341 = recoveredValue18[0];
                        java.lang.String recoveredValue342 = ((java.math.BigInteger)(recoveredValue341)).toString((int)(16));
                        java.lang.StringBuilder recoveredValue343 = ((java.lang.StringBuilder)(recoveredValue340)).append((java.lang.String)(recoveredValue342));
                        java.lang.String recoveredValue344 = "V@";
                        java.lang.String recoveredValue345 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue344));
                        java.lang.StringBuilder recoveredValue346 = ((java.lang.StringBuilder)(recoveredValue343)).append((java.lang.String)(recoveredValue345));
                        java.math.BigInteger recoveredValue347 = recoveredValue18[1];
                        java.lang.String recoveredValue348 = ((java.math.BigInteger)(recoveredValue347)).toString((int)(16));
                        java.lang.StringBuilder recoveredValue349 = ((java.lang.StringBuilder)(recoveredValue346)).append((java.lang.String)(recoveredValue348));
                        java.lang.String recoveredValue350 = ",\u001a";
                        java.lang.String recoveredValue351 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue350));
                        java.lang.StringBuilder recoveredValue352 = ((java.lang.StringBuilder)(recoveredValue349)).append((java.lang.String)(recoveredValue351));
                        java.lang.String recoveredValue353 = ((java.lang.StringBuilder)(recoveredValue352)).toString();
                        com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue335), (java.lang.Object)(recoveredValue353));
                        java.lang.String recoveredValue354 = "d";
                        java.lang.String recoveredValue355 = ((java.math.BigInteger)(recoveredValue298)).toString((int)(16));
                        com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue354), (java.lang.Object)(recoveredValue355));
                        java.lang.String recoveredValue356 = "R/*4S@\u001dQ";
                        java.lang.String recoveredValue357 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue356));
                        java.lang.String recoveredValue358 = ((java.math.BigInteger)(recoveredValue308)).toString((int)(16));
                        com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue357), (java.lang.Object)(recoveredValue358));
                        java.lang.String recoveredValue359 = "$(\\3%GkU";
                        java.lang.String recoveredValue360 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue359));
                        java.lang.String recoveredValue361 = ((java.math.BigInteger)(recoveredValue313)).toString((int)(16));
                        com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue360), (java.lang.Object)(recoveredValue361));
                        java.lang.String recoveredValue362 = "R/*4S@\u0018\t\u000e\u0013";
                        java.lang.String recoveredValue363 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue362));
                        java.lang.String recoveredValue364 = java.lang.Integer.toString((int)(recoveredValue304));
                        com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue363), (java.lang.Object)(recoveredValue364));
                        return;
                     } else {
                        java.math.BigInteger recoveredValue365 = recoveredValue290[0];
                        java.math.BigInteger recoveredValue366 = recoveredValue365;
                        java.math.BigInteger[] recoveredValue367 = (java.math.BigInteger[])(recoveredValue18);
                        java.math.BigInteger recoveredValue368 = (java.math.BigInteger)(recoveredValue366);
                        java.math.BigInteger recoveredValue369 = (java.math.BigInteger)(recoveredValue365);
                        looprecoveredValue370: while (true) {
                           java.math.BigInteger recoveredValue371 = recoveredValue290[1];
                           int recoveredValue372 = ((java.math.BigInteger)(recoveredValue369)).compareTo((java.math.BigInteger)(recoveredValue371));
                           if (recoveredValue372 > 0) {
                              java.math.BigInteger recoveredValue373 = recoveredValue8[0];
                              java.math.BigInteger recoveredValue374 = recoveredValue367[1];
                              java.math.BigInteger recoveredValue375 = ((java.math.BigInteger)(recoveredValue373)).multiply((java.math.BigInteger)(recoveredValue374));
                              java.math.BigInteger recoveredValue376 = recoveredValue8[1];
                              java.math.BigInteger recoveredValue377 = recoveredValue367[0];
                              java.math.BigInteger recoveredValue378 = ((java.math.BigInteger)(recoveredValue376)).multiply((java.math.BigInteger)(recoveredValue377));
                              java.math.BigInteger recoveredValue379 = ((java.math.BigInteger)(recoveredValue375)).subtract((java.math.BigInteger)(recoveredValue378));
                              java.math.BigInteger recoveredValue380 = recoveredValue379;
                              int recoveredValue381 = ((java.math.BigInteger)(arg0)).bitLength();
                              int recoveredValue382 = (recoveredValue381 + 16);
                              int recoveredValue383 = ((java.math.BigInteger)(arg0)).bitLength();
                              int recoveredValue384 = (recoveredValue383 & 7);
                              int recoveredValue385 = (recoveredValue382 - recoveredValue384);
                              int recoveredValue386 = recoveredValue385;
                              java.math.BigInteger recoveredValue387 = recoveredValue367[1];
                              java.math.BigInteger recoveredValue388 = ((java.math.BigInteger)(recoveredValue387)).shiftLeft((int)(recoveredValue386));
                              java.math.BigInteger recoveredValue389 = com.spire.presentation.packages.sprcdh.spr_u2536__u203C_((java.math.BigInteger)(recoveredValue388), (java.math.BigInteger)(recoveredValue380));
                              java.math.BigInteger recoveredValue390 = recoveredValue389;
                              java.math.BigInteger recoveredValue391 = recoveredValue8[1];
                              java.math.BigInteger recoveredValue392 = ((java.math.BigInteger)(recoveredValue391)).shiftLeft((int)(recoveredValue386));
                              java.math.BigInteger recoveredValue393 = com.spire.presentation.packages.sprcdh.spr_u2536__u203C_((java.math.BigInteger)(recoveredValue392), (java.math.BigInteger)(recoveredValue380));
                              java.math.BigInteger recoveredValue394 = ((java.math.BigInteger)(recoveredValue393)).negate();
                              java.math.BigInteger recoveredValue395 = recoveredValue394;
                              java.lang.String recoveredValue396 = "\fQ";
                              java.lang.String recoveredValue397 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue396));
                              java.lang.StringBuilder recoveredValue399 = new java.lang.StringBuilder();
                              java.lang.String recoveredValue400 = "wG";
                              java.lang.String recoveredValue401 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue400));
                              java.lang.StringBuilder recoveredValue402 = ((java.lang.StringBuilder)(recoveredValue399)).insert((int)(0), (java.lang.String)(recoveredValue401));
                              java.math.BigInteger recoveredValue403 = recoveredValue8[0];
                              java.lang.String recoveredValue404 = ((java.math.BigInteger)(recoveredValue403)).toString((int)(16));
                              java.lang.StringBuilder recoveredValue405 = ((java.lang.StringBuilder)(recoveredValue402)).append((java.lang.String)(recoveredValue404));
                              java.lang.String recoveredValue406 = "V@";
                              java.lang.String recoveredValue407 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue406));
                              java.lang.StringBuilder recoveredValue408 = ((java.lang.StringBuilder)(recoveredValue405)).append((java.lang.String)(recoveredValue407));
                              java.math.BigInteger recoveredValue409 = recoveredValue8[1];
                              java.lang.String recoveredValue410 = ((java.math.BigInteger)(recoveredValue409)).toString((int)(16));
                              java.lang.StringBuilder recoveredValue411 = ((java.lang.StringBuilder)(recoveredValue408)).append((java.lang.String)(recoveredValue410));
                              java.lang.String recoveredValue412 = ",\u001a";
                              java.lang.String recoveredValue413 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue412));
                              java.lang.StringBuilder recoveredValue414 = ((java.lang.StringBuilder)(recoveredValue411)).append((java.lang.String)(recoveredValue413));
                              java.lang.String recoveredValue415 = ((java.lang.StringBuilder)(recoveredValue414)).toString();
                              com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue397), (java.lang.Object)(recoveredValue415));
                              java.lang.String recoveredValue416 = "\fR";
                              java.lang.String recoveredValue417 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue416));
                              java.lang.StringBuilder recoveredValue419 = new java.lang.StringBuilder();
                              java.lang.String recoveredValue420 = "wG";
                              java.lang.String recoveredValue421 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue420));
                              java.lang.StringBuilder recoveredValue422 = ((java.lang.StringBuilder)(recoveredValue419)).insert((int)(0), (java.lang.String)(recoveredValue421));
                              java.math.BigInteger recoveredValue423 = recoveredValue367[0];
                              java.lang.String recoveredValue424 = ((java.math.BigInteger)(recoveredValue423)).toString((int)(16));
                              java.lang.StringBuilder recoveredValue425 = ((java.lang.StringBuilder)(recoveredValue422)).append((java.lang.String)(recoveredValue424));
                              java.lang.String recoveredValue426 = "V@";
                              java.lang.String recoveredValue427 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue426));
                              java.lang.StringBuilder recoveredValue428 = ((java.lang.StringBuilder)(recoveredValue425)).append((java.lang.String)(recoveredValue427));
                              java.math.BigInteger recoveredValue429 = recoveredValue367[1];
                              java.lang.String recoveredValue430 = ((java.math.BigInteger)(recoveredValue429)).toString((int)(16));
                              java.lang.StringBuilder recoveredValue431 = ((java.lang.StringBuilder)(recoveredValue428)).append((java.lang.String)(recoveredValue430));
                              java.lang.String recoveredValue432 = ",\u001a";
                              java.lang.String recoveredValue433 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue432));
                              java.lang.StringBuilder recoveredValue434 = ((java.lang.StringBuilder)(recoveredValue431)).append((java.lang.String)(recoveredValue433));
                              java.lang.String recoveredValue435 = ((java.lang.StringBuilder)(recoveredValue434)).toString();
                              com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue417), (java.lang.Object)(recoveredValue435));
                              java.lang.String recoveredValue436 = "d";
                              java.lang.String recoveredValue437 = ((java.math.BigInteger)(recoveredValue380)).toString((int)(16));
                              com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue436), (java.lang.Object)(recoveredValue437));
                              java.lang.String recoveredValue438 = "R/*4S@\u001dQ";
                              java.lang.String recoveredValue439 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue438));
                              java.lang.String recoveredValue440 = ((java.math.BigInteger)(recoveredValue390)).toString((int)(16));
                              com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue439), (java.lang.Object)(recoveredValue440));
                              java.lang.String recoveredValue441 = "$(\\3%GkU";
                              java.lang.String recoveredValue442 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue441));
                              java.lang.String recoveredValue443 = ((java.math.BigInteger)(recoveredValue395)).toString((int)(16));
                              com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue442), (java.lang.Object)(recoveredValue443));
                              java.lang.String recoveredValue444 = "R/*4S@\u0018\t\u000e\u0013";
                              java.lang.String recoveredValue445 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue444));
                              java.lang.String recoveredValue446 = java.lang.Integer.toString((int)(recoveredValue386));
                              com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue445), (java.lang.Object)(recoveredValue446));
                              return;
                           } else {
                              java.math.BigInteger[] recoveredValue447 = new java.math.BigInteger[2];
                              java.math.BigInteger recoveredValue448 = ((java.math.BigInteger)(recoveredValue368)).multiply((java.math.BigInteger)(recoveredValue172));
                              java.math.BigInteger recoveredValue449 = ((java.math.BigInteger)(recoveredValue274)).add((java.math.BigInteger)(recoveredValue448));
                              ((java.lang.Object[])(recoveredValue447))[0] = recoveredValue449;
                              java.math.BigInteger recoveredValue450 = ((java.math.BigInteger)(recoveredValue368)).multiply((java.math.BigInteger)(recoveredValue174));
                              java.math.BigInteger recoveredValue451 = ((java.math.BigInteger)(recoveredValue259)).add((java.math.BigInteger)(recoveredValue450));
                              ((java.lang.Object[])(recoveredValue447))[1] = recoveredValue451;
                              java.math.BigInteger[] recoveredValue452 = recoveredValue447;
                              boolean recoveredValue453 = com.spire.presentation.packages.sprcdh.spr_u2153__u203B_((java.math.BigInteger[])(recoveredValue447), (java.math.BigInteger[])(recoveredValue367));
                              if ((recoveredValue453 ? 1 : 0) == 0) {
                                 java.math.BigInteger recoveredValue454 = com.spire.presentation.packages.sprck.spr_u2031_;
                                 java.math.BigInteger recoveredValue455 = ((java.math.BigInteger)(recoveredValue368)).add((java.math.BigInteger)(recoveredValue454));
                                 java.math.BigInteger recoveredValue456 = recoveredValue455;
                                 java.math.BigInteger[] recoveredValue457 = (java.math.BigInteger[])(recoveredValue367);
                                 java.math.BigInteger recoveredValue458 = (java.math.BigInteger)(recoveredValue456);
                                 java.math.BigInteger recoveredValue459 = (java.math.BigInteger)(recoveredValue455);
                                 recoveredValue367 = recoveredValue457;
                                 recoveredValue368 = recoveredValue458;
                                 recoveredValue369 = recoveredValue459;
                                 continue looprecoveredValue370;
                              } else {
                                 java.math.BigInteger[] recoveredValue460 = recoveredValue452;
                                 java.math.BigInteger recoveredValue461 = com.spire.presentation.packages.sprck.spr_u2031_;
                                 java.math.BigInteger recoveredValue462 = ((java.math.BigInteger)(recoveredValue368)).add((java.math.BigInteger)(recoveredValue461));
                                 java.math.BigInteger recoveredValue463 = recoveredValue462;
                                 java.math.BigInteger[] recoveredValue464 = (java.math.BigInteger[])(recoveredValue460);
                                 java.math.BigInteger recoveredValue465 = (java.math.BigInteger)(recoveredValue463);
                                 java.math.BigInteger recoveredValue466 = (java.math.BigInteger)(recoveredValue462);
                                 recoveredValue367 = recoveredValue464;
                                 recoveredValue368 = recoveredValue465;
                                 recoveredValue369 = recoveredValue466;
                                 continue looprecoveredValue370;
                              }
                           }
                        }
                     }
                  } else {
                     java.math.BigInteger recoveredValue467 = ((java.math.BigInteger)(recoveredValue261)).negate();
                     java.math.BigInteger recoveredValue468 = recoveredValue467;
                     java.math.BigInteger recoveredValue469 = ((java.math.BigInteger)(recoveredValue178)).multiply((java.math.BigInteger)(recoveredValue259));
                     java.math.BigInteger recoveredValue470 = ((java.math.BigInteger)(recoveredValue174)).multiply((java.math.BigInteger)(recoveredValue468));
                     java.math.BigInteger recoveredValue471 = ((java.math.BigInteger)(recoveredValue469)).subtract((java.math.BigInteger)(recoveredValue470));
                     java.math.BigInteger recoveredValue472 = com.spire.presentation.packages.sprck.spr_u2031_;
                     boolean recoveredValue473 = ((java.math.BigInteger)(recoveredValue471)).equals((java.lang.Object)(recoveredValue472));
                     if (!((recoveredValue473 ? 1 : 0) != 0)) {
                        java.lang.IllegalStateException recoveredValue475 = new java.lang.IllegalStateException();
                        throw recoveredValue475;
                     }
                     java.math.BigInteger recoveredValue476 = ((java.math.BigInteger)(recoveredValue468)).multiply((java.math.BigInteger)(arg0));
                     java.math.BigInteger recoveredValue477 = ((java.math.BigInteger)(recoveredValue259)).multiply((java.math.BigInteger)(arg1));
                     java.math.BigInteger recoveredValue478 = ((java.math.BigInteger)(recoveredValue476)).subtract((java.math.BigInteger)(recoveredValue477));
                     java.math.BigInteger recoveredValue479 = recoveredValue478;
                     java.math.BigInteger recoveredValue480 = ((java.math.BigInteger)(recoveredValue259)).negate();
                     java.math.BigInteger recoveredValue481 = recoveredValue480;
                     java.math.BigInteger recoveredValue482 = ((java.math.BigInteger)(recoveredValue479)).negate();
                     java.math.BigInteger recoveredValue483 = recoveredValue482;
                     java.math.BigInteger recoveredValue484 = com.spire.presentation.packages.sprck.spr_u2031_;
                     java.math.BigInteger recoveredValue485 = ((java.math.BigInteger)(arg0)).subtract((java.math.BigInteger)(recoveredValue484));
                     java.math.BigInteger recoveredValue486 = com.spire.presentation.packages.sprcdh.spr_u322F__u20E0__u203C_((java.math.BigInteger)(recoveredValue485));
                     java.math.BigInteger recoveredValue487 = com.spire.presentation.packages.sprck.spr_u2031_;
                     java.math.BigInteger recoveredValue488 = ((java.math.BigInteger)(recoveredValue486)).add((java.math.BigInteger)(recoveredValue487));
                     java.math.BigInteger recoveredValue489 = recoveredValue488;
                     java.math.BigInteger[] recoveredValue490 = com.spire.presentation.packages.sprcdh.spr_uFE34__u203C_((java.math.BigInteger)(recoveredValue481), (java.math.BigInteger)(recoveredValue489), (java.math.BigInteger)(recoveredValue174));
                     java.math.BigInteger[] recoveredValue491 = recoveredValue490;
                     java.math.BigInteger[] recoveredValue492 = com.spire.presentation.packages.sprcdh.spr_uFE34__u203C_((java.math.BigInteger)(recoveredValue483), (java.math.BigInteger)(recoveredValue489), (java.math.BigInteger)(recoveredValue172));
                     java.math.BigInteger[] recoveredValue493 = recoveredValue492;
                     java.math.BigInteger[] recoveredValue494 = com.spire.presentation.packages.sprcdh.spr_u3020__u203B_((java.math.BigInteger[])(recoveredValue491), (java.math.BigInteger[])(recoveredValue493));
                     java.math.BigInteger[] recoveredValue495 = recoveredValue494;
                     if (recoveredValue494 == null) {
                        java.math.BigInteger recoveredValue496 = recoveredValue8[0];
                        java.math.BigInteger recoveredValue497 = recoveredValue18[1];
                        java.math.BigInteger recoveredValue498 = ((java.math.BigInteger)(recoveredValue496)).multiply((java.math.BigInteger)(recoveredValue497));
                        java.math.BigInteger recoveredValue499 = recoveredValue8[1];
                        java.math.BigInteger recoveredValue500 = recoveredValue18[0];
                        java.math.BigInteger recoveredValue501 = ((java.math.BigInteger)(recoveredValue499)).multiply((java.math.BigInteger)(recoveredValue500));
                        java.math.BigInteger recoveredValue502 = ((java.math.BigInteger)(recoveredValue498)).subtract((java.math.BigInteger)(recoveredValue501));
                        java.math.BigInteger recoveredValue503 = recoveredValue502;
                        int recoveredValue504 = ((java.math.BigInteger)(arg0)).bitLength();
                        int recoveredValue505 = (recoveredValue504 + 16);
                        int recoveredValue506 = ((java.math.BigInteger)(arg0)).bitLength();
                        int recoveredValue507 = (recoveredValue506 & 7);
                        int recoveredValue508 = (recoveredValue505 - recoveredValue507);
                        int recoveredValue509 = recoveredValue508;
                        java.math.BigInteger recoveredValue510 = recoveredValue18[1];
                        java.math.BigInteger recoveredValue511 = ((java.math.BigInteger)(recoveredValue510)).shiftLeft((int)(recoveredValue509));
                        java.math.BigInteger recoveredValue512 = com.spire.presentation.packages.sprcdh.spr_u2536__u203C_((java.math.BigInteger)(recoveredValue511), (java.math.BigInteger)(recoveredValue503));
                        java.math.BigInteger recoveredValue513 = recoveredValue512;
                        java.math.BigInteger recoveredValue514 = recoveredValue8[1];
                        java.math.BigInteger recoveredValue515 = ((java.math.BigInteger)(recoveredValue514)).shiftLeft((int)(recoveredValue509));
                        java.math.BigInteger recoveredValue516 = com.spire.presentation.packages.sprcdh.spr_u2536__u203C_((java.math.BigInteger)(recoveredValue515), (java.math.BigInteger)(recoveredValue503));
                        java.math.BigInteger recoveredValue517 = ((java.math.BigInteger)(recoveredValue516)).negate();
                        java.math.BigInteger recoveredValue518 = recoveredValue517;
                        java.lang.String recoveredValue519 = "\fQ";
                        java.lang.String recoveredValue520 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue519));
                        java.lang.StringBuilder recoveredValue522 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue523 = "wG";
                        java.lang.String recoveredValue524 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue523));
                        java.lang.StringBuilder recoveredValue525 = ((java.lang.StringBuilder)(recoveredValue522)).insert((int)(0), (java.lang.String)(recoveredValue524));
                        java.math.BigInteger recoveredValue526 = recoveredValue8[0];
                        java.lang.String recoveredValue527 = ((java.math.BigInteger)(recoveredValue526)).toString((int)(16));
                        java.lang.StringBuilder recoveredValue528 = ((java.lang.StringBuilder)(recoveredValue525)).append((java.lang.String)(recoveredValue527));
                        java.lang.String recoveredValue529 = "V@";
                        java.lang.String recoveredValue530 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue529));
                        java.lang.StringBuilder recoveredValue531 = ((java.lang.StringBuilder)(recoveredValue528)).append((java.lang.String)(recoveredValue530));
                        java.math.BigInteger recoveredValue532 = recoveredValue8[1];
                        java.lang.String recoveredValue533 = ((java.math.BigInteger)(recoveredValue532)).toString((int)(16));
                        java.lang.StringBuilder recoveredValue534 = ((java.lang.StringBuilder)(recoveredValue531)).append((java.lang.String)(recoveredValue533));
                        java.lang.String recoveredValue535 = ",\u001a";
                        java.lang.String recoveredValue536 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue535));
                        java.lang.StringBuilder recoveredValue537 = ((java.lang.StringBuilder)(recoveredValue534)).append((java.lang.String)(recoveredValue536));
                        java.lang.String recoveredValue538 = ((java.lang.StringBuilder)(recoveredValue537)).toString();
                        com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue520), (java.lang.Object)(recoveredValue538));
                        java.lang.String recoveredValue539 = "\fR";
                        java.lang.String recoveredValue540 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue539));
                        java.lang.StringBuilder recoveredValue542 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue543 = "wG";
                        java.lang.String recoveredValue544 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue543));
                        java.lang.StringBuilder recoveredValue545 = ((java.lang.StringBuilder)(recoveredValue542)).insert((int)(0), (java.lang.String)(recoveredValue544));
                        java.math.BigInteger recoveredValue546 = recoveredValue18[0];
                        java.lang.String recoveredValue547 = ((java.math.BigInteger)(recoveredValue546)).toString((int)(16));
                        java.lang.StringBuilder recoveredValue548 = ((java.lang.StringBuilder)(recoveredValue545)).append((java.lang.String)(recoveredValue547));
                        java.lang.String recoveredValue549 = "V@";
                        java.lang.String recoveredValue550 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue549));
                        java.lang.StringBuilder recoveredValue551 = ((java.lang.StringBuilder)(recoveredValue548)).append((java.lang.String)(recoveredValue550));
                        java.math.BigInteger recoveredValue552 = recoveredValue18[1];
                        java.lang.String recoveredValue553 = ((java.math.BigInteger)(recoveredValue552)).toString((int)(16));
                        java.lang.StringBuilder recoveredValue554 = ((java.lang.StringBuilder)(recoveredValue551)).append((java.lang.String)(recoveredValue553));
                        java.lang.String recoveredValue555 = ",\u001a";
                        java.lang.String recoveredValue556 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue555));
                        java.lang.StringBuilder recoveredValue557 = ((java.lang.StringBuilder)(recoveredValue554)).append((java.lang.String)(recoveredValue556));
                        java.lang.String recoveredValue558 = ((java.lang.StringBuilder)(recoveredValue557)).toString();
                        com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue540), (java.lang.Object)(recoveredValue558));
                        java.lang.String recoveredValue559 = "d";
                        java.lang.String recoveredValue560 = ((java.math.BigInteger)(recoveredValue503)).toString((int)(16));
                        com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue559), (java.lang.Object)(recoveredValue560));
                        java.lang.String recoveredValue561 = "R/*4S@\u001dQ";
                        java.lang.String recoveredValue562 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue561));
                        java.lang.String recoveredValue563 = ((java.math.BigInteger)(recoveredValue513)).toString((int)(16));
                        com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue562), (java.lang.Object)(recoveredValue563));
                        java.lang.String recoveredValue564 = "$(\\3%GkU";
                        java.lang.String recoveredValue565 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue564));
                        java.lang.String recoveredValue566 = ((java.math.BigInteger)(recoveredValue518)).toString((int)(16));
                        com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue565), (java.lang.Object)(recoveredValue566));
                        java.lang.String recoveredValue567 = "R/*4S@\u0018\t\u000e\u0013";
                        java.lang.String recoveredValue568 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue567));
                        java.lang.String recoveredValue569 = java.lang.Integer.toString((int)(recoveredValue509));
                        com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue568), (java.lang.Object)(recoveredValue569));
                        return;
                     } else {
                        java.math.BigInteger recoveredValue570 = recoveredValue495[0];
                        java.math.BigInteger recoveredValue571 = recoveredValue570;
                        java.math.BigInteger[] recoveredValue572 = (java.math.BigInteger[])(recoveredValue18);
                        java.math.BigInteger recoveredValue573 = (java.math.BigInteger)(recoveredValue571);
                        java.math.BigInteger recoveredValue574 = (java.math.BigInteger)(recoveredValue570);
                        looprecoveredValue575: while (true) {
                           java.math.BigInteger recoveredValue576 = recoveredValue495[1];
                           int recoveredValue577 = ((java.math.BigInteger)(recoveredValue574)).compareTo((java.math.BigInteger)(recoveredValue576));
                           if (recoveredValue577 > 0) {
                              java.math.BigInteger recoveredValue578 = recoveredValue8[0];
                              java.math.BigInteger recoveredValue579 = recoveredValue572[1];
                              java.math.BigInteger recoveredValue580 = ((java.math.BigInteger)(recoveredValue578)).multiply((java.math.BigInteger)(recoveredValue579));
                              java.math.BigInteger recoveredValue581 = recoveredValue8[1];
                              java.math.BigInteger recoveredValue582 = recoveredValue572[0];
                              java.math.BigInteger recoveredValue583 = ((java.math.BigInteger)(recoveredValue581)).multiply((java.math.BigInteger)(recoveredValue582));
                              java.math.BigInteger recoveredValue584 = ((java.math.BigInteger)(recoveredValue580)).subtract((java.math.BigInteger)(recoveredValue583));
                              java.math.BigInteger recoveredValue585 = recoveredValue584;
                              int recoveredValue586 = ((java.math.BigInteger)(arg0)).bitLength();
                              int recoveredValue587 = (recoveredValue586 + 16);
                              int recoveredValue588 = ((java.math.BigInteger)(arg0)).bitLength();
                              int recoveredValue589 = (recoveredValue588 & 7);
                              int recoveredValue590 = (recoveredValue587 - recoveredValue589);
                              int recoveredValue591 = recoveredValue590;
                              java.math.BigInteger recoveredValue592 = recoveredValue572[1];
                              java.math.BigInteger recoveredValue593 = ((java.math.BigInteger)(recoveredValue592)).shiftLeft((int)(recoveredValue591));
                              java.math.BigInteger recoveredValue594 = com.spire.presentation.packages.sprcdh.spr_u2536__u203C_((java.math.BigInteger)(recoveredValue593), (java.math.BigInteger)(recoveredValue585));
                              java.math.BigInteger recoveredValue595 = recoveredValue594;
                              java.math.BigInteger recoveredValue596 = recoveredValue8[1];
                              java.math.BigInteger recoveredValue597 = ((java.math.BigInteger)(recoveredValue596)).shiftLeft((int)(recoveredValue591));
                              java.math.BigInteger recoveredValue598 = com.spire.presentation.packages.sprcdh.spr_u2536__u203C_((java.math.BigInteger)(recoveredValue597), (java.math.BigInteger)(recoveredValue585));
                              java.math.BigInteger recoveredValue599 = ((java.math.BigInteger)(recoveredValue598)).negate();
                              java.math.BigInteger recoveredValue600 = recoveredValue599;
                              java.lang.String recoveredValue601 = "\fQ";
                              java.lang.String recoveredValue602 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue601));
                              java.lang.StringBuilder recoveredValue604 = new java.lang.StringBuilder();
                              java.lang.String recoveredValue605 = "wG";
                              java.lang.String recoveredValue606 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue605));
                              java.lang.StringBuilder recoveredValue607 = ((java.lang.StringBuilder)(recoveredValue604)).insert((int)(0), (java.lang.String)(recoveredValue606));
                              java.math.BigInteger recoveredValue608 = recoveredValue8[0];
                              java.lang.String recoveredValue609 = ((java.math.BigInteger)(recoveredValue608)).toString((int)(16));
                              java.lang.StringBuilder recoveredValue610 = ((java.lang.StringBuilder)(recoveredValue607)).append((java.lang.String)(recoveredValue609));
                              java.lang.String recoveredValue611 = "V@";
                              java.lang.String recoveredValue612 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue611));
                              java.lang.StringBuilder recoveredValue613 = ((java.lang.StringBuilder)(recoveredValue610)).append((java.lang.String)(recoveredValue612));
                              java.math.BigInteger recoveredValue614 = recoveredValue8[1];
                              java.lang.String recoveredValue615 = ((java.math.BigInteger)(recoveredValue614)).toString((int)(16));
                              java.lang.StringBuilder recoveredValue616 = ((java.lang.StringBuilder)(recoveredValue613)).append((java.lang.String)(recoveredValue615));
                              java.lang.String recoveredValue617 = ",\u001a";
                              java.lang.String recoveredValue618 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue617));
                              java.lang.StringBuilder recoveredValue619 = ((java.lang.StringBuilder)(recoveredValue616)).append((java.lang.String)(recoveredValue618));
                              java.lang.String recoveredValue620 = ((java.lang.StringBuilder)(recoveredValue619)).toString();
                              com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue602), (java.lang.Object)(recoveredValue620));
                              java.lang.String recoveredValue621 = "\fR";
                              java.lang.String recoveredValue622 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue621));
                              java.lang.StringBuilder recoveredValue624 = new java.lang.StringBuilder();
                              java.lang.String recoveredValue625 = "wG";
                              java.lang.String recoveredValue626 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue625));
                              java.lang.StringBuilder recoveredValue627 = ((java.lang.StringBuilder)(recoveredValue624)).insert((int)(0), (java.lang.String)(recoveredValue626));
                              java.math.BigInteger recoveredValue628 = recoveredValue572[0];
                              java.lang.String recoveredValue629 = ((java.math.BigInteger)(recoveredValue628)).toString((int)(16));
                              java.lang.StringBuilder recoveredValue630 = ((java.lang.StringBuilder)(recoveredValue627)).append((java.lang.String)(recoveredValue629));
                              java.lang.String recoveredValue631 = "V@";
                              java.lang.String recoveredValue632 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue631));
                              java.lang.StringBuilder recoveredValue633 = ((java.lang.StringBuilder)(recoveredValue630)).append((java.lang.String)(recoveredValue632));
                              java.math.BigInteger recoveredValue634 = recoveredValue572[1];
                              java.lang.String recoveredValue635 = ((java.math.BigInteger)(recoveredValue634)).toString((int)(16));
                              java.lang.StringBuilder recoveredValue636 = ((java.lang.StringBuilder)(recoveredValue633)).append((java.lang.String)(recoveredValue635));
                              java.lang.String recoveredValue637 = ",\u001a";
                              java.lang.String recoveredValue638 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue637));
                              java.lang.StringBuilder recoveredValue639 = ((java.lang.StringBuilder)(recoveredValue636)).append((java.lang.String)(recoveredValue638));
                              java.lang.String recoveredValue640 = ((java.lang.StringBuilder)(recoveredValue639)).toString();
                              com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue622), (java.lang.Object)(recoveredValue640));
                              java.lang.String recoveredValue641 = "d";
                              java.lang.String recoveredValue642 = ((java.math.BigInteger)(recoveredValue585)).toString((int)(16));
                              com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue641), (java.lang.Object)(recoveredValue642));
                              java.lang.String recoveredValue643 = "R/*4S@\u001dQ";
                              java.lang.String recoveredValue644 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue643));
                              java.lang.String recoveredValue645 = ((java.math.BigInteger)(recoveredValue595)).toString((int)(16));
                              com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue644), (java.lang.Object)(recoveredValue645));
                              java.lang.String recoveredValue646 = "$(\\3%GkU";
                              java.lang.String recoveredValue647 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue646));
                              java.lang.String recoveredValue648 = ((java.math.BigInteger)(recoveredValue600)).toString((int)(16));
                              com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue647), (java.lang.Object)(recoveredValue648));
                              java.lang.String recoveredValue649 = "R/*4S@\u0018\t\u000e\u0013";
                              java.lang.String recoveredValue650 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue649));
                              java.lang.String recoveredValue651 = java.lang.Integer.toString((int)(recoveredValue591));
                              com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue650), (java.lang.Object)(recoveredValue651));
                              return;
                           } else {
                              java.math.BigInteger[] recoveredValue652 = new java.math.BigInteger[2];
                              java.math.BigInteger recoveredValue653 = ((java.math.BigInteger)(recoveredValue573)).multiply((java.math.BigInteger)(recoveredValue172));
                              java.math.BigInteger recoveredValue654 = ((java.math.BigInteger)(recoveredValue479)).add((java.math.BigInteger)(recoveredValue653));
                              ((java.lang.Object[])(recoveredValue652))[0] = recoveredValue654;
                              java.math.BigInteger recoveredValue655 = ((java.math.BigInteger)(recoveredValue573)).multiply((java.math.BigInteger)(recoveredValue174));
                              java.math.BigInteger recoveredValue656 = ((java.math.BigInteger)(recoveredValue259)).add((java.math.BigInteger)(recoveredValue655));
                              ((java.lang.Object[])(recoveredValue652))[1] = recoveredValue656;
                              java.math.BigInteger[] recoveredValue657 = recoveredValue652;
                              boolean recoveredValue658 = com.spire.presentation.packages.sprcdh.spr_u2153__u203B_((java.math.BigInteger[])(recoveredValue652), (java.math.BigInteger[])(recoveredValue572));
                              if ((recoveredValue658 ? 1 : 0) == 0) {
                                 java.math.BigInteger recoveredValue659 = com.spire.presentation.packages.sprck.spr_u2031_;
                                 java.math.BigInteger recoveredValue660 = ((java.math.BigInteger)(recoveredValue573)).add((java.math.BigInteger)(recoveredValue659));
                                 java.math.BigInteger recoveredValue661 = recoveredValue660;
                                 java.math.BigInteger[] recoveredValue662 = (java.math.BigInteger[])(recoveredValue572);
                                 java.math.BigInteger recoveredValue663 = (java.math.BigInteger)(recoveredValue661);
                                 java.math.BigInteger recoveredValue664 = (java.math.BigInteger)(recoveredValue660);
                                 recoveredValue572 = recoveredValue662;
                                 recoveredValue573 = recoveredValue663;
                                 recoveredValue574 = recoveredValue664;
                                 continue looprecoveredValue575;
                              } else {
                                 java.math.BigInteger[] recoveredValue665 = recoveredValue657;
                                 java.math.BigInteger recoveredValue666 = com.spire.presentation.packages.sprck.spr_u2031_;
                                 java.math.BigInteger recoveredValue667 = ((java.math.BigInteger)(recoveredValue573)).add((java.math.BigInteger)(recoveredValue666));
                                 java.math.BigInteger recoveredValue668 = recoveredValue667;
                                 java.math.BigInteger[] recoveredValue669 = (java.math.BigInteger[])(recoveredValue665);
                                 java.math.BigInteger recoveredValue670 = (java.math.BigInteger)(recoveredValue668);
                                 java.math.BigInteger recoveredValue671 = (java.math.BigInteger)(recoveredValue667);
                                 recoveredValue572 = recoveredValue669;
                                 recoveredValue573 = recoveredValue670;
                                 recoveredValue574 = recoveredValue671;
                                 continue looprecoveredValue575;
                              }
                           }
                        }
                     }
                  }
               } else {
                  java.math.BigInteger recoveredValue672 = ((java.math.BigInteger)(recoveredValue259)).negate();
                  java.math.BigInteger recoveredValue673 = recoveredValue672;
                  int recoveredValue674 = ((java.math.BigInteger)(recoveredValue174)).signum();
                  if (recoveredValue674 <= 0) {
                     java.math.BigInteger recoveredValue675 = ((java.math.BigInteger)(recoveredValue178)).multiply((java.math.BigInteger)(recoveredValue673));
                     java.math.BigInteger recoveredValue676 = ((java.math.BigInteger)(recoveredValue174)).multiply((java.math.BigInteger)(recoveredValue261));
                     java.math.BigInteger recoveredValue677 = ((java.math.BigInteger)(recoveredValue675)).subtract((java.math.BigInteger)(recoveredValue676));
                     java.math.BigInteger recoveredValue678 = com.spire.presentation.packages.sprck.spr_u2031_;
                     boolean recoveredValue679 = ((java.math.BigInteger)(recoveredValue677)).equals((java.lang.Object)(recoveredValue678));
                     if (!((recoveredValue679 ? 1 : 0) != 0)) {
                        java.lang.IllegalStateException recoveredValue681 = new java.lang.IllegalStateException();
                        throw recoveredValue681;
                     }
                     java.math.BigInteger recoveredValue682 = ((java.math.BigInteger)(recoveredValue261)).multiply((java.math.BigInteger)(arg0));
                     java.math.BigInteger recoveredValue683 = ((java.math.BigInteger)(recoveredValue673)).multiply((java.math.BigInteger)(arg1));
                     java.math.BigInteger recoveredValue684 = ((java.math.BigInteger)(recoveredValue682)).subtract((java.math.BigInteger)(recoveredValue683));
                     java.math.BigInteger recoveredValue685 = recoveredValue684;
                     java.math.BigInteger recoveredValue686 = ((java.math.BigInteger)(recoveredValue673)).negate();
                     java.math.BigInteger recoveredValue687 = recoveredValue686;
                     java.math.BigInteger recoveredValue688 = ((java.math.BigInteger)(recoveredValue685)).negate();
                     java.math.BigInteger recoveredValue689 = recoveredValue688;
                     java.math.BigInteger recoveredValue690 = com.spire.presentation.packages.sprck.spr_u2031_;
                     java.math.BigInteger recoveredValue691 = ((java.math.BigInteger)(arg0)).subtract((java.math.BigInteger)(recoveredValue690));
                     java.math.BigInteger recoveredValue692 = com.spire.presentation.packages.sprcdh.spr_u322F__u20E0__u203C_((java.math.BigInteger)(recoveredValue691));
                     java.math.BigInteger recoveredValue693 = com.spire.presentation.packages.sprck.spr_u2031_;
                     java.math.BigInteger recoveredValue694 = ((java.math.BigInteger)(recoveredValue692)).add((java.math.BigInteger)(recoveredValue693));
                     java.math.BigInteger recoveredValue695 = recoveredValue694;
                     java.math.BigInteger[] recoveredValue696 = com.spire.presentation.packages.sprcdh.spr_uFE34__u203C_((java.math.BigInteger)(recoveredValue687), (java.math.BigInteger)(recoveredValue695), (java.math.BigInteger)(recoveredValue174));
                     java.math.BigInteger[] recoveredValue697 = recoveredValue696;
                     java.math.BigInteger[] recoveredValue698 = com.spire.presentation.packages.sprcdh.spr_uFE34__u203C_((java.math.BigInteger)(recoveredValue689), (java.math.BigInteger)(recoveredValue695), (java.math.BigInteger)(recoveredValue172));
                     java.math.BigInteger[] recoveredValue699 = recoveredValue698;
                     java.math.BigInteger[] recoveredValue700 = com.spire.presentation.packages.sprcdh.spr_u3020__u203B_((java.math.BigInteger[])(recoveredValue697), (java.math.BigInteger[])(recoveredValue699));
                     java.math.BigInteger[] recoveredValue701 = recoveredValue700;
                     if (recoveredValue700 == null) {
                        java.math.BigInteger recoveredValue702 = recoveredValue8[0];
                        java.math.BigInteger recoveredValue703 = recoveredValue18[1];
                        java.math.BigInteger recoveredValue704 = ((java.math.BigInteger)(recoveredValue702)).multiply((java.math.BigInteger)(recoveredValue703));
                        java.math.BigInteger recoveredValue705 = recoveredValue8[1];
                        java.math.BigInteger recoveredValue706 = recoveredValue18[0];
                        java.math.BigInteger recoveredValue707 = ((java.math.BigInteger)(recoveredValue705)).multiply((java.math.BigInteger)(recoveredValue706));
                        java.math.BigInteger recoveredValue708 = ((java.math.BigInteger)(recoveredValue704)).subtract((java.math.BigInteger)(recoveredValue707));
                        java.math.BigInteger recoveredValue709 = recoveredValue708;
                        int recoveredValue710 = ((java.math.BigInteger)(arg0)).bitLength();
                        int recoveredValue711 = (recoveredValue710 + 16);
                        int recoveredValue712 = ((java.math.BigInteger)(arg0)).bitLength();
                        int recoveredValue713 = (recoveredValue712 & 7);
                        int recoveredValue714 = (recoveredValue711 - recoveredValue713);
                        int recoveredValue715 = recoveredValue714;
                        java.math.BigInteger recoveredValue716 = recoveredValue18[1];
                        java.math.BigInteger recoveredValue717 = ((java.math.BigInteger)(recoveredValue716)).shiftLeft((int)(recoveredValue715));
                        java.math.BigInteger recoveredValue718 = com.spire.presentation.packages.sprcdh.spr_u2536__u203C_((java.math.BigInteger)(recoveredValue717), (java.math.BigInteger)(recoveredValue709));
                        java.math.BigInteger recoveredValue719 = recoveredValue718;
                        java.math.BigInteger recoveredValue720 = recoveredValue8[1];
                        java.math.BigInteger recoveredValue721 = ((java.math.BigInteger)(recoveredValue720)).shiftLeft((int)(recoveredValue715));
                        java.math.BigInteger recoveredValue722 = com.spire.presentation.packages.sprcdh.spr_u2536__u203C_((java.math.BigInteger)(recoveredValue721), (java.math.BigInteger)(recoveredValue709));
                        java.math.BigInteger recoveredValue723 = ((java.math.BigInteger)(recoveredValue722)).negate();
                        java.math.BigInteger recoveredValue724 = recoveredValue723;
                        java.lang.String recoveredValue725 = "\fQ";
                        java.lang.String recoveredValue726 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue725));
                        java.lang.StringBuilder recoveredValue728 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue729 = "wG";
                        java.lang.String recoveredValue730 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue729));
                        java.lang.StringBuilder recoveredValue731 = ((java.lang.StringBuilder)(recoveredValue728)).insert((int)(0), (java.lang.String)(recoveredValue730));
                        java.math.BigInteger recoveredValue732 = recoveredValue8[0];
                        java.lang.String recoveredValue733 = ((java.math.BigInteger)(recoveredValue732)).toString((int)(16));
                        java.lang.StringBuilder recoveredValue734 = ((java.lang.StringBuilder)(recoveredValue731)).append((java.lang.String)(recoveredValue733));
                        java.lang.String recoveredValue735 = "V@";
                        java.lang.String recoveredValue736 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue735));
                        java.lang.StringBuilder recoveredValue737 = ((java.lang.StringBuilder)(recoveredValue734)).append((java.lang.String)(recoveredValue736));
                        java.math.BigInteger recoveredValue738 = recoveredValue8[1];
                        java.lang.String recoveredValue739 = ((java.math.BigInteger)(recoveredValue738)).toString((int)(16));
                        java.lang.StringBuilder recoveredValue740 = ((java.lang.StringBuilder)(recoveredValue737)).append((java.lang.String)(recoveredValue739));
                        java.lang.String recoveredValue741 = ",\u001a";
                        java.lang.String recoveredValue742 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue741));
                        java.lang.StringBuilder recoveredValue743 = ((java.lang.StringBuilder)(recoveredValue740)).append((java.lang.String)(recoveredValue742));
                        java.lang.String recoveredValue744 = ((java.lang.StringBuilder)(recoveredValue743)).toString();
                        com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue726), (java.lang.Object)(recoveredValue744));
                        java.lang.String recoveredValue745 = "\fR";
                        java.lang.String recoveredValue746 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue745));
                        java.lang.StringBuilder recoveredValue748 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue749 = "wG";
                        java.lang.String recoveredValue750 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue749));
                        java.lang.StringBuilder recoveredValue751 = ((java.lang.StringBuilder)(recoveredValue748)).insert((int)(0), (java.lang.String)(recoveredValue750));
                        java.math.BigInteger recoveredValue752 = recoveredValue18[0];
                        java.lang.String recoveredValue753 = ((java.math.BigInteger)(recoveredValue752)).toString((int)(16));
                        java.lang.StringBuilder recoveredValue754 = ((java.lang.StringBuilder)(recoveredValue751)).append((java.lang.String)(recoveredValue753));
                        java.lang.String recoveredValue755 = "V@";
                        java.lang.String recoveredValue756 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue755));
                        java.lang.StringBuilder recoveredValue757 = ((java.lang.StringBuilder)(recoveredValue754)).append((java.lang.String)(recoveredValue756));
                        java.math.BigInteger recoveredValue758 = recoveredValue18[1];
                        java.lang.String recoveredValue759 = ((java.math.BigInteger)(recoveredValue758)).toString((int)(16));
                        java.lang.StringBuilder recoveredValue760 = ((java.lang.StringBuilder)(recoveredValue757)).append((java.lang.String)(recoveredValue759));
                        java.lang.String recoveredValue761 = ",\u001a";
                        java.lang.String recoveredValue762 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue761));
                        java.lang.StringBuilder recoveredValue763 = ((java.lang.StringBuilder)(recoveredValue760)).append((java.lang.String)(recoveredValue762));
                        java.lang.String recoveredValue764 = ((java.lang.StringBuilder)(recoveredValue763)).toString();
                        com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue746), (java.lang.Object)(recoveredValue764));
                        java.lang.String recoveredValue765 = "d";
                        java.lang.String recoveredValue766 = ((java.math.BigInteger)(recoveredValue709)).toString((int)(16));
                        com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue765), (java.lang.Object)(recoveredValue766));
                        java.lang.String recoveredValue767 = "R/*4S@\u001dQ";
                        java.lang.String recoveredValue768 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue767));
                        java.lang.String recoveredValue769 = ((java.math.BigInteger)(recoveredValue719)).toString((int)(16));
                        com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue768), (java.lang.Object)(recoveredValue769));
                        java.lang.String recoveredValue770 = "$(\\3%GkU";
                        java.lang.String recoveredValue771 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue770));
                        java.lang.String recoveredValue772 = ((java.math.BigInteger)(recoveredValue724)).toString((int)(16));
                        com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue771), (java.lang.Object)(recoveredValue772));
                        java.lang.String recoveredValue773 = "R/*4S@\u0018\t\u000e\u0013";
                        java.lang.String recoveredValue774 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue773));
                        java.lang.String recoveredValue775 = java.lang.Integer.toString((int)(recoveredValue715));
                        com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue774), (java.lang.Object)(recoveredValue775));
                        return;
                     } else {
                        java.math.BigInteger recoveredValue776 = recoveredValue701[0];
                        java.math.BigInteger recoveredValue777 = recoveredValue776;
                        java.math.BigInteger[] recoveredValue778 = (java.math.BigInteger[])(recoveredValue18);
                        java.math.BigInteger recoveredValue779 = (java.math.BigInteger)(recoveredValue777);
                        java.math.BigInteger recoveredValue780 = (java.math.BigInteger)(recoveredValue776);
                        looprecoveredValue781: while (true) {
                           java.math.BigInteger recoveredValue782 = recoveredValue701[1];
                           int recoveredValue783 = ((java.math.BigInteger)(recoveredValue780)).compareTo((java.math.BigInteger)(recoveredValue782));
                           if (recoveredValue783 > 0) {
                              java.math.BigInteger recoveredValue784 = recoveredValue8[0];
                              java.math.BigInteger recoveredValue785 = recoveredValue778[1];
                              java.math.BigInteger recoveredValue786 = ((java.math.BigInteger)(recoveredValue784)).multiply((java.math.BigInteger)(recoveredValue785));
                              java.math.BigInteger recoveredValue787 = recoveredValue8[1];
                              java.math.BigInteger recoveredValue788 = recoveredValue778[0];
                              java.math.BigInteger recoveredValue789 = ((java.math.BigInteger)(recoveredValue787)).multiply((java.math.BigInteger)(recoveredValue788));
                              java.math.BigInteger recoveredValue790 = ((java.math.BigInteger)(recoveredValue786)).subtract((java.math.BigInteger)(recoveredValue789));
                              java.math.BigInteger recoveredValue791 = recoveredValue790;
                              int recoveredValue792 = ((java.math.BigInteger)(arg0)).bitLength();
                              int recoveredValue793 = (recoveredValue792 + 16);
                              int recoveredValue794 = ((java.math.BigInteger)(arg0)).bitLength();
                              int recoveredValue795 = (recoveredValue794 & 7);
                              int recoveredValue796 = (recoveredValue793 - recoveredValue795);
                              int recoveredValue797 = recoveredValue796;
                              java.math.BigInteger recoveredValue798 = recoveredValue778[1];
                              java.math.BigInteger recoveredValue799 = ((java.math.BigInteger)(recoveredValue798)).shiftLeft((int)(recoveredValue797));
                              java.math.BigInteger recoveredValue800 = com.spire.presentation.packages.sprcdh.spr_u2536__u203C_((java.math.BigInteger)(recoveredValue799), (java.math.BigInteger)(recoveredValue791));
                              java.math.BigInteger recoveredValue801 = recoveredValue800;
                              java.math.BigInteger recoveredValue802 = recoveredValue8[1];
                              java.math.BigInteger recoveredValue803 = ((java.math.BigInteger)(recoveredValue802)).shiftLeft((int)(recoveredValue797));
                              java.math.BigInteger recoveredValue804 = com.spire.presentation.packages.sprcdh.spr_u2536__u203C_((java.math.BigInteger)(recoveredValue803), (java.math.BigInteger)(recoveredValue791));
                              java.math.BigInteger recoveredValue805 = ((java.math.BigInteger)(recoveredValue804)).negate();
                              java.math.BigInteger recoveredValue806 = recoveredValue805;
                              java.lang.String recoveredValue807 = "\fQ";
                              java.lang.String recoveredValue808 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue807));
                              java.lang.StringBuilder recoveredValue810 = new java.lang.StringBuilder();
                              java.lang.String recoveredValue811 = "wG";
                              java.lang.String recoveredValue812 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue811));
                              java.lang.StringBuilder recoveredValue813 = ((java.lang.StringBuilder)(recoveredValue810)).insert((int)(0), (java.lang.String)(recoveredValue812));
                              java.math.BigInteger recoveredValue814 = recoveredValue8[0];
                              java.lang.String recoveredValue815 = ((java.math.BigInteger)(recoveredValue814)).toString((int)(16));
                              java.lang.StringBuilder recoveredValue816 = ((java.lang.StringBuilder)(recoveredValue813)).append((java.lang.String)(recoveredValue815));
                              java.lang.String recoveredValue817 = "V@";
                              java.lang.String recoveredValue818 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue817));
                              java.lang.StringBuilder recoveredValue819 = ((java.lang.StringBuilder)(recoveredValue816)).append((java.lang.String)(recoveredValue818));
                              java.math.BigInteger recoveredValue820 = recoveredValue8[1];
                              java.lang.String recoveredValue821 = ((java.math.BigInteger)(recoveredValue820)).toString((int)(16));
                              java.lang.StringBuilder recoveredValue822 = ((java.lang.StringBuilder)(recoveredValue819)).append((java.lang.String)(recoveredValue821));
                              java.lang.String recoveredValue823 = ",\u001a";
                              java.lang.String recoveredValue824 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue823));
                              java.lang.StringBuilder recoveredValue825 = ((java.lang.StringBuilder)(recoveredValue822)).append((java.lang.String)(recoveredValue824));
                              java.lang.String recoveredValue826 = ((java.lang.StringBuilder)(recoveredValue825)).toString();
                              com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue808), (java.lang.Object)(recoveredValue826));
                              java.lang.String recoveredValue827 = "\fR";
                              java.lang.String recoveredValue828 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue827));
                              java.lang.StringBuilder recoveredValue830 = new java.lang.StringBuilder();
                              java.lang.String recoveredValue831 = "wG";
                              java.lang.String recoveredValue832 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue831));
                              java.lang.StringBuilder recoveredValue833 = ((java.lang.StringBuilder)(recoveredValue830)).insert((int)(0), (java.lang.String)(recoveredValue832));
                              java.math.BigInteger recoveredValue834 = recoveredValue778[0];
                              java.lang.String recoveredValue835 = ((java.math.BigInteger)(recoveredValue834)).toString((int)(16));
                              java.lang.StringBuilder recoveredValue836 = ((java.lang.StringBuilder)(recoveredValue833)).append((java.lang.String)(recoveredValue835));
                              java.lang.String recoveredValue837 = "V@";
                              java.lang.String recoveredValue838 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue837));
                              java.lang.StringBuilder recoveredValue839 = ((java.lang.StringBuilder)(recoveredValue836)).append((java.lang.String)(recoveredValue838));
                              java.math.BigInteger recoveredValue840 = recoveredValue778[1];
                              java.lang.String recoveredValue841 = ((java.math.BigInteger)(recoveredValue840)).toString((int)(16));
                              java.lang.StringBuilder recoveredValue842 = ((java.lang.StringBuilder)(recoveredValue839)).append((java.lang.String)(recoveredValue841));
                              java.lang.String recoveredValue843 = ",\u001a";
                              java.lang.String recoveredValue844 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue843));
                              java.lang.StringBuilder recoveredValue845 = ((java.lang.StringBuilder)(recoveredValue842)).append((java.lang.String)(recoveredValue844));
                              java.lang.String recoveredValue846 = ((java.lang.StringBuilder)(recoveredValue845)).toString();
                              com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue828), (java.lang.Object)(recoveredValue846));
                              java.lang.String recoveredValue847 = "d";
                              java.lang.String recoveredValue848 = ((java.math.BigInteger)(recoveredValue791)).toString((int)(16));
                              com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue847), (java.lang.Object)(recoveredValue848));
                              java.lang.String recoveredValue849 = "R/*4S@\u001dQ";
                              java.lang.String recoveredValue850 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue849));
                              java.lang.String recoveredValue851 = ((java.math.BigInteger)(recoveredValue801)).toString((int)(16));
                              com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue850), (java.lang.Object)(recoveredValue851));
                              java.lang.String recoveredValue852 = "$(\\3%GkU";
                              java.lang.String recoveredValue853 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue852));
                              java.lang.String recoveredValue854 = ((java.math.BigInteger)(recoveredValue806)).toString((int)(16));
                              com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue853), (java.lang.Object)(recoveredValue854));
                              java.lang.String recoveredValue855 = "R/*4S@\u0018\t\u000e\u0013";
                              java.lang.String recoveredValue856 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue855));
                              java.lang.String recoveredValue857 = java.lang.Integer.toString((int)(recoveredValue797));
                              com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue856), (java.lang.Object)(recoveredValue857));
                              return;
                           } else {
                              java.math.BigInteger[] recoveredValue858 = new java.math.BigInteger[2];
                              java.math.BigInteger recoveredValue859 = ((java.math.BigInteger)(recoveredValue779)).multiply((java.math.BigInteger)(recoveredValue172));
                              java.math.BigInteger recoveredValue860 = ((java.math.BigInteger)(recoveredValue685)).add((java.math.BigInteger)(recoveredValue859));
                              ((java.lang.Object[])(recoveredValue858))[0] = recoveredValue860;
                              java.math.BigInteger recoveredValue861 = ((java.math.BigInteger)(recoveredValue779)).multiply((java.math.BigInteger)(recoveredValue174));
                              java.math.BigInteger recoveredValue862 = ((java.math.BigInteger)(recoveredValue673)).add((java.math.BigInteger)(recoveredValue861));
                              ((java.lang.Object[])(recoveredValue858))[1] = recoveredValue862;
                              java.math.BigInteger[] recoveredValue863 = recoveredValue858;
                              boolean recoveredValue864 = com.spire.presentation.packages.sprcdh.spr_u2153__u203B_((java.math.BigInteger[])(recoveredValue858), (java.math.BigInteger[])(recoveredValue778));
                              if ((recoveredValue864 ? 1 : 0) == 0) {
                                 java.math.BigInteger recoveredValue865 = com.spire.presentation.packages.sprck.spr_u2031_;
                                 java.math.BigInteger recoveredValue866 = ((java.math.BigInteger)(recoveredValue779)).add((java.math.BigInteger)(recoveredValue865));
                                 java.math.BigInteger recoveredValue867 = recoveredValue866;
                                 java.math.BigInteger[] recoveredValue868 = (java.math.BigInteger[])(recoveredValue778);
                                 java.math.BigInteger recoveredValue869 = (java.math.BigInteger)(recoveredValue867);
                                 java.math.BigInteger recoveredValue870 = (java.math.BigInteger)(recoveredValue866);
                                 recoveredValue778 = recoveredValue868;
                                 recoveredValue779 = recoveredValue869;
                                 recoveredValue780 = recoveredValue870;
                                 continue looprecoveredValue781;
                              } else {
                                 java.math.BigInteger[] recoveredValue871 = recoveredValue863;
                                 java.math.BigInteger recoveredValue872 = com.spire.presentation.packages.sprck.spr_u2031_;
                                 java.math.BigInteger recoveredValue873 = ((java.math.BigInteger)(recoveredValue779)).add((java.math.BigInteger)(recoveredValue872));
                                 java.math.BigInteger recoveredValue874 = recoveredValue873;
                                 java.math.BigInteger[] recoveredValue875 = (java.math.BigInteger[])(recoveredValue871);
                                 java.math.BigInteger recoveredValue876 = (java.math.BigInteger)(recoveredValue874);
                                 java.math.BigInteger recoveredValue877 = (java.math.BigInteger)(recoveredValue873);
                                 recoveredValue778 = recoveredValue875;
                                 recoveredValue779 = recoveredValue876;
                                 recoveredValue780 = recoveredValue877;
                                 continue looprecoveredValue781;
                              }
                           }
                        }
                     }
                  } else {
                     java.math.BigInteger recoveredValue878 = ((java.math.BigInteger)(recoveredValue261)).negate();
                     java.math.BigInteger recoveredValue879 = recoveredValue878;
                     java.math.BigInteger recoveredValue880 = ((java.math.BigInteger)(recoveredValue178)).multiply((java.math.BigInteger)(recoveredValue673));
                     java.math.BigInteger recoveredValue881 = ((java.math.BigInteger)(recoveredValue174)).multiply((java.math.BigInteger)(recoveredValue879));
                     java.math.BigInteger recoveredValue882 = ((java.math.BigInteger)(recoveredValue880)).subtract((java.math.BigInteger)(recoveredValue881));
                     java.math.BigInteger recoveredValue883 = com.spire.presentation.packages.sprck.spr_u2031_;
                     boolean recoveredValue884 = ((java.math.BigInteger)(recoveredValue882)).equals((java.lang.Object)(recoveredValue883));
                     if (!((recoveredValue884 ? 1 : 0) != 0)) {
                        java.lang.IllegalStateException recoveredValue886 = new java.lang.IllegalStateException();
                        throw recoveredValue886;
                     }
                     java.math.BigInteger recoveredValue887 = ((java.math.BigInteger)(recoveredValue879)).multiply((java.math.BigInteger)(arg0));
                     java.math.BigInteger recoveredValue888 = ((java.math.BigInteger)(recoveredValue673)).multiply((java.math.BigInteger)(arg1));
                     java.math.BigInteger recoveredValue889 = ((java.math.BigInteger)(recoveredValue887)).subtract((java.math.BigInteger)(recoveredValue888));
                     java.math.BigInteger recoveredValue890 = recoveredValue889;
                     java.math.BigInteger recoveredValue891 = ((java.math.BigInteger)(recoveredValue673)).negate();
                     java.math.BigInteger recoveredValue892 = recoveredValue891;
                     java.math.BigInteger recoveredValue893 = ((java.math.BigInteger)(recoveredValue890)).negate();
                     java.math.BigInteger recoveredValue894 = recoveredValue893;
                     java.math.BigInteger recoveredValue895 = com.spire.presentation.packages.sprck.spr_u2031_;
                     java.math.BigInteger recoveredValue896 = ((java.math.BigInteger)(arg0)).subtract((java.math.BigInteger)(recoveredValue895));
                     java.math.BigInteger recoveredValue897 = com.spire.presentation.packages.sprcdh.spr_u322F__u20E0__u203C_((java.math.BigInteger)(recoveredValue896));
                     java.math.BigInteger recoveredValue898 = com.spire.presentation.packages.sprck.spr_u2031_;
                     java.math.BigInteger recoveredValue899 = ((java.math.BigInteger)(recoveredValue897)).add((java.math.BigInteger)(recoveredValue898));
                     java.math.BigInteger recoveredValue900 = recoveredValue899;
                     java.math.BigInteger[] recoveredValue901 = com.spire.presentation.packages.sprcdh.spr_uFE34__u203C_((java.math.BigInteger)(recoveredValue892), (java.math.BigInteger)(recoveredValue900), (java.math.BigInteger)(recoveredValue174));
                     java.math.BigInteger[] recoveredValue902 = recoveredValue901;
                     java.math.BigInteger[] recoveredValue903 = com.spire.presentation.packages.sprcdh.spr_uFE34__u203C_((java.math.BigInteger)(recoveredValue894), (java.math.BigInteger)(recoveredValue900), (java.math.BigInteger)(recoveredValue172));
                     java.math.BigInteger[] recoveredValue904 = recoveredValue903;
                     java.math.BigInteger[] recoveredValue905 = com.spire.presentation.packages.sprcdh.spr_u3020__u203B_((java.math.BigInteger[])(recoveredValue902), (java.math.BigInteger[])(recoveredValue904));
                     java.math.BigInteger[] recoveredValue906 = recoveredValue905;
                     if (recoveredValue905 == null) {
                        java.math.BigInteger recoveredValue907 = recoveredValue8[0];
                        java.math.BigInteger recoveredValue908 = recoveredValue18[1];
                        java.math.BigInteger recoveredValue909 = ((java.math.BigInteger)(recoveredValue907)).multiply((java.math.BigInteger)(recoveredValue908));
                        java.math.BigInteger recoveredValue910 = recoveredValue8[1];
                        java.math.BigInteger recoveredValue911 = recoveredValue18[0];
                        java.math.BigInteger recoveredValue912 = ((java.math.BigInteger)(recoveredValue910)).multiply((java.math.BigInteger)(recoveredValue911));
                        java.math.BigInteger recoveredValue913 = ((java.math.BigInteger)(recoveredValue909)).subtract((java.math.BigInteger)(recoveredValue912));
                        java.math.BigInteger recoveredValue914 = recoveredValue913;
                        int recoveredValue915 = ((java.math.BigInteger)(arg0)).bitLength();
                        int recoveredValue916 = (recoveredValue915 + 16);
                        int recoveredValue917 = ((java.math.BigInteger)(arg0)).bitLength();
                        int recoveredValue918 = (recoveredValue917 & 7);
                        int recoveredValue919 = (recoveredValue916 - recoveredValue918);
                        int recoveredValue920 = recoveredValue919;
                        java.math.BigInteger recoveredValue921 = recoveredValue18[1];
                        java.math.BigInteger recoveredValue922 = ((java.math.BigInteger)(recoveredValue921)).shiftLeft((int)(recoveredValue920));
                        java.math.BigInteger recoveredValue923 = com.spire.presentation.packages.sprcdh.spr_u2536__u203C_((java.math.BigInteger)(recoveredValue922), (java.math.BigInteger)(recoveredValue914));
                        java.math.BigInteger recoveredValue924 = recoveredValue923;
                        java.math.BigInteger recoveredValue925 = recoveredValue8[1];
                        java.math.BigInteger recoveredValue926 = ((java.math.BigInteger)(recoveredValue925)).shiftLeft((int)(recoveredValue920));
                        java.math.BigInteger recoveredValue927 = com.spire.presentation.packages.sprcdh.spr_u2536__u203C_((java.math.BigInteger)(recoveredValue926), (java.math.BigInteger)(recoveredValue914));
                        java.math.BigInteger recoveredValue928 = ((java.math.BigInteger)(recoveredValue927)).negate();
                        java.math.BigInteger recoveredValue929 = recoveredValue928;
                        java.lang.String recoveredValue930 = "\fQ";
                        java.lang.String recoveredValue931 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue930));
                        java.lang.StringBuilder recoveredValue933 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue934 = "wG";
                        java.lang.String recoveredValue935 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue934));
                        java.lang.StringBuilder recoveredValue936 = ((java.lang.StringBuilder)(recoveredValue933)).insert((int)(0), (java.lang.String)(recoveredValue935));
                        java.math.BigInteger recoveredValue937 = recoveredValue8[0];
                        java.lang.String recoveredValue938 = ((java.math.BigInteger)(recoveredValue937)).toString((int)(16));
                        java.lang.StringBuilder recoveredValue939 = ((java.lang.StringBuilder)(recoveredValue936)).append((java.lang.String)(recoveredValue938));
                        java.lang.String recoveredValue940 = "V@";
                        java.lang.String recoveredValue941 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue940));
                        java.lang.StringBuilder recoveredValue942 = ((java.lang.StringBuilder)(recoveredValue939)).append((java.lang.String)(recoveredValue941));
                        java.math.BigInteger recoveredValue943 = recoveredValue8[1];
                        java.lang.String recoveredValue944 = ((java.math.BigInteger)(recoveredValue943)).toString((int)(16));
                        java.lang.StringBuilder recoveredValue945 = ((java.lang.StringBuilder)(recoveredValue942)).append((java.lang.String)(recoveredValue944));
                        java.lang.String recoveredValue946 = ",\u001a";
                        java.lang.String recoveredValue947 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue946));
                        java.lang.StringBuilder recoveredValue948 = ((java.lang.StringBuilder)(recoveredValue945)).append((java.lang.String)(recoveredValue947));
                        java.lang.String recoveredValue949 = ((java.lang.StringBuilder)(recoveredValue948)).toString();
                        com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue931), (java.lang.Object)(recoveredValue949));
                        java.lang.String recoveredValue950 = "\fR";
                        java.lang.String recoveredValue951 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue950));
                        java.lang.StringBuilder recoveredValue953 = new java.lang.StringBuilder();
                        java.lang.String recoveredValue954 = "wG";
                        java.lang.String recoveredValue955 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue954));
                        java.lang.StringBuilder recoveredValue956 = ((java.lang.StringBuilder)(recoveredValue953)).insert((int)(0), (java.lang.String)(recoveredValue955));
                        java.math.BigInteger recoveredValue957 = recoveredValue18[0];
                        java.lang.String recoveredValue958 = ((java.math.BigInteger)(recoveredValue957)).toString((int)(16));
                        java.lang.StringBuilder recoveredValue959 = ((java.lang.StringBuilder)(recoveredValue956)).append((java.lang.String)(recoveredValue958));
                        java.lang.String recoveredValue960 = "V@";
                        java.lang.String recoveredValue961 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue960));
                        java.lang.StringBuilder recoveredValue962 = ((java.lang.StringBuilder)(recoveredValue959)).append((java.lang.String)(recoveredValue961));
                        java.math.BigInteger recoveredValue963 = recoveredValue18[1];
                        java.lang.String recoveredValue964 = ((java.math.BigInteger)(recoveredValue963)).toString((int)(16));
                        java.lang.StringBuilder recoveredValue965 = ((java.lang.StringBuilder)(recoveredValue962)).append((java.lang.String)(recoveredValue964));
                        java.lang.String recoveredValue966 = ",\u001a";
                        java.lang.String recoveredValue967 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue966));
                        java.lang.StringBuilder recoveredValue968 = ((java.lang.StringBuilder)(recoveredValue965)).append((java.lang.String)(recoveredValue967));
                        java.lang.String recoveredValue969 = ((java.lang.StringBuilder)(recoveredValue968)).toString();
                        com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue951), (java.lang.Object)(recoveredValue969));
                        java.lang.String recoveredValue970 = "d";
                        java.lang.String recoveredValue971 = ((java.math.BigInteger)(recoveredValue914)).toString((int)(16));
                        com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue970), (java.lang.Object)(recoveredValue971));
                        java.lang.String recoveredValue972 = "R/*4S@\u001dQ";
                        java.lang.String recoveredValue973 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue972));
                        java.lang.String recoveredValue974 = ((java.math.BigInteger)(recoveredValue924)).toString((int)(16));
                        com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue973), (java.lang.Object)(recoveredValue974));
                        java.lang.String recoveredValue975 = "$(\\3%GkU";
                        java.lang.String recoveredValue976 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue975));
                        java.lang.String recoveredValue977 = ((java.math.BigInteger)(recoveredValue929)).toString((int)(16));
                        com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue976), (java.lang.Object)(recoveredValue977));
                        java.lang.String recoveredValue978 = "R/*4S@\u0018\t\u000e\u0013";
                        java.lang.String recoveredValue979 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue978));
                        java.lang.String recoveredValue980 = java.lang.Integer.toString((int)(recoveredValue920));
                        com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue979), (java.lang.Object)(recoveredValue980));
                        return;
                     } else {
                        java.math.BigInteger recoveredValue981 = recoveredValue906[0];
                        java.math.BigInteger recoveredValue982 = recoveredValue981;
                        java.math.BigInteger[] recoveredValue983 = (java.math.BigInteger[])(recoveredValue18);
                        java.math.BigInteger recoveredValue984 = (java.math.BigInteger)(recoveredValue982);
                        java.math.BigInteger recoveredValue985 = (java.math.BigInteger)(recoveredValue981);
                        looprecoveredValue986: while (true) {
                           java.math.BigInteger recoveredValue987 = recoveredValue906[1];
                           int recoveredValue988 = ((java.math.BigInteger)(recoveredValue985)).compareTo((java.math.BigInteger)(recoveredValue987));
                           if (recoveredValue988 > 0) {
                              java.math.BigInteger recoveredValue989 = recoveredValue8[0];
                              java.math.BigInteger recoveredValue990 = recoveredValue983[1];
                              java.math.BigInteger recoveredValue991 = ((java.math.BigInteger)(recoveredValue989)).multiply((java.math.BigInteger)(recoveredValue990));
                              java.math.BigInteger recoveredValue992 = recoveredValue8[1];
                              java.math.BigInteger recoveredValue993 = recoveredValue983[0];
                              java.math.BigInteger recoveredValue994 = ((java.math.BigInteger)(recoveredValue992)).multiply((java.math.BigInteger)(recoveredValue993));
                              java.math.BigInteger recoveredValue995 = ((java.math.BigInteger)(recoveredValue991)).subtract((java.math.BigInteger)(recoveredValue994));
                              java.math.BigInteger recoveredValue996 = recoveredValue995;
                              int recoveredValue997 = ((java.math.BigInteger)(arg0)).bitLength();
                              int recoveredValue998 = (recoveredValue997 + 16);
                              int recoveredValue999 = ((java.math.BigInteger)(arg0)).bitLength();
                              int recoveredValue1000 = (recoveredValue999 & 7);
                              int recoveredValue1001 = (recoveredValue998 - recoveredValue1000);
                              int recoveredValue1002 = recoveredValue1001;
                              java.math.BigInteger recoveredValue1003 = recoveredValue983[1];
                              java.math.BigInteger recoveredValue1004 = ((java.math.BigInteger)(recoveredValue1003)).shiftLeft((int)(recoveredValue1002));
                              java.math.BigInteger recoveredValue1005 = com.spire.presentation.packages.sprcdh.spr_u2536__u203C_((java.math.BigInteger)(recoveredValue1004), (java.math.BigInteger)(recoveredValue996));
                              java.math.BigInteger recoveredValue1006 = recoveredValue1005;
                              java.math.BigInteger recoveredValue1007 = recoveredValue8[1];
                              java.math.BigInteger recoveredValue1008 = ((java.math.BigInteger)(recoveredValue1007)).shiftLeft((int)(recoveredValue1002));
                              java.math.BigInteger recoveredValue1009 = com.spire.presentation.packages.sprcdh.spr_u2536__u203C_((java.math.BigInteger)(recoveredValue1008), (java.math.BigInteger)(recoveredValue996));
                              java.math.BigInteger recoveredValue1010 = ((java.math.BigInteger)(recoveredValue1009)).negate();
                              java.math.BigInteger recoveredValue1011 = recoveredValue1010;
                              java.lang.String recoveredValue1012 = "\fQ";
                              java.lang.String recoveredValue1013 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue1012));
                              java.lang.StringBuilder recoveredValue1015 = new java.lang.StringBuilder();
                              java.lang.String recoveredValue1016 = "wG";
                              java.lang.String recoveredValue1017 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue1016));
                              java.lang.StringBuilder recoveredValue1018 = ((java.lang.StringBuilder)(recoveredValue1015)).insert((int)(0), (java.lang.String)(recoveredValue1017));
                              java.math.BigInteger recoveredValue1019 = recoveredValue8[0];
                              java.lang.String recoveredValue1020 = ((java.math.BigInteger)(recoveredValue1019)).toString((int)(16));
                              java.lang.StringBuilder recoveredValue1021 = ((java.lang.StringBuilder)(recoveredValue1018)).append((java.lang.String)(recoveredValue1020));
                              java.lang.String recoveredValue1022 = "V@";
                              java.lang.String recoveredValue1023 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue1022));
                              java.lang.StringBuilder recoveredValue1024 = ((java.lang.StringBuilder)(recoveredValue1021)).append((java.lang.String)(recoveredValue1023));
                              java.math.BigInteger recoveredValue1025 = recoveredValue8[1];
                              java.lang.String recoveredValue1026 = ((java.math.BigInteger)(recoveredValue1025)).toString((int)(16));
                              java.lang.StringBuilder recoveredValue1027 = ((java.lang.StringBuilder)(recoveredValue1024)).append((java.lang.String)(recoveredValue1026));
                              java.lang.String recoveredValue1028 = ",\u001a";
                              java.lang.String recoveredValue1029 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue1028));
                              java.lang.StringBuilder recoveredValue1030 = ((java.lang.StringBuilder)(recoveredValue1027)).append((java.lang.String)(recoveredValue1029));
                              java.lang.String recoveredValue1031 = ((java.lang.StringBuilder)(recoveredValue1030)).toString();
                              com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue1013), (java.lang.Object)(recoveredValue1031));
                              java.lang.String recoveredValue1032 = "\fR";
                              java.lang.String recoveredValue1033 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue1032));
                              java.lang.StringBuilder recoveredValue1035 = new java.lang.StringBuilder();
                              java.lang.String recoveredValue1036 = "wG";
                              java.lang.String recoveredValue1037 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue1036));
                              java.lang.StringBuilder recoveredValue1038 = ((java.lang.StringBuilder)(recoveredValue1035)).insert((int)(0), (java.lang.String)(recoveredValue1037));
                              java.math.BigInteger recoveredValue1039 = recoveredValue983[0];
                              java.lang.String recoveredValue1040 = ((java.math.BigInteger)(recoveredValue1039)).toString((int)(16));
                              java.lang.StringBuilder recoveredValue1041 = ((java.lang.StringBuilder)(recoveredValue1038)).append((java.lang.String)(recoveredValue1040));
                              java.lang.String recoveredValue1042 = "V@";
                              java.lang.String recoveredValue1043 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue1042));
                              java.lang.StringBuilder recoveredValue1044 = ((java.lang.StringBuilder)(recoveredValue1041)).append((java.lang.String)(recoveredValue1043));
                              java.math.BigInteger recoveredValue1045 = recoveredValue983[1];
                              java.lang.String recoveredValue1046 = ((java.math.BigInteger)(recoveredValue1045)).toString((int)(16));
                              java.lang.StringBuilder recoveredValue1047 = ((java.lang.StringBuilder)(recoveredValue1044)).append((java.lang.String)(recoveredValue1046));
                              java.lang.String recoveredValue1048 = ",\u001a";
                              java.lang.String recoveredValue1049 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue1048));
                              java.lang.StringBuilder recoveredValue1050 = ((java.lang.StringBuilder)(recoveredValue1047)).append((java.lang.String)(recoveredValue1049));
                              java.lang.String recoveredValue1051 = ((java.lang.StringBuilder)(recoveredValue1050)).toString();
                              com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue1033), (java.lang.Object)(recoveredValue1051));
                              java.lang.String recoveredValue1052 = "d";
                              java.lang.String recoveredValue1053 = ((java.math.BigInteger)(recoveredValue996)).toString((int)(16));
                              com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue1052), (java.lang.Object)(recoveredValue1053));
                              java.lang.String recoveredValue1054 = "R/*4S@\u001dQ";
                              java.lang.String recoveredValue1055 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue1054));
                              java.lang.String recoveredValue1056 = ((java.math.BigInteger)(recoveredValue1006)).toString((int)(16));
                              com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue1055), (java.lang.Object)(recoveredValue1056));
                              java.lang.String recoveredValue1057 = "$(\\3%GkU";
                              java.lang.String recoveredValue1058 = com.spire.presentation.packages.sprgpr.spr_u2156__u201C_((java.lang.String)(recoveredValue1057));
                              java.lang.String recoveredValue1059 = ((java.math.BigInteger)(recoveredValue1011)).toString((int)(16));
                              com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue1058), (java.lang.Object)(recoveredValue1059));
                              java.lang.String recoveredValue1060 = "R/*4S@\u0018\t\u000e\u0013";
                              java.lang.String recoveredValue1061 = com.spire.presentation.packages.sprggp.spr_u2156__u201C_((java.lang.String)(recoveredValue1060));
                              java.lang.String recoveredValue1062 = java.lang.Integer.toString((int)(recoveredValue1002));
                              com.spire.presentation.packages.sprcdh.spr_u253B__u203C_((java.lang.String)(recoveredValue1061), (java.lang.Object)(recoveredValue1062));
                              return;
                           } else {
                              java.math.BigInteger[] recoveredValue1063 = new java.math.BigInteger[2];
                              java.math.BigInteger recoveredValue1064 = ((java.math.BigInteger)(recoveredValue984)).multiply((java.math.BigInteger)(recoveredValue172));
                              java.math.BigInteger recoveredValue1065 = ((java.math.BigInteger)(recoveredValue890)).add((java.math.BigInteger)(recoveredValue1064));
                              ((java.lang.Object[])(recoveredValue1063))[0] = recoveredValue1065;
                              java.math.BigInteger recoveredValue1066 = ((java.math.BigInteger)(recoveredValue984)).multiply((java.math.BigInteger)(recoveredValue174));
                              java.math.BigInteger recoveredValue1067 = ((java.math.BigInteger)(recoveredValue673)).add((java.math.BigInteger)(recoveredValue1066));
                              ((java.lang.Object[])(recoveredValue1063))[1] = recoveredValue1067;
                              java.math.BigInteger[] recoveredValue1068 = recoveredValue1063;
                              boolean recoveredValue1069 = com.spire.presentation.packages.sprcdh.spr_u2153__u203B_((java.math.BigInteger[])(recoveredValue1063), (java.math.BigInteger[])(recoveredValue983));
                              if ((recoveredValue1069 ? 1 : 0) == 0) {
                                 java.math.BigInteger recoveredValue1070 = com.spire.presentation.packages.sprck.spr_u2031_;
                                 java.math.BigInteger recoveredValue1071 = ((java.math.BigInteger)(recoveredValue984)).add((java.math.BigInteger)(recoveredValue1070));
                                 java.math.BigInteger recoveredValue1072 = recoveredValue1071;
                                 java.math.BigInteger[] recoveredValue1073 = (java.math.BigInteger[])(recoveredValue983);
                                 java.math.BigInteger recoveredValue1074 = (java.math.BigInteger)(recoveredValue1072);
                                 java.math.BigInteger recoveredValue1075 = (java.math.BigInteger)(recoveredValue1071);
                                 recoveredValue983 = recoveredValue1073;
                                 recoveredValue984 = recoveredValue1074;
                                 recoveredValue985 = recoveredValue1075;
                                 continue looprecoveredValue986;
                              } else {
                                 java.math.BigInteger[] recoveredValue1076 = recoveredValue1068;
                                 java.math.BigInteger recoveredValue1077 = com.spire.presentation.packages.sprck.spr_u2031_;
                                 java.math.BigInteger recoveredValue1078 = ((java.math.BigInteger)(recoveredValue984)).add((java.math.BigInteger)(recoveredValue1077));
                                 java.math.BigInteger recoveredValue1079 = recoveredValue1078;
                                 java.math.BigInteger[] recoveredValue1080 = (java.math.BigInteger[])(recoveredValue1076);
                                 java.math.BigInteger recoveredValue1081 = (java.math.BigInteger)(recoveredValue1079);
                                 java.math.BigInteger recoveredValue1082 = (java.math.BigInteger)(recoveredValue1078);
                                 recoveredValue983 = recoveredValue1080;
                                 recoveredValue984 = recoveredValue1081;
                                 recoveredValue985 = recoveredValue1082;
                                 continue looprecoveredValue986;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static boolean spr_u25D1__u203C_(java.math.BigInteger arg0, java.math.BigInteger arg1) {
      java.math.BigInteger recoveredValue0 = ((java.math.BigInteger)(arg0)).gcd((java.math.BigInteger)(arg1));
      java.math.BigInteger recoveredValue1 = com.spire.presentation.packages.sprck.spr_u2031_;
      boolean recoveredValue2 = ((java.math.BigInteger)(recoveredValue0)).equals((java.lang.Object)(recoveredValue1));
      return recoveredValue2;
   }

   private static boolean spr_u2153__u203B_(java.math.BigInteger[] arg0, java.math.BigInteger[] arg1) {
      java.math.BigInteger recoveredValue0 = arg0[0];
      java.math.BigInteger recoveredValue1 = ((java.math.BigInteger)(recoveredValue0)).abs();
      java.math.BigInteger recoveredValue2 = recoveredValue1;
      java.math.BigInteger recoveredValue3 = arg0[1];
      java.math.BigInteger recoveredValue4 = ((java.math.BigInteger)(recoveredValue3)).abs();
      java.math.BigInteger recoveredValue5 = recoveredValue4;
      java.math.BigInteger recoveredValue6 = arg1[0];
      java.math.BigInteger recoveredValue7 = ((java.math.BigInteger)(recoveredValue6)).abs();
      java.math.BigInteger recoveredValue8 = recoveredValue7;
      java.math.BigInteger recoveredValue9 = arg1[1];
      java.math.BigInteger recoveredValue10 = ((java.math.BigInteger)(recoveredValue9)).abs();
      java.math.BigInteger recoveredValue11 = recoveredValue10;
      int recoveredValue12 = ((java.math.BigInteger)(recoveredValue2)).compareTo((java.math.BigInteger)(recoveredValue8));
      if (recoveredValue12 >= 0) {
         int recoveredValue13 = 0;
         int recoveredValue14 = ((java.math.BigInteger)(recoveredValue5)).compareTo((java.math.BigInteger)(recoveredValue11));
         if (recoveredValue14 >= 0) {
            int recoveredValue15 = 0;
            if (!(recoveredValue13 != recoveredValue15)) {
               return ((recoveredValue13 & 1) != 0);
            }
            java.math.BigInteger recoveredValue16 = ((java.math.BigInteger)(recoveredValue2)).multiply((java.math.BigInteger)(recoveredValue2));
            java.math.BigInteger recoveredValue17 = ((java.math.BigInteger)(recoveredValue5)).multiply((java.math.BigInteger)(recoveredValue5));
            java.math.BigInteger recoveredValue18 = ((java.math.BigInteger)(recoveredValue16)).add((java.math.BigInteger)(recoveredValue17));
            java.math.BigInteger recoveredValue19 = recoveredValue18;
            java.math.BigInteger recoveredValue20 = ((java.math.BigInteger)(recoveredValue8)).multiply((java.math.BigInteger)(recoveredValue8));
            java.math.BigInteger recoveredValue21 = ((java.math.BigInteger)(recoveredValue11)).multiply((java.math.BigInteger)(recoveredValue11));
            java.math.BigInteger recoveredValue22 = ((java.math.BigInteger)(recoveredValue20)).add((java.math.BigInteger)(recoveredValue21));
            java.math.BigInteger recoveredValue23 = recoveredValue22;
            int recoveredValue24 = ((java.math.BigInteger)(recoveredValue19)).compareTo((java.math.BigInteger)(recoveredValue23));
            if (!(recoveredValue24 >= 0)) {
               return ((1 & 1) != 0);
            }
            return ((0 & 1) != 0);
         } else {
            int recoveredValue25 = 1;
            if (!(recoveredValue13 != recoveredValue25)) {
               return ((recoveredValue13 & 1) != 0);
            }
            java.math.BigInteger recoveredValue26 = ((java.math.BigInteger)(recoveredValue2)).multiply((java.math.BigInteger)(recoveredValue2));
            java.math.BigInteger recoveredValue27 = ((java.math.BigInteger)(recoveredValue5)).multiply((java.math.BigInteger)(recoveredValue5));
            java.math.BigInteger recoveredValue28 = ((java.math.BigInteger)(recoveredValue26)).add((java.math.BigInteger)(recoveredValue27));
            java.math.BigInteger recoveredValue29 = recoveredValue28;
            java.math.BigInteger recoveredValue30 = ((java.math.BigInteger)(recoveredValue8)).multiply((java.math.BigInteger)(recoveredValue8));
            java.math.BigInteger recoveredValue31 = ((java.math.BigInteger)(recoveredValue11)).multiply((java.math.BigInteger)(recoveredValue11));
            java.math.BigInteger recoveredValue32 = ((java.math.BigInteger)(recoveredValue30)).add((java.math.BigInteger)(recoveredValue31));
            java.math.BigInteger recoveredValue33 = recoveredValue32;
            int recoveredValue34 = ((java.math.BigInteger)(recoveredValue29)).compareTo((java.math.BigInteger)(recoveredValue33));
            if (!(recoveredValue34 >= 0)) {
               return ((1 & 1) != 0);
            }
            return ((0 & 1) != 0);
         }
      } else {
         int recoveredValue35 = 1;
         int recoveredValue36 = ((java.math.BigInteger)(recoveredValue5)).compareTo((java.math.BigInteger)(recoveredValue11));
         if (recoveredValue36 >= 0) {
            int recoveredValue37 = 0;
            if (!(recoveredValue35 != recoveredValue37)) {
               return ((recoveredValue35 & 1) != 0);
            }
            java.math.BigInteger recoveredValue38 = ((java.math.BigInteger)(recoveredValue2)).multiply((java.math.BigInteger)(recoveredValue2));
            java.math.BigInteger recoveredValue39 = ((java.math.BigInteger)(recoveredValue5)).multiply((java.math.BigInteger)(recoveredValue5));
            java.math.BigInteger recoveredValue40 = ((java.math.BigInteger)(recoveredValue38)).add((java.math.BigInteger)(recoveredValue39));
            java.math.BigInteger recoveredValue41 = recoveredValue40;
            java.math.BigInteger recoveredValue42 = ((java.math.BigInteger)(recoveredValue8)).multiply((java.math.BigInteger)(recoveredValue8));
            java.math.BigInteger recoveredValue43 = ((java.math.BigInteger)(recoveredValue11)).multiply((java.math.BigInteger)(recoveredValue11));
            java.math.BigInteger recoveredValue44 = ((java.math.BigInteger)(recoveredValue42)).add((java.math.BigInteger)(recoveredValue43));
            java.math.BigInteger recoveredValue45 = recoveredValue44;
            int recoveredValue46 = ((java.math.BigInteger)(recoveredValue41)).compareTo((java.math.BigInteger)(recoveredValue45));
            if (!(recoveredValue46 >= 0)) {
               return ((1 & 1) != 0);
            }
            return ((0 & 1) != 0);
         } else {
            int recoveredValue47 = 1;
            if (!(recoveredValue35 != recoveredValue47)) {
               return ((recoveredValue35 & 1) != 0);
            }
            java.math.BigInteger recoveredValue48 = ((java.math.BigInteger)(recoveredValue2)).multiply((java.math.BigInteger)(recoveredValue2));
            java.math.BigInteger recoveredValue49 = ((java.math.BigInteger)(recoveredValue5)).multiply((java.math.BigInteger)(recoveredValue5));
            java.math.BigInteger recoveredValue50 = ((java.math.BigInteger)(recoveredValue48)).add((java.math.BigInteger)(recoveredValue49));
            java.math.BigInteger recoveredValue51 = recoveredValue50;
            java.math.BigInteger recoveredValue52 = ((java.math.BigInteger)(recoveredValue8)).multiply((java.math.BigInteger)(recoveredValue8));
            java.math.BigInteger recoveredValue53 = ((java.math.BigInteger)(recoveredValue11)).multiply((java.math.BigInteger)(recoveredValue11));
            java.math.BigInteger recoveredValue54 = ((java.math.BigInteger)(recoveredValue52)).add((java.math.BigInteger)(recoveredValue53));
            java.math.BigInteger recoveredValue55 = recoveredValue54;
            int recoveredValue56 = ((java.math.BigInteger)(recoveredValue51)).compareTo((java.math.BigInteger)(recoveredValue55));
            if (!(recoveredValue56 >= 0)) {
               return ((1 & 1) != 0);
            }
            return ((0 & 1) != 0);
         }
      }
   }

   private static java.math.BigInteger[] spr_uFE34__u203C_(java.math.BigInteger arg0, java.math.BigInteger arg1, java.math.BigInteger arg2) {
      java.math.BigInteger recoveredValue0 = ((java.math.BigInteger)(arg0)).subtract((java.math.BigInteger)(arg1));
      java.math.BigInteger recoveredValue1 = ((java.math.BigInteger)(recoveredValue0)).divide((java.math.BigInteger)(arg2));
      java.math.BigInteger recoveredValue2 = recoveredValue1;
      java.math.BigInteger recoveredValue3 = ((java.math.BigInteger)(arg0)).add((java.math.BigInteger)(arg1));
      java.math.BigInteger recoveredValue4 = ((java.math.BigInteger)(recoveredValue3)).divide((java.math.BigInteger)(arg2));
      java.math.BigInteger recoveredValue5 = recoveredValue4;
      java.math.BigInteger[] recoveredValue6 = com.spire.presentation.packages.sprcdh.spr_u2013__u203C_((java.math.BigInteger)(recoveredValue2), (java.math.BigInteger)(recoveredValue5));
      return (java.math.BigInteger[])(recoveredValue6);
   }

   private static java.math.BigInteger spr_u2536__u203C_(java.math.BigInteger arg0, java.math.BigInteger arg1) {
      int recoveredValue0 = ((java.math.BigInteger)(arg0)).signum();
      int recoveredValue1 = ((java.math.BigInteger)(arg1)).signum();
      if (recoveredValue0 == recoveredValue1) {
         int recoveredValue2 = 0;
         java.math.BigInteger recoveredValue3 = ((java.math.BigInteger)(arg0)).abs();
         java.math.BigInteger recoveredValue4 = recoveredValue3;
         java.math.BigInteger recoveredValue5 = ((java.math.BigInteger)(arg1)).abs();
         java.math.BigInteger recoveredValue6 = recoveredValue5;
         java.math.BigInteger recoveredValue7 = ((java.math.BigInteger)(recoveredValue6)).shiftRight((int)(1));
         java.math.BigInteger recoveredValue8 = ((java.math.BigInteger)(recoveredValue4)).add((java.math.BigInteger)(recoveredValue7));
         java.math.BigInteger recoveredValue9 = ((java.math.BigInteger)(recoveredValue8)).divide((java.math.BigInteger)(recoveredValue6));
         java.math.BigInteger recoveredValue10 = recoveredValue9;
         if (!(recoveredValue2 == 0)) {
            java.math.BigInteger recoveredValue11 = ((java.math.BigInteger)(recoveredValue10)).negate();
            return (java.math.BigInteger)(recoveredValue11);
         }
         return (java.math.BigInteger)(recoveredValue10);
      } else {
         int recoveredValue12 = 1;
         java.math.BigInteger recoveredValue13 = ((java.math.BigInteger)(arg0)).abs();
         java.math.BigInteger recoveredValue14 = recoveredValue13;
         java.math.BigInteger recoveredValue15 = ((java.math.BigInteger)(arg1)).abs();
         java.math.BigInteger recoveredValue16 = recoveredValue15;
         java.math.BigInteger recoveredValue17 = ((java.math.BigInteger)(recoveredValue16)).shiftRight((int)(1));
         java.math.BigInteger recoveredValue18 = ((java.math.BigInteger)(recoveredValue14)).add((java.math.BigInteger)(recoveredValue17));
         java.math.BigInteger recoveredValue19 = ((java.math.BigInteger)(recoveredValue18)).divide((java.math.BigInteger)(recoveredValue16));
         java.math.BigInteger recoveredValue20 = recoveredValue19;
         if (!(recoveredValue12 == 0)) {
            java.math.BigInteger recoveredValue21 = ((java.math.BigInteger)(recoveredValue20)).negate();
            return (java.math.BigInteger)(recoveredValue21);
         }
         return (java.math.BigInteger)(recoveredValue20);
      }
   }

   private static java.math.BigInteger[] spr_u3020__u203B_(java.math.BigInteger[] arg0, java.math.BigInteger[] arg1) {
      java.math.BigInteger recoveredValue0 = arg0[0];
      java.math.BigInteger recoveredValue1 = arg1[0];
      java.math.BigInteger recoveredValue2 = ((java.math.BigInteger)(recoveredValue0)).max((java.math.BigInteger)(recoveredValue1));
      java.math.BigInteger recoveredValue3 = recoveredValue2;
      java.math.BigInteger recoveredValue4 = arg0[1];
      java.math.BigInteger recoveredValue5 = arg1[1];
      java.math.BigInteger recoveredValue6 = ((java.math.BigInteger)(recoveredValue4)).min((java.math.BigInteger)(recoveredValue5));
      java.math.BigInteger recoveredValue7 = recoveredValue6;
      int recoveredValue8 = ((java.math.BigInteger)(recoveredValue3)).compareTo((java.math.BigInteger)(recoveredValue7));
      if (!(recoveredValue8 <= 0)) {
         return (java.math.BigInteger[])(null);
      }
      java.math.BigInteger[] recoveredValue9 = new java.math.BigInteger[2];
      ((java.lang.Object[])(recoveredValue9))[0] = recoveredValue3;
      ((java.lang.Object[])(recoveredValue9))[1] = recoveredValue7;
      return (java.math.BigInteger[])(recoveredValue9);
   }

   private static boolean spr_u215A__u203B_(java.math.BigInteger[] arg0, java.math.BigInteger arg1) {
      java.math.BigInteger recoveredValue0 = arg0[0];
      java.math.BigInteger recoveredValue1 = ((java.math.BigInteger)(recoveredValue0)).abs();
      java.math.BigInteger recoveredValue2 = arg0[1];
      java.math.BigInteger recoveredValue3 = ((java.math.BigInteger)(recoveredValue2)).abs();
      java.math.BigInteger recoveredValue4 = ((java.math.BigInteger)(recoveredValue1)).max((java.math.BigInteger)(recoveredValue3));
      boolean recoveredValue5 = com.spire.presentation.packages.sprcdh.spr_u3004__u203B_((java.math.BigInteger)(recoveredValue4), (java.math.BigInteger)(arg1));
      return recoveredValue5;
   }

   private static java.math.BigInteger[] spr_u2476__u203C_(java.math.BigInteger[] arg0, java.math.BigInteger[] arg1) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprcdh.spr_u2153__u203B_((java.math.BigInteger[])(arg0), (java.math.BigInteger[])(arg1));
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         return (java.math.BigInteger[])(arg0);
      }
      return (java.math.BigInteger[])(arg1);
   }

   private static boolean spr_u3004__u203B_(java.math.BigInteger arg0, java.math.BigInteger arg1) {
      java.math.BigInteger recoveredValue0 = ((java.math.BigInteger)(arg0)).abs();
      java.math.BigInteger recoveredValue1 = recoveredValue0;
      java.math.BigInteger recoveredValue2 = ((java.math.BigInteger)(arg1)).abs();
      java.math.BigInteger recoveredValue3 = recoveredValue2;
      int recoveredValue4 = ((java.math.BigInteger)(recoveredValue3)).bitLength();
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = ((java.math.BigInteger)(recoveredValue1)).bitLength();
      int recoveredValue7 = (recoveredValue6 * 2);
      int recoveredValue8 = recoveredValue7;
      int recoveredValue9 = (recoveredValue7 - 1);
      if (recoveredValue9 > recoveredValue5) {
         return ((0 & 1) != 0);
      } else {
         if (recoveredValue8 < recoveredValue5) {
            return ((1 & 1) != 0);
         } else {
            java.math.BigInteger recoveredValue10 = ((java.math.BigInteger)(recoveredValue1)).multiply((java.math.BigInteger)(recoveredValue1));
            int recoveredValue11 = ((java.math.BigInteger)(recoveredValue10)).compareTo((java.math.BigInteger)(recoveredValue3));
            if (!(recoveredValue11 >= 0)) {
               return ((1 & 1) != 0);
            }
            return ((0 & 1) != 0);
         }
      }
   }

   private static java.math.BigInteger[] spr_u2013__u203C_(java.math.BigInteger arg0, java.math.BigInteger arg1) {
      int recoveredValue0 = ((java.math.BigInteger)(arg0)).compareTo((java.math.BigInteger)(arg1));
      if (!(recoveredValue0 > 0)) {
         java.math.BigInteger[] recoveredValue1 = new java.math.BigInteger[2];
         ((java.lang.Object[])(recoveredValue1))[0] = arg0;
         ((java.lang.Object[])(recoveredValue1))[1] = arg1;
         return (java.math.BigInteger[])(recoveredValue1);
      }
      java.math.BigInteger[] recoveredValue2 = new java.math.BigInteger[2];
      ((java.lang.Object[])(recoveredValue2))[0] = arg1;
      ((java.lang.Object[])(recoveredValue2))[1] = arg0;
      return (java.math.BigInteger[])(recoveredValue2);
   }

   private static java.math.BigInteger[] spr_u3180__u203B_(java.math.BigInteger arg0, java.math.BigInteger arg1) {
      java.math.BigInteger recoveredValue0 = arg0;
      java.math.BigInteger recoveredValue1 = arg1;
      java.math.BigInteger recoveredValue2 = com.spire.presentation.packages.sprck.spr_u2020_;
      java.math.BigInteger recoveredValue3 = recoveredValue2;
      java.math.BigInteger recoveredValue4 = com.spire.presentation.packages.sprck.spr_u2031_;
      java.math.BigInteger recoveredValue5 = recoveredValue4;
      java.math.BigInteger recoveredValue6 = (java.math.BigInteger)(recoveredValue0);
      java.math.BigInteger recoveredValue7 = (java.math.BigInteger)(recoveredValue1);
      java.math.BigInteger recoveredValue8 = (java.math.BigInteger)(recoveredValue3);
      java.math.BigInteger recoveredValue9 = (java.math.BigInteger)(recoveredValue5);
      java.math.BigInteger recoveredValue10 = (java.math.BigInteger)(recoveredValue0);
      looprecoveredValue11: while (true) {
         java.math.BigInteger[] recoveredValue12 = ((java.math.BigInteger)(recoveredValue10)).divideAndRemainder((java.math.BigInteger)(recoveredValue7));
         java.math.BigInteger recoveredValue13 = recoveredValue12[0];
         java.math.BigInteger recoveredValue14 = recoveredValue13;
         java.math.BigInteger recoveredValue15 = recoveredValue12[1];
         java.math.BigInteger recoveredValue16 = recoveredValue15;
         java.math.BigInteger recoveredValue17 = ((java.math.BigInteger)(recoveredValue14)).multiply((java.math.BigInteger)(recoveredValue9));
         java.math.BigInteger recoveredValue18 = ((java.math.BigInteger)(recoveredValue8)).subtract((java.math.BigInteger)(recoveredValue17));
         java.math.BigInteger recoveredValue19 = recoveredValue18;
         boolean recoveredValue20 = com.spire.presentation.packages.sprcdh.spr_u3004__u203B_((java.math.BigInteger)(recoveredValue7), (java.math.BigInteger)(arg0));
         if (!((recoveredValue20 ? 1 : 0) == 0)) {
            java.math.BigInteger[] recoveredValue21 = new java.math.BigInteger[6];
            ((java.lang.Object[])(recoveredValue21))[0] = recoveredValue6;
            ((java.lang.Object[])(recoveredValue21))[1] = recoveredValue8;
            ((java.lang.Object[])(recoveredValue21))[2] = recoveredValue7;
            ((java.lang.Object[])(recoveredValue21))[3] = recoveredValue9;
            ((java.lang.Object[])(recoveredValue21))[4] = recoveredValue16;
            ((java.lang.Object[])(recoveredValue21))[5] = recoveredValue19;
            return (java.math.BigInteger[])(recoveredValue21);
         }
         java.math.BigInteger recoveredValue22 = recoveredValue7;
         java.math.BigInteger recoveredValue23 = recoveredValue16;
         java.math.BigInteger recoveredValue24 = recoveredValue9;
         java.math.BigInteger recoveredValue25 = recoveredValue19;
         java.math.BigInteger recoveredValue26 = (java.math.BigInteger)(recoveredValue22);
         java.math.BigInteger recoveredValue27 = (java.math.BigInteger)(recoveredValue23);
         java.math.BigInteger recoveredValue28 = (java.math.BigInteger)(recoveredValue24);
         java.math.BigInteger recoveredValue29 = (java.math.BigInteger)(recoveredValue25);
         java.math.BigInteger recoveredValue30 = (java.math.BigInteger)(recoveredValue22);
         recoveredValue6 = recoveredValue26;
         recoveredValue7 = recoveredValue27;
         recoveredValue8 = recoveredValue28;
         recoveredValue9 = recoveredValue29;
         recoveredValue10 = recoveredValue30;
         continue looprecoveredValue11;
      }
   }

   private static java.math.BigInteger[] spr_u2122__u2030_(java.math.BigInteger[] arg0) {
      java.math.BigInteger recoveredValue0 = arg0[0];
      java.math.BigInteger recoveredValue1 = arg0[1];
      int recoveredValue2 = ((java.math.BigInteger)(recoveredValue0)).compareTo((java.math.BigInteger)(recoveredValue1));
      int recoveredValue6;
      joinrecoveredValue3: {
if (recoveredValue2 >= 0) {
         recoveredValue6 = (int)(0);
         break joinrecoveredValue3;
      } else {
         recoveredValue6 = (int)(1);
         break joinrecoveredValue3;
      }
      }
      int recoveredValue7 = recoveredValue6;
      joinrecoveredValue8: {
if (recoveredValue7 == 0) {
         
         break joinrecoveredValue8;
      } else {
         com.spire.presentation.packages.sprcdh.spr_u258A__u203B_((java.math.BigInteger[])(arg0));
         
         break joinrecoveredValue8;
      }
      }
      java.math.BigInteger recoveredValue11 = arg0[0];
      java.math.BigInteger recoveredValue12 = recoveredValue11;
      java.math.BigInteger recoveredValue13 = arg0[1];
      java.math.BigInteger recoveredValue14 = recoveredValue13;
      java.math.BigInteger recoveredValue15 = com.spire.presentation.packages.sprck.spr_u2031_;
      java.math.BigInteger recoveredValue16 = recoveredValue15;
      java.math.BigInteger recoveredValue17 = com.spire.presentation.packages.sprck.spr_u2020_;
      java.math.BigInteger recoveredValue18 = recoveredValue17;
      java.math.BigInteger recoveredValue19 = com.spire.presentation.packages.sprck.spr_u2020_;
      java.math.BigInteger recoveredValue20 = recoveredValue19;
      java.math.BigInteger recoveredValue21 = com.spire.presentation.packages.sprck.spr_u2031_;
      java.math.BigInteger recoveredValue22 = recoveredValue21;
      java.math.BigInteger recoveredValue23 = (java.math.BigInteger)(recoveredValue12);
      java.math.BigInteger recoveredValue24 = (java.math.BigInteger)(recoveredValue14);
      java.math.BigInteger recoveredValue25 = (java.math.BigInteger)(recoveredValue16);
      java.math.BigInteger recoveredValue26 = (java.math.BigInteger)(recoveredValue18);
      java.math.BigInteger recoveredValue27 = (java.math.BigInteger)(recoveredValue20);
      java.math.BigInteger recoveredValue28 = (java.math.BigInteger)(recoveredValue22);
      java.math.BigInteger recoveredValue29 = (java.math.BigInteger)(recoveredValue14);
      looprecoveredValue30: while (true) {
         java.math.BigInteger recoveredValue31 = com.spire.presentation.packages.sprck.spr_u2031_;
         int recoveredValue32 = ((java.math.BigInteger)(recoveredValue29)).compareTo((java.math.BigInteger)(recoveredValue31));
         if (recoveredValue32 <= 0) {
            int recoveredValue33 = ((java.math.BigInteger)(recoveredValue24)).signum();
            if (!(recoveredValue33 > 0)) {
               return (java.math.BigInteger[])(null);
            }
            java.math.BigInteger[] recoveredValue34 = new java.math.BigInteger[2];
            ((java.lang.Object[])(recoveredValue34))[0] = recoveredValue26;
            ((java.lang.Object[])(recoveredValue34))[1] = recoveredValue28;
            java.math.BigInteger[] recoveredValue35 = recoveredValue34;
            joinrecoveredValue36: {
      if (recoveredValue7 == 0) {
               
               break joinrecoveredValue36;
            } else {
               com.spire.presentation.packages.sprcdh.spr_u258A__u203B_((java.math.BigInteger[])(recoveredValue35));
               
               break joinrecoveredValue36;
            }
            }
            return (java.math.BigInteger[])(recoveredValue35);
         } else {
            java.math.BigInteger[] recoveredValue39 = ((java.math.BigInteger)(recoveredValue23)).divideAndRemainder((java.math.BigInteger)(recoveredValue24));
            java.math.BigInteger[] recoveredValue40 = recoveredValue39;
            java.math.BigInteger recoveredValue41 = recoveredValue39[0];
            java.math.BigInteger recoveredValue42 = recoveredValue41;
            java.math.BigInteger recoveredValue43 = recoveredValue39[1];
            java.math.BigInteger recoveredValue44 = recoveredValue43;
            java.math.BigInteger recoveredValue45 = ((java.math.BigInteger)(recoveredValue42)).multiply((java.math.BigInteger)(recoveredValue26));
            java.math.BigInteger recoveredValue46 = ((java.math.BigInteger)(recoveredValue25)).subtract((java.math.BigInteger)(recoveredValue45));
            java.math.BigInteger recoveredValue47 = recoveredValue46;
            java.math.BigInteger recoveredValue48 = ((java.math.BigInteger)(recoveredValue42)).multiply((java.math.BigInteger)(recoveredValue28));
            java.math.BigInteger recoveredValue49 = ((java.math.BigInteger)(recoveredValue27)).subtract((java.math.BigInteger)(recoveredValue48));
            java.math.BigInteger recoveredValue50 = recoveredValue49;
            java.math.BigInteger recoveredValue51 = recoveredValue24;
            java.math.BigInteger recoveredValue52 = recoveredValue44;
            java.math.BigInteger recoveredValue53 = recoveredValue26;
            java.math.BigInteger recoveredValue54 = recoveredValue47;
            java.math.BigInteger recoveredValue55 = recoveredValue28;
            java.math.BigInteger recoveredValue56 = recoveredValue50;
            java.math.BigInteger recoveredValue57 = (java.math.BigInteger)(recoveredValue51);
            java.math.BigInteger recoveredValue58 = (java.math.BigInteger)(recoveredValue52);
            java.math.BigInteger recoveredValue59 = (java.math.BigInteger)(recoveredValue53);
            java.math.BigInteger recoveredValue60 = (java.math.BigInteger)(recoveredValue54);
            java.math.BigInteger recoveredValue61 = (java.math.BigInteger)(recoveredValue55);
            java.math.BigInteger recoveredValue62 = (java.math.BigInteger)(recoveredValue56);
            java.math.BigInteger recoveredValue63 = (java.math.BigInteger)(recoveredValue52);
            recoveredValue23 = recoveredValue57;
            recoveredValue24 = recoveredValue58;
            recoveredValue25 = recoveredValue59;
            recoveredValue26 = recoveredValue60;
            recoveredValue27 = recoveredValue61;
            recoveredValue28 = recoveredValue62;
            recoveredValue29 = recoveredValue63;
            continue looprecoveredValue30;
         }
      }
   }

   private static java.math.BigInteger spr_u322F__u20E0__u203C_(java.math.BigInteger arg0) {
      int recoveredValue0 = ((java.math.BigInteger)(arg0)).bitLength();
      int recoveredValue1 = (recoveredValue0 / 2);
      java.math.BigInteger recoveredValue2 = ((java.math.BigInteger)(arg0)).shiftRight((int)(recoveredValue1));
      java.math.BigInteger recoveredValue3 = recoveredValue2;
      java.math.BigInteger recoveredValue4 = (java.math.BigInteger)(recoveredValue3);
      java.math.BigInteger recoveredValue5 = (java.math.BigInteger)(recoveredValue2);
      looprecoveredValue6: while (true) {
         java.math.BigInteger recoveredValue7 = ((java.math.BigInteger)(arg0)).divide((java.math.BigInteger)(recoveredValue4));
         java.math.BigInteger recoveredValue8 = ((java.math.BigInteger)(recoveredValue5)).add((java.math.BigInteger)(recoveredValue7));
         java.math.BigInteger recoveredValue9 = ((java.math.BigInteger)(recoveredValue8)).shiftRight((int)(1));
         java.math.BigInteger recoveredValue10 = recoveredValue9;
         boolean recoveredValue11 = ((java.math.BigInteger)(recoveredValue9)).equals((java.lang.Object)(recoveredValue4));
         if (!((recoveredValue11 ? 1 : 0) == 0)) {
            return (java.math.BigInteger)(recoveredValue10);
         }
         java.math.BigInteger recoveredValue12 = recoveredValue10;
         java.math.BigInteger recoveredValue13 = (java.math.BigInteger)(recoveredValue12);
         java.math.BigInteger recoveredValue14 = (java.math.BigInteger)(recoveredValue10);
         recoveredValue4 = recoveredValue13;
         recoveredValue5 = recoveredValue14;
         continue looprecoveredValue6;
      }
   }

   private static void spr_u258A__u203B_(java.math.BigInteger[] arg0) {
      java.math.BigInteger recoveredValue0 = arg0[0];
      java.math.BigInteger recoveredValue1 = recoveredValue0;
      java.math.BigInteger recoveredValue2 = arg0[1];
      ((java.lang.Object[])(arg0))[0] = recoveredValue2;
      ((java.lang.Object[])(arg0))[1] = recoveredValue1;
      return;
   }
}
