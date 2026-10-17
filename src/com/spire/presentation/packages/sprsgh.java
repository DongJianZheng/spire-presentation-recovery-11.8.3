package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcbaa;
import com.spire.presentation.packages.sprchl;
import com.spire.presentation.packages.sprgxh;
import com.spire.presentation.packages.sprlsh;
import com.spire.presentation.packages.sprmvh;
import com.spire.presentation.packages.sprnhm;
import com.spire.presentation.packages.sprtny;
import com.spire.presentation.packages.sprzkl;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.TreeSet;

public class sprsgh {
   public static void spr_u322C__u20DD__u2339_/* $VF was: spr㈬⃝⌹ */(sprgxh sprgxh) {
      if (!sprmvh.spr_u2540__u233B_/* $VF was: spr╀⌻ */(sprgxh)) {
         throw new IllegalArgumentException(sprcbaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u007fpz\"arzkcktczkal.m`nw\"jghk`gj\"atkp.afc|cmvkpgqzkm/<\"hkknjq"));
      }

      spr_u251B__u233A_/* $VF was: spr┛⌺ */(sprgxh);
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
            spr_u251B__u233A_/* $VF was: spr┛⌺ */(sprgxh);
         }
      }
   }

   private static /* synthetic */ void spr_u251B__u233A_(sprgxh arg0) {
        sprlsh sprlsh2 = arg0.spr_u2158__u2042_(BigInteger.valueOf(2L));
        sprlsh sprlsh3 = sprlsh2.spr_u2505__u203C_();
        System.out.println(sprlsh3.spr_u2158__u203C_().toString(16).toUpperCase());
        if (!sprlsh3.spr_u2584__u2021_().equals(sprlsh2)) {
            throw new IllegalStateException(sprtny.spr_u2156__u201C_((String)"Jfq\u007fh\u007f\u007fsa;vgwb%edxlb|6f~`un6cwlz`r"));
        }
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
