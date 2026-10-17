package com.spire.presentation.packages;


import com.spire.presentation.packages.sprchl;
import com.spire.presentation.packages.sprcmfa;
import com.spire.presentation.packages.sprgxh;
import com.spire.presentation.packages.sprlsh;
import com.spire.presentation.packages.sprmvh;
import com.spire.presentation.packages.sprnhm;
import com.spire.presentation.packages.spruaf;
import com.spire.presentation.packages.spruci;
import com.spire.presentation.packages.sprzkl;
import java.util.Enumeration;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TreeSet;

public class sprwch {
   private static final BigInteger spr_u201D_ = BigInteger.valueOf(1L);
   private static final SecureRandom spr_u2031_ = new SecureRandom();

   public static void spr_u322C__u20DD__u233A_/* $VF was: spr㈬⃝⌺ */(sprgxh sprgxh) {
      int i = sprgxh.spr_u2588_/* $VF was: spr█ */();
      ArrayList arraylist = new ArrayList();

      int j;
      for (int l1 = j = 0; l1 < i; l1 = ++j) {
         if (0 != (j & 1) || 0 == j) {
            BigInteger biginteger = spr_u201D_.shiftLeft(j);
            if (spr_u2046__u233B_/* $VF was: spr⁆⌻ */(sprgxh.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(biginteger)) != 0) {
               arraylist.add(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(j));
               System.out.print(new StringBuilder().insert(0, " ").append(j).toString());
            }
         } else if (arraylist.contains(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(j >>> 1))) {
            arraylist.add(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(j));
            System.out.print(new StringBuilder().insert(0, " ").append(j).toString());
         }
      }

      System.out.println();

      for (int j1 = j = 0; j1 < 1000; j1 = ++j) {
         BigInteger biginteger1 = new BigInteger(i, spr_u2031_);
         int k = spr_u2046__u233B_/* $VF was: spr⁆⌻ */(sprgxh.spr_u2158__u2042_/* $VF was: spr⅘⁂ */(biginteger1));
         byte b0 = 0;

         int l;
         for (int k1 = l = 0; k1 < arraylist.size(); k1 = ++l) {
            int i1 = (Integer)arraylist.get(l);
            if (biginteger1.testBit(i1)) {
               b0 ^= 1;
            }
         }

         if (k != b0) {
            throw new IllegalStateException(
               sprcmfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  ":v\u0001o\u0018o\u000fc\u0011+\u0001t\u0014e\u0010&\u0006g\u001bo\u0001\u007fUe\u001dc\u0016mU`\u0014o\u0019c\u0011"
               )
            );
         }
      }
   }

   public static void spr_u3020__u2339_/* $VF was: spr〠⌹ */(sprgxh sprgxh) {
      if (!sprmvh.spr_u2540__u233B_/* $VF was: spr╀⌻ */(sprgxh)) {
         throw new IllegalArgumentException(
            sprcmfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "!t\u0014e\u0010&\u001ah\u0019\u007fUb\u0010`\u001ch\u0010bUi\u0003c\u0007&\u0016n\u0014t\u0014e\u0001c\u0007o\u0006r\u001ceX4U`\u001cc\u0019b\u0006"
            )
         );
      }

      spr_u322C__u20DD__u233A_/* $VF was: spr㈬⃝⌺ */(sprgxh);
   }

   public static void main(String[] astring) {
      TreeSet treeset;
      (treeset = new TreeSet(spr_uFE34__u233A_/* $VF was: spr︴⌺ */(sprnhm.spr_u2542__u2019_/* $VF was: spr╂’ */())))
         .addAll(spr_uFE34__u233A_/* $VF was: spr︴⌺ */(sprchl.spr_u2542__u2019_/* $VF was: spr╂’ */()));
      Iterator iterator = treeset.iterator();

      while (iterator.hasNext()) {
         String s;
         sprzkl sprzkl;
         if ((sprzkl = sprchl.spr_u2544__u2449_/* $VF was: spr╄⑉ */(s = (String)iterator.next())) == null) {
            sprzkl = sprnhm.spr_u2544__u2449_/* $VF was: spr╄⑉ */(s);
         }

         sprgxh sprgxh;
         if (sprzkl != null && sprmvh.spr_u2540__u233B_/* $VF was: spr╀⌻ */(sprgxh = sprzkl.spr_u00AC__u203C_/* $VF was: spr¬‼ */())) {
            System.out.print(new StringBuilder().insert(0, s).append(":").toString());
            spr_u322C__u20DD__u233A_/* $VF was: spr㈬⃝⌺ */(sprgxh);
         }
      }
   }

   private static /* synthetic */ int spr_u2046__u233B_(sprlsh arg0) {
        sprlsh sprlsh2 = arg0;
        int n = sprlsh2.spr_u2588_();
        int n2 = 31 - spruaf.spr_u2444__u222C_((int)n);
        int n3 = 1;
        sprlsh sprlsh3 = sprlsh2;
        block0: while (true) {
            int n4 = n2;
            while (n4 > 0) {
                sprlsh3 = sprlsh3.spr_u2538__u233C_(n3).spr_u2020__u233C_(sprlsh3);
                if (0 == ((n3 = n >>> --n2) & 1)) continue block0;
                sprlsh3 = sprlsh3.spr_u2584__u2021_().spr_u2020__u233C_(arg0);
                n4 = n2;
            }
            break;
        }
        if (sprlsh3.spr_u21AE_()) {
            return 0;
        }
        if (sprlsh3.spr_u224C_()) {
            return 1;
        }
        throw new IllegalStateException(spruci.spr_u2156__u201C_((String)"O8r3t8g:&3t$i$&?hvr$g5cve7j5s:g\"o9h"));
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
}
