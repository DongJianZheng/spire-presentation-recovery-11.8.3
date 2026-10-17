package com.spire.presentation.packages;


import com.spire.presentation.packages.sprgsd;
import com.spire.presentation.packages.sprmee;
import com.spire.presentation.packages.sprmsd;
import com.spire.presentation.packages.sproqd;
import com.spire.presentation.packages.sprqxd;
import java.util.Iterator;
import java.util.Set;
import java.io.IOException;
import java.math.BigInteger;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;

public class sprtpd {
   private Date spr_u201C_;
   private sprgsd spr_u2018_;
   private sprmsd spr_u2020_;
   private Collection spr_u2026_ = new HashSet();
   private sproqd spr_u203C_;
   private Collection spr_u201D_ = new HashSet();
   private BigInteger spr_u2031_;

   public void spr_u250A__u21A0_/* $VF was: spr┊↠ */(sprgsd sprgsd) {
      this.spr_u2018_ = sprgsd;
   }

   public void spr_u2154__u2019_/* $VF was: spr⅔’ */(BigInteger biginteger) {
      this.spr_u2031_ = biginteger;
   }

   public void spr_u21C6__u201C_/* $VF was: spr⇆“ */(Date date) {
      if (date != null) {
         this.spr_u201C_ = new Date(date.getTime());
      } else {
         this.spr_u201C_ = null;
      }
   }

   public void spr_u2593__u21A0_/* $VF was: spr▓↠ */(sprmsd sprmsd) {
      this.spr_u2020_ = sprmsd;
   }

   public sprqxd spr_u2535__u2013_/* $VF was: spr┵– */() {
      return new sprqxd(
         this.spr_u2018_,
         this.spr_u2020_,
         this.spr_u2031_,
         this.spr_u201C_,
         this.spr_u203C_,
         Collections.unmodifiableCollection(new HashSet(this.spr_u2026_)),
         Collections.unmodifiableCollection(new HashSet(this.spr_u201D_))
      );
   }

   public void spr_u251B__u201C_/* $VF was: spr┛“ */(Collection collection) throws IOException {
      this.spr_u201D_ = this.spr_u322B__u20E1__u201C_/* $VF was: spr㈫⃡“ */(collection);
   }

   public void spr_u222B__u21A0_/* $VF was: spr∫↠ */(sproqd sproqd) {
      this.spr_u203C_ = sproqd;
   }

   public void spr_u257D__u201C_/* $VF was: spr╽“ */(sprmee sprmee) {
      this.spr_u2026_.add(sprmee);
   }

   public void spr_u00A7__u201C_/* $VF was: spr§“ */(Collection collection) throws IOException {
      this.spr_u2026_ = this.spr_u322B__u20E1__u201C_/* $VF was: spr㈫⃡“ */(collection);
   }

   public void spr_u2523__u201C_/* $VF was: spr┣“ */(sprmee sprmee) {
      this.spr_u201D_.add(sprmee);
   }

   private /* synthetic */ Set spr_u322B__u20E1__u201C_(Collection arg0) throws IOException {
        Iterator iterator;
        if (arg0 == null || arg0.isEmpty()) {
            return new HashSet();
        }
        HashSet<sprmee> hashSet = new HashSet<sprmee>();
        Iterator iterator2 = iterator = arg0.iterator();
        while (iterator2.hasNext()) {
            Iterator iterator3 = iterator;
            iterator2 = iterator3;
            hashSet.add(sprmee.spr_u2531__u201C_(iterator3.next()));
        }
        return hashSet;
    }
}
