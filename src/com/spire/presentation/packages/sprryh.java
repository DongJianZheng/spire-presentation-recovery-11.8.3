package com.spire.presentation.packages;


import com.spire.presentation.packages.sprale;
import com.spire.presentation.packages.sprcqe;
import com.spire.presentation.packages.sprcse;
import com.spire.presentation.packages.sprhd;
import com.spire.presentation.packages.sprhve;
import com.spire.presentation.packages.sprine;
import com.spire.presentation.packages.sprocaa;
import com.spire.presentation.packages.sprrai;
import com.spire.presentation.packages.sprsvh;
import com.spire.presentation.packages.sprxi;
import java.security.cert.X509Certificate;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;

public class sprryh extends sprsvh {
   private sprale spr_u2031_;

   @Override
   public void spr_u253A__u233C_/* $VF was: spr┺⌼ */(sprxi sprxi) {
      if (!(sprxi instanceof sprrai)) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprocaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("NYnCnVk^}Vs^hY'GfEfZbCbEt\u0017jBtC'Ub\u0017fY'^iDsViTb\u0017hQ'"))
               .append(sprrai.class.getName())
               .append(".")
               .toString()
         );
      }

      this.spr_u2031_ = new sprale((sprrai)sprxi);
   }

   @Override
   public Collection spr_u257A__u233B_/* $VF was: spr╺⌻ */(sprhd sprhd) throws sprine {
      if (!(sprhd instanceof sprhve)) {
         return Collections.EMPTY_SET;
      } else {
         sprhve sprhve = (sprhve)sprhd;
         HashSet hashset = new HashSet();
         if (sprhve.getBasicConstraints() > 0) {
            hashset.addAll(this.spr_u2031_.spr_u2593__u21C6_/* $VF was: spr▓⇆ */(sprhve));
            hashset.addAll(this.spr_u2534__u233C_/* $VF was: spr┴⌼ */(sprhve));
            return hashset;
         } else if (sprhve.getBasicConstraints() == -2) {
            hashset.addAll(this.spr_u2031_.spr_u2534__u222C_/* $VF was: spr┴∬ */(sprhve));
            return hashset;
         } else {
            hashset.addAll(this.spr_u2031_.spr_u2534__u222C_/* $VF was: spr┴∬ */(sprhve));
            hashset.addAll(this.spr_u2031_.spr_u2593__u21C6_/* $VF was: spr▓⇆ */(sprhve));
            hashset.addAll(this.spr_u2534__u233C_/* $VF was: spr┴⌼ */(sprhve));
            return hashset;
         }
      }
   }

   private /* synthetic */ Collection spr_u2534__u233C_(sprhve arg0) throws sprine {
        HashSet hashSet = new HashSet();
        sprcqe sprcqe2 = new sprcqe();
        sprcqe2.spr_u203C__u222C_(arg0);
        sprcqe2.spr_u2556__u222C_(new sprhve());
        HashSet hashSet2 = new HashSet(this.spr_u2031_.spr_u2586__u222C_(sprcqe2));
        HashSet<X509Certificate> hashSet3 = new HashSet<X509Certificate>();
        HashSet<X509Certificate> hashSet4 = new HashSet<X509Certificate>();
        for (Object __recoveredObject68 : hashSet2) { sprcse sprcse2 = (sprcse)__recoveredObject68;
            if (sprcse2.spr_u2594__u00A7_() != null) {
                hashSet3.add(sprcse2.spr_u2594__u00A7_());
            }
            if (sprcse2.spr_u322C__u20DD__u2019_() == null) continue;
            hashSet4.add(sprcse2.spr_u322C__u20DD__u2019_());
        }
        HashSet hashSet5 = hashSet;
        hashSet5.addAll(hashSet3);
        hashSet.addAll(hashSet4);
        return hashSet5;
    }
}
