package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.List;

public class sprbsf implements sprnl {
   private final List<sprknf> spr_u203C_;
   private final spreqf spr_u201D_;
   private final sprlpf spr_u2031_;

   @Override
   public byte[] spr_u21C7_/* $VF was: spr⇇ */() {
      int i = this.spr_u2031_.spr_u3027__u222E_/* $VF was: spr〧∮ */();
      int j = this.spr_u2031_.spr_u21AE__u2242_/* $VF was: spr↮≂ */().spr_u253E__u2013_/* $VF was: spr┾– */().spr_u251A__u222F_/* $VF was: spr┚∯ */() * i;
      int k = this.spr_u2031_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * i;
      byte[] abyte3 = new byte[j + k];
      boolean flag = true;
      byte[] abyte = abyte3;
      int l = 0;
      byte[][] abyte1 = this.spr_u201D_.spr_u21C7_/* $VF was: spr⇇ */();

      int i1;
      for (int k1 = i1 = 0; k1 < abyte1.length; k1 = i1) {
         sprvof.spr_u2042__u222F_/* $VF was: spr⁂∯ */(abyte, abyte1[i1], l);
         i1++;
         l += i;
      }

      for (int j1 = i1 = 0; j1 < this.spr_u203C_.size(); j1 = i1) {
         byte[] abyte2 = this.spr_u203C_.get(i1).spr_u2540_/* $VF was: spr╀ */();
         sprvof.spr_u2042__u222F_/* $VF was: spr⁂∯ */(abyte, abyte2, l);
         i1++;
         l += i;
      }

      return abyte;
   }

   public sprlpf spr_u253E__u2013_/* $VF was: spr┾– */() {
      return this.spr_u2031_;
   }

   public spreqf spr_u322B__u20E1__u222E_/* $VF was: spr㈫⃡∮ */() {
      return this.spr_u201D_;
   }

   public List<sprknf> spr_u2526__u203B_/* $VF was: spr┦※ */() {
      return this.spr_u203C_;
   }

   public sprbsf(sprwqf sprwqf) {
      this.spr_u2031_ = sprwqf.spr_u2153__u222E_/* $VF was: spr⅓∮ */(sprwqf);
      if (this.spr_u2031_ == null) {
         throw new NullPointerException(sprvnd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a\\\u0018\\\u0007NJ\u0000W\u001d\u0004H\u0006Q"));
      }

      int i = this.spr_u2031_.spr_u3027__u222E_/* $VF was: spr〧∮ */();
      int j = this.spr_u2031_.spr_u21AE__u2242_/* $VF was: spr↮≂ */().spr_u253E__u2013_/* $VF was: spr┾– */().spr_u251A__u222F_/* $VF was: spr┚∯ */();
      int k = this.spr_u2031_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      byte[] abyte;
      if ((abyte = sprwqf.spr_u3028__u222F_/* $VF was: spr〨∯ */(sprwqf)) == null) {
         spreqf spreqf;
         sprwqf sprwqfx;
         if ((spreqf = sprwqf.spr_u06E9__u222F_/* $VF was: spr۩∯ */(sprwqf)) != null) {
            this.spr_u201D_ = spreqf;
            sprwqfx = sprwqf;
         } else {
            this.spr_u201D_ = new spreqf(this.spr_u2031_.spr_u21AE__u2242_/* $VF was: spr↮≂ */().spr_u253E__u2013_/* $VF was: spr┾– */(), new byte[j][i]);
            sprwqfx = sprwqf;
         }

         List list;
         if ((list = sprwqf.spr_u2585__u222F_/* $VF was: spr▅∯ */(sprwqfx)) != null) {
            if (list.size() != k) {
               throw new IllegalArgumentException(
                  sprvnd.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0019T\u0010XJR\f\u001d\u000bH\u001eU:\\\u001eUJS\u000fX\u000eNJI\u0005\u001d\bXJX\u001bH\u000bQJI\u0005\u001d\u0002X\u0003Z\u0002IJR\f\u001d\u001eO\u000fX"
                  )
               );
            }

            this.spr_u203C_ = list;
         } else {
            this.spr_u203C_ = new ArrayList<>();
         }
      } else {
         int l = j * i;
         int i1 = k * i;
         int j1 = l + i1;
         if (abyte.length != j1) {
            throw new IllegalArgumentException(sprgud.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\u000e|\tz\u0013n\u0015~Gs\u0006hGl\u0015t\t|Gh\u000ea\u0002"));
         }

         int k1 = 0;
         byte[][] abyte2 = new byte[j][];
         boolean flag = true;
         byte[][] abyte1 = abyte2;

         int l1;
         for (int j2 = l1 = 0; j2 < abyte1.length; j2 = l1) {
            abyte1[l1] = sprvof.spr_u322D__u20DF__u222F_/* $VF was: spr㈭⃟∯ */(abyte, k1, i);
            l1++;
            k1 += i;
         }

         this.spr_u201D_ = new spreqf(this.spr_u2031_.spr_u21AE__u2242_/* $VF was: spr↮≂ */().spr_u253E__u2013_/* $VF was: spr┾– */(), abyte1);
         ArrayList arraylist = new ArrayList();

         int i2;
         for (int k2 = i2 = 0; k2 < k; k2 = i2) {
            arraylist.add(new sprknf(i2, sprvof.spr_u322D__u20DF__u222F_/* $VF was: spr㈭⃟∯ */(abyte, k1, i)));
            i2++;
            k1 += i;
         }

         this.spr_u203C_ = arraylist;
      }
   }
}
