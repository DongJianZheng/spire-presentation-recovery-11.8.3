package com.spire.presentation.packages;


import com.spire.presentation.packages.sprava;
import com.spire.presentation.packages.sprb;
import com.spire.presentation.packages.sprblb;
import com.spire.presentation.packages.sprcwa;
import com.spire.presentation.packages.sprgma;
import com.spire.presentation.packages.sprmua;
import com.spire.presentation.packages.sprw;
import com.spire.presentation.packages.sprwlb;
import com.spire.presentation.packages.sprzwa;
import java.security.cert.X509Certificate;
import com.spire.presentation.collections.CommentList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;

public class sprhpb extends sprwlb {
   private sprmua spr_u2031_;

   @Override
   public Collection spr_u2159__u2030_/* $VF was: spr⅙‰ */(sprb sprb) throws sprzwa {
      if (!(sprb instanceof sprgma)) {
         return Collections.EMPTY_SET;
      } else {
         sprgma sprgma = (sprgma)sprb;
         HashSet hashset = new HashSet();
         if (sprgma.getBasicConstraints() > 0) {
            hashset.addAll(this.spr_u2031_.spr_u258E__u201C_/* $VF was: spr▎“ */(sprgma));
            hashset.addAll(this.spr_u2339__u2030_/* $VF was: spr⌹‰ */(sprgma));
            return hashset;
         } else if (sprgma.getBasicConstraints() == -2) {
            hashset.addAll(this.spr_u2031_.spr_u2328__u201C_/* $VF was: spr⌨“ */(sprgma));
            return hashset;
         } else {
            hashset.addAll(this.spr_u2031_.spr_u2328__u201C_/* $VF was: spr⌨“ */(sprgma));
            hashset.addAll(this.spr_u2031_.spr_u258E__u201C_/* $VF was: spr▎“ */(sprgma));
            hashset.addAll(this.spr_u2339__u2030_/* $VF was: spr⌹‰ */(sprgma));
            return hashset;
         }
      }
   }

   @Override
   public void spr_u2510__u2031_/* $VF was: spr┐‱ */(sprw sprw) {
      if (!(sprw instanceof sprblb)) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  CommentList.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0007\f'\u0016'\u0003\"\u000b4\u0003:\u000b!\fn\u0012/\u0010/\u000f+\u0016+\u0010=B#\u0017=\u0016n\u0000+B/\fn\u000b \u0011:\u0003 \u0001+B!\u0004n"
                  )
               )
               .append(sprblb.class.getName())
               .append(".")
               .toString()
         );
      }

      this.spr_u2031_ = new sprmua((sprblb)sprw);
   }

   private /* synthetic */ Collection spr_u2339__u2030_(sprgma arg0) throws sprzwa {
        HashSet hashSet = new HashSet();
        sprcwa sprcwa2 = new sprcwa();
        sprcwa2.spr_u251D__u201C_(arg0);
        sprcwa2.spr_u2122__u201C_(new sprgma());
        HashSet hashSet2 = new HashSet(this.spr_u2031_.spr_u215A__u201C_(sprcwa2));
        HashSet<X509Certificate> hashSet3 = new HashSet<X509Certificate>();
        HashSet<X509Certificate> hashSet4 = new HashSet<X509Certificate>();
        for (Object __recoveredObject73 : hashSet2) { sprava sprava2 = (sprava)__recoveredObject73;
            if (sprava2.spr_u2594__u00A7_() != null) {
                hashSet3.add(sprava2.spr_u2594__u00A7_());
            }
            if (sprava2.spr_u322C__u20DD__u2019_() == null) continue;
            hashSet4.add(sprava2.spr_u322C__u20DD__u2019_());
        }
        HashSet hashSet5 = hashSet;
        hashSet5.addAll(hashSet3);
        hashSet.addAll(hashSet4);
        return hashSet5;
    }
}
