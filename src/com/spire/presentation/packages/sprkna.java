package com.spire.presentation.packages;


import com.spire.presentation.packages.spraua;
import com.spire.presentation.packages.sprb;
import com.spire.presentation.packages.sprgle;
import com.spire.presentation.packages.sprlqe;
import com.spire.presentation.packages.sprmae;
import com.spire.presentation.packages.sprmee;
import com.spire.presentation.packages.sprpbe;
import com.spire.presentation.packages.sprrva;
import com.spire.presentation.packages.sprude;
import com.spire.presentation.packages.sprvva;
import com.spire.presentation.packages.spryfe;
import com.spire.presentation.packages.sprz;
import java.util.Set;
import java.io.IOException;
import java.math.BigInteger;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;

/** @deprecated */
public class sprkna implements sprb {
   private sprz spr_u201C_;
   private Date spr_u2018_;
   private Collection spr_u2020_ = new HashSet();
   private Collection spr_u2026_ = new HashSet();
   private BigInteger spr_u203C_;
   private sprrva spr_u201D_;
   private spraua spr_u2031_;

   public void spr_u2154__u2019_/* $VF was: spr⅔’ */(BigInteger biginteger) {
      this.spr_u203C_ = biginteger;
   }

   public void spr_u2540__u201C_/* $VF was: spr╀“ */(byte[] abyte) throws IOException {
      this.spr_u2523__u201C_/* $VF was: spr┣“ */(sprmee.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte)));
   }

   @Override
   public boolean spr_u2021_/* $VF was: spr‡ */(Object object) {
      if (!(object instanceof sprz)) {
         return false;
      }

      sprz sprz = (sprz)object;
      if (this.spr_u201C_ != null && !this.spr_u201C_.equals(sprz)) {
         return false;
      }

      if (this.spr_u203C_ != null && !sprz.spr_u00AC_/* $VF was: spr¬ */().equals(this.spr_u203C_)) {
         return false;
      }

      if (this.spr_u201D_ != null && !sprz.spr_u00AE_/* $VF was: spr® */().equals(this.spr_u201D_)) {
         return false;
      }

      if (this.spr_u2031_ != null && !sprz.spr_u2022_/* $VF was: spr• */().equals(this.spr_u2031_)) {
         return false;
      }

      sprkna sprkna;
      if (this.spr_u2018_ != null) {
         try {
            sprz.spr_uFE3B_/* $VF was: spr︻ */(this.spr_u2018_);
         } catch (CertificateExpiredException certificateexpiredexception) {
            return false;
         } catch (CertificateNotYetValidException certificatenotyetvalidexception) {
            return false;
         }

         sprkna = this;
      } else {
         sprkna = this;
      }

      byte[] abyte;
      if ((!sprkna.spr_u2020_.isEmpty() || !this.spr_u2026_.isEmpty()) && (abyte = sprz.getExtensionValue(sprude.spr_u224B_.spr_u2539__u2018_/* $VF was: spr┹‘ */())) != null) {
         sprmae sprmae;
         try {
            sprmae = com.spire.presentation.packages.sprmae.spr_u2531__u201C_/* $VF was: spr┱“ */(
               new sprgle(((sprlqe)sprlqe.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte)).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()).spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()
            );
         } catch (IOException ioexception) {
            return false;
         } catch (IllegalArgumentException illegalargumentexception) {
            return false;
         }

         spryfe[] aspryfe = sprmae.spr_u258F__u21AE_/* $VF was: spr▏↮ */();
         if (!this.spr_u2020_.isEmpty()) {
            boolean flag = false;

            int i;
            for (int i1 = i = 0; i1 < aspryfe.length; i1 = ++i) {
               spryfe spryfex;
               sprpbe[] asprpbe = (spryfex = aspryfe[i]).spr_u2327__u21AE_/* $VF was: spr⌧↮ */();

               int j;
               for (int j1 = j = 0; j1 < asprpbe.length; j1 = ++j) {
                  if (this.spr_u2020_.contains(sprmee.spr_u2531__u201C_/* $VF was: spr┱“ */(asprpbe[j].spr_u2536__u21AE_/* $VF was: spr┶↮ */()))) {
                     flag = true;
                     break;
                  }
               }
            }

            if (!flag) {
               return false;
            }
         }

         if (!this.spr_u2026_.isEmpty()) {
            boolean flag1 = false;

            int k;
            for (int k1 = k = 0; k1 < aspryfe.length; k1 = ++k) {
               spryfe spryfe;
               sprpbe[] asprpbe1 = (spryfe = aspryfe[k]).spr_u2327__u21AE_/* $VF was: spr⌧↮ */();

               int l;
               for (int l1 = l = 0; l1 < asprpbe1.length; l1 = ++l) {
                  if (this.spr_u2026_.contains(sprmee.spr_u2531__u201C_/* $VF was: spr┱“ */(asprpbe1[l].spr_u222B__u21AE_/* $VF was: spr∫↮ */()))) {
                     flag1 = true;
                     break;
                  }
               }
            }

            if (!flag1) {
               return false;
            }
         }
      }

      return true;
   }

   public spraua spr_u2022_/* $VF was: spr• */() {
      return this.spr_u2031_;
   }

   public void spr_u25D1__u201C_/* $VF was: spr◑“ */(spraua spraua) {
      this.spr_u2031_ = spraua;
   }

   public sprrva spr_u00AE_/* $VF was: spr® */() {
      return this.spr_u201D_;
   }

   public void spr_u21C6__u201C_/* $VF was: spr⇆“ */(Date date) {
      if (date != null) {
         this.spr_u2018_ = new Date(date.getTime());
      } else {
         this.spr_u2018_ = null;
      }
   }

   public void spr_u224B__u201C_/* $VF was: spr≋“ */(sprrva sprrva) {
      this.spr_u201D_ = sprrva;
   }

   public void spr_u257D__u201C_/* $VF was: spr╽“ */(sprmee sprmee) {
      this.spr_u2020_.add(sprmee);
   }

   @Override
   public Object clone() {
      sprkna sprkna = new sprkna();
      sprkna.spr_u201C_ = this.spr_u201C_;
      sprkna.spr_u2018_ = this.spr_u257E__u2019_/* $VF was: spr╾’ */();
      sprkna.spr_u201D_ = this.spr_u201D_;
      sprkna.spr_u2031_ = this.spr_u2031_;
      sprkna.spr_u203C_ = this.spr_u203C_;
      sprkna.spr_u2026_ = this.spr_u2247__u201C_/* $VF was: spr≇“ */();
      sprkna.spr_u2020_ = this.spr_u251C__u201C_/* $VF was: spr├“ */();
      return sprkna;
   }

   public void spr_u00A7__u201C_/* $VF was: spr§“ */(Collection collection) throws IOException {
      this.spr_u2020_ = this.spr_u322B__u20E1__u201C_/* $VF was: spr㈫⃡“ */(collection);
   }

   public void spr_u2523__u201C_/* $VF was: spr┣“ */(sprmee sprmee) {
      this.spr_u2026_.add(sprmee);
   }

   public BigInteger spr_u00AC_/* $VF was: spr¬ */() {
      return this.spr_u203C_;
   }

   public Collection spr_u2247__u201C_/* $VF was: spr≇“ */() {
      return Collections.unmodifiableCollection(this.spr_u2026_);
   }

   public void spr_u21A1__u201C_/* $VF was: spr↡“ */(byte[] abyte) throws IOException {
      this.spr_u257D__u201C_/* $VF was: spr╽“ */(sprmee.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte)));
   }

   public sprz spr_u2582__u201C_/* $VF was: spr▂“ */() {
      return this.spr_u201C_;
   }

   public void spr_u251B__u201C_/* $VF was: spr┛“ */(Collection collection) throws IOException {
      this.spr_u2026_ = this.spr_u322B__u20E1__u201C_/* $VF was: spr㈫⃡“ */(collection);
   }

   public Date spr_u257E__u2019_/* $VF was: spr╾’ */() {
      return this.spr_u2018_ != null ? new Date(this.spr_u2018_.getTime()) : null;
   }

   public Collection spr_u251C__u201C_/* $VF was: spr├“ */() {
      return Collections.unmodifiableCollection(this.spr_u2020_);
   }

   public void spr_u222F__u201C_/* $VF was: spr∯“ */(sprz sprz) {
      this.spr_u201C_ = sprz;
   }

   private /* synthetic */ Set spr_u322B__u20E1__u201C_(Collection arg0) throws IOException {
        if (arg0 == null || arg0.isEmpty()) {
            return new HashSet();
        }
        HashSet hashSet = new HashSet();
        for (Object e : arg0) {
            if (e instanceof sprmee) {
                hashSet.add(e);
                continue;
            }
            hashSet.add(sprmee.spr_u2531__u201C_((Object)sprvva.spr_u25D1__u2019_((byte[])((byte[])e))));
        }
        return hashSet;
    }
}
