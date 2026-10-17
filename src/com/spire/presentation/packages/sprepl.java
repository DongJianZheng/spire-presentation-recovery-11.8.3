package com.spire.presentation.packages;


import com.spire.presentation.packages.sprhwl;
import com.spire.presentation.packages.sprigm;
import com.spire.presentation.packages.spriul;
import com.spire.presentation.packages.sprlpl;
import com.spire.presentation.packages.sprypl;
import java.util.Iterator;
import java.util.Set;
import java.io.IOException;
import java.math.BigInteger;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;

public class sprepl {
   private sprypl spr_u201C_;
   private Date spr_u2018_;
   private sprlpl spr_u2020_;
   private sprhwl spr_u2026_;
   private Collection spr_u203C_ = new HashSet();
   private BigInteger spr_u201D_;
   private Collection spr_u2031_ = new HashSet();

   public void spr_u2154__u2019_/* $VF was: spr⅔’ */(BigInteger biginteger) {
      this.spr_u201D_ = biginteger;
   }

   public spriul spr_u2535__u2013_/* $VF was: spr┵– */() {
      return new spriul(
         this.spr_u2020_,
         this.spr_u2026_,
         this.spr_u201D_,
         this.spr_u2018_,
         this.spr_u201C_,
         Collections.unmodifiableCollection(new HashSet(this.spr_u203C_)),
         Collections.unmodifiableCollection(new HashSet(this.spr_u2031_))
      );
   }

   public void spr_u2022__u2476_/* $VF was: spr•⑶ */(sprhwl sprhwl) {
      this.spr_u2026_ = sprhwl;
   }

   public void spr_u2544__u2476_/* $VF was: spr╄⑶ */(sprypl sprypl) {
      this.spr_u201C_ = sprypl;
   }

   public void spr_u00A7__u201C_/* $VF was: spr§“ */(Collection collection) throws IOException {
      this.spr_u203C_ = this.spr_u322B__u20E1__u201C_/* $VF was: spr㈫⃡“ */(collection);
   }

   public void spr_u232E__u222D_/* $VF was: spr⌮∭ */(sprigm sprigm) {
      this.spr_u203C_.add(sprigm);
   }

   public void spr_u25D1__u2476_/* $VF was: spr◑⑶ */(sprlpl sprlpl) {
      this.spr_u2020_ = sprlpl;
   }

   public void spr_u2511__u222D_/* $VF was: spr┑∭ */(sprigm sprigm) {
      this.spr_u2031_.add(sprigm);
   }

   public void spr_u21C6__u201C_/* $VF was: spr⇆“ */(Date date) {
      if (date != null) {
         this.spr_u2018_ = new Date(date.getTime());
      } else {
         this.spr_u2018_ = null;
      }
   }

   public void spr_u251B__u201C_/* $VF was: spr┛“ */(Collection collection) throws IOException {
      this.spr_u2031_ = this.spr_u322B__u20E1__u201C_/* $VF was: spr㈫⃡“ */(collection);
   }

   private /* synthetic */ Set spr_u322B__u20E1__u201C_(Collection arg0) throws IOException {
        Iterator iterator;
        if (arg0 == null || arg0.isEmpty()) {
            return new HashSet();
        }
        HashSet<sprigm> hashSet = new HashSet<sprigm>();
        Iterator iterator2 = iterator = arg0.iterator();
        while (iterator2.hasNext()) {
            Iterator iterator3 = iterator;
            iterator2 = iterator3;
            hashSet.add(sprigm.spr_u2531__u201C_(iterator3.next()));
        }
        return hashSet;
    }
}
